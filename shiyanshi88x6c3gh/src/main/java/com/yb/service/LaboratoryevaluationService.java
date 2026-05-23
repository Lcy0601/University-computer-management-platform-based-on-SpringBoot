package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.LaboratoryevaluationEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.LaboratoryevaluationVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.LaboratoryevaluationView;


/**
 * 实验室评价
 *
 * @author 
 * @email 
 * @date 2026-05-16 16:24:18
 */
public interface LaboratoryevaluationService extends IService<LaboratoryevaluationEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<LaboratoryevaluationVO> selectListVO(QueryWrapper<LaboratoryevaluationEntity> wrapper);
   	
   	LaboratoryevaluationVO selectVO(@Param("ew") QueryWrapper<LaboratoryevaluationEntity> wrapper);
   	
   	List<LaboratoryevaluationView> selectListView(QueryWrapper<LaboratoryevaluationEntity> wrapper);
   	
   	LaboratoryevaluationView selectView(@Param("ew") QueryWrapper<LaboratoryevaluationEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<LaboratoryevaluationEntity> wrapper);

   	

}

