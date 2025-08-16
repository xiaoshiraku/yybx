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
 * 诊疗项目
 * </p>
 *
 * @author SIX
 * @since 2025-07-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Schema(name="诊疗项目")
public class Zlxm implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 唯一主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "唯一主键")
    private Integer id;

    /**
     * 财务分类代码（单字母分类，如C）
     */
    @Schema(description = "财务分类代码（单字母分类，如C）")
    private String financialClassification;

    /**
     * 项目内部编码（如110200001-1）
     */
    @Schema(description = "项目内部编码（如110200001-1）")
    private String itemCode;

    /**
     * 国家标准编码（长格式编码，如001102000010300-110200001-1）
     */
    @Schema(description = "国家标准编码（长格式编码，如001102000010300-110200001-1）")
    private String nationalStandardCode;

    /**
     * 项目名称（如门诊诊查费(医师)）
     */
    @Schema(description = "项目名称（如门诊诊查费(医师)）")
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
     * 计价单位（如次/件/千克）
     */
    @Schema(description = "计价单位（如次/件/千克）")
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
    @Schema(description = "逻辑删除字段（0：显示，1：删除）")
    private Integer isDeleted;


}
