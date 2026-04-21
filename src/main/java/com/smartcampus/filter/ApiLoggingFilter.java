package com.smartcampus.filter;

import javax.ws.rs.container.*;
import javax.ws.rs.ext.Provider;
import java.io.IOException;
import java.util.logging.Logger;

/**
 * Part 5.5 - API Observability Filter
 *
 * Implements BOTH ContainerRequestFilter and ContainerResponseFilter
 * to log every incoming request and outgoing response.
 *
 * Using filters for cross-cutting concerns (like logging) is superior
 * to placing Logger.info() in every resource method because:
 * - Single point of change (open/close principle)
 * - No code duplication across 20+ resource methods
 * - Cleaner resource classes focused on business logic only
 */
@Provider
public class ApiLoggingFilter implements ContainerRequestFilter, ContainerResponseFilter {

    private static final Logger LOGGER = Logger.getLogger(ApiLoggingFilter.class.getName());

    /** Logs the HTTP method and URI for every incoming request */
    @Override
    public void filter(ContainerRequestContext requestContext) throws IOException {
        LOGGER.info(String.format("[REQUEST]  %s %s",
                requestContext.getMethod(),
                requestContext.getUriInfo().getRequestUri()));
    }

    /** Logs the HTTP status code for every outgoing response */
    @Override
    public void filter(ContainerRequestContext requestContext,
                       ContainerResponseContext responseContext) throws IOException {
        LOGGER.info(String.format("[RESPONSE] %s %s -> HTTP %d",
                requestContext.getMethod(),
                requestContext.getUriInfo().getRequestUri(),
                responseContext.getStatus()));
    }
}
