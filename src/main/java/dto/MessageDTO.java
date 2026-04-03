
package dto;

import java.time.LocalDate;
import java.time.LocalTime;

public record MessageDTO( String id, String fromId, String toId, String sms, LocalDate date, LocalTime time) {
}
