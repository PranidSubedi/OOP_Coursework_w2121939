package uk.ac.westminster.it_support_desk.models;

import org.junit.jupiter.api.Test;
import uk.ac.westminster.it_support_desk.models.Agent;
import static org.junit.jupiter.api.Assertions.*;

class AgentTest {

    @Test
    void shouldRejectNegativeId (){
        Agent testAgent = new Agent(1L, "test", "test@gmail.com", true);

        assertThrows(IllegalArgumentException.class, () -> testAgent.setAgentId(-1L));
    }

    @Test
    void shouldUpdateWhenValidId (){
        Agent testAgent = new Agent(1L, "test", "test@gmail.com", true);

        testAgent.setAgentId(3L);
        assertEquals(3L, testAgent.getAgentId());
    }
}