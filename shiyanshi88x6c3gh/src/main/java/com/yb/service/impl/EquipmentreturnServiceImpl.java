package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.EquipmentreturnDao;
import com.yb.entity.EquipmentreturnEntity;
import com.yb.service.EquipmentreturnService;
import com.yb.entity.vo.EquipmentreturnVO;
import com.yb.entity.view.EquipmentreturnView;

@Service("equipmentreturnService")
public class EquipmentreturnServiceImpl extends ServiceImpl<EquipmentreturnDao, EquipmentreturnEntity> implements EquipmentreturnService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<EquipmentreturnEntity> page = baseMapper.selectPage(new Query<EquipmentreturnEntity>(params).getPage(),new QueryWrapper<EquipmentreturnEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<EquipmentreturnEntity> wrapper) {
        Page<EquipmentreturnEntity> page = baseMapper.selectPage(new Query<EquipmentreturnEntity>(params).getPage(),wrapper);
        Page<EquipmentreturnView> pageVo = (Page<EquipmentreturnView>)page.convert(EquipmentreturnView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<EquipmentreturnVO> selectListVO(QueryWrapper<EquipmentreturnEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public EquipmentreturnVO selectVO(QueryWrapper<EquipmentreturnEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<EquipmentreturnView> selectListView(QueryWrapper<EquipmentreturnEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public EquipmentreturnView selectView(QueryWrapper<EquipmentreturnEntity> wrapper) {
        EquipmentreturnEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new EquipmentreturnView(entity);
        } else {
            return null;
        }
	}


}
