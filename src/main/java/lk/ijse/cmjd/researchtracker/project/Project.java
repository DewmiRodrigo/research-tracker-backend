package lk.ijse.cmjd.researchtracker.project;
import jakarta.persistence.*;
import lk.ijse.cmjd.researchtracker.common.Status;
import lk.ijse.cmjd.researchtracker.user.User;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Entity
@Table(name = "project")
public class Project {
    @Id
    private String id;
    private String title;
    @Column(columnDefinition = "TEXT")
    private String summary;
    @Enumerated(EnumType.STRING)
    private Status status;
    @ManyToOne
    @JoinColumn(name = "pi_id")
    private User pi;
    private String tags;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    public Project() {}
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public User getPi() { return pi; }
    public void setPi(User pi) { this.pi = pi; }
    public String getTags() { return tags; }
    public void setTags(String tags) { this.tags = tags; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
