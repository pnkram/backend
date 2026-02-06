package com.pattern.recognition.controller;

import com.pattern.recognition.dto.PointDTO;
import com.pattern.recognition.service.PatternRecognitionService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@Validated
@RequestMapping("/")
public class PatternRecognitionController {

    private final PatternRecognitionService patternRecognitionService;

    public PatternRecognitionController(PatternRecognitionService patternRecognitionService) {
        this.patternRecognitionService = patternRecognitionService;
    }

    @PostMapping("/point")
    public void addPoint(@Valid @RequestBody PointDTO point) {
        patternRecognitionService.addPoint(point);
    }

    @GetMapping("/space")
    public List<PointDTO> getSpace() {
        return patternRecognitionService.getAllPoints();
    }

    @DeleteMapping("/space")
    public void deleteSpace() {
        patternRecognitionService.removeAllPoints();
    }

    @GetMapping("/lines/{n}")
    public Set<Set<PointDTO>> getLines(@PathVariable @Min(value = 2, message = "N deve essere almeno 2 per formare una linea") int n) {
        return patternRecognitionService.getLines(n);
    }
}