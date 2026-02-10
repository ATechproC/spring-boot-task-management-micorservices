package com.atechproc.model;

import com.atechproc.enums.TASK_STATUS;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "submissions")
public class TaskSubmission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long taskId;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private String gitHubLink;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private TASK_STATUS status = TASK_STATUS.PENDING;

    private LocalDateTime submissionTime = LocalDateTime.now();
}
