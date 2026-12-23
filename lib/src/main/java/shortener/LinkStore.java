package shortener;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class LinkStore {
    private final Map<String, String> linkCodeStorage = new HashMap<>();

    public void save(String code, String url) {
        linkCodeStorage.put(code, url);
    }

    public Optional<String> find(String code) {
        return Optional.ofNullable(linkCodeStorage.get(code));
    }
}
