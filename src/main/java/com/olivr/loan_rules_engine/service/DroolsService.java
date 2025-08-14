package com.olivr.loan_rules_engine.service;

import com.olivr.loan_rules_engine.model.Person;
import org.kie.api.io.ResourceType;
import org.kie.api.runtime.KieSession;
import org.kie.internal.utils.KieHelper;
import org.springframework.stereotype.Service;

@Service
public class DroolsService {

    public Person evaluate(Person person, String drl) {
        KieHelper helper = new KieHelper();
        helper.addContent(drl, ResourceType.DRL);

        KieSession session = helper.build().newKieSession();
        session.insert(person);
        session.fireAllRules();
        session.dispose();

        return person;
    }
}
