package com.spendsmart.spendsmart.restcontroller;

import com.spendsmart.spendsmart.model.Notification;
import com.spendsmart.spendsmart.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin(origins = "http://localhost:5173/")
public class NotificationController {

    @Autowired
    private NotificationRepository nRepo;

    @GetMapping("/getAll")
    public List<Notification> getAll() {
        return nRepo.findAll(Sort.by(Sort.Direction.DESC, "createdAt"));
    }

    @PostMapping("/markAllRead")
    public String markAllRead() {
        List<Notification> notifs = nRepo.findAll();
        notifs.forEach(n -> n.setRead(true));
        nRepo.saveAll(notifs);
        return "All notifications marked as read.";
    }

    @DeleteMapping("/deleteRead")
    public String deleteRead() {
        List<Notification> readNotifs = nRepo.findAll().stream()
                .filter(Notification::isRead)
                .toList();
        nRepo.deleteAll(readNotifs);
        return "All read notifications deleted.";
    }
}
