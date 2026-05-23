package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.PotentialsafetyhazardEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.PotentialsafetyhazardVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.PotentialsafetyhazardView;


/**
 * 安全隐患
 *
 * @author 
 * @email 
 * @date 2026-05-16 16:24:18
 */
public interface PotentialsafetyhazardService extends IService<PotentialsafetyhazardEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<PotentialsafetyhazardVO> selectListVO(QueryWrapper<PotentialsafetyhazardEntity> wrapper);
   	
   	PotentialsafetyhazardVO selectVO(@Param("ew") QueryWrapper<PotentialsafetyhazardEntity> wrapper);
   	
   	List<PotentialsafetyhazardView> selectListView(QueryWrapper<PotentialsafetyhazardEntity> wrapper);
   	
   	PotentialsafetyhazardView selectView(@Param("ew") QueryWrapper<PotentialsafetyhazardEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<PotentialsafetyhazardEntity> wrapper);

   	

}

