package shortener;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CodeGeneratorTest {

    private CodeGenerator codeGenerator;

    @BeforeEach
    void init() {
        codeGenerator = new CodeGenerator();
    }

    @Test
    void createsASevenCharacterCode() {
        String code = codeGenerator.generate();
        assertEquals(7, code.length());
    }

    @Test
    void createsADifferentCodeEachTime() {
        String firstCode = codeGenerator.generate();
        String secondCode = codeGenerator.generate();
        assertNotEquals(firstCode, secondCode);
    }
}
