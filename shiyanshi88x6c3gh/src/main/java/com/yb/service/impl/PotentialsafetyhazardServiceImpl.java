package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.PotentialsafetyhazardDao;
import com.yb.entity.PotentialsafetyhazardEntity;
import com.yb.service.PotentialsafetyhazardService;
import com.yb.entity.vo.PotentialsafetyhazardVO;
import com.yb.entity.view.PotentialsafetyhazardView;

@Service("potentialsafetyhazardService")
public class PotentialsafetyhazardServiceImpl extends ServiceImpl<PotentialsafetyhazardDao, PotentialsafetyhazardEntity> implements PotentialsafetyhazardService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<PotentialsafetyhazardEntity> page = baseMapper.selectPage(new Query<PotentialsafetyhazardEntity>(params).getPage(),new QueryWrapper<PotentialsafetyhazardEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<PotentialsafetyhazardEntity> wrapper) {
        Page<PotentialsafetyhazardEntity> page = baseMapper.selectPage(new Query<PotentialsafetyhazardEntity>(params).getPage(),wrapper);
        Page<PotentialsafetyhazardView> pageVo = (Page<PotentialsafetyhazardView>)page.convert(PotentialsafetyhazardView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<PotentialsafetyhazardVO> selectListVO(QueryWrapper<PotentialsafetyhazardEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public PotentialsafetyhazardVO selectVO(QueryWrapper<PotentialsafetyhazardEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<PotentialsafetyhazardView> selectListView(QueryWrapper<PotentialsafetyhazardEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public PotentialsafetyhazardView selectView(QueryWrapper<PotentialsafetyhazardEntity> wrapper) {
        PotentialsafetyhazardEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new PotentialsafetyhazardView(entity);
        } else {
            return null;
        }
	}


}
