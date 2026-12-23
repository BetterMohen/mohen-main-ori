package com.mohen.edu.main.newbc;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class JsonUtil {
    public static String transferJson(List<Object> list) {
        try {
            return new ObjectMapper().writeValueAsString(list);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String transferIntegerJson(List<Integer> list) {
        try {
            return new ObjectMapper().writeValueAsString(list);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String transferStringJson(List<String> list) {
        try {
            return new ObjectMapper().writeValueAsString(list);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String serializer(SendBean sendBean) {
        try {
            return new ObjectMapper().writeValueAsString(sendBean);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return "";
        }
    }
}
