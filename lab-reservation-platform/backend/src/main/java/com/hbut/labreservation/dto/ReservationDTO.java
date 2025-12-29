package com.hbut.labreservation.dto;

import lombok.Data;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * 预约DTO
 */
@Data
public class ReservationDTO {
    @NotNull(message = "实验室ID不能为空")
    private Long labId;
    
    private List<Long> equipmentIds;
    
    @NotNull(message = "预约日期不能为空")
    private LocalDate reservationDate;
    
    @NotNull(message = "开始时间不能为空")
    private LocalTime startTime;
    
    @NotNull(message = "结束时间不能为空")
    private LocalTime endTime;
    
    private String purpose;
    private String remark;
}

