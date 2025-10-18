package lk.ijse.cmjd.researchtracker.document;
import java.util.List;
public interface DocumentService {
    void uploadDocument(String projectId, DocumentDTO dto) throws Exception;
    List<DocumentDTO> getDocumentsByProject(String projectId);
    void deleteDocument(String id) throws Exception;
    DocumentDTO getDocument(String id) throws Exception;
}
