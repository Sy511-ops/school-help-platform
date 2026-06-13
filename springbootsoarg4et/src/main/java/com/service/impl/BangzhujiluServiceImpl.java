package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.BangzhujiluDao;
import com.entity.BangzhujiluEntity;
import com.service.BangzhujiluService;
import com.entity.vo.BangzhujiluVO;
import com.entity.view.BangzhujiluView;

@Service("bangzhujiluService")
public class BangzhujiluServiceImpl extends ServiceImpl<BangzhujiluDao, BangzhujiluEntity> implements BangzhujiluService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<BangzhujiluEntity> page = this.selectPage(
                new Query<BangzhujiluEntity>(params).getPage(),
                new EntityWrapper<BangzhujiluEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<BangzhujiluEntity> wrapper) {
		  Page<BangzhujiluView> page =new Query<BangzhujiluView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<BangzhujiluVO> selectListVO(Wrapper<BangzhujiluEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public BangzhujiluVO selectVO(Wrapper<BangzhujiluEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<BangzhujiluView> selectListView(Wrapper<BangzhujiluEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public BangzhujiluView selectView(Wrapper<BangzhujiluEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<BangzhujiluEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<BangzhujiluEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<BangzhujiluEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
