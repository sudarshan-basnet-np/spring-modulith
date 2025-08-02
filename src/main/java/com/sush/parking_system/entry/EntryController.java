package com.sush.parking_system.entry;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/parking")
public class EntryController {

    public final EntryService entryService;
    public final ExitService exitService;

    public EntryController(EntryService entryService,
                           ExitService exitService) {
        this.entryService = entryService;
        this.exitService = exitService;
    }

    @PostMapping("entry")
    public ResponseEntity<String> entry(@RequestParam String vehicleNumber) {
        this.entryService.vehicleEntry(vehicleNumber);
        return ResponseEntity.ok("success entry to parking");
    }

    @PostMapping("exit")
    public ResponseEntity<String> exit(@RequestParam String vehicleNumber) {
        this.exitService.vehicleExit(vehicleNumber);
        return ResponseEntity.ok("Exit success to parking");
    }


}
