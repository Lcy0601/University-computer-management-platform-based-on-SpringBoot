package com.yb.dao;

import com.yb.entity.LaboratoryevaluationEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.LaboratoryevaluationVO;
import com.yb.entity.view.LaboratoryevaluationView;


/**
 * 实验室评价
 * 
 * @author 
 * @email 
 * @date 2026-05-16 16:24:18
 */
public interface LaboratoryevaluationDao extends BaseMapper<LaboratoryevaluationEntity> {
	
	List<LaboratoryevaluationVO> selectListVO(@Param("ew") QueryWrapper<LaboratoryevaluationEntity> wrapper);
	
	LaboratoryevaluationVO selectVO(@Param("ew") QueryWrapper<LaboratoryevaluationEntity> wrapper);
	
	List<LaboratoryevaluationView> selectListView(@Param("ew") QueryWrapper<LaboratoryevaluationEntity> wrapper);

	List<LaboratoryevaluationView> selectListView(Page page,@Param("ew") QueryWrapper<LaboratoryevaluationEntity> wrapper);

	
	LaboratoryevaluationView selectView(@Param("ew") QueryWrapper<LaboratoryevaluationEntity> wrapper);
	

}
