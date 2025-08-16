package com.cy.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "患者-医疗服务项目信息管理")
public class PylfwxmDto {
    /**
     * 住院号
     */
    @Schema(description = "住院号")
    private String hospitalId;

    /**
     * 医疗服务项目主键ID
     */
    @Schema(description = "医疗服务项目主键ID")
    private Integer ylfwxmId;

}
