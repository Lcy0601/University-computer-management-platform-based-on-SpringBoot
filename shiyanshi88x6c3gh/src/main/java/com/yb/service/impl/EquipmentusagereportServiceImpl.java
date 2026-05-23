package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.EquipmentusagereportDao;
import com.yb.entity.EquipmentusagereportEntity;
import com.yb.service.EquipmentusagereportService;
import com.yb.entity.vo.EquipmentusagereportVO;
import com.yb.entity.view.EquipmentusagereportView;

@Service("equipmentusagereportService")
public class EquipmentusagereportServiceImpl extends ServiceImpl<EquipmentusagereportDao, EquipmentusagereportEntity> implements EquipmentusagereportService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<EquipmentusagereportEntity> page = baseMapper.selectPage(new Query<EquipmentusagereportEntity>(params).getPage(),new QueryWrapper<EquipmentusagereportEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<EquipmentusagereportEntity> wrapper) {
        Page<EquipmentusagereportEntity> page = baseMapper.selectPage(new Query<EquipmentusagereportEntity>(params).getPage(),wrapper);
        Page<EquipmentusagereportView> pageVo = (Page<EquipmentusagereportView>)page.convert(EquipmentusagereportView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<EquipmentusagereportVO> selectListVO(QueryWrapper<EquipmentusagereportEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public EquipmentusagereportVO selectVO(QueryWrapper<EquipmentusagereportEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<EquipmentusagereportView> selectListView(QueryWrapper<EquipmentusagereportEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public EquipmentusagereportView selectView(QueryWrapper<EquipmentusagereportEntity> wrapper) {
        EquipmentusagereportEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new EquipmentusagereportView(entity);
        } else {
            return null;
        }
	}


}
