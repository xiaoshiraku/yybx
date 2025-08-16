package com.cy.service;

import com.cy.domain.Patient;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cy.utils.ResultVo;

/**
 * <p>
 * 患者住院信息表 服务类
 * </p>
 *
 * @author pjy
 * @since 2025-07-10
 */
public interface IPatientService extends IService<Patient> {

    ResultVo getDrug(String hospitalId);

    ResultVo getZlxm(String hospitalId);

    ResultVo getDisease(String hospitalId);

    ResultVo getYlfwxm(String hospitalId);

    ResultVo getDrug2(String hospitalId);
}
