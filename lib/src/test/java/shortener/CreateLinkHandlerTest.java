package shortener;

import com.amazonaws.services.lambda.runtime.events.APIGatewayV2HTTPEvent;
import com.amazonaws.services.lambda.runtime.events.APIGatewayV2HTTPResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.ObjectMapper;

import static org.junit.jupiter.api.Assertions.*;

public class CreateLinkHandlerTest {
    private APIGatewayV2HTTPEvent event;
    private CreateLinkHandler createLinkHandler;

    @BeforeEach
    void init() {
        event = new APIGatewayV2HTTPEvent();
        createLinkHandler = new CreateLinkHandler();
    }

    @Test
    void returns400ForAnInvalidUrl() {
        event.setBody(
                """
                        {"url": "hello"}
                        """
        );
        APIGatewayV2HTTPResponse response = createLinkHandler.handleRequest(event, null);
        assertEquals(400, response.getStatusCode());
    }

    @Test
    void returns201ForAValidUrl() {
        event.setBody(
                """
                        {"url": "https://example.com"}
                        """
        );
        APIGatewayV2HTTPResponse response = createLinkHandler.handleRequest(event, null);
        assertEquals(201, response.getStatusCode());
    }

    @Test
    void returns400ForABodyThatIsNotJson() {
        event.setBody("not JSON");
        APIGatewayV2HTTPResponse response = createLinkHandler.handleRequest(event, null);
        assertEquals(400, response.getStatusCode());
    }

    @Test
    void returns400WhenTheUrlIsMissing() {
        event.setBody("{}");
        APIGatewayV2HTTPResponse response = createLinkHandler.handleRequest(event, null);
        assertEquals(400, response.getStatusCode());
    }

    @Test
    void returns400WhenThereIsNoBody() {
        APIGatewayV2HTTPResponse response = createLinkHandler.handleRequest(event, null);
        assertEquals(400, response.getStatusCode());
    }

    @Test
    void returnsTheShortCodeInTheBody() {
        event.setBody(
                """
                        {"url": "https://example.com"}
                        """
        );
        APIGatewayV2HTTPResponse response = createLinkHandler.handleRequest(event, null);
        assertNotNull(response.getBody());

        CreateLinkResponse linkResponse = new ObjectMapper().readValue(response.getBody(), CreateLinkResponse.class);
        assertEquals(7, linkResponse.code().length());
    }

}
