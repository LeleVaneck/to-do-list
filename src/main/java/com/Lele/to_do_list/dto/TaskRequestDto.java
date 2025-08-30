package com.Lele.to_do_list.dto;

import com.Lele.to_do_list.model.TaskStatus;
import com.Lele.to_do_list.validation.MandatoryField;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.ZonedDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TaskRequestDto {
    @MandatoryField
    private String title;

    @MandatoryField
    private String description;

    @MandatoryField
    private TaskStatus status;

    private ZonedDateTime dueDate;
}
