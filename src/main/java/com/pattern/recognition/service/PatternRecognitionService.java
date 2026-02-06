package com.pattern.recognition.service;

import com.pattern.recognition.dto.PointDTO;
import com.pattern.recognition.model.AngularCoefficient;
import com.pattern.recognition.model.Point;
import com.pattern.recognition.repository.PatternRecognitionRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PatternRecognitionService {

    private final PatternRecognitionRepository patternRecognitionRepository;

    public PatternRecognitionService(PatternRecognitionRepository patternRecognitionRepository) {
        this.patternRecognitionRepository = patternRecognitionRepository;
    }

    @Transactional
    public void addPoint(PointDTO pointDTO) {
        // fatto in modo che a db le coordinate x e y sono univoci
        if (!patternRecognitionRepository.existsByXAndY(pointDTO.getX(), pointDTO.getY())) {
            patternRecognitionRepository.save(Point.fromDTO(pointDTO));
        }
    }

    public List<PointDTO> getAllPoints() {
        return patternRecognitionRepository.findAll().stream()
                .map(Point::toDTO)
                .toList();
    }

    @Transactional
    public void removeAllPoints() {
        patternRecognitionRepository.deleteAll();
    }

    public Set<Set<PointDTO>> getLines(int n) {
        List<PointDTO> points = getAllPoints();
        Set<Set<PointDTO>> results = new HashSet<>();

        // per ogni punto sul piano calcolo il coeff. angolare con tutti gli altri punti
        // così trovo le coppie con gli stessi coeff. e che quindi appartengono alla stessa retta
        // e per ogni punto avrò una mappa con chiave il coeff. angulare e come valore una lista dei punti nella stessa retta
        // del punto di partenza
        // per mantenere la precisione, il coeff. angulare è stato rappresentato con una classe con attributi dx e dy
        // anziché usare dy/dx
        for (int i = 0; i < points.size(); i++) {
            PointDTO startingPoint = points.get(i);
            // mappa coeff. angulare e lista punti nella stessa retta del punto di partenza
            Map<AngularCoefficient, List<PointDTO>> acMap = new HashMap<>();

            for (int j = 0; j < points.size(); j++) {
                // evito calcolo coeff. del punto che sto trattando con se stesso
                if (i == j)
                    continue;

                PointDTO otherPoint = points.get(j);

                AngularCoefficient angCoeff = new AngularCoefficient(
                        otherPoint.getX() - startingPoint.getX(),
                        otherPoint.getY() - startingPoint.getY()
                );

                if (!acMap.containsKey(angCoeff)) {
                    acMap.put(angCoeff, new ArrayList<>());
                }

                acMap.get(angCoeff).add(otherPoint);
            }

            // arrivato qui avrò nella mappa elementi con stessi coeff angulari uguali rispetto al punto di partenza
            // e mi basterà aggiungere il punto di partenza per avere tutti i punti nella stessa retta
            // uso un TreeSet così saranno ordinati e quando li aggiungerò in results non si potranno avere duplicati
            // essendo un Set e verrà fatto in automatico check se ho già la lista nel Set
            acMap.values().forEach(pointsList -> {
                if (pointsList.size() >= n - 1) {
                    Set<PointDTO> line = new TreeSet<>();
                    line.add(startingPoint);
                    line.addAll(pointsList);
                    results.add(line);
                }
            });

        }

        return results;
    }
}