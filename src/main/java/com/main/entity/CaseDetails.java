package com.main.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;

import static com.main.constant.CommonConstant.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "case_details")
public class CaseDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long caseId;

    @NotBlank(message = VALIDATION_MESSAGE_FOR_TITLE)
    @Column(nullable = false)
    private String title;

    private String description;

    @NotBlank(message = VALIDATION_MESSAGE_FOR_STATUS)
    @Column(nullable = false)
    private String status;

    @NotNull(message = VALIDATION_MESSAGE_FOR_DATETIME)
    @Column(nullable = false)
    private OffsetDateTime dueDateTime;
}
