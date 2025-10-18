package lk.ijse.cmjd.researchtracker.milestone;
import jakarta.transaction.Transactional;
import lk.ijse.cmjd.researchtracker.project.ProjectRepository;
import lk.ijse.cmjd.researchtracker.user.UserRepository;
import lk.ijse.cmjd.researchtracker.util.Conversion;
import lk.ijse.cmjd.researchtracker.util.IDGen;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
@Transactional
@RequiredArgsConstructor
public class MilestoneServiceImpl implements MilestoneService {
    private final MilestoneRepository milestoneRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final Conversion conversion;
    @Override
    public void addMilestone(String projectId, MilestoneDTO dto) throws Exception {
        var project = projectRepository.findById(projectId).orElseThrow(() -> new Exception("Project not found"));
        var m = conversion.toMilestoneEntity(dto);
        m.setId(IDGen.generateMilestoneID());
        m.setProject(project);
        if (dto.getCreatedById() != null) m.setCreatedBy(userRepository.findById(dto.getCreatedById()).orElse(null));
        milestoneRepository.save(m);
    }
    @Override
    public void updateMilestone(String id, MilestoneDTO dto) throws Exception {
        var found = milestoneRepository.findById(id).orElseThrow(() -> new Exception("Milestone not found"));
        found.setTitle(dto.getTitle());
        found.setDescription(dto.getDescription());
        found.setDueDate(dto.getDueDate());
        found.setCompleted(dto.isCompleted());
    }
    @Override
    public void deleteMilestone(String id) throws Exception {
        if (!milestoneRepository.existsById(id)) throw new Exception("Milestone not found");
        milestoneRepository.deleteById(id);
    }
    @Override
    public List<MilestoneDTO> getMilestonesByProject(String projectId) {
        return conversion.toMilestoneDTOList(milestoneRepository.findByProjectId(projectId));
    }
    @Override
    public MilestoneDTO getMilestone(String id) throws Exception {
        var m = milestoneRepository.findById(id).orElseThrow(() -> new Exception("Milestone not found"));
        return conversion.toMilestoneDTO(m);
    }
}
