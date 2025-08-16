package com.cy.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "医保药品信息管理")
public class YbypDto {
    @Schema(description = "当前页码")
    private Integer currentPage;
    @Schema(description = "每页显示数")
    private Integer pageSize;
    @Schema(description = "药品名称")
    private String cnName;
}
