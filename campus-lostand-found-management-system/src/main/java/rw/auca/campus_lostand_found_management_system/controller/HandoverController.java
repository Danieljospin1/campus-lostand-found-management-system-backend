package rw.auca.campus_lostand_found_management_system.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import rw.auca.campus_lostand_found_management_system.domain.Handover;
import rw.auca.campus_lostand_found_management_system.service.HandoverService;

@RestController
@RequestMapping("/api/handovers")
public class HandoverController {

    private final HandoverService handoverService;

    public HandoverController(HandoverService handoverService) {
        this.handoverService = handoverService;
    }

    @PostMapping("/save")
    public ResponseEntity<String> saveHandover(
            @RequestParam UUID itemReportId,
            @RequestBody Handover handover) {

        String result = handoverService.saveHandover(handover, itemReportId);

        if (result.equals("The item report with that id does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
        } else if (result.equals("Handovers are only for RETURNED item reports")) {
            return ResponseEntity.badRequest().body(result);
        } else {
            return ResponseEntity.status(HttpStatus.CREATED).body(result);
        }
    }

    @GetMapping("/campus-member/{campusId}")
    public ResponseEntity<List<Handover>> getHandoversByCampusMember(
            @PathVariable String campusId) {

        List<Handover> handovers = handoverService.getHandoversByCampusMember(campusId);

        return ResponseEntity.ok(handovers);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteHandover(@PathVariable UUID id) {

        String result = handoverService.deleteHandover(id);

        if (result.equals("The handover with that id does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
        }

        return ResponseEntity.ok(result);
    }

}