package lk.ijse.cmjd.researchtracker.util;
import lk.ijse.cmjd.researchtracker.document.Document;
import lk.ijse.cmjd.researchtracker.document.DocumentDTO;
import lk.ijse.cmjd.researchtracker.milestone.Milestone;
import lk.ijse.cmjd.researchtracker.milestone.MilestoneDTO;
import lk.ijse.cmjd.researchtracker.project.Project;
import lk.ijse.cmjd.researchtracker.project.ProjectDTO;
import lk.ijse.cmjd.researchtracker.user.User;
import lk.ijse.cmjd.researchtracker.user.UserDTO;
import lk.ijse.cmjd.researchtracker.user.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;
@Component
public class Conversion {
    private final ModelMapper modelMapper;
    private final UserRepository userRepository;
    public Conversion(ModelMapper modelMapper, UserRepository userRepository) {
        this.modelMapper = modelMapper;
        this.userRepository = userRepository;
    }
    public User toUserEntity(UserDTO dto){
        return modelMapper.map(dto, User.class);
    }
    public UserDTO toUserDTO(User e){
        return modelMapper.map(e, UserDTO.class);
    }
    public Project toProjectEntity(ProjectDTO dto){
        Project p = modelMapper.map(dto, Project.class);
        if (dto.getPiId() != null) userRepository.findById(dto.getPiId()).ifPresent(p::setPi);
        return p;
    }
    public ProjectDTO toProjectDTO(Project e){
        ProjectDTO dto = modelMapper.map(e, ProjectDTO.class);
        if (e.getPi() != null) dto.setPiId(e.getPi().getId());
        return dto;
    }
    public Milestone toMilestoneEntity(MilestoneDTO dto){
        Milestone m = modelMapper.map(dto, Milestone.class);
        return m;
    }
    public MilestoneDTO toMilestoneDTO(Milestone e){
        MilestoneDTO dto = modelMapper.map(e, MilestoneDTO.class);
        if (e.getProject() != null) dto.setProjectId(e.getProject().getId());
        if (e.getCreatedBy() != null) dto.setCreatedById(e.getCreatedBy().getId());
        return dto;
    }
    public Document toDocumentEntity(DocumentDTO dto){
        Document d = modelMapper.map(dto, Document.class);
        return d;
    }
    public DocumentDTO toDocumentDTO(Document e){
        DocumentDTO dto = modelMapper.map(e, DocumentDTO.class);
        if (e.getProject() != null) dto.setProjectId(e.getProject().getId());
        if (e.getUploadedBy() != null) dto.setUploadedById(e.getUploadedBy().getId());
        return dto;
    }
    public List<ProjectDTO> toProjectDTOList(List<Project> list){ return list.stream().map(this::toProjectDTO).collect(Collectors.toList()); }
    public List<MilestoneDTO> toMilestoneDTOList(List<Milestone> list){ return list.stream().map(this::toMilestoneDTO).collect(Collectors.toList()); }
    public List<DocumentDTO> toDocumentDTOList(List<Document> list){ return list.stream().map(this::toDocumentDTO).collect(Collectors.toList()); }
}
