package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.CanceldevicereservationDao;
import com.yb.entity.CanceldevicereservationEntity;
import com.yb.service.CanceldevicereservationService;
import com.yb.entity.vo.CanceldevicereservationVO;
import com.yb.entity.view.CanceldevicereservationView;

@Service("canceldevicereservationService")
public class CanceldevicereservationServiceImpl extends ServiceImpl<CanceldevicereservationDao, CanceldevicereservationEntity> implements CanceldevicereservationService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CanceldevicereservationEntity> page = baseMapper.selectPage(new Query<CanceldevicereservationEntity>(params).getPage(),new QueryWrapper<CanceldevicereservationEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<CanceldevicereservationEntity> wrapper) {
        Page<CanceldevicereservationEntity> page = baseMapper.selectPage(new Query<CanceldevicereservationEntity>(params).getPage(),wrapper);
        Page<CanceldevicereservationView> pageVo = (Page<CanceldevicereservationView>)page.convert(CanceldevicereservationView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<CanceldevicereservationVO> selectListVO(QueryWrapper<CanceldevicereservationEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public CanceldevicereservationVO selectVO(QueryWrapper<CanceldevicereservationEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<CanceldevicereservationView> selectListView(QueryWrapper<CanceldevicereservationEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public CanceldevicereservationView selectView(QueryWrapper<CanceldevicereservationEntity> wrapper) {
        CanceldevicereservationEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new CanceldevicereservationView(entity);
        } else {
            return null;
        }
	}


}
