package com.sanalberto.svp.traveltogethermongo.repositories;


import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

import com.sanalberto.svp.traveltogethermongo.database.Connection;
import com.sanalberto.svp.traveltogethermongo.dto.LoginDTO;
import com.sanalberto.svp.traveltogethermongo.entities.Usuario;
import org.bson.Document;



public class LoginRepo {

        private final MongoCollection<Usuario> collection;

    public LoginRepo() {
            MongoDatabase db = Connection.getDatabase();
            // Obtenemos la colección indicando la clase Usuario.class
            this.collection = db.getCollection("Usuario", Usuario.class);
        }
    public Usuario findAdmin(LoginDTO loginDTO) {
        Usuario usuario = null;
        usuario = collection.find(new Document("correo", loginDTO.getCorreo()).append("pass",loginDTO.getPassword())).first();
        return usuario;
    }
}
