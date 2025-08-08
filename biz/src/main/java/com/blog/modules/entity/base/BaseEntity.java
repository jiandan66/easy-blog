package com.blog.modules.entity.base;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Schema(name = "BaseEntity", description = "实体类基类")
public class BaseEntity<T> extends Model implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 删除标记
     */
    @TableLogic
    @TableField("is_del")
    @Schema(description = "删除标记")
    private Integer isDel;

    /**
     * 创建人
     */
    @TableField("create_by")
    @Schema(description = "创建人")
    private Long createBy;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    @TableField("update_by")
    @Schema(description = "修改人")
    private Long updateBy;

    /**
     * 修改时间
     */
    @TableField(value = "update_time", fill = FieldFill.UPDATE)
    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

}
