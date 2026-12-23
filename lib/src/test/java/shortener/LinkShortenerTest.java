package shortener;

import org.junit.jupiter.api.Test;

import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class LinkShortenerTest {

    private LinkStore linkStore = new LinkStore();

    @Test
    void retriesWhenACodeIsTaken() {
        linkStore.save("aaaaaaa", "https://first.com");
        Iterator<String> codes = List.of("aaaaaaa", "bbbbbbb").iterator();

        LinkShortener linkShortener = new LinkShortener(linkStore, () -> codes.next());
        String code = linkShortener.shorten("https://second.com");

        assertEquals("bbbbbbb", code);
        assertEquals(Optional.of("https://first.com"), linkStore.find("aaaaaaa"));
        assertEquals(Optional.of("https://second.com"), linkStore.find("bbbbbbb"));
    }

}
