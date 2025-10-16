package com.b1g4.entrysense.service;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import org.json.JSONObject;

import com.b1g4.entrysense.database.DatabaseResult;
import com.b1g4.entrysense.database.RFIDInfoManager;
import com.b1g4.entrysense.database.Column;

public class RFIDInfoService {
    
    /**
     * Returns a JSON String.
     * @return
     */
    public static String getRFIDInformation(long rfid_id, boolean prettily) {
        DatabaseResult<Map<Column, Object>> dbr = RFIDInfoManager.getRFIDInfoByRFID_ID(rfid_id);
        return switch(dbr.getState()){
            case PRESENT_VALUE -> toJSONObjectString(dbr.getValue(), prettily);
            case EMPTY_VALUE -> "None found";
            case EXCEPTION -> "Error: " + dbr.getException();
        };
    }

    public static String getRFIDInformation(long rfid_id){
        return getRFIDInformation(rfid_id, false);
    }

    private static String toJSONObjectString(Map<Column, Object> map, boolean prettily){
        Map<String, Object> ret = new HashMap<>();
        for(Entry<Column, Object> entry : map.entrySet()){
            ret.put(entry.getKey().getFieldName(), entry.getValue());
        }
        return new JSONObject(ret).toString(prettily ? 4 : 0);
    }
}
