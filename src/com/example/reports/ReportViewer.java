package com.example.reports;

/**
 * ReportViewer now depends on the Report abstraction (interface).
 * It works with both real reports and proxied reports transparently.
 */
public class ReportViewer {

    public void open(Report report, User user) {
        report.display(user);
    }
}
