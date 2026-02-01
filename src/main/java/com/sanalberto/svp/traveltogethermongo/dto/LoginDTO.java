package com.sanalberto.svp.traveltogethermongo.dto;

public class LoginDTO {
    private String correo;
    private String pass;

    public LoginDTO() {
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getPassword() {
        return pass;
    }

    public void setPassword(String password) {
        this.pass = password;
    }
}
