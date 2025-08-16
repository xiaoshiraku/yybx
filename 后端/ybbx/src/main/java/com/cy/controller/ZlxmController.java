package com.cy.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cy.domain.Ylfwxm;
import com.cy.domain.Zlxm;
import com.cy.dto.YlfwxmDto;
import com.cy.dto.ZlxmDto;
import com.cy.service.IZlxmService;
import com.cy.utils.ResultVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 诊疗项目 前端控制器
 * </p>
 *
 * @author SIX
 * @since 2025-07-12
 */
@RestController
@RequestMapping("/zlxm")
@Tag(name = "诊疗项目管理")
public class ZlxmController {

    @Autowired
    private IZlxmService zlxmService;

    @Operation(summary = "获取所有诊疗项目")
    @PostMapping("/getAllZlxm")
    public ResultVo getAllZlxm(@RequestBody ZlxmDto zlxmDto) {
        IPage<Zlxm> page = new Page<>(zlxmDto.getCurrentPage(), zlxmDto.getPageSize());
        LambdaQueryWrapper<Zlxm> lqw = new LambdaQueryWrapper<>();
        zlxmService.page(page,lqw);
        return ResultVo.ok(page);
    }

    @Operation(summary = "根据名称获取诊疗项目")
    @PostMapping("/getZlxmsByName")
    public ResultVo getZlxmsByName(@RequestBody ZlxmDto zlxmDto) {
        IPage<Zlxm> page = new Page<>(zlxmDto.getCurrentPage(),zlxmDto.getPageSize());
        LambdaQueryWrapper<Zlxm> lqw = new LambdaQueryWrapper<>();
        if(zlxmDto.getItemName() != null &&  !zlxmDto.getItemName().isEmpty()){
            lqw.like(Zlxm::getItemName,zlxmDto.getItemName());
        }
        zlxmService.page(page,lqw);
        return ResultVo.ok(page);
    }


    @Operation(summary = "新增诊疗项目")
    @PostMapping("/add")
    public ResultVo add(@RequestBody Zlxm zlxm){
        LambdaQueryWrapper<Zlxm> lqw = new LambdaQueryWrapper<>();
        lqw.eq(Zlxm::getItemCode, zlxm.getItemCode());
        Zlxm zlxm1 = zlxmService.getOne(lqw);
        if (zlxm1 != null) {
            return ResultVo.fail("项目已存在");
        }
        zlxmService.save(zlxm);
        return ResultVo.ok(zlxm1,"新增诊疗项目成功");
    }

    @Operation(summary = "删除诊疗项目")
    @GetMapping("/delete/{id}")
    public ResultVo delete(@PathVariable Integer id){
        try {
            boolean result = zlxmService.removeById(id);
            if (result) {
                return ResultVo.ok("删除诊疗项目成功");
            } else {
                return ResultVo.fail("删除失败，可能项目不存在");
            }
        } catch (Exception e) {
            return ResultVo.fail("删除诊疗项目出现异常：" + e.getMessage());
        }
    }

    @Operation(summary = "查询诊疗项目-分页")
    @PostMapping("/select")
    public ResultVo select(@RequestBody ZlxmDto zlxmDto){
        Page<Zlxm> page = new Page<>(zlxmDto.getCurrentPage(), zlxmDto.getPageSize());
        LambdaQueryWrapper<Zlxm> lqw = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(zlxmDto.getItemCode())) {
            lqw.like(Zlxm::getItemCode, zlxmDto.getItemCode());
        }
        if (StringUtils.hasText(zlxmDto.getItemName())) {
            lqw.like(Zlxm::getItemName, zlxmDto.getItemName());
        }
        if (StringUtils.hasText(zlxmDto.getFinancialClassification())) {
            lqw.eq(Zlxm::getFinancialClassification, zlxmDto.getFinancialClassification());
        }
        Page<Zlxm> zlxmPage = zlxmService.page(page, lqw);
        return ResultVo.ok(zlxmPage,"查询诊疗项目成功");
    }

    @Operation(summary = "修改诊疗项目")
    @PostMapping("/update")
    public ResultVo update(@RequestBody Zlxm zlxm) {
        if (zlxm == null || zlxm.getId() == null) {
            return ResultVo.fail("更新id不能为空");
        }
        boolean updateResult = zlxmService.updateById(zlxm);
        return updateResult ? ResultVo.ok("修改诊疗项目成功") : ResultVo.fail("更新失败");
    }

}

