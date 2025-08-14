package com.petstore.exception;

import javax.servlet.http.HttpServletRequest;

import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomErrorController implements ErrorController {


    /**
     * Handle unmapped URLs and return a friendly error message.
     * @param request the HTTP request
     * @return a 404 response with a friendly message
     */
    @RequestMapping("/error")
    public ResponseEntity<String> handleError(HttpServletRequest request) {
        return ResponseEntity.status(404).body("Oops! The URL you entered does not exist. Please check your request and try again.");
    }

    /**
     * Get the error path for the controller.
     * @return the error path
     */
    public String getErrorPath() {
        return "/error";
    }
}
