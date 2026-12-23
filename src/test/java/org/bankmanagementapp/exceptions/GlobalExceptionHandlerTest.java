package org.bankmanagementapp.exceptions;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

class GlobalExceptionHandlerTest {

	private final MockMvc mvc = MockMvcBuilders.standaloneSetup(new TestController())
			.setControllerAdvice(new GlobalExceptionHandler()).build();

	@Test
	void missingRecordUsesResponseStructure() throws Exception {
		mvc.perform(post("/record"))
				.andExpect(status().isNotFound())
				.andExpect(content().json("""
						{"statusCode":404,"message":"Record not found","data":"Failure"}
						"""));
	}

	@Test
	void dataConflictReturnsPublicMessage() throws Exception {
		mvc.perform(post("/conflict"))
				.andExpect(status().isConflict())
				.andExpect(content().json("""
						{"statusCode":409,"message":"Request conflicts with existing data","data":"Failure"}
						"""));
	}

	@Test
	void mvcErrorsKeepHttpHeadersAndUseResponseStructure() throws Exception {
		mvc.perform(get("/record"))
				.andExpect(status().isMethodNotAllowed())
				.andExpect(header().string("Allow", "POST"))
				.andExpect(jsonPath("$.statusCode").value(405))
				.andExpect(jsonPath("$.message").isNotEmpty())
				.andExpect(jsonPath("$.data").value("Failure"));
	}

	@RestController
	static class TestController {
		@PostMapping("/conflict")
		void conflict() {
			throw new DataIntegrityViolationException("Internal constraint details");
		}

		@PostMapping("/record")
		void record() {
			throw new IdNotFoundException("Record not found");
		}
	}
}
