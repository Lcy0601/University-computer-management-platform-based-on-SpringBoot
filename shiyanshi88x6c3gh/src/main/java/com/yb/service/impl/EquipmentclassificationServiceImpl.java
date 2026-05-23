package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.EquipmentclassificationDao;
import com.yb.entity.EquipmentclassificationEntity;
import com.yb.service.EquipmentclassificationService;
import com.yb.entity.vo.EquipmentclassificationVO;
import com.yb.entity.view.EquipmentclassificationView;

@Service("equipmentclassificationService")
public class EquipmentclassificationServiceImpl extends ServiceImpl<EquipmentclassificationDao, EquipmentclassificationEntity> implements EquipmentclassificationService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<EquipmentclassificationEntity> page = baseMapper.selectPage(new Query<EquipmentclassificationEntity>(params).getPage(),new QueryWrapper<EquipmentclassificationEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<EquipmentclassificationEntity> wrapper) {
        Page<EquipmentclassificationEntity> page = baseMapper.selectPage(new Query<EquipmentclassificationEntity>(params).getPage(),wrapper);
        Page<EquipmentclassificationView> pageVo = (Page<EquipmentclassificationView>)page.convert(EquipmentclassificationView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<EquipmentclassificationVO> selectListVO(QueryWrapper<EquipmentclassificationEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public EquipmentclassificationVO selectVO(QueryWrapper<EquipmentclassificationEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<EquipmentclassificationView> selectListView(QueryWrapper<EquipmentclassificationEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public EquipmentclassificationView selectView(QueryWrapper<EquipmentclassificationEntity> wrapper) {
        EquipmentclassificationEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new EquipmentclassificationView(entity);
        } else {
            return null;
        }
	}


}
