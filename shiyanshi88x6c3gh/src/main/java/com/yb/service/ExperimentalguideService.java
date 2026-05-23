package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.ExperimentalguideEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.ExperimentalguideVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.ExperimentalguideView;


/**
 * 实验指导
 *
 * @author 
 * @email 
 * @date 2026-05-16 16:24:18
 */
public interface ExperimentalguideService extends IService<ExperimentalguideEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ExperimentalguideVO> selectListVO(QueryWrapper<ExperimentalguideEntity> wrapper);
   	
   	ExperimentalguideVO selectVO(@Param("ew") QueryWrapper<ExperimentalguideEntity> wrapper);
   	
   	List<ExperimentalguideView> selectListView(QueryWrapper<ExperimentalguideEntity> wrapper);
   	
   	ExperimentalguideView selectView(@Param("ew") QueryWrapper<ExperimentalguideEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ExperimentalguideEntity> wrapper);

   	

}

