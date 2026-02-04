package com.hunterteixeira.wine.controller;

import com.hunterteixeira.wine.service.WineProjectService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/projects")
public class WineProjectController {
	
	@GetMapping
	public String health() {
	    return "Wine Project Manager is running. Use PUT/DELETE /api/projects/{id}.";
	}
	
	@GetMapping("/ping")
	public String ping() {
	    return "pong";
	}



    private final WineProjectService service;

    public WineProjectController(WineProjectService service) {
        this.service = service;
    }

    public record UpdateProjectRequest(
            String name,
            String grape,
            Integer vintageYear,
            String status
    ) {}

    @PutMapping("/{id}")
    public ResponseEntity<String> update(@PathVariable("id") Long id,
                                         @RequestBody UpdateProjectRequest req) {
        service.updateProject(id, req.name(), req.grape(), req.vintageYear(), req.status());
        return ResponseEntity.ok("Updated project " + id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable("id") Long id) {
        service.deleteProject(id);
        return ResponseEntity.ok("Deleted project " + id);
    }
}
