package com.cy.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cy.domain.Patient;
import com.cy.domain.User;
import com.cy.dto.PatientDto;
import com.cy.service.IPatientService;
import com.cy.utils.ResultVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.EqualsAndHashCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 患者住院信息表 前端控制器
 * </p>
 *
 * @author SIX
 * @since 2025-07-09
 */
@RestController
@RequestMapping("/patient")
@Tag(name = "患者信息管理")
public class PatientController {

    @Autowired
    private IPatientService patientService;

    @Operation(summary = "新增患者信息")
    @PostMapping("/addPatient")
    public ResultVo addPatient(@RequestBody Patient patient){
        return patientService.save(patient)?ResultVo.ok("新增患者信息成功"):ResultVo.fail("新增患者信息失败");
    }

    @Operation(summary = "查询患者 by 姓名")
    @PostMapping("/getPatientByName")
    public ResultVo getPatientByName(@RequestBody PatientDto patientDto){
        IPage< Patient> page = new Page<>(patientDto.getCurrentPage(),patientDto.getPageSize());
        LambdaQueryWrapper<Patient> lqw = new LambdaQueryWrapper<>();
        if(patientDto.getBrName() != null && !patientDto.getBrName().isEmpty()){
            lqw.like(Patient::getBrName,patientDto.getBrName());
        }
        patientService.page(page,lqw);
        return ResultVo.ok(page);
    }

    @Operation(summary = "查询所有患者")
    @PostMapping("/listPatient")
    public ResultVo listPatient(@RequestBody PatientDto patientDto){
        IPage<Patient> page = new Page<>(patientDto.getCurrentPage(), patientDto.getPageSize());
        LambdaQueryWrapper<Patient> lqw = new LambdaQueryWrapper<>();
        patientService.page(page,lqw);
        return ResultVo.ok(page);
    }

    @Operation(summary = "查询患者 by ID")
    @GetMapping("/getPatientByID/{id}")
    public ResultVo getPatientByID(@PathVariable Integer id){
        Patient patient = patientService.getById( id);
        if (patient == null) {
            return ResultVo.fail("患者不存在");
        }
        return ResultVo.ok(patient);
    }

    @Operation(summary = "修改患者 by ID")
    @PostMapping("/updatePatient")
    public ResultVo updatePatient(@RequestBody Patient patient){
        return patientService.updateById(patient)?ResultVo.ok("修改患者信息成功"):ResultVo.fail("修改患者信息失败");
    }


    @Operation(summary = "分页查询患者信息")
    @PostMapping("/listByPage")
    public ResultVo listByPage(@RequestBody PatientDto patientDto){
        IPage< Patient> page = new Page<>(patientDto.getCurrentPage(),patientDto.getPageSize());
        LambdaQueryWrapper<Patient> lqw = new LambdaQueryWrapper<>();
        if(patientDto.getHospitalId()!=null){
            lqw.eq(Patient::getHospitalId,patientDto.getHospitalId());
        }
        if(patientDto.getBrName()!=null) {
            lqw.like(Patient::getBrName, patientDto.getBrName());
        }
        lqw.eq(Patient::getIsDeleted,0);
        return ResultVo.ok(patientService.page(page,lqw));
    }


    @Operation(summary = "添加患者信息")
    @PostMapping("/add")
    public ResultVo add(@RequestBody Patient patient){
        return  patientService.save(patient)?ResultVo.ok("添加成功"):ResultVo.fail("添加失败");
    }

    @Operation(summary = "修改患者信息")
    @PostMapping("/update")
    public ResultVo update(@RequestBody Patient patient){
        return  patientService.updateById(patient)?ResultVo.ok("修改成功"):ResultVo.fail("修改失败");
    }

    @Operation(summary = "删除患者信息")
    @GetMapping("/delete/{id}")
    public ResultVo delete(@PathVariable Integer id){
        return  patientService.removeById(id)?ResultVo.ok("删除成功"):ResultVo.fail("删除失败");
    }

    @Operation(summary="根据患者查询药品详情")
    @GetMapping("/getDrug/{hospitalId}")
    public ResultVo getDrug(@PathVariable String hospitalId){
        return ResultVo.ok(patientService.getDrug(hospitalId));
    }

    @Operation(summary="根据患者查询诊疗项目")
    @GetMapping("/getZlxm/{hospitalId}")
    public ResultVo getZlxm(@PathVariable String hospitalId){
        return ResultVo.ok(patientService.getZlxm(hospitalId));
    }

    @Operation(summary = "根据患者查询诊断情况")
    @GetMapping("/getDisease/{hospitalId}")
    public ResultVo getDisease(@PathVariable String hospitalId){
        return ResultVo.ok(patientService.getDisease(hospitalId));
    }

    @Operation(summary = "根据患者查询医疗服务项目")
    @GetMapping("/getYlfwxm/{hospitalId}")
    public ResultVo getYlfwxm(@PathVariable String hospitalId){
        return ResultVo.ok(patientService.getYlfwxm(hospitalId));
    }


    @Operation(summary = "根据患者查询药品详情2.0")
    @GetMapping("/getDrug2/{hospitalId}")
    public ResultVo getDrug2(@PathVariable String hospitalId){
        return ResultVo.ok(patientService.getDrug2(hospitalId));
    }

}

