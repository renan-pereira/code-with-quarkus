package com.estudo.resource;

import com.estudo.model.ItemCardapio;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/itens-cardapio")
@Produces(MediaType.APPLICATION_JSON)
public class ItemCardapioResource {

    @GET
    public List<ItemCardapio> listarTodos() {
        return ItemCardapio.listAll();
    }

}
