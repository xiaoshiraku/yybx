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
 * 医保药品目录表
 * </p>
 *
 * @author SIX
 * @since 2025-07-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description="医保药品目录表")
public class Ybyp implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "主键ID")
    private Integer id;

    /**
     * 药品分类
     */
    @Schema(description = "药品分类")
    private String drugClass;

    /**
     * 医保中文名称
     */
    @Schema(description = "医保中文名称")
    private String cnName;

    /**
     * 商品名
     */
    @Schema(description = "商品名")
    private String tradeName;

    /**
     * 规格
     */
    @Schema(description = "规格")
    private String specification;

    /**
     * 单位
     */
    @Schema(description = "单位")
    private String unit;

    /**
     * 生产企业
     */
    @Schema(description = "生产企业")
    private String manufacturer;

    /**
     * 支付标准(元)
     */
    @Schema(description = "支付标准(元)")
    private BigDecimal paymentStandard;

    /**
     * 备注
     */
    @Schema(description = "备注")
    private String remarks;

    /**
     * 逻辑删除（0：显示，1：删除）
     */
    @TableLogic(value = "0", delval = "1")
    @Schema(description = "逻辑删除（0：显示，1：删除）")
    private Integer isDeleted;


}
