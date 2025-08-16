package com.cy.mapper;

import com.cy.domain.Patientdisease;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 患者-疾病关联表 Mapper 接口
 * </p>
 *
 * @author SIX
 * @since 2025-07-09
 */
public interface PatientdiseaseMapper extends BaseMapper<Patientdisease> {
    //int insert(Patientdisease record);
//    int countByPatientAndType(@Param("hospitalId") String hospitalId,
//                              @Param("icdCode")  String icdCode,
//                              @Param("dignoseClass") Integer dignoseClass);
}
