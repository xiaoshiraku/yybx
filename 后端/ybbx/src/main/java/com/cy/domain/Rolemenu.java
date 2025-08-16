package com.cy.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 
 * </p>
 *
 * @author SIX
 * @since 2025-07-09
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "角色菜单关联表")
public class Rolemenu implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 角色编号
     */
    @Schema(description = "角色编号")
    private Integer roleId;

    /**
     * 菜单编号
     */
    @Schema(description = "菜单编号")
    private Integer menu;


}
