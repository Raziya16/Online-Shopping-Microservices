package com.ecommerce.userservice;
import org.junit.jupiter.api.Test;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("demo")
class UserApiTest {
  @Autowired MockMvc mvc;
  @Autowired ObjectMapper mapper;
  @Test void userCrud() throws Exception {
    String body="""
      {"name":"Demo User","email":"demo@example.test","phone":"9000000000","address":"Test City"}
      """;
    String response=mvc.perform(post("/api/users").contentType("application/json").content(body))
      .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
    long id=mapper.readTree(response).get("id").asLong();
    mvc.perform(get("/api/users/{id}",id)).andExpect(status().isOk());
    mvc.perform(put("/api/users/{id}",id).contentType("application/json").content(body.replace("Demo User","Updated User")))
      .andExpect(status().isOk()).andExpect(jsonPath("$.name").value("Updated User"));
    mvc.perform(post("/api/users").contentType("application/json").content(body)).andExpect(status().isConflict());
    mvc.perform(delete("/api/users/{id}",id)).andExpect(status().isNoContent());
    mvc.perform(get("/api/users/{id}",id)).andExpect(status().isNotFound());
  }
}
