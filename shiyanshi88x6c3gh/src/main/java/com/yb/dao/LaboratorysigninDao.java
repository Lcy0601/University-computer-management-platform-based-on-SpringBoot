package com.yb.dao;

import com.yb.entity.LaboratorysigninEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.LaboratorysigninVO;
import com.yb.entity.view.LaboratorysigninView;


/**
 * 实验室签到
 * 
 * @author 
 * @email 
 * @date 2026-05-16 16:24:17
 */
public interface LaboratorysigninDao extends BaseMapper<LaboratorysigninEntity> {
	
	List<LaboratorysigninVO> selectListVO(@Param("ew") QueryWrapper<LaboratorysigninEntity> wrapper);
	
	LaboratorysigninVO selectVO(@Param("ew") QueryWrapper<LaboratorysigninEntity> wrapper);
	
	List<LaboratorysigninView> selectListView(@Param("ew") QueryWrapper<LaboratorysigninEntity> wrapper);

	List<LaboratorysigninView> selectListView(Page page,@Param("ew") QueryWrapper<LaboratorysigninEntity> wrapper);

	
	LaboratorysigninView selectView(@Param("ew") QueryWrapper<LaboratorysigninEntity> wrapper);
	

}
