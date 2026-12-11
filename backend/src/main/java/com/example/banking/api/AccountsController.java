package com.example.banking.api;
import com.example.banking.model.Models.*;
import com.example.banking.service.AccountsService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/v1/clients/{clientId}/accounts")
public class AccountsController {
    private final AccountsService service;
    public AccountsController(AccountsService service){this.service=service;}
    @GetMapping public List<Account> list(@RequestHeader(value="X-Demo-User",required=false) String identity,@PathVariable String clientId){return service.list(DemoIdentity.resolve(identity),clientId);}
    @GetMapping("/{accountId}/balance") public Detail detail(@RequestHeader(value="X-Demo-User",required=false) String identity,@PathVariable String clientId,@PathVariable String accountId){return service.detail(DemoIdentity.resolve(identity),clientId,accountId);}
}
