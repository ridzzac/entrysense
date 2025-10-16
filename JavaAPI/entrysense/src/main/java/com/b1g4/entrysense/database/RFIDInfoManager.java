package com.b1g4.entrysense.database;

import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * @author Riddell Isaac C. Soriano
 */
public class RFIDInfoManager {
    
    public static DatabaseResult<Boolean> isExistingRFID_ID(long rfid_id){
        try {
            Statement statement = RFIDDatabasePool.getConnection().createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM rfid_info WHERE rfid_id = " + rfid_id);
            return DatabaseResult.of(resultSet.next());
        }
        catch (SQLException exception){
            return DatabaseResult.exception(exception);
        }
    }

    /**
     * Returns the full record of an RFID Info.
     * The fields are:
     * <ul>
     *  <li>rfid_id</li>
     *  <li>created_at</li>
     *  <li>issued_at</li>
     *  <li>valid_from</li>
     *  <li>valid_to</li>
     *  <li>is_enabled</li>
     *  <li>updated_at</li>
     * </ul>
     * <hr>
     * @param rfid_id
     * @return {@code DatabaseResult<Map<Field, Object>>} if present, an {@code empty DatabaseResult} if not found.
     */
    public static DatabaseResult<Map<Column, Object>> getRFIDInfoByRFID_ID(long rfid_id){
        try {
            Statement statement = RFIDDatabasePool.getConnection().createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM rfid_info WHERE rfid_id = " + rfid_id);
            if(resultSet.next()){
                Map<Column, Object> rfidInfo = new HashMap<>();
                rfidInfo.put(Column.RFID_ID, resultSet.getString(Column.RFID_ID.getFieldName()));
                rfidInfo.put(Column.IS_ENABLED, resultSet.getInt(Column.IS_ENABLED.getFieldName()));
                rfidInfo.put(Column.CREATED_AT, getDateTime(resultSet, Column.CREATED_AT));
                rfidInfo.put(Column.ISSUED_AT, getDateTime(resultSet, Column.ISSUED_AT));
                rfidInfo.put(Column.VALID_FROM, getDateTime(resultSet, Column.VALID_FROM));
                rfidInfo.put(Column.VALID_TO, getDateTime(resultSet, Column.VALID_TO));
                rfidInfo.put(Column.UPDATED_AT, getDateTime(resultSet, Column.UPDATED_AT));
                return DatabaseResult.of(rfidInfo);
            }
            return DatabaseResult.empty();
        }
        catch (SQLException exception){
            return DatabaseResult.exception(exception);
        }
    }

    private static LocalDateTime getDateTime(ResultSet resultSet, Column field) throws SQLException {
        LocalDateTime ret = resultSet.getObject(field.getFieldName(), LocalDateTime.class);
        return ret;
    }
}
