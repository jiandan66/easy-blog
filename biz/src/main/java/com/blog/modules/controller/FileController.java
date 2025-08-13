package com.blog.modules.controller;

import com.blog.modules.entity.query.FileQuery;
import com.blog.modules.service.FileService;
import com.blog.modules.service.FileUploaderStrategy;
import com.blog.modules.utils.FileUtils;
import com.blog.response.RestResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * <p>
 * 博客文件表 前端控制器
 * </p>
 *
 * @author hwk
 * @since 2025-08-12
 */
@Slf4j
@RestController
@RequestMapping("/modules/file")
@RequiredArgsConstructor
public class FileController {

    private final FileUtils fileUtils;

    @PostMapping(value = "/uploadFile")
    @Operation(summary = "上传文件", description = "上传文件",
            parameters = {@Parameter(description = "文件", name = "file", required = true, schema = @Schema(implementation = MultipartFile.class)),
                    @Parameter(name = "fileSha", description = "文件sha", required = false, schema = @Schema(implementation = String.class))
            })
    public RestResponse<?> uploadFile(@RequestParam("file") MultipartFile file, @RequestParam(value = "fileSha", required = false) String fileSha) {
        return RestResponse.success(fileUtils.uploadFile(file, fileSha));
    }

    @PostMapping(value = "/switchStorageType")
    @Operation(summary = "切换存储类型", description = "切换存储类型",
            parameters = {@Parameter(description = "存储类型", required = true, schema = @Schema(implementation = String.class))})
    public RestResponse<?> switchStorageType(@RequestParam @NotBlank(message = "存储类型不能为空") String storageType) {
        fileUtils.switchStorageType(storageType);
        return RestResponse.success();
    }

    @PostMapping(value = "/pageFile")
//    @RequiresPermissions("file:pageFile")
    @Operation(summary = "分页查询文件列表", description = "分页查询文件列表",
            parameters = {@Parameter(description = "分页查询对象", required = true, schema = @Schema(implementation = FileQuery.class))})
    public RestResponse<?> pageFile(@Valid @RequestBody FileQuery fileQuery) {
        return RestResponse.success(fileUtils.pageFile(fileQuery));
    }


}
