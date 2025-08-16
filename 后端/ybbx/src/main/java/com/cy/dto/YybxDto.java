package com.cy.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "YybxDto对象")
public class YybxDto {
    @Schema(description = "当前页")
    private Integer currentPage;
    @Schema(description = "每页数量")
    private Integer pageSize;
    @Schema(description = "医院等级（1：一级，2：二级，3：三级 ）")
    private Integer hospitalGrade;
}
