
package com.paytabs.poc.controller; import org.springframework.stereotype.Controller; import org.springframework.web.bind.annotation.GetMapping;
@Controller public class UIController { @GetMapping("/") public String index(){ return "redirect:/login"; } @GetMapping("/admin") public String adminPage(){ return "admin"; } @GetMapping("/customer") public String customerPage(){ return "customer"; } }
