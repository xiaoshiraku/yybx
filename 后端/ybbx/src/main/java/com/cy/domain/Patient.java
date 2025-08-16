package com.cy.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import java.time.LocalDate;
import com.baomidou.mybatisplus.annotation.TableId;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.TableLogic;
import java.io.Serializable;
import java.util.Date;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 患者住院信息表
 * </p>
 *
 * @author SIX
 * @since 2025-07-09
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class Patient implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    @Schema(description = "主键ID")
    private Integer id;

    /**
     * 住院号
     */
    @Schema(description = "住院号")
    private String hospitalId;

    /**
     * 0=未删除,1=删除
     */
    @TableLogic
    @Schema(description = "0=未删除,1=删除")
    private Integer isDeleted;

    /**
     * 姓名
     */
    @Schema(description = "姓名")
    private String brName;

    /**
     * 身份证号
     */
    @Schema(description = "身份证号")
    private String idCard;

    /**
     * 年龄
     */
    @Schema(description = "年龄")
    private Integer age;

    /**
     * 年龄类型:0=岁,1=月
     */
    @Schema(description = "年龄类型:0=岁,1=月")
    private Integer ageType;

    /**
     * 出生日期
     */
    @Schema(description = "出生日期")
    private Date birthDate;

    /**
     * 性别:0=男,1=女
     */
    @Schema(description = "性别:0=男,1=女")
    private Integer gender;

    /**
     * 家庭住址(可选)
     */
    @Schema(description = "家庭住址(可选)")
    private String address;

    /**
     * 结算类别:0=医保,1=自费
     */
    @Schema(description = "结算类别:0=医保,1=自费")
    private Integer settlementType;

    /**
     * 工作状态:0=在职,1=退休,2=学生,3=失业
     */
    @Schema(description = "工作状态:0=在职,1=退休")
    private Integer employmentStatus;

    /**
     * 入院时间
     */
    @Schema(description = "入院时间")
//    暂时先用date类型，后续再优化看能不能搞成时分秒
    private Date admissionTime;


}
