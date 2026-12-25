package shortener;

import java.net.URI;

public class UrlValidator {

    public boolean isValid(String url) {
        if (url == null) {
            return false;
        }
        boolean hasValidScheme = (url.startsWith("http://") || url.startsWith("https://"));
        if (!hasValidScheme) {
            return false;
        }
        try {
            URI urlObject = URI.create(url);
            return urlObject.getHost() != null;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
