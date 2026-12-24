package com.fadil.imc.service;

import com.fadil.imc.dto.ImcDTO;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ImcService {

    public Map<String, String> calculateImc(ImcDTO imcDTO){

        double imc = imcDTO.poids() / Math.pow(imcDTO.taille(), 2);
        imc = Math.round(imc * 100) / 100;

        String advise = this.analyseImc(imc);

        return Map.of("imc", String.valueOf(imc), "avis", advise);
    }

    private String analyseImc(double imc) {

        if (imc < 16.5) return "ÉLEVÉ";
        if (imc >= 16.5 && imc < 18.5) return "ACCRU";
        if (imc >= 18.5 && imc < 25) return "NORMAL";
        if (imc >= 25 && imc < 30) return "SURPOIDS";
        if (imc >= 35 && imc < 40) return "TRÈS ELEVÉ";
        if (imc >= 40) return "OBÈSE";

        return "RAS";
    }

}
