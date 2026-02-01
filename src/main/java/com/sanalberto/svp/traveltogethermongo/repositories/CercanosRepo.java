package com.sanalberto.svp.traveltogethermongo.repositories;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.sanalberto.svp.traveltogethermongo.database.Connection;
import com.sanalberto.svp.traveltogethermongo.dto.CercanosDTO;
import com.sanalberto.svp.traveltogethermongo.entities.Destino;
import com.sanalberto.svp.traveltogethermongo.entities.Usuario;
import com.sanalberto.svp.traveltogethermongo.entities.Viaje;
import org.bson.Document;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CercanosRepo {
    private final MongoCollection<Destino> collection;

    public CercanosRepo() {
        MongoDatabase db = Connection.getDatabase();
        // Obtenemos la colección indicando la clase Usuario.class
            this.collection =db.getCollection("Destino", Destino.class);
    }

    public List<Destino> getViajes(CercanosDTO cercanosDTO) {
        List<Destino> viajes;
        Document query = new Document("ubicacion", new Document("$near",
                new Document("$geometry", new Document("type", "Point")
                        .append("coordinates", Arrays.asList(cercanosDTO.getLongitude(), cercanosDTO.getLatitude())))
                        .append("$maxDistance", cercanosDTO.getRadio())
        ));
        viajes = collection.find(query).into(new ArrayList<>());
        return viajes;

    }
}
