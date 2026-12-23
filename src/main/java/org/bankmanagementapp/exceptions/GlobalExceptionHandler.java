package org.bankmanagementapp.exceptions;

import org.bankmanagementapp.dto.ResponseStructure;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

	@ExceptionHandler({ IdNotFoundException.class, NoRecordAvailableException.class })
	public ResponseEntity<ResponseStructure<String>> handleNotFound(RuntimeException ex) {
		ResponseStructure<String> response = new ResponseStructure<>();

		response.setStatusCode(HttpStatus.NOT_FOUND.value());
		response.setMessage(ex.getMessage());
		response.setData("Failure");

		return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ResponseStructure<String>> handleInvalidArgument(IllegalArgumentException ex) {
		ResponseStructure<String> response = new ResponseStructure<>();

		response.setStatusCode(HttpStatus.BAD_REQUEST.value());
		response.setMessage(ex.getMessage());
		response.setData("Failure");

		return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(DuplicateRecordException.class)
	public ResponseEntity<ResponseStructure<String>> handleDuplicateRecord(DuplicateRecordException ex) {
		ResponseStructure<String> response = new ResponseStructure<>();

		response.setStatusCode(HttpStatus.CONFLICT.value());
		response.setMessage(ex.getMessage());
		response.setData("Failure");

		return new ResponseEntity<>(response, HttpStatus.CONFLICT);
	}

	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<ResponseStructure<String>> handleDataConflict() {
		ResponseStructure<String> response = new ResponseStructure<>();

		response.setStatusCode(HttpStatus.CONFLICT.value());
		response.setMessage("Request conflicts with existing data");
		response.setData("Failure");

		return new ResponseEntity<>(response, HttpStatus.CONFLICT);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ResponseStructure<String>> handleUnexpectedException(Exception ex) {
		logger.error("Unexpected request failure", ex);
		ResponseStructure<String> response = new ResponseStructure<>();

		response.setStatusCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
		response.setMessage("An unexpected error occurred");
		response.setData("Failure");

		return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
	}

	@Override
	protected ResponseEntity<Object> createResponseEntity(Object body, HttpHeaders headers, HttpStatusCode status,
			WebRequest request) {
		ResponseStructure<String> response = new ResponseStructure<>();

		response.setStatusCode(status.value());
		response.setMessage(body instanceof ProblemDetail detail && detail.getDetail() != null
				? detail.getDetail() : "Request failed");
		response.setData("Failure");

		return new ResponseEntity<>(response, headers, status);
	}
}
