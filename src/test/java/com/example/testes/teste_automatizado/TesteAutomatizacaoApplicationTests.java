package com.example.testes.teste_automatizado;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.Environment;
import org.springframework.test.context.ActiveProfiles;

import javax.sql.DataSource;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("local")
class TesteAutomatizacaoApplicationTests {

    @Autowired
    private Environment environment;

    @Autowired
    private DataSource dataSource;

    @Test
    void localProfileLoadsConfiguredH2AndConsole() throws SQLException, IOException, InterruptedException {
        assertEquals("jdbc:h2:mem:testdb", environment.getProperty("spring.datasource.url"));
        assertEquals("true", environment.getProperty("spring.h2.console.enabled"));
        assertEquals("/h2-console", environment.getProperty("spring.h2.console.path"));

        try (var connection = dataSource.getConnection()) {
            assertEquals("jdbc:h2:mem:testdb", connection.getMetaData().getURL());
        }

        int port = environment.getRequiredProperty("local.server.port", Integer.class);
        HttpClient client = HttpClient.newBuilder()
                .followRedirects(HttpClient.Redirect.NORMAL)
                .build();
        HttpRequest request = HttpRequest.newBuilder(
                URI.create("http://localhost:" + port + "/h2-console")).GET().build();

        assertEquals(200, client.send(request, HttpResponse.BodyHandlers.discarding()).statusCode());
    }
    @Test
    void main ()  {

        TesteAutomatizacaoApplication.main(new String[] {});
    }


}
