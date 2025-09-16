package testData;

import lombok.Builder;

@Builder
public record RegisterFormBuilder(
        String name,
        String email,
        String password
) {
}
