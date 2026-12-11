package com.example.banking.api;
import com.example.banking.model.Models.Dashboard;
import com.example.banking.service.DashboardService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/v2/clients/{clientId}/dashboard/accounts")
public class DashboardController {
    private final DashboardService service;
    public DashboardController(DashboardService service){this.service=service;}
    @GetMapping public Dashboard list(@RequestHeader(value="X-Demo-User",required=false) String identity,@PathVariable String clientId,HttpServletRequest request){return service.load(DemoIdentity.resolve(identity),clientId,(String)request.getAttribute("correlationId"));}
}
