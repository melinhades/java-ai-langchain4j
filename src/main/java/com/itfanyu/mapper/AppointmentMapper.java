package com.itfanyu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itfanyu.entity.Appointment;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AppointmentMapper extends BaseMapper<Appointment> {
}
