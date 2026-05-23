package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.CancellaboratoryreservationEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.CancellaboratoryreservationVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.CancellaboratoryreservationView;


/**
 * 取消实验室预约
 *
 * @author 
 * @email 
 * @date 2026-05-16 16:24:18
 */
public interface CancellaboratoryreservationService extends IService<CancellaboratoryreservationEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<CancellaboratoryreservationVO> selectListVO(QueryWrapper<CancellaboratoryreservationEntity> wrapper);
   	
   	CancellaboratoryreservationVO selectVO(@Param("ew") QueryWrapper<CancellaboratoryreservationEntity> wrapper);
   	
   	List<CancellaboratoryreservationView> selectListView(QueryWrapper<CancellaboratoryreservationEntity> wrapper);
   	
   	CancellaboratoryreservationView selectView(@Param("ew") QueryWrapper<CancellaboratoryreservationEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<CancellaboratoryreservationEntity> wrapper);

   	

}

