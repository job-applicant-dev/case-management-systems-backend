package com.main.service;

import com.main.entity.CaseDetails;
import com.main.global.HelperUtil;
import com.main.repository.CaseDetailsRepository;
import com.main.service.impl.CaseDetailsServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CaseDetailsServiceImplTest {

    @Mock
    private CaseDetailsRepository caseDetailsRepository;

    @InjectMocks
    private CaseDetailsServiceImpl caseDetailsService;

    @Test
    public void testCreateCaseDetailsSuccessful() {
        CaseDetails caseDetails = HelperUtil.createCaseDetails();
        when(caseDetailsRepository.save(any(CaseDetails.class)))
                .thenReturn(caseDetails);

        CaseDetails created = caseDetailsService.createCaseDetails(caseDetails);
        assertEquals("Sample", created.getTitle());
        assertEquals(caseDetails, created);
        verify(caseDetailsRepository, times(1))
                .save(caseDetails);
    }

    @Test
    void testCreateCaseDetails_RepositoryThrowsException() {
        CaseDetails caseDetails = HelperUtil.createCaseDetails();

        // simulate DB failure
        when(caseDetailsRepository.save(caseDetails))
                .thenThrow(new RuntimeException("Database error"));

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> caseDetailsService.createCaseDetails(caseDetails)
        );

        assertEquals("Database error", exception.getMessage());
        verify(caseDetailsRepository, times(1)).save(caseDetails);
    }
}