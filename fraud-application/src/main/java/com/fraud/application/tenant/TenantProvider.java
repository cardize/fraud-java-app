package com.fraud.application.tenant;

/**
 * PORT for querying the current request's tenant.
 *
 * The application layer doesn't know the technical details of tenant resolution (thread-local,
 * header parsing...) — it only uses this interface. The implementation (adapter) lives in
 * INFRASTRUCTURE.
 */
public interface TenantProvider {

    /** Tenant id used in single-tenant mode / when no tenant is set. */
    String DEFAULT_TENANT = "default";

    /** The current request's tenant id; {@link #DEFAULT_TENANT} when no tenant is set. */
    String currentTenant();
}
