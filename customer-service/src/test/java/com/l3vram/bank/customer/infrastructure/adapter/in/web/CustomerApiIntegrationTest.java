package com.l3vram.bank.customer.infrastructure.adapter.in.web;

import com.l3vram.bank.customer.TestcontainersConfiguration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.startsWith;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
class CustomerApiIntegrationTest {

    private static final String BODY = """
            {"nombre":"Jose Lema","genero":"MALE","edad":30,"identificacion":"%s",
             "direccion":"Otavalo sn y principal","telefono":"098254785","contrasena":"1234"}
            """;

    @Autowired
    private WebApplicationContext context;
    @Autowired
    private JdbcTemplate jdbcTemplate;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
    }

    @Test
    void customerLifecycleOverHttpAndDatabase() throws Exception {
        String location = mockMvc.perform(post("/api/clientes").contentType(MediaType.APPLICATION_JSON)
                        .content(BODY.formatted("1111111111")))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", startsWith("http://localhost/api/clientes/")))
                .andExpect(jsonPath("$.nombre").value("Jose Lema"))
                .andExpect(jsonPath("$.estado").value(true))
                .andExpect(jsonPath("$.contrasena").doesNotExist())
                .andReturn().getResponse().getHeader("Location");

        String storedPassword = jdbcTemplate.queryForObject(
                "select password from customer where person_id = (select id from person where identification = ?)",
                String.class, "1111111111");
        assertThat(storedPassword).startsWith("$2").isNotEqualTo("1234");

        mockMvc.perform(post("/api/clientes").contentType(MediaType.APPLICATION_JSON)
                        .content(BODY.formatted("1111111111")))
                .andExpect(status().isConflict());

        mockMvc.perform(delete(location)).andExpect(status().isNoContent());

        mockMvc.perform(get(location))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.estado").value(false));
    }

    @Test
    void invalidPayloadReturnsProblemDetailWithFieldErrors() throws Exception {
        mockMvc.perform(post("/api/clientes").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nombre\":\"\",\"identificacion\":\"x\",\"contrasena\":\"1\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errores.nombre").exists())
                .andExpect(jsonPath("$.errores.contrasena").exists());
    }

    @Test
    void unknownCustomerReturns404() throws Exception {
        mockMvc.perform(get("/api/clientes/999999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }
}
