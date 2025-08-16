package com.cy.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 药品报销	
 * </p>
 *
 * @author SIX
 * @since 2025-07-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class Ypbx implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "主键")
    private Integer id;

    /**
     * 药品分类（等级）
     */
    @Schema(description = "药品分类（等级）")
    private String drugClass;

    /**
     * 报销比例
     */
    @Schema(description = "报销比例")
    private Integer reimbursementRate;

    /**
     * 状态（0：启用，1：停用)
     */
    @Schema(description = "状态（0：启用，1：停用)")
    private Integer status;

    /**
     * 逻辑删除字段（0：显示，1：删除）
     */
    @Schema(description = "逻辑删除字段（0：显示，1：删除）")
    @TableLogic(value = "0", delval = "1")
    private Integer isDeleted;


}
