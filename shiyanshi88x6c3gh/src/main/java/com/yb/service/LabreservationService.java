package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.LabreservationEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.LabreservationVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.LabreservationView;


/**
 * 实验室预约
 *
 * @author 
 * @email 
 * @date 2026-05-16 16:24:17
 */
public interface LabreservationService extends IService<LabreservationEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<LabreservationVO> selectListVO(QueryWrapper<LabreservationEntity> wrapper);
   	
   	LabreservationVO selectVO(@Param("ew") QueryWrapper<LabreservationEntity> wrapper);
   	
   	List<LabreservationView> selectListView(QueryWrapper<LabreservationEntity> wrapper);
   	
   	LabreservationView selectView(@Param("ew") QueryWrapper<LabreservationEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<LabreservationEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,QueryWrapper<LabreservationEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,QueryWrapper<LabreservationEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,QueryWrapper<LabreservationEntity> wrapper);



}

