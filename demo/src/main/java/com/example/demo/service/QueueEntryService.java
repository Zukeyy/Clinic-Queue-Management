package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.QueueEntryRequest;
import com.example.demo.model.QueueEntry;

public interface QueueEntryService {

    QueueEntry createQueueEntryFromRequest(QueueEntryRequest request);

    QueueEntry getQueueEntryById(Long id);

    List<QueueEntry> getAllQueueEntries();

    QueueEntry updateQueueEntry(Long id, QueueEntry updatedEntry);

    void deleteQueueEntry(Long id);
}
