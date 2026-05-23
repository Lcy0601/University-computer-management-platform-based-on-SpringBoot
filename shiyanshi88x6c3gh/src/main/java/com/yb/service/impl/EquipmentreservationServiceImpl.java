package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.EquipmentreservationDao;
import com.yb.entity.EquipmentreservationEntity;
import com.yb.service.EquipmentreservationService;
import com.yb.entity.vo.EquipmentreservationVO;
import com.yb.entity.view.EquipmentreservationView;

@Service("equipmentreservationService")
public class EquipmentreservationServiceImpl extends ServiceImpl<EquipmentreservationDao, EquipmentreservationEntity> implements EquipmentreservationService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<EquipmentreservationEntity> page = baseMapper.selectPage(new Query<EquipmentreservationEntity>(params).getPage(),new QueryWrapper<EquipmentreservationEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<EquipmentreservationEntity> wrapper) {
        Page<EquipmentreservationEntity> page = baseMapper.selectPage(new Query<EquipmentreservationEntity>(params).getPage(),wrapper);
        Page<EquipmentreservationView> pageVo = (Page<EquipmentreservationView>)page.convert(EquipmentreservationView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<EquipmentreservationVO> selectListVO(QueryWrapper<EquipmentreservationEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public EquipmentreservationVO selectVO(QueryWrapper<EquipmentreservationEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<EquipmentreservationView> selectListView(QueryWrapper<EquipmentreservationEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public EquipmentreservationView selectView(QueryWrapper<EquipmentreservationEntity> wrapper) {
        EquipmentreservationEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new EquipmentreservationView(entity);
        } else {
            return null;
        }
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, QueryWrapper<EquipmentreservationEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, QueryWrapper<EquipmentreservationEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, QueryWrapper<EquipmentreservationEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
