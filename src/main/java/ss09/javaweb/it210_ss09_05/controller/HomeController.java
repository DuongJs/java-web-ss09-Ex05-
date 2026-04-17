package ss09.javaweb.it210_ss09_05.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String index() {
        // Tra ve ten view trang chu.
        return "index";
    }
}