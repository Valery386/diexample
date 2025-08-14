package guru.springframework.diexample.database;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("spanish")
public class SpanishDiDataStore implements DataStore {
    private final String user;
    private final String password;
    private final String url;

    public SpanishDiDataStore(@Value("${guru.sfg.user}") String user,
                              @Value("${guru.sfg.password}") String password,
                              @Value("${guru.sfg.url}")String url) {
        this.user = user;
        this.password = password;
        this.url = url;
    }

    public String queryDatabase() {
        return "hola mundo";
    }
}