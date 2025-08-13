package com.blog.modules.entity.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 文件VO类
 *
 * @Author onion
 * @Date 2025/08/12 21:24
 **/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FileDTO {

    @Schema(description = "文件id")
    private Long fileId;

    @Schema(description = "存储桶名称")
    private String bucketName;

    @Schema(description = "原始文件名")
    private String fileOrigName;

    @Schema(description = "文件名")
    private String fileName;

    @Schema(description = "文件类型")
    private String fileType;

    @Schema(description = "文件路径")
    private String filePath;

    @Schema(description = "文件大小")
    private String fileSize;

    @Schema(description = "文件摘要")
    private String fileSha;

    @Schema(description = "文件URL")
    private String fileUrl;

}
