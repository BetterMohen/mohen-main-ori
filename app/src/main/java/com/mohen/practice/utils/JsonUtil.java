package com.mohen.practice.utils;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mohen.practice.entity.OCRExam;
import com.mohen.practice.entity.WebUnit;
import com.mohen.practice.rich.RichObj;
import java.io.IOException;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class JsonUtil {
    public static String serializer(List<RichObj> richList) {
        try {
            return new ObjectMapper().writeValueAsString(richList);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String serializer(OCRExam mExam) {
        try {
            return new ObjectMapper().writeValueAsString(mExam);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String serializeJson(JSONObject object) {
        try {
            return new ObjectMapper().writeValueAsString(object);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String serializeWeb(WebUnit unit) {
        try {
            return new ObjectMapper().writeValueAsString(unit);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String transferJson(List<Object> list) {
        try {
            return new ObjectMapper().writeValueAsString(list);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static List<RichObj> deserialize(String jsonlist) {
        try {
            return (List) new ObjectMapper().readValue(jsonlist, List.class);
        } catch (JsonParseException e) {
            e.printStackTrace();
            return null;
        } catch (JsonMappingException e2) {
            e2.printStackTrace();
            return null;
        } catch (IOException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public static OCRExam deserializeOCRExam(String json) {
        try {
            return (OCRExam) new ObjectMapper().readValue(json, OCRExam.class);
        } catch (JsonParseException e) {
            e.printStackTrace();
            return null;
        } catch (JsonMappingException e2) {
            e2.printStackTrace();
            return null;
        } catch (IOException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public static String editJsonMessageConfig(Object mObject) {
        try {
            return new ObjectMapper().writeValueAsString(mObject);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return "";
        }
    }
}
