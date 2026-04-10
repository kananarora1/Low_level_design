package com.example.reports;

/**
 * Proxy: controls access and implements lazy loading + caching.
 * - Performs access control check before loading
 * - Loads RealReport only on first successful access
 * - Caches and reuses the loaded RealReport for subsequent calls
 */
public class ReportProxy implements Report {

    private final String reportId;
    private final String title;
    private final String classification;
    private final AccessControl accessControl = new AccessControl();
    
    private RealReport realReport; // Lazy-loaded cache

    public ReportProxy(String reportId, String title, String classification) {
        this.reportId = reportId;
        this.title = title;
        this.classification = classification;
        this.realReport = null;
    }

    @Override
    public void display(User user) {
        // Step 1: Check access control
        if (!accessControl.canAccess(user, classification)) {
            System.out.println("ACCESS DENIED -> User " + user.getName() 
                + " cannot access " + classification + " report " + reportId);
            return;
        }
        
        // Step 2: Lazy-load RealReport only if not already cached
        if (realReport == null) {
            System.out.println("[proxy] creating RealReport for " + reportId);
            realReport = new RealReport(reportId, title, classification);
        } else {
            System.out.println("[proxy] reusing cached RealReport for " + reportId);
        }
        
        // Step 3: Delegate to the real report
        realReport.display(user);
    }
}
