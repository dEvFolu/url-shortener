package shortener;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LinkStoreTest {
    private LinkStore linkStore;

    @BeforeEach
    void init() {
        linkStore = new LinkStore();
    }

    @Test
    void looksUpAStoredUrl() {
        linkStore.save("abcd123", "https://example.com");
        Optional<String> link = linkStore.find("abcd123");
        assertEquals(Optional.of("https://example.com"), link);
    }

    @Test
    void returnsNothingForAnUnknownCode() {
        Optional<String> link = linkStore.find("abcdefg");
        assertEquals(Optional.empty(), link);
    }
}
