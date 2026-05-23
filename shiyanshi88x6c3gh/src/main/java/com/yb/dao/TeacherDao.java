package com.yb.dao;

import com.yb.entity.TeacherEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.TeacherVO;
import com.yb.entity.view.TeacherView;


/**
 * 教师
 * 
 * @author 
 * @email 
 * @date 2026-05-16 16:24:16
 */
public interface TeacherDao extends BaseMapper<TeacherEntity> {
	
	List<TeacherVO> selectListVO(@Param("ew") QueryWrapper<TeacherEntity> wrapper);
	
	TeacherVO selectVO(@Param("ew") QueryWrapper<TeacherEntity> wrapper);
	
	List<TeacherView> selectListView(@Param("ew") QueryWrapper<TeacherEntity> wrapper);

	List<TeacherView> selectListView(Page page,@Param("ew") QueryWrapper<TeacherEntity> wrapper);

	
	TeacherView selectView(@Param("ew") QueryWrapper<TeacherEntity> wrapper);
	

}
