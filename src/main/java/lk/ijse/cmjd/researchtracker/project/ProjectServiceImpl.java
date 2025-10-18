package lk.ijse.cmjd.researchtracker.project;
import jakarta.transaction.Transactional;
import lk.ijse.cmjd.researchtracker.user.User;
import lk.ijse.cmjd.researchtracker.user.UserRepository;
import lk.ijse.cmjd.researchtracker.util.Conversion;
import lk.ijse.cmjd.researchtracker.util.IDGen;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
@Service
@Transactional
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final Conversion conversion;
    @Override
    public void createProject(ProjectDTO dto) {
        var entity = conversion.toProjectEntity(dto);
        entity.setId(IDGen.generateProjectID());
        entity.setCreatedAt(LocalDateTime.now());
        projectRepository.save(entity);
    }
    @Override
    public void updateProject(String id, ProjectDTO dto) throws Exception {
        Optional<Project> found = projectRepository.findById(id);
        if (found.isEmpty()) throw new Exception("Project not found");
        var ent = found.get();
        ent.setTitle(dto.getTitle());
        ent.setSummary(dto.getSummary());
        ent.setTags(dto.getTags());
        ent.setStartDate(dto.getStartDate());
        ent.setEndDate(dto.getEndDate());
        ent.setUpdatedAt(LocalDateTime.now());
        if (dto.getPiId() != null) {
            User u = userRepository.findById(dto.getPiId()).orElseThrow(() -> new Exception("PI not found"));
            ent.setPi(u);
        }
    }
    @Override
    public ProjectDTO getProject(String id) throws Exception {
        var p = projectRepository.findById(id).orElseThrow(() -> new Exception("Project not found"));
        return conversion.toProjectDTO(p);
    }
    @Override
    public List<ProjectDTO> getAllProjects() {
        return conversion.toProjectDTOList(projectRepository.findAll());
    }
    @Override
    public void deleteProject(String id) throws Exception {
        if (!projectRepository.existsById(id)) throw new Exception("Project not found");
        projectRepository.deleteById(id);
    }
    @Override
    public void updateStatus(String id, String status) throws Exception {
        var p = projectRepository.findById(id).orElseThrow(() -> new Exception("Project not found"));
        p.setStatus(java.time.temporal.TemporalAdjusters.lastDayOfMonth() == null ? p.getStatus() : p.getStatus());
        p.setStatus(lk.ijse.cmjd.researchtracker.common.Status.valueOf(status));
        p.setUpdatedAt(LocalDateTime.now());
    }
}
