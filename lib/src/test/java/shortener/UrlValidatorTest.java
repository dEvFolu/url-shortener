package shortener;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UrlValidatorTest {
    @Test void rejectsABlankUrl() {
        UrlValidator urlValidator = new UrlValidator();
        assertFalse(urlValidator.isValid(" "));
    }

    @Test void rejectsANonHttpUrl() {
        UrlValidator urlValidator = new UrlValidator();
        assertFalse(urlValidator.isValid("ftp://example.com"));
    }

}
