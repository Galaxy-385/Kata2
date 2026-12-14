package software.ulpgc;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;

public class UrlEmployeeSource implements EmployeeSource {

    private final String url;

    public UrlEmployeeSource(String url) {
        this.url = url;
    }

    @Override
    public InputStream open() throws IOException {
        return URI.create(url).toURL().openStream();
    }
}