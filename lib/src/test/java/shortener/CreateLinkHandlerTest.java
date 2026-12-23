package shortener;

import com.amazonaws.services.lambda.runtime.events.APIGatewayV2HTTPEvent;
import com.amazonaws.services.lambda.runtime.events.APIGatewayV2HTTPResponse;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CreateLinkHandlerTest {

    @Test
    void returns400ForAnInvalidUrl() {
        APIGatewayV2HTTPEvent event = new APIGatewayV2HTTPEvent();
        event.setBody(
                """
                        {"url": "hello"}
                        """
        );
        CreateLinkHandler createLinkHandler = new CreateLinkHandler();
        APIGatewayV2HTTPResponse response = createLinkHandler.handleRequest(event, null);
        assertEquals(400, response.getStatusCode());
    }

}
