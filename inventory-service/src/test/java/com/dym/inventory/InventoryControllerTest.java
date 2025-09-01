package com.dym.inventory;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import org.hamcrest.core.StringStartsWith;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
//     org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

@WebMvcTest(InventoryController.class)
public class InventoryControllerTest {

    final String result = "<" + 123 + ">[商品名称]:保温杯 [库存]:";

    @Autowired
    MockMvc mvc;
    
    @MockitoBean
    InventoryConfiguration cfg;

    @BeforeAll
    public static void init() {
        System.setProperty("nacos.logging.default.config.enabled", "false");
    }
    
    @Test
    public void testStorage() throws Exception {
        mvc.perform(get("/storage/123").contentType("application/json")).andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content().string(StringStartsWith.startsWith(result))).andDo(MockMvcResultHandlers.print());
    }
}
