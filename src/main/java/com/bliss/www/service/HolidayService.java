package com.bliss.www.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bliss.www.model.Holiday;
import com.bliss.www.repository.HolidayRepository;

@Service
public class HolidayService {

    @Autowired
    private HolidayRepository holidayRepository;

    public Holiday createHoliday(Holiday holiday) {
        return holidayRepository.save(holiday);
    }

    public List<Holiday> getAllHolidays() {
        return holidayRepository.findAll();
    }

    public Optional<Holiday> getHolidayById(Integer id) {
        return holidayRepository.findById(id);
    }

    public List<Holiday> getHolidaysByHostelId(Integer hostelId) {
        return holidayRepository.findByHostelId(hostelId);
    }

    public List<Holiday> getHolidaysByOwnerId(Integer ownerId) {
        return holidayRepository.findByOwnerId(ownerId);
    }

    public Holiday updateHoliday(Integer id, Holiday updatedHoliday) {
        return holidayRepository.findById(id).map(holiday -> {
            holiday.setHolidayDate(updatedHoliday.getHolidayDate());
            holiday.setHolidayName(updatedHoliday.getHolidayName());
            holiday.setRemarks(updatedHoliday.getRemarks());
            return holidayRepository.save(holiday);
        }).orElseThrow();
    }

    public void deleteHoliday(Integer id) {
        holidayRepository.deleteById(id);
    }
}
