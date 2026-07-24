package jobagent.matching;

import jobagent.job.Job;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "job_matches")
public class JobMatch {

    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "job_id",
            nullable = false,
            unique = true
    )
    private Job job;

    private Integer overallScore;

    private Integer requiredSkillsMatch;

    private Integer technicalMatch;

    private Integer careerMatch;

    private Integer locationMatch;

    private Integer governmentMatch;

    private Integer growthPotential;

    @Enumerated(EnumType.STRING)
    private Recommendation recommendation;

    @Column(
            columnDefinition = "TEXT"
    )
    private String matchedSkills;

    @Column(
            columnDefinition = "TEXT"
    )
    private String missingSkills;

    @Column(
            columnDefinition = "TEXT"
    )
    private String transferableSkills;

    @Column(
            columnDefinition = "TEXT"
    )
    private String redFlags;

    @Column(
            columnDefinition = "TEXT"
    )
    private String reasoning;

    private String recommendedResume;

    private Boolean coverLetterRequired;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    // getters / setters


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Job getJob() {
        return job;
    }

    public void setJob(Job job) {
        this.job = job;
    }

    public Integer getOverallScore() {
        return overallScore;
    }

    public void setOverallScore(Integer overallScore) {
        this.overallScore = overallScore;
    }

    public Integer getRequiredSkillsMatch() {
        return requiredSkillsMatch;
    }

    public void setRequiredSkillsMatch(Integer requiredSkillsMatch) {
        this.requiredSkillsMatch = requiredSkillsMatch;
    }

    public Integer getTechnicalMatch() {
        return technicalMatch;
    }

    public void setTechnicalMatch(Integer technicalMatch) {
        this.technicalMatch = technicalMatch;
    }

    public Integer getCareerMatch() {
        return careerMatch;
    }

    public void setCareerMatch(Integer careerMatch) {
        this.careerMatch = careerMatch;
    }

    public Integer getLocationMatch() {
        return locationMatch;
    }

    public void setLocationMatch(Integer locationMatch) {
        this.locationMatch = locationMatch;
    }

    public Integer getGovernmentMatch() {
        return governmentMatch;
    }

    public void setGovernmentMatch(Integer governmentMatch) {
        this.governmentMatch = governmentMatch;
    }

    public Integer getGrowthPotential() {
        return growthPotential;
    }

    public void setGrowthPotential(Integer growthPotential) {
        this.growthPotential = growthPotential;
    }

    public Recommendation getRecommendation() {
        return recommendation;
    }

    public void setRecommendation(Recommendation recommendation) {
        this.recommendation = recommendation;
    }

    public String getMatchedSkills() {
        return matchedSkills;
    }

    public void setMatchedSkills(String matchedSkills) {
        this.matchedSkills = matchedSkills;
    }

    public String getMissingSkills() {
        return missingSkills;
    }

    public void setMissingSkills(String missingSkills) {
        this.missingSkills = missingSkills;
    }

    public String getTransferableSkills() {
        return transferableSkills;
    }

    public void setTransferableSkills(String transferableSkills) {
        this.transferableSkills = transferableSkills;
    }

    public String getRedFlags() {
        return redFlags;
    }

    public void setRedFlags(String redFlags) {
        this.redFlags = redFlags;
    }

    public String getReasoning() {
        return reasoning;
    }

    public void setReasoning(String reasoning) {
        this.reasoning = reasoning;
    }

    public String getRecommendedResume() {
        return recommendedResume;
    }

    public void setRecommendedResume(String recommendedResume) {
        this.recommendedResume = recommendedResume;
    }

    public Boolean getCoverLetterRequired() {
        return coverLetterRequired;
    }

    public void setCoverLetterRequired(Boolean coverLetterRequired) {
        this.coverLetterRequired = coverLetterRequired;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
