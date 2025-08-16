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
 * 国际疾病分类表
 * </p>
 *
 * @author SIX
 * @since 2025-07-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class Disease implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 国际ICD编码（主键）
     */
    @Schema(description = "国际ICD编码（主键）")
    private String icdCode;

    /**
     * 疾病编码
     */
    @Schema(description = "疾病编码")
    private String diseaseCode;

    /**
     * 疾病名称
     */
    @Schema(description = "疾病名称")
    private String diseaseName;

    /**
     * 疾病分类
     */
    @Schema(description = "疾病分类")
    private String diseaseCategory;

    /**
     * 删除状态:0=未删除,1=已删除
     */
    @TableLogic(value = "0", delval = "1")
    @Schema(description = "删除状态:0=未删除,1=已删除")
    private Integer isDeleted;

    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "主键ID")
    private Integer id;


}
