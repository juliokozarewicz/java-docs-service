package documentation.documentation;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class DocumentationJson {

    // Env
    // -------------------------------------------------------------------------
    @Value("${APPLICATION_TITLE}")
    private String applicationTitle;

    @Value("${PUBLIC_DOMAIN}")
    private String publicDomain;

    @Value("${HELLOWORLD_BASE_URL}")
    private String helloworldBaseURL;
    // -------------------------------------------------------------------------

    private static final ObjectMapper mapper = new ObjectMapper();

    private String descriptionText() {
        return """
            *** Application Description***

            ## Base URL

            ```
            https://PUBLIC_DOMAIN_REPLACE
            ```

            ## Localization (Translation)

            Any response containing the "message" field in the body will have 
            its message translated server-side, based on the language specified 
            in the request header, for the supported languages.

            ## Common responses from services

            **Authentication Error (401):**
            If the user is not authenticated (e.g., missing or invalid token), the response will be:

            ```json
            {
                "status": 401,
                "statusMessage": "error",
                "message": "Invalid credentials."
            }
            ```

            **Form field validation error (422):**
            If there are validation errors in the form fields, the response will include the fields and their respective error messages:

            ```json
            {
                "statusCode": 422,
                "statusMessage": "error",
                "fieldErrors": [
                    { "field": "field name", "message": "This field is required." },
                    { "field": "field name", "message": "This field is required." }
                ]
            }
            ```

            **Bad request (400):**
            If the request is malformed or invalid, the response will be:

            ```json
            {
                "statusCode": 400,
                "statusMessage": "error",
                "message": "The request has an error, check."
            }
            ```

            ## API Gateway Errors (No translation support)

            **Service Unavailable (503):**
            The service is temporarily unavailable, often due to maintenance or overload.

            ```json
            {
                "statusCode": 503,
                "statusMessage": "error",
                "detail": "Service Unavailable (API Gateway)"
            }
            ```

            **Rate limit exceeded (429):**
            If the user exceeds the allowed number of requests, the response will be:

            ```json
            {
                "statusCode": 429,
                "statusMessage": "error",
                "detail": "Access blocked by rate limiter (API Gateway)"
            }
            ```

            **Internal server error (500):**
            If there's an unexpected condition preventing the server from fulfilling the request:

            ```json
            {
                "statusCode": 500,
                "statusMessage": "error",
                "detail": "Server error (API Gateway)"
            }
            ```
            """;
    }

    public String documentationText() {

        String safeDescription = mapper.valueToTree(descriptionText()).toString();

        String docs = new StringBuilder()

            .append(
                """
                {
                "openapi":"3.0.0",
                "info": {
                    "title": "TITLE_REPLACE",
                    "version": "1.0",
                    "description":
                """
            )

            .append(safeDescription)

            .append(
                """
                },
                "components":{
                    "securitySchemes":{
                        "BearerAuth":{
                            "type":"http",
                            "scheme":"bearer",
                            "bearerFormat":"JWT"
                        }
                    }
                },
                "paths":{
                """
            )

            .append(
                """
                # HELLOWORLD
                # ==============================================================
                "/HELLOWORLD_BASE_URL_REPLACE":{
                    "get":{
                        "summary":"Get hello world message",
                        "description":"Retrieves a hello world message. You can optionally provide a custom message via query parameter.",
                        "tags":[
                            "HELLO WORLD"
                        ],
                        "parameters":[
                            {
                                "name":"message",
                                "in":"query",
                                "required":false,
                                "description":"Custom message to be returned. Defaults to 'Hello World!' if not provided.",
                                "schema":{
                                    "type":"string",
                                    "example":"Hello from the API!"
                                }
                            }
                        ],
                        "responses":{
                            "200":{
                                "description":"Successful response with hello world message.",
                                "content":{
                                    "application/json":{
                                        "schema":{
                                            "type":"object",
                                            "properties":{
                                                "statusCode":{
                                                    "type":"integer",
                                                    "example":200
                                                },
                                                "statusMessage":{
                                                    "type":"string",
                                                    "example":"success"
                                                },
                                                "message":{
                                                    "type":"string",
                                                    "example":"Data received successfully. (Hello World!)"
                                                },
                                                "links":{
                                                    "type":"object",
                                                    "properties":{
                                                        "self":{
                                                            "type":"string",
                                                            "example":"/HELLOWORLD_BASE_URL_REPLACE"
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                },
                """
            )

            .append(
                """
                }}
                # ==============================================================
                """
            ).toString();

        // Replace strings
        // ---------------------------------------------------------------------
        return docs
            .replace("TITLE_REPLACE", applicationTitle.toUpperCase())
            .replace("PUBLIC_DOMAIN_REPLACE", publicDomain.split(",")[0].trim())
            .replace("HELLOWORLD_BASE_URL_REPLACE", helloworldBaseURL);
        // ---------------------------------------------------------------------

    }

}