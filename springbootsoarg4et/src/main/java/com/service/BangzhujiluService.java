package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.BangzhujiluEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.BangzhujiluVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.BangzhujiluView;


/**
 * 帮助记录
 *
 * @author 
 * @email 
 * @date 2025-05-01 16:29:03
 */
public interface BangzhujiluService extends IService<BangzhujiluEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<BangzhujiluVO> selectListVO(Wrapper<BangzhujiluEntity> wrapper);
   	
   	BangzhujiluVO selectVO(@Param("ew") Wrapper<BangzhujiluEntity> wrapper);
   	
   	List<BangzhujiluView> selectListView(Wrapper<BangzhujiluEntity> wrapper);
   	
   	BangzhujiluView selectView(@Param("ew") Wrapper<BangzhujiluEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<BangzhujiluEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<BangzhujiluEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<BangzhujiluEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<BangzhujiluEntity> wrapper);



}

