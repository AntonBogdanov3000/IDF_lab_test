package com.idflab.api;

import com.idflab.utils.JsonUtils;
import config.ConfigurationManager;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.List;
import static io.restassured.RestAssured.given;

public class ApiUtils {

    private final static Logger logger = LogManager.getLogger();
    private static String BOOKS_ENDPOINT = "/BookStore/v1/Books";
    private static String USER_ENDPOINT = "/Account/v1/User";

    public static List<String> apiGetBooksTitles() {
        List<String> titles;
        Response response = given()
                .baseUri(ConfigurationManager.config().apiUrl() + BOOKS_ENDPOINT)
                .get();
        JsonPath jsonPath = new JsonPath(response.asString());
        titles = jsonPath.getList("books.title");
        logger.info("Getting books titles from api : {}", titles);
        return titles;
    }

    public static void apiUserCreate () {
        Response response = given()
                .contentType(ContentType.JSON)
                .baseUri(ConfigurationManager.config().apiUrl() + USER_ENDPOINT)
                .body(JsonUtils.getUserDataJson())
                .post();
        if(response.statusCode() == 201) {
            logger.info("New user created");
        } else if(response.statusCode() == 406) {
            logger.info("User already exists");
        }
    }

}
