package testData;

import lombok.Builder;

@Builder
public record AuthFormBuilder(
        String email,
        String password
) {
}
