package com.cy.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cy.domain.Disease;
import com.cy.domain.Ybyp;
import com.cy.dto.DiseaseDto;
import com.cy.dto.YbypDto;
import com.cy.service.IYbypService;
import com.cy.utils.ResultVo;
import com.cy.vo.YbypVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 医保药品目录表 前端控制器
 * </p>
 *
 * @author SIX
 * @since 2025-07-12
 */
@RestController
@RequestMapping("/ybyp")
@Tag(name = "医保药品目录表管理")
public class YbypController {
    @Autowired
    private IYbypService ybypService;


    @Operation(summary = "查询药品_分页")
    @PostMapping("/listAllYbyp")
    public ResultVo listAllYbyp(@RequestBody YbypDto ybypDto) {
        IPage<Ybyp> page = new Page<>(ybypDto.getCurrentPage(), ybypDto.getPageSize());
        LambdaQueryWrapper<Ybyp> lqw = new LambdaQueryWrapper<>();
        ybypService.page(page,lqw);
        return ResultVo.ok(page);
    }

    @Operation(summary = "根据中文名查询药品")
    @PostMapping("/getYbypByCnName")
    public ResultVo getYbypByCnName(@RequestBody YbypDto ybypDto) {
        IPage< Ybyp> page = new Page<>(ybypDto.getCurrentPage(),ybypDto.getPageSize());
        LambdaQueryWrapper<Ybyp> lqw = new LambdaQueryWrapper<>();
        if(ybypDto.getCnName() != null &&  !ybypDto.getCnName().isEmpty()){
            lqw.like(Ybyp::getCnName,ybypDto.getCnName());
        }
        ybypService.page(page,lqw);
        return ResultVo.ok(page);
    }

    @Operation(summary = "根据ID修改药品")
    @PostMapping("/updateYbyp")
    public ResultVo updateYbyp(@RequestBody Ybyp ybyp) {
        if (ybyp.getId() == null){
            return ResultVo.fail("ID不能为空");
        }
        ybypService.updateById(ybyp);
        return ResultVo.ok("修改成功");
    }

    @Operation(summary = "删除药品")
    @GetMapping("/deleteYbyp/{id}")
    public ResultVo deleteYbyp(@PathVariable Integer id) {
        ybypService.removeById(id);
        return ResultVo.ok("删除成功");
    }
    @Operation(summary = "添加药品")
    @PostMapping("/addYbyp")
    public ResultVo addYbyp(@RequestBody Ybyp ybyp) {
        ybypService.save(ybyp);
        return ResultVo.ok("添加成功");
    }

}

