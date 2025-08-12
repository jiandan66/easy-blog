package com.blog.modules.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.blog.modules.entity.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 博客文件表
 * </p>
 *
 * @author hwk
 * @since 2025-08-12
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("blog_file")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = true)
@Schema(name = "FileEntity", description = "博客文件表")
public class FileEntity extends BaseEntity<FileEntity> {

    private static final long serialVersionUID = 1L;

    /**
     * 文件id
     */
    @Schema(description = "文件id")
    @TableId(value = "file_id", type = IdType.ASSIGN_ID)
    private Long fileId;

    /**
     * 存储桶名称
     */
    @TableField("bucket_name")
    @Schema(description = "存储桶名称")
    private String bucketName;

    /**
     * 原始文件名
     */
    @TableField("file_orig_name")
    @Schema(description = "原始文件名")
    private String fileOrigName;

    /**
     * 文件名
     */
    @TableField("file_name")
    @Schema(description = "文件名")
    private String fileName;

    /**
     * 文件类型
     */
    @TableField("file_type")
    @Schema(description = "文件类型")
    private String fileType;

    /**
     * 文件路径
     */
    @TableField("file_path")
    @Schema(description = "文件路径")
    private String filePath;

    /**
     * 文件大小
     */
    @TableField("file_size")
    @Schema(description = "文件大小")
    private String fileSize;

    /**
     * 删除标记
     */
    @TableLogic
    @TableField("is_del")
    @Schema(description = "删除标记")
    private Integer isDel;

    /**
     * 文件摘要
     */
    @TableField("file_sha")
    @Schema(description = "文件摘要")
    private String fileSha;

    @Override
    public Serializable pkVal() {
        return this.fileId;
    }
}
