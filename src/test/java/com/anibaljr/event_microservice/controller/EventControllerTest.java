package com.anibaljr.event_microservice.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.contains;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.anibaljr.event_microservice.domain.Subscription;
import com.anibaljr.event_microservice.repository.EventRepository;
import com.anibaljr.event_microservice.repository.SubscriptionRepository;
import com.anibaljr.event_microservice.service.EmailServiceClient;
import com.jayway.jsonpath.JsonPath;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

@SpringBootTest
@AutoConfigureMockMvc
class EventControllerTest {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private SubscriptionRepository subscriptionRepository;

    @MockitoBean
    private EmailServiceClient emailServiceClient;

    @BeforeEach
    void limpaBanco() {
        subscriptionRepository.deleteAll();
        eventRepository.deleteAll();
    }

    @Test
    void recusaInscricaoQuandoAsVagasAcabam() throws Exception {
        String id = criaEvento("Meetup Java", LocalDate.now().plusDays(10), 1);

        inscreve(id, "primeira@example.com").andExpect(status().isOk());
        inscreve(id, "segunda@example.com").andExpect(status().isConflict());

        mockMvc.perform(get("/events")).andExpect(jsonPath("$[0].registeredParticipants").value(1));
        verify(emailServiceClient, times(1)).sendEmail(any());
    }

    @Test
    void listaSoOsProximosEventosEmOrdemDeData() throws Exception {
        criaEvento("Passado", LocalDate.now().minusDays(1), 10);
        criaEvento("Mês que vem", LocalDate.now().plusDays(30), 10);
        criaEvento("Hoje", LocalDate.now(), 10);

        mockMvc.perform(get("/events/upcoming"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].title", contains("Hoje", "Mês que vem")));
    }

    @Test
    void mantemADataNoFormatoDiaMesAno() throws Exception {
        criaEvento("Meetup Java", LocalDate.of(2030, 1, 5), 10);

        mockMvc.perform(get("/events")).andExpect(jsonPath("$[0].date").value("05/01/2030"));
    }

    @Test
    void guardaOEmailDeQuemSeInscreve() throws Exception {
        String id = criaEvento("Meetup Java", LocalDate.now().plusDays(10), 10);

        inscreve(id, "pessoa@example.com").andExpect(status().isOk());

        assertThat(subscriptionRepository.findAll())
                .extracting(Subscription::getParticipantEmail)
                .containsExactly("pessoa@example.com");
    }

    private String criaEvento(String titulo, LocalDate data, int vagas) throws Exception {
        String corpo = """
                {"title": "%s", "description": "Encontro", "date": "%s", "maxParticipants": %d, "registeredParticipants": 0}
                """.formatted(titulo, data.format(FORMATO), vagas);
        String resposta = mockMvc.perform(post("/events").contentType(MediaType.APPLICATION_JSON).content(corpo))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        return JsonPath.read(resposta, "$.id");
    }

    private ResultActions inscreve(String id, String email) throws Exception {
        return mockMvc.perform(post("/events/" + id + "/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"participantEmail\": \"" + email + "\"}"));
    }
}
