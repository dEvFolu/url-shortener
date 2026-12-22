package shortener;

public class UrlValidator {

    public boolean isValid(String url) {
        return !url.isBlank();
    }
}
