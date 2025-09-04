package com.idflab.utils;

import config.ConfigurationManager;
import org.json.JSONObject;

public class JsonUtils {

    public static String getUserDataJson() {
        JSONObject userData = new JSONObject();
        userData.put("userName", ConfigurationManager.config().username());
        userData.put("password", ConfigurationManager.config().password());
        return userData.toString();
    }

}
