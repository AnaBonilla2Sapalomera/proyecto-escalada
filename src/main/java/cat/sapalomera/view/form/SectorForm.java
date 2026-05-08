package cat.sapalomera.view.form;

import cat.sapalomera.model.entity.School;
import cat.sapalomera.model.entity.Sector;
import cat.sapalomera.model.enums.Popularity;
import cat.sapalomera.model.enums.TerrainType;
import cat.sapalomera.util.FormUtils;

import java.util.List;

public class SectorForm {
    private final FormUtils formUtils;

    public SectorForm(FormUtils formUtils) {
        this.formUtils = formUtils;
    }

    public Sector show(School school) {
        var name = formUtils.askStringRequired("Nombre del sector: ");

        var latitude = formUtils.askDouble("Latitud del sector: ");
        var longitude = formUtils.askDouble("Longitud del sector: ");

        var accessInstructions = formUtils.askStringRequired("Instrucciones de acceso: ");

        var rankPopularity = List.of(Popularity.HIGH, Popularity.MEDIUM, Popularity.LOW);
        var popularity = formUtils.askListOptions("Popularidad: ", rankPopularity);

        var terrainTypes = List.of(TerrainType.ROCK, TerrainType.ICE);
        var terrainType = formUtils.askListOptions("Tipo de terreno: ", terrainTypes);

        return new Sector(0, name, latitude, longitude, accessInstructions, popularity, terrainType, school.getId());
    }
}
