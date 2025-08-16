package com.cy.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "诊疗项目管理")
public class ZlxmDto {
    @Schema(description = "当前页码")
    private Integer currentPage;
    @Schema(description = "每页显示数")
    private Integer pageSize;
    @Schema(description = "项目名称（如门诊诊查费(医师)）")
    private String itemName;
    @Schema(description = "项目id")
    private Integer id;
    @Schema(description = "财务分类代码")
    private String financialClassification;
    @Schema(description = "项目内部编码")
    private String itemCode;
}
