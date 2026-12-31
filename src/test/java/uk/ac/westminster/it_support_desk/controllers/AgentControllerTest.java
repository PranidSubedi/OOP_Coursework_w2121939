
package uk.ac.westminster.it_support_desk.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import uk.ac.westminster.it_support_desk.exceptions.AgentNotFoundException;
import uk.ac.westminster.it_support_desk.services.AgentService;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(AgentController.class)
class AgentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AgentService service;

    @Test
    void shouldReturn404WhenAgentMissing() throws Exception {

        // Arrange: Mock the service to throw an exception
        when(service.getAgentById(99L))
                .thenThrow(new AgentNotFoundException(99L));

        // Act and Assert: Perform the GET request and check the response
        mockMvc.perform(get("/agents/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").exists());
    }
}
