package com.example.banking;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;
@SpringBootTest @AutoConfigureMockMvc
class DashboardHttpTest {
    @Autowired MockMvc mvc;
    @Test void authorisedProjection() throws Exception {mvc.perform(get("/v2/clients/DEMO-C01/dashboard/accounts").header("X-Demo-User","DEMO-U01")).andExpect(status().isOk()).andExpect(header().string("Cache-Control","no-store")).andExpect(jsonPath("$.accounts",hasSize(2))).andExpect(jsonPath("$.accounts[0].availableBalance").value("12500.00")).andExpect(jsonPath("$.accounts[1].status").value("RESTRICTED")).andExpect(jsonPath("$.accounts[1].availableBalance").value(nullValue())).andExpect(content().string(not(containsString("DEMO-A02")))).andExpect(content().string(not(containsString("ledgerBalance"))));}
    @Test void noIdentity() throws Exception {mvc.perform(get("/v2/clients/DEMO-C01/dashboard/accounts")).andExpect(status().isUnauthorized());}
    @Test void directDenied() throws Exception {mvc.perform(get("/v1/clients/DEMO-C01/accounts/DEMO-A02/balance").header("X-Demo-User","DEMO-U01")).andExpect(status().isForbidden()).andExpect(content().string(not(containsString("8000.00"))));}
}
