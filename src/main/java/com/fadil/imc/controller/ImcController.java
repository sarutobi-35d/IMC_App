package com.fadil.imc.controller;

import com.fadil.imc.dto.ImcDTO;
import com.fadil.imc.service.ImcService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping(path = "imc", consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class ImcController {

    private final ImcService imcService;

    @PostMapping
    public @ResponseBody Map<String, String> calculateImc(@RequestBody ImcDTO imcDTO){

        return imcService.calculateImc(imcDTO);
    }

}
