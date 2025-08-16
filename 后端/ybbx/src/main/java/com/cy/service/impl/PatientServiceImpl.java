package com.cy.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cy.domain.*;
import com.cy.mapper.*;
import com.cy.service.IPatientService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cy.service.IPatientzlxmService;
import com.cy.service.IYpbxService;
import com.cy.utils.ResultVo;
import com.cy.vo.DieaseVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * <p>
 * 患者住院信息表 服务实现类
 * </p>
 *
 * @author pjy
 * @since 2025-07-10
 */
@Service
public class PatientServiceImpl extends ServiceImpl<PatientMapper, Patient> implements IPatientService {
    @Autowired
    private PatientybypMapper patientybypMapper;
    @Autowired
    private YbypMapper ybypMapper;
    @Autowired
    private PatientzlxmMapper patientzlxmMapper;
    @Autowired
    private ZlxmMapper zlxmMapper;
    @Autowired
    private DiseaseMapper diseaseMapper;
    @Autowired
    private PatientylfwxmMapper patientylfwxmMapper;
    @Autowired
    private YlfwxmMapper ylfwxmMapper;
    @Autowired
    private IYpbxService ypbxService;

    @Override
    public ResultVo getDrug(String hostpitalId) {
        //创建查询对象
        LambdaQueryWrapper<Patientybyp> lqw = new LambdaQueryWrapper<>();
        //构造查询条件
        lqw.eq(Patientybyp::getHospitalId,hostpitalId);
        lqw.select(Patientybyp::getYbypId);
        //根据hospitalId查询药品ID
        List ids = patientybypMapper.selectObjs(lqw);
        if(ids.isEmpty()){
            return ResultVo.ok("未查询到药品费用信息");
        }
        if(ids.size()==1){
           Ybyp ybyp = ybypMapper.selectById((Serializable) ids.get(0));
           List<Ybyp> ybypList = new ArrayList<>();
           ybypList.add(ybyp);
           return ResultVo.ok(ybypList);
        }
        //根据ybypIds查询药品名称和价格
        List<Ybyp> ybypList = ybypMapper.selectBatchIds(new ArrayList<>(ids));

        return ResultVo.ok(ybypList);
    }

    @Override
    public ResultVo getZlxm(String hospitalId) {
        LambdaQueryWrapper<Patientzlxm> lqw = new LambdaQueryWrapper<>();
        lqw.eq(Patientzlxm::getHospitalId,hospitalId);
        lqw.select(Patientzlxm::getZlxmId);
        List zlxmIds = patientzlxmMapper.selectObjs(lqw);
        if(zlxmIds.isEmpty()){
            return ResultVo.ok("未查询到诊疗项目费用信息");
        }
        if(zlxmIds.size()==1){
            Zlxm zlxm = zlxmMapper.selectById((Serializable) zlxmIds.get(0));
            List<Zlxm> zlxmList = new ArrayList<>();
            zlxmList.add(zlxm);
            return ResultVo.ok(zlxmList);
        }
        List<Zlxm> zlxmList =  zlxmMapper.selectBatchIds(new ArrayList<>(zlxmIds));
        return ResultVo.ok(zlxmList);
    }

    @Override
    public ResultVo getDisease(String hospitalId) {
        List<DieaseVo> diseaseList = diseaseMapper.selectDiseaseVo(hospitalId);
        return ResultVo.ok(diseaseList);
    }

    @Override
    public ResultVo getYlfwxm(String hospitalId) {
        LambdaQueryWrapper<Patientylfwxm> lqw = new LambdaQueryWrapper<>();
        lqw.eq(Patientylfwxm::getHospitalId,hospitalId);
        lqw.select(Patientylfwxm::getYlfwxmId);
        List ylfwxmIds = patientylfwxmMapper.selectObjs(lqw);
        if(ylfwxmIds.isEmpty()){
            return ResultVo.ok("未查询到医疗服务项目");
        }
        if(ylfwxmIds.size()==1){
            Ylfwxm ylfwxm = ylfwxmMapper.selectById((Serializable) ylfwxmIds.get(0));
            List<Ylfwxm> ylfwxmList = new ArrayList<>();
            ylfwxmList.add(ylfwxm);
            return ResultVo.ok(ylfwxmList);
        }
        List<Ylfwxm> ylfwxmList = ylfwxmMapper.selectBatchIds(new ArrayList<>(ylfwxmIds));
        return ResultVo.ok(ylfwxmList);
    }

    @Override
    public ResultVo getDrug2(String hospitalId) {
        //创建查询对象
        LambdaQueryWrapper<Patientybyp> lqw = new LambdaQueryWrapper<>();
        //构造查询条件
        lqw.eq(Patientybyp::getHospitalId,hospitalId);
        lqw.select(Patientybyp::getYbypId);
        //根据hospitalId查询药品ID
        List ids = patientybypMapper.selectObjs(lqw);
        if(ids.isEmpty()){
            return ResultVo.ok("未查询到药品费用信息");
        }
        List<Ypbx> ypbxList = ypbxService.list();
        if(ids.size()==1){
            Ybyp ybyp = ybypMapper.selectById((Serializable) ids.get(0));
            List<Ybyp> ybypList = new ArrayList<>();
            ybypList.add(ybyp);
            for(Ypbx ypbx:ypbxList){
                if(Objects.equals(ybyp.getDrugClass(), ypbx.getDrugClass())){
                    BigDecimal paymentStandard = ybyp.getPaymentStandard()
                            .multiply(BigDecimal.valueOf(ypbx.getReimbursementRate()))
                            .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
                    ybyp.setPaymentStandard(paymentStandard);
                }
            }
            return ResultVo.ok(ybypList);
        }
        //根据ybypIds查询药品名称和价格
        List<Ybyp> ybypList = ybypMapper.selectBatchIds(new ArrayList<>(ids));
        for(Ypbx ypbx:ypbxList){
            for(Ybyp ybyp:ybypList){
                if(Objects.equals(ybyp.getDrugClass(), ypbx.getDrugClass())){
                    BigDecimal paymentStandard = ybyp.getPaymentStandard()
                            .multiply(BigDecimal.valueOf(ypbx.getReimbursementRate()))
                            .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
                    ybyp.setPaymentStandard(paymentStandard);
                }
            }
        }
        return ResultVo.ok(ybypList);
    }
}
