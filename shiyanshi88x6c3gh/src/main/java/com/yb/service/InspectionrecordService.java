package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.InspectionrecordEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.InspectionrecordVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.InspectionrecordView;


/**
 * 巡查记录
 *
 * @author 
 * @email 
 * @date 2026-05-16 16:24:18
 */
public interface InspectionrecordService extends IService<InspectionrecordEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<InspectionrecordVO> selectListVO(QueryWrapper<InspectionrecordEntity> wrapper);
   	
   	InspectionrecordVO selectVO(@Param("ew") QueryWrapper<InspectionrecordEntity> wrapper);
   	
   	List<InspectionrecordView> selectListView(QueryWrapper<InspectionrecordEntity> wrapper);
   	
   	InspectionrecordView selectView(@Param("ew") QueryWrapper<InspectionrecordEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<InspectionrecordEntity> wrapper);

   	

}

