package shortener;

import java.util.function.Supplier;

public class LinkShortener {

    private final LinkStore linkStore;
    private final Supplier<String> codeSupplier;

    public LinkShortener(LinkStore linkStore, Supplier<String> codeSupplier) {
        this.linkStore = linkStore;
        this.codeSupplier = codeSupplier;
    }

    public String shorten(String url) {
        String code = codeSupplier.get();
        while (linkStore.find(code).isPresent()) {
            code = codeSupplier.get();
        }
        linkStore.save(code, url);
        return code;
    }
}
