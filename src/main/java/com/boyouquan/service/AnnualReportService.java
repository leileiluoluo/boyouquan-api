package com.boyouquan.service;

import com.boyouquan.model.BlogAnnualReport;

public interface AnnualReportService {

    String getAnnualReport(String domainName);

    BlogAnnualReport getAnnualReportJson(String domainName);

    void sendAnnualReport(String domainName);

}
