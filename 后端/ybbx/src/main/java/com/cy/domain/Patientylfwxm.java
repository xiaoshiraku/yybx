package com.cy.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 患者-医疗服务项目关联表
 * </p>
 *
 * @author SIX
 * @since 2025-07-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Schema(name="患者-医疗服务项目关联表")
public class Patientylfwxm implements Serializable {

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
     * 医疗服务项目主键ID
     */
    @Schema(description = "医疗服务项目主键ID")
    private Integer ylfwxmId;

    /**
     * 删除状态:0=未删除,1=已删除
     */
    @TableLogic(value = "0", delval = "1")
    @Schema(description = "删除状态:0=未删除,1=已删除")
    private Integer isDeleted;


}
