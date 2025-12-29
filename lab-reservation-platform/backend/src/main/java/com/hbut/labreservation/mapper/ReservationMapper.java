package com.hbut.labreservation.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hbut.labreservation.entity.Reservation;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Mapper
public interface ReservationMapper extends BaseMapper<Reservation> {
    
    /**
     * 检查时间段冲突
     */
    List<Reservation> checkTimeConflict(@Param("labId") Long labId,
                                        @Param("reservationDate") LocalDate reservationDate,
                                        @Param("startTime") LocalTime startTime,
                                        @Param("endTime") LocalTime endTime,
                                        @Param("excludeId") Long excludeId);
    
    /**
     * 检查设备冲突
     */
    List<Reservation> checkEquipmentConflict(@Param("equipmentIds") List<Long> equipmentIds,
                                              @Param("reservationDate") LocalDate reservationDate,
                                              @Param("startTime") LocalTime startTime,
                                              @Param("endTime") LocalTime endTime,
                                              @Param("excludeId") Long excludeId);
}

