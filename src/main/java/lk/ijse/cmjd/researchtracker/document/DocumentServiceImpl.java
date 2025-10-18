package lk.ijse.cmjd.researchtracker.document;
import jakarta.transaction.Transactional;
import lk.ijse.cmjd.researchtracker.project.ProjectRepository;
import lk.ijse.cmjd.researchtracker.user.UserRepository;
import lk.ijse.cmjd.researchtracker.util.Conversion;
import lk.ijse.cmjd.researchtracker.util.IDGen;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
@Service
@Transactional
@RequiredArgsConstructor
public class DocumentServiceImpl implements DocumentService {
    private final DocumentRepository documentRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final Conversion conversion;
    @Override
    public void uploadDocument(String projectId, DocumentDTO dto) throws Exception {
        var project = projectRepository.findById(projectId).orElseThrow(() -> new Exception("Project not found"));
        var d = conversion.toDocumentEntity(dto);
        d.setId(IDGen.generateDocumentID());
        d.setProject(project);
        if (dto.getUploadedById() != null) d.setUploadedBy(userRepository.findById(dto.getUploadedById()).orElse(null));
        d.setUploadedAt(dto.getUploadedAt() != null ? dto.getUploadedAt() : LocalDateTime.now());
        documentRepository.save(d);
    }
    @Override
    public List<DocumentDTO> getDocumentsByProject(String projectId) {
        return conversion.toDocumentDTOList(documentRepository.findByProjectId(projectId));
    }
    @Override
    public void deleteDocument(String id) throws Exception {
        if (!documentRepository.existsById(id)) throw new Exception("Document not found");
        documentRepository.deleteById(id);
    }
    @Override
    public DocumentDTO getDocument(String id) throws Exception {
        var d = documentRepository.findById(id).orElseThrow(() -> new Exception("Document not found"));
        return conversion.toDocumentDTO(d);
    }
}
