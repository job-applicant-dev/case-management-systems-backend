package com.main.service.impl;

import com.main.entity.CaseDetails;
import com.main.repository.CaseDetailsRepository;
import com.main.service.CaseDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CaseDetailsServiceImpl implements CaseDetailsService {

    private final CaseDetailsRepository detailsRepository;

    @Transactional
    @Override
    public CaseDetails createCaseDetails(CaseDetails caseDetails) {
        return detailsRepository.save(caseDetails);
    }
}
