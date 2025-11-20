package com.api.searchResolver.unit.infrastructure;

import com.api.searchResolver.infrastructure.in.web.controller.exceptions.GlobalExceptionHandler;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    @DisplayName("handleIllegalArguments returns 400 with correct error format")
    void testHandleIllegalArguments() {
        IllegalArgumentException ex =
                new IllegalArgumentException("Invalid data provided");

        ResponseEntity<Object> response = handler.handleIllegalArguments(ex);

        assertEquals(400, response.getStatusCode().value());

        Map<String, Object> body = (Map<String, Object>) response.getBody();
        assertNotNull(body);

        assertEquals("Invalid argument", body.get("error"));
        assertEquals("Invalid data provided", body.get("message"));
        assertEquals(400, body.get("status"));
        assertNotNull(body.get("timestamp"));
    }

    @Test
    @DisplayName("handleValidationErrors returns 400 with validation details")
    void testHandleValidationErrors() {

        var targetObject = new Object();
        BeanPropertyBindingResult bindingResult =
                new BeanPropertyBindingResult(targetObject, "objectName");

        bindingResult.addError(new FieldError("objectName", "hotelId", "must not be blank"));
        bindingResult.addError(new FieldError("objectName", "checkIn", "invalid date"));

        MethodArgumentNotValidException ex =
                new MethodArgumentNotValidException(null, bindingResult);

        ResponseEntity<Object> response = handler.handleValidationErrors(ex);

        assertEquals(400, response.getStatusCode().value());

        Map<String, Object> body = (Map<String, Object>) response.getBody();
        assertNotNull(body);

        assertEquals("Validation Error", body.get("error"));
        assertEquals(400, body.get("status"));
        assertNotNull(body.get("timestamp"));

        List<String> details = (List<String>) body.get("details");
        assertEquals(2, details.size());
        assertTrue(details.contains("hotelId: must not be blank"));
        assertTrue(details.contains("checkIn: invalid date"));
    }

    @Test
    @DisplayName("handleGeneral returns 500 with correct error response")
    void testHandleGeneralException() {

        Exception ex = new Exception("Something went wrong");

        ResponseEntity<Object> response = handler.handleGeneral(ex);

        assertEquals(500, response.getStatusCode().value());

        Map<String, Object> body = (Map<String, Object>) response.getBody();
        assertNotNull(body);

        assertEquals("Exception", body.get("error"));
        assertEquals("Something went wrong", body.get("message"));
        assertEquals("none", body.get("cause"));
        assertEquals(500, body.get("status"));
        assertNotNull(body.get("timestamp"));
    }

    @Test
    @DisplayName("handleGeneral returns 500 and includes cause when present")
    void testHandleGeneralWithCause() {

        Throwable cause = new RuntimeException("Root cause message");
        Exception ex = new Exception("Something went wrong", cause);

        ResponseEntity<Object> response = handler.handleGeneral(ex);

        assertEquals(500, response.getStatusCode().value());

        Map<String, Object> body = (Map<String, Object>) response.getBody();
        assertNotNull(body);

        assertEquals("Exception", body.get("error"));
        assertEquals("Something went wrong", body.get("message"));
        assertEquals(cause.toString(), body.get("cause"));  // <-- esta es la rama que faltaba
        assertEquals(500, body.get("status"));
        assertNotNull(body.get("timestamp"));
    }

}