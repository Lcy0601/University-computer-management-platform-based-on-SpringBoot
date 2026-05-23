package com.yb.dao;

import com.yb.entity.InspectionrecordEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.InspectionrecordVO;
import com.yb.entity.view.InspectionrecordView;


/**
 * 巡查记录
 * 
 * @author 
 * @email 
 * @date 2026-05-16 16:24:18
 */
public interface InspectionrecordDao extends BaseMapper<InspectionrecordEntity> {
	
	List<InspectionrecordVO> selectListVO(@Param("ew") QueryWrapper<InspectionrecordEntity> wrapper);
	
	InspectionrecordVO selectVO(@Param("ew") QueryWrapper<InspectionrecordEntity> wrapper);
	
	List<InspectionrecordView> selectListView(@Param("ew") QueryWrapper<InspectionrecordEntity> wrapper);

	List<InspectionrecordView> selectListView(Page page,@Param("ew") QueryWrapper<InspectionrecordEntity> wrapper);

	
	InspectionrecordView selectView(@Param("ew") QueryWrapper<InspectionrecordEntity> wrapper);
	

}
