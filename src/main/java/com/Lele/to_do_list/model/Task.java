package com.Lele.to_do_list.model;

import com.Lele.to_do_list.validation.MandatoryField;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.ZonedDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldNameConstants
@Table(name = "task")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @MandatoryField
    private String title;

    @MandatoryField
    private String description;

    @Enumerated(EnumType.STRING)
    @MandatoryField
    private TaskStatus status;

    @MandatoryField
    private ZonedDateTime dueDate;

    @CreationTimestamp
    @MandatoryField
    private ZonedDateTime createdAt;

    @UpdateTimestamp
    @MandatoryField
    private ZonedDateTime updatedAt;
}
