package com.cy.mapper;

import com.cy.domain.Disease;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cy.vo.DieaseVo;

import java.util.List;

/**
 * <p>
 * 国际疾病分类表 Mapper 接口
 * </p>
 *
 * @author SIX
 * @since 2025-07-11
 */
public interface DiseaseMapper extends BaseMapper<Disease> {
    List<DieaseVo> selectDiseaseVo(String hospitalId);
}
