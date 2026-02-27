package org.x1ron1k.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/panel")
    public String panelPage() {
        return "panel";    // panel.html
    }

    @GetMapping("/screen/{floor}/{room}/{number}")
    public String screenPage() {
        return "screen";   // screen.html
    }
}