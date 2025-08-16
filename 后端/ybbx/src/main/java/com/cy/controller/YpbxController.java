package com.cy.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cy.domain.Ylfwxm;
import com.cy.domain.Ypbx;
import com.cy.dto.YpbxDto;
import com.cy.service.IYpbxService;
import com.cy.utils.ResultVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 药品报销	 前端控制器
 * </p>
 *
 * @author SIX
 * @since 2025-07-12
 */
@RestController
@RequestMapping("/ypbx")
@Tag(name = "药品报销")
public class YpbxController {
    @Autowired
    private IYpbxService ypbxService;

    @PostMapping("/listAllYpbx")
    @Operation(summary = "查询报销_分页")
    public ResultVo listAllYpbx(@RequestBody YpbxDto ypbxDto) {
        Page<Ypbx> page = new Page<>(ypbxDto.getCurrentPage(), ypbxDto.getPageSize());
        LambdaQueryWrapper<Ypbx> qw = new LambdaQueryWrapper<>();
        ypbxService.page(page, qw);
        return ResultVo.ok(page);
    }
    @Operation(summary = "添加报销")
    @PostMapping("/addYpbx")
    public ResultVo addYpbx(@RequestBody Ypbx ypbx) {
        boolean save = ypbxService.save(ypbx);
        return save ? ResultVo.ok("添加成功") : ResultVo.fail("添加失败");
    }
    @Operation(summary = "修改报销")
    @PostMapping("/updateYpbx")
    public ResultVo updateYpbx(@RequestBody Ypbx ypbx) {
        if(ypbx.getId() == null||ypbx == null){
            return ResultVo.fail("修改失败");
        }
        boolean update = ypbxService.updateById(ypbx);
        return update ? ResultVo.ok("修改成功") : ResultVo.fail("修改失败");
    }
    @Operation(summary = "删除报销")
    @PostMapping("/deleteYpbx")
    public ResultVo deleteYpbx(Integer id) {
        boolean delete = ypbxService.removeById(id);
        return delete ? ResultVo.ok("删除成功") : ResultVo.fail("删除失败");
    }

}

