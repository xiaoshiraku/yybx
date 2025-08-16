package com.cy.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cy.domain.Disease;
import com.cy.domain.Patient;
import com.cy.domain.Patientdisease;
import com.cy.dto.PdiseaseDto;
import com.cy.service.IDiseaseService;
import com.cy.service.IPatientService;
import com.cy.service.IPatientdiseaseService;
import com.cy.utils.ResultVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.EqualsAndHashCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 患者-疾病关联表 前端控制器
 * </p>
 *
 * @author SIX
 * @since 2025-07-09
 */
@RestController
@RequestMapping("/patientdisease")
@Tag(name = "患者-疾病关联表管理")
public class PatientdiseaseController {

    @Autowired
    private IPatientdiseaseService patientdiseaseService;

    @Autowired
    private IPatientService patientService;

    @Autowired
    private IDiseaseService diseaseService;

    @Operation(summary = "添加患者-疾病关联")
    @PostMapping("/addPatientDiagnosis")
    public ResultVo addPatientDiagnosis(@RequestBody PdiseaseDto pdiseaseDto){
        // 检查患者是否存在
        LambdaQueryWrapper<Patient> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Patient::getHospitalId,pdiseaseDto.getHospitalId() );
        Patient patient = patientService.getOne(queryWrapper);
        if (patient == null) {
            return ResultVo.fail("患者不存在");
        }
        // 检查疾病是否存在
        LambdaQueryWrapper<Disease> lqw = new LambdaQueryWrapper<>();
        lqw.eq(Disease::getIcdCode, pdiseaseDto.getIcdCode());
        Disease disease = diseaseService.getOne(lqw);
        if (disease == null) {
            return ResultVo.fail("疾病不存在");
        }
        Patientdisease record = new Patientdisease();
        record.setHospitalId(pdiseaseDto.getHospitalId());
        record.setIcdCode(pdiseaseDto.getIcdCode());
        record.setDignoseClass(pdiseaseDto.getDignoseClass());
        // 保存新记录
        boolean success = patientdiseaseService.save(record);
        if (success) {
            return ResultVo.ok("诊断添加成功");
        } else {
            return ResultVo.fail("添加诊断失败");
        }
        }
    }


