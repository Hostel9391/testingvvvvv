package com.bliss.www.controler;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bliss.www.model.Holiday;
import com.bliss.www.service.HolidayService;

@RestController
@RequestMapping("/api/holidays")
@CrossOrigin(origins = {
	    "https://staytrakk.netlify.app",
	    "https://stayleeapp.netlify.app/"
	})
public class HolidayController {

    @Autowired
    private HolidayService holidayService;

    @PostMapping
    public ResponseEntity<Holiday> createHoliday(@RequestBody Holiday holiday) {
        return ResponseEntity.ok(holidayService.createHoliday(holiday));
    }

    @GetMapping
    public ResponseEntity<List<Holiday>> getAllHolidays() {
        return ResponseEntity.ok(holidayService.getAllHolidays());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Holiday> getHolidayById(@PathVariable Integer id) {
        return holidayService.getHolidayById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/hostel/{hostelId}")
    public ResponseEntity<List<Holiday>> getByHostelId(@PathVariable Integer hostelId) {
        return ResponseEntity.ok(holidayService.getHolidaysByHostelId(hostelId));
    }

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<Holiday>> getByOwnerId(@PathVariable Integer ownerId) {
        return ResponseEntity.ok(holidayService.getHolidaysByOwnerId(ownerId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Holiday> updateHoliday(@PathVariable Integer id, @RequestBody Holiday updatedHoliday) {
        return ResponseEntity.ok(holidayService.updateHoliday(id, updatedHoliday));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHoliday(@PathVariable Integer id) {
        holidayService.deleteHoliday(id);
        return ResponseEntity.noContent().build();
    }
}
