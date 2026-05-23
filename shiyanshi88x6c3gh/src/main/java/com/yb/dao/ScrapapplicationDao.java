package com.yb.dao;

import com.yb.entity.ScrapapplicationEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.ScrapapplicationVO;
import com.yb.entity.view.ScrapapplicationView;


/**
 * 报废申请
 * 
 * @author 
 * @email 
 * @date 2026-05-16 16:24:17
 */
public interface ScrapapplicationDao extends BaseMapper<ScrapapplicationEntity> {
	
	List<ScrapapplicationVO> selectListVO(@Param("ew") QueryWrapper<ScrapapplicationEntity> wrapper);
	
	ScrapapplicationVO selectVO(@Param("ew") QueryWrapper<ScrapapplicationEntity> wrapper);
	
	List<ScrapapplicationView> selectListView(@Param("ew") QueryWrapper<ScrapapplicationEntity> wrapper);

	List<ScrapapplicationView> selectListView(Page page,@Param("ew") QueryWrapper<ScrapapplicationEntity> wrapper);

	
	ScrapapplicationView selectView(@Param("ew") QueryWrapper<ScrapapplicationEntity> wrapper);
	

}
