package com.example.monolithic_student_management.marks;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/marks")
public class MarksController {

    private final MarksRepository marksRepository;

    public MarksController(MarksRepository marksRepository) {
        this.marksRepository = marksRepository;
    }

    @GetMapping
    public List<Marks> getAllMarks() {
        return marksRepository.findAll();
    }

    @PostMapping
    public Marks addMarks(@RequestBody Marks marks) {
        return marksRepository.save(marks);
    }

    @GetMapping("/{id}")
    public Marks getMarksById(@PathVariable Long id) {
        return marksRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Marks updateMarks(@PathVariable Long id, @RequestBody Marks marks) {
        marks.setMarksId(id);
        return marksRepository.save(marks);
    }

    @DeleteMapping("/{id}")
    public String deleteMarks(@PathVariable Long id) {
        marksRepository.deleteById(id);
        return "Marks deleted successfully";
    }
}