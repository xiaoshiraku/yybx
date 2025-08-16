package com.cy.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@Schema(name = "患者信息管理")
public class PatientDto {
    @Schema(description = "当前页码")
    private Integer currentPage;
    @Schema(description = "每页显示数")
    private Integer pageSize;
    @Schema(description = "患者姓名")
    private String brName;

    @Schema(description = "住院号")
    private String hospitalId;
}
