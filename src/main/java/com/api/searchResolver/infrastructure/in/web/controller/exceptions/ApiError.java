package com.api.searchResolver.infrastructure.in.web.controller.exceptions;

import java.time.LocalDateTime;

public record ApiError (
    LocalDateTime timestamp,
    int status,
    String error,
    String message,
    String path
) {}
