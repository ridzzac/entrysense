<?php
    $url = "http://localhost:8080/rfid_info?rfid_id=1017&pretty=true";

    $ch = curl_init($url);
    curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
    $response = curl_exec($ch);
    if(curl_errno($ch)){
        echo "Error: " . curl_error($ch);
    }
    else{
        echo "Response: " . $response;
    }

    curl_close($ch);
?>