package lk.ijse.cmjd.researchtracker.controller;
import lk.ijse.cmjd.researchtracker.milestone.MilestoneDTO;
import lk.ijse.cmjd.researchtracker.milestone.MilestoneService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequiredArgsConstructor
public class MilestoneController {
    private final MilestoneService milestoneService;
    @GetMapping("/api/projects/{projectId}/milestones")
    public ResponseEntity<List<MilestoneDTO>> list(@PathVariable String projectId){ return new ResponseEntity<>(milestoneService.getMilestonesByProject(projectId), HttpStatus.OK); }
    @PostMapping("/api/projects/{projectId}/milestones")
    public ResponseEntity<Void> add(@PathVariable String projectId, @RequestBody MilestoneDTO dto){
        try { milestoneService.addMilestone(projectId, dto); return new ResponseEntity<>(HttpStatus.CREATED); } catch (Exception e) { return new ResponseEntity<>(HttpStatus.BAD_REQUEST); }
    }
    @PutMapping("/api/milestones/{id}")
    public ResponseEntity<Void> update(@PathVariable String id, @RequestBody MilestoneDTO dto){
        try { milestoneService.updateMilestone(id, dto); return new ResponseEntity<>(HttpStatus.NO_CONTENT); } catch (Exception e) { return new ResponseEntity<>(HttpStatus.BAD_REQUEST); }
    }
    @DeleteMapping("/api/milestones/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id){
        try { milestoneService.deleteMilestone(id); return new ResponseEntity<>(HttpStatus.NO_CONTENT); } catch (Exception e) { return new ResponseEntity<>(HttpStatus.BAD_REQUEST); }
    }
}
