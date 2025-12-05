package in.ameya.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import in.ameya.service.StatementService;

@RestController
@RequestMapping("api/statement")
public class StatementController {
	@Autowired
	private StatementService statementService;
	@GetMapping
	public String welcome() {
		return "Its run sucessfully ";
	}
	@GetMapping("/fetch")
    public ResponseEntity<Map<String, Object>> fetchStatement(
            @RequestParam String accountId,
            @RequestParam String fromDate,
            @RequestParam String toDate) {
        
        try {
            Map<String, Object> response = statementService.fetchAndStoreStatement(accountId, fromDate, toDate);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("status", "ERROR");
            error.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }


}
