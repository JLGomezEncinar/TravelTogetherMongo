package com.sanalberto.svp.traveltogethermongo.services;


import com.sanalberto.svp.traveltogethermongo.dto.LoginDTO;
import com.sanalberto.svp.traveltogethermongo.entities.Usuario;
import com.sanalberto.svp.traveltogethermongo.repositories.LoginRepo;

public class LoginServices {
    private LoginRepo loginRepo = new LoginRepo();

    public Usuario login(LoginDTO loginDTO) {
        // Devolvemos el usuario si existe
        Usuario usuario = loginRepo.findAdmin(loginDTO);



        return usuario; // Fallo de autenticación
    }
}
