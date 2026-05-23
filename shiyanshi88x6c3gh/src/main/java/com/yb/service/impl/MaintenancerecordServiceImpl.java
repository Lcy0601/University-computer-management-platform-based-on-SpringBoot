package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.MaintenancerecordDao;
import com.yb.entity.MaintenancerecordEntity;
import com.yb.service.MaintenancerecordService;
import com.yb.entity.vo.MaintenancerecordVO;
import com.yb.entity.view.MaintenancerecordView;

@Service("maintenancerecordService")
public class MaintenancerecordServiceImpl extends ServiceImpl<MaintenancerecordDao, MaintenancerecordEntity> implements MaintenancerecordService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<MaintenancerecordEntity> page = baseMapper.selectPage(new Query<MaintenancerecordEntity>(params).getPage(),new QueryWrapper<MaintenancerecordEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<MaintenancerecordEntity> wrapper) {
        Page<MaintenancerecordEntity> page = baseMapper.selectPage(new Query<MaintenancerecordEntity>(params).getPage(),wrapper);
        Page<MaintenancerecordView> pageVo = (Page<MaintenancerecordView>)page.convert(MaintenancerecordView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<MaintenancerecordVO> selectListVO(QueryWrapper<MaintenancerecordEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public MaintenancerecordVO selectVO(QueryWrapper<MaintenancerecordEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<MaintenancerecordView> selectListView(QueryWrapper<MaintenancerecordEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public MaintenancerecordView selectView(QueryWrapper<MaintenancerecordEntity> wrapper) {
        MaintenancerecordEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new MaintenancerecordView(entity);
        } else {
            return null;
        }
	}


}
