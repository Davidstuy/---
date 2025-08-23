package com.sky.mapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface setmealDishMapper {
    /**
     * 根据菜品id查询套餐id
     * @param ids
     * @return
     */
    //select setmeal_id from setmeal_dish where dish_id in (ids)
    List<Long> getSetmealIdByDishId(List<Long> ids);
}
