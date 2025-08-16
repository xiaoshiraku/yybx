package com.cy.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cy.domain.*;
import com.cy.dto.PdiseaseDto;
import com.cy.dto.PybypDto;
import com.cy.service.*;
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
 * 患者-医保药品关联表 前端控制器
 * </p>
 *
 * @author SIX
 * @since 2025-07-12
 */
@RestController
@RequestMapping("/patientybyp")
@Tag(name = "患者-医保药品关联表管理")
public class PatientybypController {
    @Autowired
    private IPatientybypService patientybypService;


    @Autowired
    private IPatientService patientService;

    @Autowired
    private IYbypService ybypService;

    @Operation(summary = "添加患者-药品关联")
    @PostMapping("/addPatientYbyp")
    public ResultVo addPatientYbyp(@RequestBody PybypDto patientybypDto){
        // 检查患者是否存在
        LambdaQueryWrapper<Patient> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Patient::getHospitalId,patientybypDto.getHospitalId() );
        Patient patient = patientService.getOne(queryWrapper);
        if (patient == null) {
            return ResultVo.fail("患者不存在");
        }
        // 检查疾病是否存在
        LambdaQueryWrapper<Ybyp> lqw = new LambdaQueryWrapper<>();
        lqw.eq(Ybyp::getId, patientybypDto.getYbypId());
        Ybyp ybyp = ybypService.getOne(lqw);
        if (ybyp == null) {
            return ResultVo.fail("药品不存在");
        }
        Patientybyp record = new Patientybyp();
        record.setHospitalId(patientybypDto.getHospitalId());
        record.setYbypId(patientybypDto.getYbypId());
        // 保存新记录
        boolean success = patientybypService.save(record);
        if (success) {
            return ResultVo.ok("药品添加成功");
        } else {
            return ResultVo.fail("添加药品失败");
        }
    }

}

