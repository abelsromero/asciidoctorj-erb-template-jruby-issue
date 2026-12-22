package demo;

import java.io.File;

import org.asciidoctor.Asciidoctor;
import org.asciidoctor.Options;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ErbTemplateTest {

    @Test
    void should_convert_with_an_erb_template() {
        Options options = Options.builder()
                .templateDirs(new File("src/test/resources/templates"))
                .build();

        try (Asciidoctor asciidoctor = Asciidoctor.Factory.create()) {
            String html = asciidoctor.convert("Hello", options);

            assertEquals("<p class=\"custom\">Hello</p>", html.trim());
        }
    }
}
