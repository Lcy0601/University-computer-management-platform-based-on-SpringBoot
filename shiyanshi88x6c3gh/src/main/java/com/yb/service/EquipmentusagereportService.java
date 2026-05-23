package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.EquipmentusagereportEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.EquipmentusagereportVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.EquipmentusagereportView;


/**
 * 设备使用报告
 *
 * @author 
 * @email 
 * @date 2026-05-16 16:24:17
 */
public interface EquipmentusagereportService extends IService<EquipmentusagereportEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<EquipmentusagereportVO> selectListVO(QueryWrapper<EquipmentusagereportEntity> wrapper);
   	
   	EquipmentusagereportVO selectVO(@Param("ew") QueryWrapper<EquipmentusagereportEntity> wrapper);
   	
   	List<EquipmentusagereportView> selectListView(QueryWrapper<EquipmentusagereportEntity> wrapper);
   	
   	EquipmentusagereportView selectView(@Param("ew") QueryWrapper<EquipmentusagereportEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<EquipmentusagereportEntity> wrapper);

   	

}

