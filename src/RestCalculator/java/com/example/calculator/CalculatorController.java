package com.example.calculator;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/calculator")
public class CalculatorController {
    @GetMapping("/add")
    public Map<String, Integer> add(@RequestParam int intA, @RequestParam int intB) {
        return Map.of("result", intA + intB);
    }

    @GetMapping("/subtract")
    public Map<String, Integer> subtract(@RequestParam int intA, @RequestParam int intB) {
        return Map.of("result", intA - intB);
    }

    @GetMapping("/multiply")
    public Map<String, Integer> multiply(@RequestParam int intA, @RequestParam int intB) {
        return Map.of("result", intA * intB);
    }

    @GetMapping("/divide")
    public Map<String, Integer> divide(@RequestParam int intA, @RequestParam int intB) {
        if (intB == 0) throw new IllegalArgumentException("Division by zero");
        return Map.of("result", intA / intB);
    }
}
