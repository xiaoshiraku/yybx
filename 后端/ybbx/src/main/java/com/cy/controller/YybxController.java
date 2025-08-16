package com.cy.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cy.domain.Yybx;
import com.cy.dto.YybxDto;
import com.cy.service.IYybxService;
import com.cy.utils.ResultVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 医院报销比例 前端控制器
 * </p>
 *
 * @author sf
 * @since 2025-07-12
 */
@RestController
@RequestMapping("/yybx")
@Tag(name = "医院报销比例管理")
public class YybxController {
    @Autowired
    private IYybxService yybxService;

    @Operation(summary = "新增医院报销比例")
    @PostMapping("/add")
    public ResultVo add(@RequestBody Yybx yybx) {
        return yybxService.save(yybx) ? ResultVo.ok("新增医院报销比例成功") : ResultVo.fail("新增医院报销比例失败");
    }

    @Operation(summary = "删除医院报销比例")
    @GetMapping("/delete/{id}")
    public ResultVo delete(@PathVariable Integer id){
        return yybxService.removeById(id) ? ResultVo.ok("删除医院报销比例成功") : ResultVo.fail("删除医院报销比例失败");
    }

    @Operation(summary = "查询医院报销比例-分页")
    @PostMapping("/select")
    public ResultVo select(@RequestBody YybxDto yybxDto) {
        Page<Yybx> page = new Page<>(yybxDto.getCurrentPage(), yybxDto.getPageSize());
        LambdaQueryWrapper<Yybx> lqw = new LambdaQueryWrapper<>();
        if (yybxDto.getHospitalGrade() != null ){
            lqw.eq(Yybx::getHospitalGrade, yybxDto.getHospitalGrade());
        }
        Page<Yybx> result = yybxService.page(page, lqw);
        return ResultVo.ok(result, "查询医院报销比例成功");
    }

    @Operation(summary = "修改医院报销比例")
    @PostMapping("/update")
    public ResultVo update(@RequestBody Yybx yybx) {
        if (yybx == null || yybx.getId() == null) {
            return ResultVo.fail("更新ID不能为空");
        }
        return yybxService.updateById(yybx) ? ResultVo.ok("修改医院报销比例成功") : ResultVo.fail("更新失败");
    }
}

