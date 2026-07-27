package com.smartcity.explorer.initializer;

import com.smartcity.explorer.entity.Place;
import com.smartcity.explorer.repository.PlaceRepository;
import com.smartcity.explorer.service.PlaceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.PrecisionModel;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final PlaceRepository placeRepository;
    private final PlaceService placeService;

    @Override
    public void run(String... args) {
        if (placeRepository.count() == 0) {
            log.info("Seeding initial 15 places into PostGIS & Elasticsearch...");
            GeometryFactory geometryFactory = new GeometryFactory(new PrecisionModel(), 4326);

            // Istanbul
            Point sisliEtfal = createPoint(geometryFactory, 41.0558, 28.9880);
            Point besiktasCafe = createPoint(geometryFactory, 41.0425, 29.0076);
            Point kadikoyMetro = createPoint(geometryFactory, 40.9900, 29.0225);
            Point modaPark = createPoint(geometryFactory, 40.9785, 29.0232);
            Point camlicaPark = createPoint(geometryFactory, 41.0261, 29.0683);
            Point bakirkoyHastane = createPoint(geometryFactory, 40.9855, 28.8710);
            Point yenikapiMetro = createPoint(geometryFactory, 41.0050, 28.9515);
            Point emirganPark = createPoint(geometryFactory, 41.1085, 29.0532);
            Point karakoyCafe = createPoint(geometryFactory, 41.0235, 28.9760);
            Point taksimHastane = createPoint(geometryFactory, 41.0335, 28.9845);

            // Ankara
            Point ankaraSehirHastane = createPoint(geometryFactory, 39.9070, 32.7665);
            Point kizilayMetro = createPoint(geometryFactory, 39.9208, 32.8541);
            Point segmenlerPark = createPoint(geometryFactory, 39.8942, 32.8610);
            Point tunaliCafe = createPoint(geometryFactory, 39.9078, 32.8615);
            Point hacettepeHastane = createPoint(geometryFactory, 39.9315, 32.8645);

            List<Place> places = List.of(
                    // Istanbul Places
                    Place.builder().name("Şişli Etfal Eğitim ve Araştırma Hastanesi").category("Hastane").location(sisliEtfal).build(),
                    Place.builder().name("Beşiktaş Kahve Dünyası").category("Kafe").location(besiktasCafe).build(),
                    Place.builder().name("Kadıköy Metro İstasyonu").category("Metro Durağı").location(kadikoyMetro).build(),
                    Place.builder().name("Moda Sahil Parkı").category("Park").location(modaPark).build(),
                    Place.builder().name("Çamlıca Tepesi Parkı").category("Park").location(camlicaPark).build(),
                    Place.builder().name("Bakırköy Dr. Sadi Konuk Devlet Hastanesi").category("Hastane").location(bakirkoyHastane).build(),
                    Place.builder().name("Yenikapı Metro İstasyonu").category("Metro Durağı").location(yenikapiMetro).build(),
                    Place.builder().name("Emirgan Korusu Parkı").category("Park").location(emirganPark).build(),
                    Place.builder().name("Karaköy Güllüoğlu Kafe").category("Kafe").location(karakoyCafe).build(),
                    Place.builder().name("Taksim Eğitim ve Araştırma Hastanesi").category("Hastane").location(taksimHastane).build(),

                    // Ankara Places
                    Place.builder().name("Ankara Şehir Hastanesi").category("Hastane").location(ankaraSehirHastane).build(),
                    Place.builder().name("Kızılay Metro İstasyonu").category("Metro Durağı").location(kizilayMetro).build(),
                    Place.builder().name("Seğmenler Parkı").category("Park").location(segmenlerPark).build(),
                    Place.builder().name("Tunalı Hilmi Arabica Kafe").category("Kafe").location(tunaliCafe).build(),
                    Place.builder().name("Hacettepe Üniversitesi Hastanesi").category("Hastane").location(hacettepeHastane).build()
            );

            placeService.saveAllPlaces(places);
            log.info("Successfully seeded and indexed {} places.", places.size());
        } else {
            log.info("Database already contains places, skipping seed initialization.");
        }
    }

    private Point createPoint(GeometryFactory factory, double latitude, double longitude) {
        Point point = factory.createPoint(new Coordinate(longitude, latitude));
        point.setSRID(4326);
        return point;
    }
}
