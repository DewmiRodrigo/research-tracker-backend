package lk.ijse.cmjd.researchtracker.project;
import java.util.List;
public interface ProjectService {
    void createProject(ProjectDTO dto);
    void updateProject(String id, ProjectDTO dto) throws Exception;
    ProjectDTO getProject(String id) throws Exception;
    List<ProjectDTO> getAllProjects();
    void deleteProject(String id) throws Exception;
    void updateStatus(String id, String status) throws Exception;
}
