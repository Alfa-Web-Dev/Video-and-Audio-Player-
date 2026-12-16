package com.tiktok.appevents.base;

import com.tiktok.util.JSON;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class TTBaseEvent {
    public String eventId;
    public String eventName;
    public JSONObject properties;

    public static class Builder {
        public String eventId;
        public String eventName;
        public JSONObject properties;

        public Builder(String r3) {
            this.properties = JSON.build();
            this.eventName = r3;
        }

        private void safeAddProperty(String r3, Object r4) {
            JSON.putObject(this.properties, r3, r4);     // Catch: Throwable -> L4
            return;
        }

        public Builder addProperty(String r3, Object r4) {
            safeAddProperty(r3, r4);
            return this;
        }

        public TTBaseEvent build() {
            return new TTBaseEvent(this.eventName, this.properties, this.eventId);
        }

        public Builder addProperty(String r3, String r4) {
            safeAddProperty(r3, r4);
            return this;
        }

        public Builder addProperty(String r3, boolean r4) {
            safeAddProperty(r3, Boolean.valueOf(r4));
            return this;
        }

        public Builder(String r3, String r4) {
            this.properties = JSON.build();
            this.eventName = r3;
            this.eventId = r4;
        }

        public Builder addProperty(String r3, double r4) {
            safeAddProperty(r3, Double.valueOf(r4));
            return this;
        }

        public Builder addProperty(String r3, int r4) {
            safeAddProperty(r3, Integer.valueOf(r4));
            return this;
        }

        public Builder addProperty(String r3, long r4) {
            safeAddProperty(r3, Long.valueOf(r4));
            return this;
        }
    }

    public TTBaseEvent(String r3, JSONObject r4, String r5) {
        this.eventName = r3;
        this.properties = r4;
        this.eventId = r5;
    }

    public static Builder newBuilder(String r3) {
        return new Builder(r3);
    }

    public static Builder newBuilder(String r3, String r4) {
        return new Builder(r3, r4);
    }
}
