package shortener;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.amazonaws.services.lambda.runtime.events.APIGatewayV2HTTPEvent;
import com.amazonaws.services.lambda.runtime.events.APIGatewayV2HTTPResponse;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

public class CreateLinkHandler implements RequestHandler<APIGatewayV2HTTPEvent, APIGatewayV2HTTPResponse> {

    private final UrlValidator urlValidator = new UrlValidator();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public APIGatewayV2HTTPResponse handleRequest(APIGatewayV2HTTPEvent input, Context context) {
        APIGatewayV2HTTPResponse response = new APIGatewayV2HTTPResponse();
        if (input.getBody() == null) {
            response.setStatusCode(400);
            return response;
        }
        CreateLinkRequest linkRequest;

        try {
            linkRequest = objectMapper.readValue(input.getBody(), CreateLinkRequest.class);
        } catch (JacksonException e) {
            response.setStatusCode(400);
            return response;
        }

        String url = linkRequest.url();
        if (!urlValidator.isValid(url)) {
            response.setStatusCode(400);
            return response;
        }
        response.setStatusCode(201);
        return response;
    }
}
