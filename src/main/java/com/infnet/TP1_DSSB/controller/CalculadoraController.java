package com.infnet.TP1_DSSB.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CalculadoraController {

    @RequestMapping(value = "/soma", method = {RequestMethod.GET, RequestMethod.POST})
    public double somar(@RequestParam double a, @RequestParam double b) {
        return a + b;
    }

    @RequestMapping(value = "/subtrai", method = {RequestMethod.GET, RequestMethod.POST})
    public double subtrair(@RequestParam double a, @RequestParam double b) {
        return a - b;
    }

    @RequestMapping(value = "/multiplica", method = {RequestMethod.GET, RequestMethod.POST})
    public double multiplicar(@RequestParam double a, @RequestParam double b) {
        return a * b;
    }

    @RequestMapping(value = "/divide", method = {RequestMethod.GET, RequestMethod.POST})
    public double dividir(@RequestParam double a, @RequestParam double b) {
        if (b == 0) throw new ArithmeticException("Divisão por zero");
        return a / b;
    }

    @RequestMapping(value = "/potencia", method = {RequestMethod.GET, RequestMethod.POST})
    public double potencia(@RequestParam double a, @RequestParam double b) {
        return Math.pow(a, b);
    }
}