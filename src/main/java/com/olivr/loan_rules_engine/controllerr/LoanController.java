package com.olivr.loan_rules_engine.controllerr;

import com.olivr.loan_rules_engine.model.Person;
import com.olivr.loan_rules_engine.service.DroolsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/loan")
public class LoanController {

    private final DroolsService droolsService;

    public LoanController(DroolsService droolsService) {
        this.droolsService = droolsService;
    }

    @PostMapping("/evaluate")
    public ResponseEntity<?> evaluate(@RequestBody Person person) {
        String drl = // @TODO Load from MongoDB
                "package rules\n" +
                        "import com.example.loan.model.Person;\n" +
                        "rule \"Loan Eligibility\"\n" +
                        "when\n" +
                        "  $p : Person(score > 600)\n" +
                        "then\n" +
                        "  $p.setEligible(true);\n" +
                        "end";

        return ResponseEntity.ok(droolsService.evaluate(person, drl));
    }
}

