package com.example.demo.api;

public final class TenantContext {
    private static final ThreadLocal<Long> INSTITUTION_ID = new ThreadLocal<>();
    private TenantContext() {}
    public static void setInstitutionId(Long institutionId) { INSTITUTION_ID.set(institutionId); }
    public static Long getInstitutionId() { return INSTITUTION_ID.get(); }
    public static void clear() { INSTITUTION_ID.remove(); }
}
