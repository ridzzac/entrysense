package com.b1g4.entrysense.api;

import java.util.Map;
import java.util.Objects;

import com.b1g4.entrysense.database.Column;
import com.b1g4.entrysense.service.RFIDInfoService;

import fi.iki.elonen.NanoHTTPD;

public class EntrySenseAPI extends NanoHTTPD {

    private static final String PLAIN_TEXT = "text/plain";
    
    public EntrySenseAPI() throws Exception {
        super(8080);
        start(SOCKET_READ_TIMEOUT, false);
        System.out.println("EntrySense API running at http://localhost:8080/");
    }

    @Override
    public Response serve(IHTTPSession session) {
        String uri = session.getUri();
        Method method = session.getMethod();

        if("/hello".equals(uri) && method == Method.GET){
            return newFixedLengthResponse(Response.Status.OK, PLAIN_TEXT, "Hello from EntrySenseAPI");
        }

        if("/rfid_info".equals(uri) && method == Method.GET) {
            Map<String, String> params = session.getParms();
            String rfid_id = params.get(Column.RFID_ID.getFieldName());
            if(rfid_id == null){
                return newFixedLengthResponse("Missing ?rfid_id parameter");
            }
            boolean pretty = Objects.equals("true", params.get("pretty"));
            return newFixedLengthResponse(RFIDInfoService.getRFIDInformation(Long.parseLong(rfid_id), pretty));
        }

        return newFixedLengthResponse(Response.Status.NOT_FOUND, PLAIN_TEXT, "Not Found");
    }

    
}
