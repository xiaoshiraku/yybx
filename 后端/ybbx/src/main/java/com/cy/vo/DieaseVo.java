package com.cy.vo;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description="diseaseVo对象")
public class DieaseVo {
    /**
     * 国际ICD编码（主键）
     */
    @TableId(value = "icd_code")
    @Schema(description = "国际ICD编码（主键）")
    private String icdCode;

    /**
     * 疾病编码
     */
    @Schema(description = "疾病编码")
    private String diseaseCode;

    /**
     * 疾病名称
     */
    @Schema(description = "疾病名称")
    private String diseaseName;

    /**
     * 疾病分类
     */
    @Schema(description = "疾病分类")
    private String diseaseCategory;

    /**
     * 删除状态:0=未删除,1=已删除
     */
    @TableLogic(value = "0", delval = "1")
    @Schema(description = "逻辑删除标记:0=未删除,1=已删除")
    private Integer isDeleted;

    /**
     * 诊断类别（0-入门诊断，1-主要诊断，2-其它诊断）
     */
    @Schema(description = "诊断类别（0-入门诊断，1-主要诊断，2-其它诊断）")
    private Integer dignoseClass;


}
