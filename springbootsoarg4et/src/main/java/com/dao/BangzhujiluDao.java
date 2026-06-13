package com.dao;

import com.entity.BangzhujiluEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.BangzhujiluVO;
import com.entity.view.BangzhujiluView;


/**
 * 帮助记录
 * 
 * @author 
 * @email 
 * @date 2025-05-01 16:29:03
 */
public interface BangzhujiluDao extends BaseMapper<BangzhujiluEntity> {
	
	List<BangzhujiluVO> selectListVO(@Param("ew") Wrapper<BangzhujiluEntity> wrapper);
	
	BangzhujiluVO selectVO(@Param("ew") Wrapper<BangzhujiluEntity> wrapper);
	
	List<BangzhujiluView> selectListView(@Param("ew") Wrapper<BangzhujiluEntity> wrapper);

	List<BangzhujiluView> selectListView(Pagination page,@Param("ew") Wrapper<BangzhujiluEntity> wrapper);

	
	BangzhujiluView selectView(@Param("ew") Wrapper<BangzhujiluEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<BangzhujiluEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<BangzhujiluEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<BangzhujiluEntity> wrapper);



}
