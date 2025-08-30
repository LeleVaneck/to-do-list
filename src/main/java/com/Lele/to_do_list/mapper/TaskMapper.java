package com.Lele.to_do_list.mapper;

import com.Lele.to_do_list.dto.TaskRequestDto;
import com.Lele.to_do_list.dto.TaskResponseDto;
import com.Lele.to_do_list.model.Task;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TaskMapper {

    @Mapping(target = "createdAt", expression = "java(java.time.ZonedDateTime.now())")
    @Mapping(target = "updatedAt", expression = "java(java.time.ZonedDateTime.now())")
    public abstract Task toEntity(TaskRequestDto taskDto);

    public abstract TaskResponseDto toDto(Task task);

    public abstract List<TaskResponseDto> toDtoList(List<Task> taskList);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", expression = "java(java.time.ZonedDateTime.now())")
    public abstract Task update(Task source, @MappingTarget Task target);
}
