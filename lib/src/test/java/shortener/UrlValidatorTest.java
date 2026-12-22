package shortener;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UrlValidatorTest {

    private UrlValidator urlValidator;

    @BeforeEach void init() {
        urlValidator = new UrlValidator();
    }


    @Test void rejectsABlankUrl() {
        assertFalse(urlValidator.isValid(" "));
    }

    @Test void rejectsANonHttpUrl() {
        assertFalse(urlValidator.isValid("ftp://example.com"));
    }

    @Test void acceptsAValidHttpsUrl() {
        assertTrue(urlValidator.isValid("https://example.com"));
    }

    @Test void rejectsAUrlWithoutADomain() {
        assertFalse(urlValidator.isValid("https://"));
    }
}
