package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.CancellaboratoryreservationDao;
import com.yb.entity.CancellaboratoryreservationEntity;
import com.yb.service.CancellaboratoryreservationService;
import com.yb.entity.vo.CancellaboratoryreservationVO;
import com.yb.entity.view.CancellaboratoryreservationView;

@Service("cancellaboratoryreservationService")
public class CancellaboratoryreservationServiceImpl extends ServiceImpl<CancellaboratoryreservationDao, CancellaboratoryreservationEntity> implements CancellaboratoryreservationService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CancellaboratoryreservationEntity> page = baseMapper.selectPage(new Query<CancellaboratoryreservationEntity>(params).getPage(),new QueryWrapper<CancellaboratoryreservationEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<CancellaboratoryreservationEntity> wrapper) {
        Page<CancellaboratoryreservationEntity> page = baseMapper.selectPage(new Query<CancellaboratoryreservationEntity>(params).getPage(),wrapper);
        Page<CancellaboratoryreservationView> pageVo = (Page<CancellaboratoryreservationView>)page.convert(CancellaboratoryreservationView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<CancellaboratoryreservationVO> selectListVO(QueryWrapper<CancellaboratoryreservationEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public CancellaboratoryreservationVO selectVO(QueryWrapper<CancellaboratoryreservationEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<CancellaboratoryreservationView> selectListView(QueryWrapper<CancellaboratoryreservationEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public CancellaboratoryreservationView selectView(QueryWrapper<CancellaboratoryreservationEntity> wrapper) {
        CancellaboratoryreservationEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new CancellaboratoryreservationView(entity);
        } else {
            return null;
        }
	}


}
