package sajeevan.task_track.Controller;

import org.springframework.web.bind.annotation.RestController;

import sajeevan.task_track.Repository.ProjectRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    @Autowired
    private ProjectRepository projectRepo;

    
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/projects/{projectId}")
    public ResponseEntity<String> deleteProject(@PathVariable Long projectId){
        projectRepo.deleteById(projectId);
        return ResponseEntity.ok("Project deleted with ID "+ projectId);
    }
}
