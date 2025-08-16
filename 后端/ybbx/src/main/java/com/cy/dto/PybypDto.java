package com.cy.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "患者-医保药品信息管理")
public class PybypDto {
    /**
     * 住院号
     */
    @Schema(description = "住院号")
    private String hospitalId;

    /**
     * 医保药品主键ID
     */
    @Schema(description = "医保药品主键ID")
    private Integer ybypId;

}
