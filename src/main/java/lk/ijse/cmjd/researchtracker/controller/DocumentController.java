package lk.ijse.cmjd.researchtracker.controller;
import lk.ijse.cmjd.researchtracker.document.DocumentDTO;
import lk.ijse.cmjd.researchtracker.document.DocumentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequiredArgsConstructor
public class DocumentController {
    private final DocumentService documentService;
    @GetMapping("/api/projects/{projectId}/documents")
    public ResponseEntity<List<DocumentDTO>> list(@PathVariable String projectId){ return new ResponseEntity<>(documentService.getDocumentsByProject(projectId), HttpStatus.OK); }
    @PostMapping("/api/projects/{projectId}/documents")
    public ResponseEntity<Void> upload(@PathVariable String projectId, @RequestBody DocumentDTO dto){
        try { documentService.uploadDocument(projectId, dto); return new ResponseEntity<>(HttpStatus.CREATED); } catch (Exception e) { return new ResponseEntity<>(HttpStatus.BAD_REQUEST); }
    }
    @DeleteMapping("/api/documents/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id){
        try { documentService.deleteDocument(id); return new ResponseEntity<>(HttpStatus.NO_CONTENT); } catch (Exception e) { return new ResponseEntity<>(HttpStatus.BAD_REQUEST); }
    }
}
