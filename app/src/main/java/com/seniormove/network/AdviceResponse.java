package com.seniormove.network;

import com.google.gson.annotations.SerializedName;
public class AdviceResponse {

    @SerializedName("slip")
    public Slip slip;

    public static class Slip {
        @SerializedName("id")
        public int id;

        @SerializedName("advice")
        public String advice;
    }
}
