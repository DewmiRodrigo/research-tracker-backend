package lk.ijse.cmjd.researchtracker.milestone;
import java.util.List;
public interface MilestoneService {
    void addMilestone(String projectId, MilestoneDTO dto) throws Exception;
    void updateMilestone(String id, MilestoneDTO dto) throws Exception;
    void deleteMilestone(String id) throws Exception;
    List<MilestoneDTO> getMilestonesByProject(String projectId);
    MilestoneDTO getMilestone(String id) throws Exception;
}
