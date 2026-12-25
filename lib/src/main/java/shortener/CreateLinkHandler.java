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
    private final LinkStore linkStore = new LinkStore();
    private final CodeGenerator codeGenerator = new CodeGenerator();
    private final LinkShortener linkShortener = new LinkShortener(linkStore, () -> codeGenerator.generate());

    @Override
    public APIGatewayV2HTTPResponse handleRequest(APIGatewayV2HTTPEvent input, Context context) {

        if (input.getBody() == null) {
            return badRequest();
        }

        CreateLinkRequest linkRequest;
        try {
            linkRequest = objectMapper.readValue(input.getBody(), CreateLinkRequest.class);
        } catch (JacksonException e) {
            return badRequest();
        }

        String url = linkRequest.url();
        if (!urlValidator.isValid(url)) {
            return badRequest();
        }

        String code = linkShortener.shorten(url);
        CreateLinkResponse linkResponse = new CreateLinkResponse(code);
        String responseBody = objectMapper.writeValueAsString(linkResponse);
        APIGatewayV2HTTPResponse response = new APIGatewayV2HTTPResponse();
        response.setBody(responseBody);
        response.setStatusCode(201);
        return response;
    }

    private APIGatewayV2HTTPResponse badRequest() {
        APIGatewayV2HTTPResponse response = new APIGatewayV2HTTPResponse();
        response.setStatusCode(400);
        return response;
    }
}
