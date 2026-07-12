package ioc.session09.departmentmanagementproject.common.response;

import lombok.*;
import java.time.LocalDateTime;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponse<T> {
    private T error;
    private String path;
    private LocalDateTime createdAt;
}