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
 * 医院报销比例
 * </p>
 *
 * @author sf
 * @since 2025-07-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "医院报销比例")
public class Yybx implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID，自增
     */
    @Schema(description = "主键ID，自增")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 起付线
     */
    @Schema(description = "起付线")
    private Integer deductible;

    /**
     * 等级线
     */
    @Schema(description = "等级线")
    private Integer gradeLine;

    /**
     * 人员类别（0:在职，1：停职 ）
     */
    @Schema(description = "人员类别（0:在职，1：停职 ）")
    private Integer personnelType;

    /**
     * 报销比例
     */
    @Schema(description = "报销比例")
    private Integer reimbursementRatio;

    /**
     * 状态，（0：启用，1：停用 ）
     */
    @Schema(description = "状态，（0：启用，1：停用 ）")
    private Integer status;

    /**
     * 医院等级（1：一级，2：二级，3：三级 ）
     */
    @Schema(description = "医院等级（1：一级，2：二级，3：三级 ）")
    private Integer hospitalGrade;

    /**
     * 逻辑删除字段（0：显示，1：删除）
     */
    @Schema(description = "逻辑删除（0：显示，1：删除）")
    @TableLogic(value = "0", delval = "1")
    private Integer isDeleted;

}
