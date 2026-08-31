package net.engineeringdigest.journalApp.dto;


//import lombok.Getter;
//import lombok.Setter;
//
//@Getter
//@Setter
public class UserRegisterResponseDto {

    private String username;
    private String message;

    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }

    public String getMessage() {
         return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
}
