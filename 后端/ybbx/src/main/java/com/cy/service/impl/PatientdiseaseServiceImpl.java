package com.cy.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cy.domain.Disease;
import com.cy.domain.Patient;
import com.cy.domain.Patientdisease;
import com.cy.mapper.DiseaseMapper;
import com.cy.mapper.PatientMapper;
import com.cy.mapper.PatientdiseaseMapper;
import com.cy.service.IPatientdiseaseService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cy.utils.ResultVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 患者-疾病关联表 服务实现类
 * </p>
 *
 * @author SIX
 * @since 2025-07-09
 */
@Service
public class PatientdiseaseServiceImpl extends ServiceImpl<PatientdiseaseMapper, Patientdisease> implements IPatientdiseaseService {


    }



