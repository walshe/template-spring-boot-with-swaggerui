package walshe.templatespringboot.controller;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;
import walshe.templatespringboot.HolidayDTO;
import walshe.templatespringboot.entities.HolidayLookup;
import walshe.templatespringboot.repositories.HolidayLookupRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Controller
public class HolidayController {

    private final HolidayLookupRepository repo;
    private final RestTemplate restTemplate = new RestTemplate();

    public HolidayController(HolidayLookupRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/")
    public String home(Model model) {

        HolidayDTO[] holidays = restTemplate.getForObject(
                "https://date.nager.at/api/v3/publicholidays/2026/US",
                HolidayDTO[].class
        );

        model.addAttribute("holidays", holidays);
        model.addAttribute("history",
                repo.findAll(Sort.by(Sort.Direction.DESC, "lookupTime")));

        return "index";
    }

    @PostMapping("/calculate")
    public String calculate(@RequestParam String date) {

        HolidayDTO[] holidays = restTemplate.getForObject(
                "https://date.nager.at/api/v3/publicholidays/2026/US",
                HolidayDTO[].class
        );

        String name = "Unknown Holiday";
        if (holidays != null) {
            for (HolidayDTO h : holidays) {
                if (h.date.equals(date)) {
                    name = h.name;
                    break;
                }
            }
        }

        LocalDate holidayDate = LocalDate.parse(date);
        long days = ChronoUnit.DAYS.between(
                LocalDate.now(), holidayDate);

        HolidayLookup lookup = new HolidayLookup();
        lookup.setHolidayName(name);
        lookup.setHolidayDate(holidayDate);
        lookup.setDaysUntil(days);
        lookup.setLookupTime(LocalDateTime.now());

        repo.save(lookup);

        return "redirect:/";
    }
}

