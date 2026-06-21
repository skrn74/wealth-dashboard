package portfolio_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class DashboardController {

    @GetMapping("/api/v1/portfolio/dashboard")
    public Map<String, Object> getDashboard() {

        return Map.of(
                "application", "Wealth Dashboard",
                "status", "Running",
                "version", "1.0.0"
        );
    }
}