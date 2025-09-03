package com.IDFLab.api;

import config.ConfigurationManager;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.List;
import static io.restassured.RestAssured.given;

public class ApiUtils {

    private final static Logger logger = LogManager.getLogger();

    private static String PREFIX = "/BookStore/v1/Books";

    public static List<String> getBooksTitles() {
        List<String> titles;
        RequestSpecification spec = given().baseUri(ConfigurationManager.config().apiUrl() + PREFIX);
        Response response = spec.get();
        JsonPath jsonPath = new JsonPath(response.asString());
        titles = jsonPath.getList("books.title");
        logger.info("Getting books titles from api : {}", titles);
        return titles;
    }

}
