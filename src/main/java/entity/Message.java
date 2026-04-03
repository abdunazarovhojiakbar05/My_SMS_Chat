
package entity;

import lombok.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(of = {"sms", "localTime"})

public class Message implements Serializable {

    private String id;

    private String fromUserId;
    private String toUserId;

    private String sms;

    private LocalDate localDate;
    private LocalTime localTime;

    public Message(String fromUserId, String toUserId, String sms) {
        this.id = UUID.randomUUID().toString();
        this.fromUserId = fromUserId;
        this.toUserId = toUserId;
        this.sms = sms;
        this.localDate = LocalDate.now();
        this.localTime = LocalTime.now();
    }




}
