package com.sanalberto.svp.traveltogethermongo.services;

import com.sanalberto.svp.traveltogethermongo.dto.CercanosDTO;
import com.sanalberto.svp.traveltogethermongo.dto.DestinoDTO;
import com.sanalberto.svp.traveltogethermongo.dto.ViajeDTO;
import com.sanalberto.svp.traveltogethermongo.entities.Destino;
import com.sanalberto.svp.traveltogethermongo.entities.Viaje;
import com.sanalberto.svp.traveltogethermongo.repositories.CercanosRepo;
import com.sanalberto.svp.traveltogethermongo.repositories.ViajesRepo;

import java.util.ArrayList;
import java.util.List;

public class CercanosServices {

    private CercanosRepo cercanosRepo = new CercanosRepo();

    public ArrayList<DestinoDTO> getCercanos(CercanosDTO cercanosDTO) {
        ArrayList<DestinoDTO> viajes = new ArrayList<>();

        DestinoDTO viajeDTO;
        List<Destino> viajesDAO = cercanosRepo.getViajes(cercanosDTO);
        for (Destino viaje : viajesDAO) {
            viajeDTO = new DestinoDTO();
            viajeDTO.setNombre(viaje.getNombre());
            viajeDTO.setDescripcion(viaje.getDescripcion());
            viajeDTO.setAlias_destino(viaje.getAliasDestino());
            viajeDTO.setDificultad(viaje.getDificultad());

            viajes.add(viajeDTO);
        }
        return viajes;
    }


}

