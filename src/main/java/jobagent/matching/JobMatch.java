package jobagent.matching;

import jobagent.job.Job;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "job_matches")
public class JobMatch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "job_id",
            nullable = false,
            unique = true
    )
    private Job job;

    private Integer overallScore;

    private Integer technicalMatch;

    private Integer careerMatch;

    private Integer locationMatch;

    private Integer governmentMatch;

    private Integer growthPotential;

    @Enumerated(EnumType.STRING)
    private Recommendation recommendation;

    @Column(columnDefinition = "TEXT")
    private String matchedSkills;

    @Column(columnDefinition = "TEXT")
    private String missingSkills;

    @Column(columnDefinition = "TEXT")
    private String reasoning;

    private LocalDateTime createdAt;

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
    }

    // getters and setters
}
