package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.HiddendangerhandlingEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.HiddendangerhandlingVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.HiddendangerhandlingView;


/**
 * 隐患处理
 *
 * @author 
 * @email 
 * @date 2026-05-16 16:24:18
 */
public interface HiddendangerhandlingService extends IService<HiddendangerhandlingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<HiddendangerhandlingVO> selectListVO(QueryWrapper<HiddendangerhandlingEntity> wrapper);
   	
   	HiddendangerhandlingVO selectVO(@Param("ew") QueryWrapper<HiddendangerhandlingEntity> wrapper);
   	
   	List<HiddendangerhandlingView> selectListView(QueryWrapper<HiddendangerhandlingEntity> wrapper);
   	
   	HiddendangerhandlingView selectView(@Param("ew") QueryWrapper<HiddendangerhandlingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<HiddendangerhandlingEntity> wrapper);

   	

}

