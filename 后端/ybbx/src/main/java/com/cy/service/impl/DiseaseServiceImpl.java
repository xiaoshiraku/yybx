package com.cy.service.impl;

import com.cy.domain.Disease;
import com.cy.dto.DiseaseDto;
import com.cy.mapper.DiseaseMapper;
import com.cy.service.IDiseaseService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cy.utils.ResultVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 国际疾病分类表 服务实现类
 * </p>
 *
 * @author SIX
 * @since 2025-07-11
 */
@Service
public class DiseaseServiceImpl extends ServiceImpl<DiseaseMapper, Disease> implements IDiseaseService {


}
