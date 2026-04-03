
package entity;

import enums.Status;
import enums.UserRole;
import lombok.*;

import java.io.Serializable;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(of = {"fullName", "email"})

public class User implements Serializable {

    private String id;

    private String fullName;
    private String email;
    private String password;

    private Status status;
    private UserRole role;

}
