package com.yb.dao;

import com.yb.entity.MaintenancerecordEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.yb.entity.vo.MaintenancerecordVO;
import com.yb.entity.view.MaintenancerecordView;


/**
 * 维护记录
 * 
 * @author 
 * @email 
 * @date 2026-05-16 16:24:17
 */
public interface MaintenancerecordDao extends BaseMapper<MaintenancerecordEntity> {
	
	List<MaintenancerecordVO> selectListVO(@Param("ew") QueryWrapper<MaintenancerecordEntity> wrapper);
	
	MaintenancerecordVO selectVO(@Param("ew") QueryWrapper<MaintenancerecordEntity> wrapper);
	
	List<MaintenancerecordView> selectListView(@Param("ew") QueryWrapper<MaintenancerecordEntity> wrapper);

	List<MaintenancerecordView> selectListView(Page page,@Param("ew") QueryWrapper<MaintenancerecordEntity> wrapper);

	
	MaintenancerecordView selectView(@Param("ew") QueryWrapper<MaintenancerecordEntity> wrapper);
	

}
