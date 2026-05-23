package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.ScrapapplicationEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.ScrapapplicationVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.ScrapapplicationView;


/**
 * 报废申请
 *
 * @author 
 * @email 
 * @date 2026-05-16 16:24:17
 */
public interface ScrapapplicationService extends IService<ScrapapplicationEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ScrapapplicationVO> selectListVO(QueryWrapper<ScrapapplicationEntity> wrapper);
   	
   	ScrapapplicationVO selectVO(@Param("ew") QueryWrapper<ScrapapplicationEntity> wrapper);
   	
   	List<ScrapapplicationView> selectListView(QueryWrapper<ScrapapplicationEntity> wrapper);
   	
   	ScrapapplicationView selectView(@Param("ew") QueryWrapper<ScrapapplicationEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ScrapapplicationEntity> wrapper);

   	

}

