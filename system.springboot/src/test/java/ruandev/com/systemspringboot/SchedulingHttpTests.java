package ruandev.com.systemspringboot;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.Page;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.data.web.PageableHandlerMethodArgumentResolver;
import ruandev.com.systemspringboot.controller.SchedulingController;
import ruandev.com.systemspringboot.service.SchedulingService;
import ruandev.com.systemspringboot.handler.RestExceptionHandler;
import ruandev.com.systemspringboot.domain.Scheduling;
import ruandev.com.systemspringboot.util.StatusType;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class SchedulingHttpTests {
    SchedulingService service;
    MockMvc mvc;
    @BeforeEach void setup() {
        service = mock(SchedulingService.class);
        mvc = MockMvcBuilders.standaloneSetup(new SchedulingController(service))
            .setCustomArgumentResolvers(new PageableHandlerMethodArgumentResolver())
            .setControllerAdvice(new RestExceptionHandler()).build();
    }
    @Test void filterAndIdUseDistinctRoutes() throws Exception {
        when(service.listByStatus(eq(StatusType.PENDENTE), any())).thenReturn(Page.empty(org.springframework.data.domain.PageRequest.of(0, 20)));
        when(service.findByIdOrThrowBadRequestException(1L)).thenReturn(Scheduling.builder().id(1L).build());
        mvc.perform(get("/schedulings").param("status", "PENDENTE")).andExpect(status().isOk());
        mvc.perform(get("/schedulings/1")).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1));
    }
    @Test void deletionReceivesPathId() throws Exception {
        mvc.perform(delete("/schedulings/42")).andExpect(status().isNoContent());
        verify(service).deleteById(42L);
    }
    @Test void updateStatusReadsJson() throws Exception {
        mvc.perform(post("/schedulings/update-status").contentType("application/json")
            .content("{\"idScheduling\":42,\"status\":\"ACEITO\"}"))
            .andExpect(status().isAccepted());
        verify(service).updateStatus(argThat(dto -> dto.getIdScheduling() == 42L && dto.getStatus() == StatusType.ACEITO));
    }
    @Test void missingStatusIsRejected() throws Exception {
        mvc.perform(post("/schedulings/update-status").contentType("application/json").content("{}"))
            .andExpect(status().isBadRequest());
        verifyNoInteractions(service);
    }
    @Test void invalidIdReturns400InsteadOfHandlerFailure() throws Exception {
        mvc.perform(get("/schedulings/not-an-id")).andExpect(status().isBadRequest());
    }
}
