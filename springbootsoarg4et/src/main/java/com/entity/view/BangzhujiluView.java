package com.entity.view;

import com.entity.BangzhujiluEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 帮助记录
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-05-01 16:29:03
 */
@TableName("bangzhujilu")
public class BangzhujiluView  extends BangzhujiluEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public BangzhujiluView(){
	}
 
 	public BangzhujiluView(BangzhujiluEntity bangzhujiluEntity){
 	try {
			BeanUtils.copyProperties(this, bangzhujiluEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
