package com.main.global;

import com.main.entity.CaseDetails;

import java.time.OffsetDateTime;

public class HelperUtil {

    public static final Long CASE_ID = 1001L;
    public static final String STATUS = "Pending";
    public static final String TITLE = "Sample";
    public static final String DESCRIPTION = "Criminal Case";

    public static CaseDetails createCaseDetails() {
        return new CaseDetails(
                CASE_ID,
                TITLE,
                DESCRIPTION,
                STATUS,
                OffsetDateTime.now().plusDays(7)
        );
    }
}
