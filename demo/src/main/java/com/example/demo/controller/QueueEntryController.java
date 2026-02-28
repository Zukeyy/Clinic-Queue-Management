package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.QueueEntryRequest;
import com.example.demo.model.QueueEntry;
import com.example.demo.service.QueueEntryService;

@RestController
@RequestMapping("/api/queue-entries")
public class QueueEntryController {

    @Autowired
    private QueueEntryService queueEntryService;

    @PostMapping
    public ResponseEntity<QueueEntry> create(@RequestBody QueueEntryRequest request) {
        return ResponseEntity.ok(queueEntryService.createQueueEntryFromRequest(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<QueueEntry> getById(@PathVariable Long id) {
        return ResponseEntity.ok(queueEntryService.getQueueEntryById(id));
    }

    @GetMapping
    public ResponseEntity<List<QueueEntry>> getAll() {
        return ResponseEntity.ok(queueEntryService.getAllQueueEntries());
    }

    @PutMapping("/{id}")
    public ResponseEntity<QueueEntry> update(@PathVariable Long id, @RequestBody QueueEntry entry) {
        return ResponseEntity.ok(queueEntryService.updateQueueEntry(id, entry));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        queueEntryService.deleteQueueEntry(id);
        return ResponseEntity.noContent().build();
    }
}
