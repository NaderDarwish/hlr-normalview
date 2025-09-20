package com.cybermak.hlrnormalview.controller;

import com.cybermak.hlrnormalview.dto.HlrRequest;
import com.cybermak.hlrnormalview.dto.HlrResponse;
import com.cybermak.hlrnormalview.service.HlrService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/hlr")
public class HlrController {

    @Autowired
    private HlrService hlrService;

    @PostMapping("/normal-view")
    public ResponseEntity<?> getNormalView(@Valid @RequestBody HlrRequest request,
                                           BindingResult bindingResult) {


        if (bindingResult.hasErrors()) {
            String errorMessage = bindingResult.getAllErrors()
                    .stream()
                    .map(ObjectError::getDefaultMessage)
                    .collect(Collectors.joining(", "));
            return ResponseEntity.badRequest().body(Map.of("error", errorMessage));
        }


        HlrResponse response = hlrService.getNormalView(request);


        return ResponseEntity.ok(response);
    }
}
