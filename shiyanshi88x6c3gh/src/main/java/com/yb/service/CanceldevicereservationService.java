package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.CanceldevicereservationEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.CanceldevicereservationVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.CanceldevicereservationView;


/**
 * 取消设备预约
 *
 * @author 
 * @email 
 * @date 2026-05-16 16:24:17
 */
public interface CanceldevicereservationService extends IService<CanceldevicereservationEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<CanceldevicereservationVO> selectListVO(QueryWrapper<CanceldevicereservationEntity> wrapper);
   	
   	CanceldevicereservationVO selectVO(@Param("ew") QueryWrapper<CanceldevicereservationEntity> wrapper);
   	
   	List<CanceldevicereservationView> selectListView(QueryWrapper<CanceldevicereservationEntity> wrapper);
   	
   	CanceldevicereservationView selectView(@Param("ew") QueryWrapper<CanceldevicereservationEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<CanceldevicereservationEntity> wrapper);

   	

}

