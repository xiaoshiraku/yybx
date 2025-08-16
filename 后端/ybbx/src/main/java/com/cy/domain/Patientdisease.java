package com.cy.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.TableLogic;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 患者-疾病关联表
 * </p>
 *
 * @author SIX
 * @since 2025-07-09
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "患者-疾病关联表")
public class Patientdisease implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "主键ID")
    private Integer id;

    /**
     * 国际ICD编码（疾病主键）
     */
    @Schema(description = "国际ICD编码（疾病主键）")
    private String icdCode;

    /**
     * 住院号
     */
    @Schema(description = "住院号")
    private String hospitalId;

    /**
     * 诊断类别（0-入门诊断，1-主要诊断，2-其它诊断）
     */
    @Schema(description = "诊断类别（0-入门诊断，1-主要诊断，2-其它诊断）")
    private Integer dignoseClass;

    /**
     * 删除状态:0=未删除,1=已删除
     */
    @TableLogic(value = "0", delval = "1")
    @Schema(description = "删除状态:0=未删除,1=已删除")
    private Integer idDeleted;


}
