package com.cy.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cy.domain.Ybyp;
import com.cy.domain.Ylfwxm;
import com.cy.dto.YlfwxmDto;
import com.cy.service.IYlfwxmService;
import com.cy.utils.ResultVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 医疗服务项目 前端控制器
 * </p>
 *
 * @author SIX
 * @since 2025-07-12
 */
@RestController
@RequestMapping("/ylfwxm")
@Tag(name = "医疗服务项目")
public class YlfwxmController {
    @Autowired
    private IYlfwxmService ylfwxmService;


    @PostMapping("/listAllYlfwxm")
    @Operation(summary = "查询项目_分页")
    public ResultVo listAllYlfwxm(@RequestBody YlfwxmDto ylfwxmDto){
        Page<Ylfwxm> page = new Page<>(ylfwxmDto.getCurrentPage(), ylfwxmDto.getPageSize());
        LambdaQueryWrapper<Ylfwxm> qw = new LambdaQueryWrapper<>();
        ylfwxmService.page(page, qw);
        return ResultVo.ok(page);
    }
    @PostMapping("/getYlfwxmByItemName")
    @Operation(summary = "根据项目名称查询项目—分页")
    public ResultVo getYlfwxmByItemName(@RequestBody YlfwxmDto ylfwxmDto){
        Page<Ylfwxm> page = new Page<>(ylfwxmDto.getCurrentPage(), ylfwxmDto.getPageSize());
        LambdaQueryWrapper<Ylfwxm> qw = new LambdaQueryWrapper<>();
        qw.like(Ylfwxm::getItemName, ylfwxmDto.getItemName());
        ylfwxmService.page(page, qw);
        return ResultVo.ok(page);
    }
    @Operation(summary = "添加项目")
    @PostMapping("/addYlfwxm")
    public ResultVo addYlfwxm(@RequestBody Ylfwxm ylfwxm){
        return ylfwxmService.save(ylfwxm) ? ResultVo.ok("添加成功") : ResultVo.fail("添加失败");
    }
    @Operation(summary = "根据ID修改项目")
    @PostMapping("/updateYlfwxm")
    public ResultVo updateYlfwxm(@RequestBody Ylfwxm ylfwxm){
        if (ylfwxm.getId() == null) {
            return ResultVo.fail("ID不能为空");
        }
        return ylfwxmService.updateById(ylfwxm) ? ResultVo.ok("修改成功") : ResultVo.fail("修改失败");
    }
    @Operation(summary = "根据ID删除项目")
    @GetMapping("/deleteYlfwxm/{id}")
    public ResultVo deleteYlfwxm(@PathVariable Integer  id){
        return ylfwxmService.removeById(id) ? ResultVo.ok("删除成功") : ResultVo.fail("删除失败");
    }

}

