package lk.ijse.cmjd.researchtracker.milestone;
import jakarta.persistence.*;
import lk.ijse.cmjd.researchtracker.project.Project;
import lk.ijse.cmjd.researchtracker.user.User;
import java.time.LocalDate;
@Entity
@Table(name = "milestone")
public class Milestone {
    @Id
    private String id;
    @ManyToOne
    @JoinColumn(name = "project_id")
    private Project project;
    private String title;
    @Column(columnDefinition = "TEXT")
    private String description;
    private LocalDate dueDate;
    private boolean isCompleted;
    @ManyToOne
    @JoinColumn(name = "created_by")
    private User createdBy;
    public Milestone() {}
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Project getProject() { return project; }
    public void setProject(Project project) { this.project = project; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public boolean isCompleted() { return isCompleted; }
    public void setCompleted(boolean completed) { isCompleted = completed; }
    public User getCreatedBy() { return createdBy; }
    public void setCreatedBy(User createdBy) { this.createdBy = createdBy; }
}
