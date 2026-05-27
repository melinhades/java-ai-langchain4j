package com.itfanyu.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itfanyu.entity.Appointment;

public interface AppointmentService extends IService<Appointment> {
    Appointment getOne(Appointment appointment);
}
