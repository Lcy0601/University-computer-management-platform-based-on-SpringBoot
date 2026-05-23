package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.HiddendangerhandlingDao;
import com.yb.entity.HiddendangerhandlingEntity;
import com.yb.service.HiddendangerhandlingService;
import com.yb.entity.vo.HiddendangerhandlingVO;
import com.yb.entity.view.HiddendangerhandlingView;

@Service("hiddendangerhandlingService")
public class HiddendangerhandlingServiceImpl extends ServiceImpl<HiddendangerhandlingDao, HiddendangerhandlingEntity> implements HiddendangerhandlingService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<HiddendangerhandlingEntity> page = baseMapper.selectPage(new Query<HiddendangerhandlingEntity>(params).getPage(),new QueryWrapper<HiddendangerhandlingEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<HiddendangerhandlingEntity> wrapper) {
        Page<HiddendangerhandlingEntity> page = baseMapper.selectPage(new Query<HiddendangerhandlingEntity>(params).getPage(),wrapper);
        Page<HiddendangerhandlingView> pageVo = (Page<HiddendangerhandlingView>)page.convert(HiddendangerhandlingView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<HiddendangerhandlingVO> selectListVO(QueryWrapper<HiddendangerhandlingEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public HiddendangerhandlingVO selectVO(QueryWrapper<HiddendangerhandlingEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<HiddendangerhandlingView> selectListView(QueryWrapper<HiddendangerhandlingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public HiddendangerhandlingView selectView(QueryWrapper<HiddendangerhandlingEntity> wrapper) {
        HiddendangerhandlingEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new HiddendangerhandlingView(entity);
        } else {
            return null;
        }
	}


}
