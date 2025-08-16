package com.cy.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@Schema(name = "患者疾病信息管理")
public class PdiseaseDto {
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

}
