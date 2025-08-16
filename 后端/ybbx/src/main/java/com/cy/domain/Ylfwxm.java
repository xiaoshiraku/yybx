package com.cy.domain;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 医疗服务项目
 * </p>
 *
 * @author SIX
 * @since 2025-07-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class Ylfwxm implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 唯一主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "唯一主键ID")
    private Integer id;

    /**
     * 财务分类代码（单字母分类，如C、G）
     */
    @Schema(description = "财务分类代码（单字母分类，如C、G）")
    private String financialClassification;

    /**
     * 项目内部编码（格式如：300000000/1）
     */
    @Schema(description = "项目内部编码（格式如：300000000/1）")
    private String itemCode;

    /**
     * 国家标准编码（长格式编码，如453300000010000-300000000/1）
     */
    @Schema(description = "国家标准编码（长格式编码，如453300000010000-300000000/1）")
    private String nationalStandardCode;

    /**
     * 项目名称（如使用膀胱镜加收）
     */
    @Schema(description = "项目名称（如使用膀胱镜加收）")
    private String itemName;

    /**
     * 项目内涵描述
     */
    @Schema(description = "项目内涵描述")
    private String itemContent;

    /**
     * 除外内容说明
     */
    @Schema(description = "除外内容说明")
    private String exclusionContent;

    /**
     * 计价单位（如次、台次）
     */
    @Schema(description = "计价单位（如次、台次）")
    private String pricingUnit;

    /**
     * 价格（精确到分）
     */
    @Schema(description = "价格（精确到分）")
    private BigDecimal price;

    /**
     * 补充说明
     */
    @Schema(description = "补充说明")
    private String explanation;

    /**
     * 逻辑删除字段（0：显示，1：删除）
     */
    @TableLogic(value = "0", delval = "1")
    private Integer isDeleted;


}
