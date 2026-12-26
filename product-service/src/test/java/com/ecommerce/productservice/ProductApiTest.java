package com.ecommerce.productservice;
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
class ProductApiTest {
  @Autowired MockMvc mvc;
  @Autowired ObjectMapper mapper;
  @Test void productCrudAndValidation() throws Exception {
    String body="""
      {"name":"Laptop","description":"Demo","price":55000,"quantity":10}
      """;
    String response=mvc.perform(post("/api/products").contentType("application/json").content(body))
        .andExpect(status().isCreated()).andExpect(jsonPath("$.name").value("Laptop"))
        .andReturn().getResponse().getContentAsString();
    long id=mapper.readTree(response).get("id").asLong();
    mvc.perform(get("/api/products/{id}",id)).andExpect(status().isOk());
    mvc.perform(get("/api/products")).andExpect(status().isOk());
    mvc.perform(put("/api/products/{id}",id).contentType("application/json").content(body.replace("Laptop","HP Laptop")))
       .andExpect(status().isOk()).andExpect(jsonPath("$.name").value("HP Laptop"));
    mvc.perform(post("/api/products").contentType("application/json").content(body.replace("55000","-1")))
       .andExpect(status().isBadRequest());
    mvc.perform(delete("/api/products/{id}",id)).andExpect(status().isNoContent());
    mvc.perform(get("/api/products/{id}",id)).andExpect(status().isNotFound());
  }
}
