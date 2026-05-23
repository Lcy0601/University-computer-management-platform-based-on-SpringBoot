package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.MaintenancerecordEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.MaintenancerecordVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.MaintenancerecordView;


/**
 * 维护记录
 *
 * @author 
 * @email 
 * @date 2026-05-16 16:24:17
 */
public interface MaintenancerecordService extends IService<MaintenancerecordEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<MaintenancerecordVO> selectListVO(QueryWrapper<MaintenancerecordEntity> wrapper);
   	
   	MaintenancerecordVO selectVO(@Param("ew") QueryWrapper<MaintenancerecordEntity> wrapper);
   	
   	List<MaintenancerecordView> selectListView(QueryWrapper<MaintenancerecordEntity> wrapper);
   	
   	MaintenancerecordView selectView(@Param("ew") QueryWrapper<MaintenancerecordEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<MaintenancerecordEntity> wrapper);

   	

}

