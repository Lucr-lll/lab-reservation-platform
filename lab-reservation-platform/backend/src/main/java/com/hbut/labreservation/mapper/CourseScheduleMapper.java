package com.hbut.labreservation.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hbut.labreservation.entity.CourseSchedule;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Mapper
public interface CourseScheduleMapper extends BaseMapper<CourseSchedule> {
    
    /**
     * 检查课程时间冲突
     */
    List<CourseSchedule> checkCourseConflict(@Param("labId") Long labId,
                                              @Param("reservationDate") LocalDate reservationDate,
                                              @Param("startTime") LocalTime startTime,
                                              @Param("endTime") LocalTime endTime);
}

