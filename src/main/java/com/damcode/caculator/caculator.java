package com.damcode.caculator;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/caculator")
public class caculator {
    @GetMapping("")
    public String calculator() {
        return "home";
    }

    @PostMapping("")
    public String calculate(@RequestParam(value = "number1", required = false, defaultValue = "0") int number1,
                            @RequestParam(value = "number2", required = false, defaultValue = "0") int number2
            , @RequestParam("operation") String operation, Model model) {
        switch (operation) {
            case "add":
                model.addAttribute("result", number1 + number2);
                break;
            case "sub":
                model.addAttribute("result", number1 - number2);
                break;
            case "mul":
                model.addAttribute("result", number1 * number2);
                break;
            case "div":
                if (number2 != 0) {
                    model.addAttribute("result", number1 / number2);
                } else {
                    model.addAttribute("result", "lỗi");
                }
        }
        return "home";

    }
}
