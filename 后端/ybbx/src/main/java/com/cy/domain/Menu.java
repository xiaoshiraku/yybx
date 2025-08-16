package com.cy.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import java.util.List;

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
@Schema(description = "菜单表")
public class Menu implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 一级菜单索引
     */
    @Schema(description = "一级菜单索引")
    private String menusIndex;

    /**
     * 菜单标题
     */
    @Schema(description = "菜单标题")
    private String title;

    /**
     * 菜单路径
     */
    @Schema(description = "菜单路径")
    private String path;

    /**
     * 父级Id
     */
    @Schema(description = "父级Id")
    private Integer parentId;

    @TableField(exist = false)
    @Schema(name ="children",description = "子菜单")
    private List<Menu> children;

}
