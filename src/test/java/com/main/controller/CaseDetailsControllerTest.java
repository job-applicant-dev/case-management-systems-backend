package com.main.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.main.entity.CaseDetails;
import com.main.global.HelperUtil;
import com.main.service.CaseDetailsService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CaseDetailsController.class)
class CaseDetailsControllerTest {

    public static final String BASE_URL_FOR_CREATE_CASE = "/api/cases/case-details-create";

    @Autowired
    private MockMvc mockMvc;

    private final ObjectMapper objectMapper = new ObjectMapper()
            .registerModule(new JavaTimeModule());

    @MockitoBean
    private CaseDetailsService detailsService;

    @Test
    public void testCreateCaseDetailsSuccessful() throws Exception {
        CaseDetails details = HelperUtil.createCaseDetails();

        when(detailsService.createCaseDetails(any(CaseDetails.class)))
                .thenReturn(details);

        mockMvc.perform(post(BASE_URL_FOR_CREATE_CASE)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(details)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.caseId").value(1001L));

    }

    @Test
    public void testCreateCaseDetailsValidationError() throws Exception {
        CaseDetails invalid = HelperUtil.createCaseDetails();
        invalid.setTitle(null);

        mockMvc.perform(post(BASE_URL_FOR_CREATE_CASE)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalid)))
                .andExpect(status().isBadRequest());
    }

    @Test
    public void testCreateCaseDetailsServerError() throws Exception {
        CaseDetails details = HelperUtil.createCaseDetails();

        when(detailsService.createCaseDetails(any(CaseDetails.class)))
                .thenThrow(new RuntimeException("Unexpected error"));

        mockMvc.perform(post(BASE_URL_FOR_CREATE_CASE)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(details)))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.message").value("Unexpected error"));
    }
}