package com.cy.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "患者-诊疗项目信息管理")
public class PzlxmDto {

    /**
     * 住院号
     */
    @Schema(description = "住院号")
    private String hospitalId;

    /**
     * 诊疗项目主键ID
     */
    @Schema(description = "诊疗项目主键ID")
    private Integer zlxmId;

}
