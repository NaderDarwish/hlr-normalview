package com.cybermak.hlrnormalview.service;

import com.cybermak.hlrnormalview.dto.HlrRequest;
import com.cybermak.hlrnormalview.dto.HlrResponse;
import org.springframework.stereotype.Service;

@Service
public class HlrService {

    public HlrResponse getNormalView(HlrRequest request) {

        return new HlrResponse(
                request.getMsisdn(),
                "123456789012345",
                "ACTIVE"
        );
    }
}
