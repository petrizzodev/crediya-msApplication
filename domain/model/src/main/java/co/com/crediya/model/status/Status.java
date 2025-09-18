package co.com.crediya.model.status;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Status {
    private String name;
    private String description;

    public static Status pendingReview() {
        return Status.builder()
                .name("Pending review")
                .description("The loan request has been received and is awaiting review.")
                .build();
    }
}
