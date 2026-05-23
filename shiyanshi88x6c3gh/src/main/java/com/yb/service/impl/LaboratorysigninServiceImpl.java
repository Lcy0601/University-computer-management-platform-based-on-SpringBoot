package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.LaboratorysigninDao;
import com.yb.entity.LaboratorysigninEntity;
import com.yb.service.LaboratorysigninService;
import com.yb.entity.vo.LaboratorysigninVO;
import com.yb.entity.view.LaboratorysigninView;

@Service("laboratorysigninService")
public class LaboratorysigninServiceImpl extends ServiceImpl<LaboratorysigninDao, LaboratorysigninEntity> implements LaboratorysigninService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<LaboratorysigninEntity> page = baseMapper.selectPage(new Query<LaboratorysigninEntity>(params).getPage(),new QueryWrapper<LaboratorysigninEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<LaboratorysigninEntity> wrapper) {
        Page<LaboratorysigninEntity> page = baseMapper.selectPage(new Query<LaboratorysigninEntity>(params).getPage(),wrapper);
        Page<LaboratorysigninView> pageVo = (Page<LaboratorysigninView>)page.convert(LaboratorysigninView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<LaboratorysigninVO> selectListVO(QueryWrapper<LaboratorysigninEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public LaboratorysigninVO selectVO(QueryWrapper<LaboratorysigninEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<LaboratorysigninView> selectListView(QueryWrapper<LaboratorysigninEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public LaboratorysigninView selectView(QueryWrapper<LaboratorysigninEntity> wrapper) {
        LaboratorysigninEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new LaboratorysigninView(entity);
        } else {
            return null;
        }
	}


}
