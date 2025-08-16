package com.cy.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cy.domain.*;
import com.cy.dto.PylfwxmDto;
import com.cy.dto.PzlxmDto;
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
 * 患者-诊疗项目关联表 前端控制器
 * </p>
 *
 * @author SIX
 * @since 2025-07-12
 */
@RestController
@RequestMapping("/patientzlxm")
@Tag(name = "患者-诊疗项目关联表管理")
public class PatientzlxmController {

    @Autowired
    private IPatientzlxmService patientzlxmService;

    @Autowired
    private IPatientService patientService;

    @Autowired
    private IZlxmService zlxmService;

    @Operation(summary = "添加患者-诊疗项目关联")
    @PostMapping("/addPatientzlxm")
    public ResultVo addPatientzlxm(@RequestBody PzlxmDto pzlxmDto){
        // 检查患者是否存在
        LambdaQueryWrapper<Patient> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Patient::getHospitalId,pzlxmDto.getHospitalId() );
        Patient patient = patientService.getOne(queryWrapper);
        if (patient == null) {
            return ResultVo.fail("患者不存在");
        }

        // 检查疾病是否存在
        LambdaQueryWrapper<Zlxm> lqw = new LambdaQueryWrapper<>();
        lqw.eq(Zlxm::getId, pzlxmDto.getZlxmId());
        Zlxm zlxm = zlxmService.getOne(lqw);
        if (zlxm == null) {
            return ResultVo.fail("诊疗项目不存在");
        }


        Patientzlxm record = new Patientzlxm();
        record.setHospitalId(pzlxmDto.getHospitalId());
        record.setZlxmId(pzlxmDto.getZlxmId());
        // 保存新记录
        boolean success = patientzlxmService.save(record);
        if (success) {
            return ResultVo.ok("医疗服务项目添加成功");
        } else {
            return ResultVo.fail("添加医疗服务项目失败");
        }

    }
}

