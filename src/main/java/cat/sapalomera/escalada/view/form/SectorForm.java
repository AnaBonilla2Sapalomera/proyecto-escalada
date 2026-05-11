package cat.sapalomera.escalada.view.form;

import cat.sapalomera.escalada.model.entity.Sector;
import cat.sapalomera.escalada.model.enums.Popularity;
import cat.sapalomera.escalada.model.enums.TerrainType;
import cat.sapalomera.escalada.util.FormUtils;

import java.util.List;

public class SectorForm {
    private final FormUtils formUtils;

    public SectorForm(FormUtils formUtils) {
        this.formUtils = formUtils;
    }

    public Sector create(long schoolId) {
        var name = formUtils.askStringRequired("Nombre del sector: ");

        var latitude = formUtils.askDouble("Latitud del sector: ");
        var longitude = formUtils.askDouble("Longitud del sector: ");

        var accessInstructions = formUtils.askStringRequired("Instrucciones de acceso: ");

        var rankPopularity = List.of(Popularity.HIGH, Popularity.MEDIUM, Popularity.LOW);
        var popularity = formUtils.askListOptions("Popularidad: ", rankPopularity);

        var terrainTypes = List.of(TerrainType.ROCK, TerrainType.ICE);
        var terrainType = formUtils.askListOptions("Tipo de terreno: ", terrainTypes);

        return new Sector(0, name, latitude, longitude, accessInstructions, popularity, terrainType, schoolId);
    }

    // permite editar el nombre, instrucciones de acceso y popularidad
    public Sector modify(long schoolId, Sector sector) {
        var name = formUtils.askStringOrDefault("Nombre del sector: ", sector.getName());

        var accessInstructions = formUtils.askStringOrDefault("Instrucciones de acceso: ",
                sector.getAccessInstructions());

        var rankPopularity = List.of(Popularity.HIGH, Popularity.MEDIUM, Popularity.LOW);
        var popularity = formUtils.askListOptions("Popularidad: " + sector.getPopularity(), rankPopularity);

        return new Sector(sector.getId(), name, sector.getLatitude(), sector.getLongitude(), accessInstructions,
                popularity, sector.getTerrainType(), schoolId);
    }
}
