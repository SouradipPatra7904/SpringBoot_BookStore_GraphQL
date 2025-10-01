package souradippatra.SpringBoot_BookStore_GraphQL.exception;

import graphql.GraphQLError;
import graphql.GraphqlErrorBuilder;
import graphql.kickstart.spring.error.ErrorContext;
import graphql.kickstart.spring.error.ThrowableGraphQLError;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GlobalExceptionHandler {

    public GraphQLError handle(ResourceNotFoundException ex, ErrorContext context) {
        return GraphqlErrorBuilder.newError()
                .message(ex.getMessage())
                .path(context.getPath())
                .location(context.getLocations().get(0))
                .build();
    }

    public GraphQLError handle(Throwable t) {
        return new ThrowableGraphQLError(t);
    }
}
