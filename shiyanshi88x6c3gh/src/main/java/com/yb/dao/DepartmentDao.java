package com.yb.dao;

import com.yb.entity.DepartmentEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.DepartmentVO;
import com.yb.entity.view.DepartmentView;


/**
 * 院系
 * 
 * @author 
 * @email 
 * @date 2026-05-16 16:24:16
 */
public interface DepartmentDao extends BaseMapper<DepartmentEntity> {
	
	List<DepartmentVO> selectListVO(@Param("ew") QueryWrapper<DepartmentEntity> wrapper);
	
	DepartmentVO selectVO(@Param("ew") QueryWrapper<DepartmentEntity> wrapper);
	
	List<DepartmentView> selectListView(@Param("ew") QueryWrapper<DepartmentEntity> wrapper);

	List<DepartmentView> selectListView(Page page,@Param("ew") QueryWrapper<DepartmentEntity> wrapper);

	
	DepartmentView selectView(@Param("ew") QueryWrapper<DepartmentEntity> wrapper);
	

}
