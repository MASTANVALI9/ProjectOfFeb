package projectfeb1.Config.exception;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ErrorResponse {
 private LocalDateTime timeStamp;
 private int status;
 private String message;
 private String path;

}

