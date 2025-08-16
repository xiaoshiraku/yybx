package com.cy.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cy.domain.*;
import com.cy.dto.PybypDto;
import com.cy.dto.PylfwxmDto;
import com.cy.service.IPatientService;
import com.cy.service.IPatientylfwxmService;
import com.cy.service.IYbypService;
import com.cy.service.IYlfwxmService;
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
 * 患者-医疗服务项目关联表 前端控制器
 * </p>
 *
 * @author SIX
 * @since 2025-07-12
 */
@RestController
@RequestMapping("/patientylfwxm")
@Tag(name = "患者-医疗服务项目关联表管理")
public class PatientylfwxmController {

    @Autowired
    private IPatientylfwxmService patientylfwxmService;

    @Autowired
    private IPatientService patientService;

    @Autowired
    private IYlfwxmService ylfwxmService;

    @Operation(summary = "添加患者-医疗服务项目关联")
    @PostMapping("/addPatientylfwxm")
    public ResultVo addPatientylfwxm(@RequestBody PylfwxmDto pylfwxmDto){
        // 检查患者是否存在
        LambdaQueryWrapper<Patient> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Patient::getHospitalId,pylfwxmDto.getHospitalId() );
        Patient patient = patientService.getOne(queryWrapper);
        if (patient == null) {
            return ResultVo.fail("患者不存在");
        }

        // 检查疾病是否存在
        LambdaQueryWrapper<Ylfwxm> lqw = new LambdaQueryWrapper<>();
        lqw.eq(Ylfwxm::getId, pylfwxmDto.getYlfwxmId());
        Ylfwxm ylfwxm = ylfwxmService.getOne(lqw);
        if (ylfwxm == null) {
            return ResultVo.fail("医疗服务项目不存在");
        }


        Patientylfwxm record = new Patientylfwxm();
        record.setHospitalId(pylfwxmDto.getHospitalId());
        record.setYlfwxmId(pylfwxmDto.getYlfwxmId());
        // 保存新记录
        boolean success = patientylfwxmService.save(record);
        if (success) {
            return ResultVo.ok("医疗服务项目添加成功");
        } else {
            return ResultVo.fail("添加医疗服务项目失败");
        }

    }

}

