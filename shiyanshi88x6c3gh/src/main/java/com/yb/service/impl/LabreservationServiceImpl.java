package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.LabreservationDao;
import com.yb.entity.LabreservationEntity;
import com.yb.service.LabreservationService;
import com.yb.entity.vo.LabreservationVO;
import com.yb.entity.view.LabreservationView;

@Service("labreservationService")
public class LabreservationServiceImpl extends ServiceImpl<LabreservationDao, LabreservationEntity> implements LabreservationService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<LabreservationEntity> page = baseMapper.selectPage(new Query<LabreservationEntity>(params).getPage(),new QueryWrapper<LabreservationEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<LabreservationEntity> wrapper) {
        Page<LabreservationEntity> page = baseMapper.selectPage(new Query<LabreservationEntity>(params).getPage(),wrapper);
        Page<LabreservationView> pageVo = (Page<LabreservationView>)page.convert(LabreservationView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<LabreservationVO> selectListVO(QueryWrapper<LabreservationEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public LabreservationVO selectVO(QueryWrapper<LabreservationEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<LabreservationView> selectListView(QueryWrapper<LabreservationEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public LabreservationView selectView(QueryWrapper<LabreservationEntity> wrapper) {
        LabreservationEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new LabreservationView(entity);
        } else {
            return null;
        }
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, QueryWrapper<LabreservationEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, QueryWrapper<LabreservationEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, QueryWrapper<LabreservationEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
