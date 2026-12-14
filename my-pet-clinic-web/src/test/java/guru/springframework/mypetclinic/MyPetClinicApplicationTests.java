package guru.springframework.mypetclinic;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class MyPetClinicApplicationTests {

    @Autowired
    private TemplateEngine templateEngine;

    @Test
    void contextLoads() {
    }

    @Test
    void indexTemplateRenders() {
        String renderedTemplate = templateEngine.process("index", new Context());

        assertTrue(renderedTemplate.contains("<h1>Index Page</h1>"));
    }

    @Test
    void vetIndexTemplateRenders() {
        String renderedTemplate = templateEngine.process("vets/index", new Context());

        assertTrue(renderedTemplate.contains("<h1>List of Vets</h1>"));
    }

    @Test
    void ownerIndexTemplateRenders() {
        String renderedTemplate = templateEngine.process("owners/index", new Context());

        assertTrue(renderedTemplate.contains("<h1>List of Owners</h1>"));
    }

}
