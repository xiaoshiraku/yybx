package com.cy.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cy.domain.Disease;
import com.cy.domain.Patient;
import com.cy.dto.DiseaseDto;
import com.cy.service.IDiseaseService;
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
 * 国际疾病分类表 前端控制器
 * </p>
 *
 * @author SIX
 * @since 2025-07-11
 */
@RestController
@RequestMapping("/disease")
@Tag(name = "疾病分类接口")
public class DiseaseController {

    @Autowired
    private IDiseaseService diseaseService;


    @Operation(summary = "获取所有疾病")
    @PostMapping("/getAllDiseases")
    public ResultVo getAllDiseases(@RequestBody DiseaseDto diseaseDto) {
        IPage<Disease> page = new Page<>(diseaseDto.getCurrentPage(), diseaseDto.getPageSize());
        LambdaQueryWrapper<Disease> lqw = new LambdaQueryWrapper<>();
        diseaseService.page(page,lqw);
        return ResultVo.ok(page);
    }

    @Operation(summary = "根据名称获取疾病")
    @PostMapping("/getDiseasesByName")
    public ResultVo getDiseasesByName(@RequestBody DiseaseDto diseaseDto) {
        IPage< Disease> page = new Page<>(diseaseDto.getCurrentPage(),diseaseDto.getPageSize());
        LambdaQueryWrapper<Disease> lqw = new LambdaQueryWrapper<>();
        if(diseaseDto.getDiseaseName()!= null && !diseaseDto.getDiseaseName().isEmpty()){
            lqw.like(Disease::getDiseaseName,diseaseDto.getDiseaseName());
        }
        diseaseService.page(page,lqw);
        return ResultVo.ok(page);
    }
}

