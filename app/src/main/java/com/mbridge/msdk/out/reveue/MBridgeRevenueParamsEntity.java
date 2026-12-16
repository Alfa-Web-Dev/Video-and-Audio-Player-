package com.mbridge.msdk.out.reveue;

import com.mbridge.msdk.foundation.tools.v0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.URLEncoder;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class MBridgeRevenueParamsEntity {
    public static final String ATTRIBUTION_PLATFORM_ADBRIX = "Adbrix";
    public static final String ATTRIBUTION_PLATFORM_ADJUST = "Adjust";
    public static final String ATTRIBUTION_PLATFORM_AIRVRIDGE = "Airbridge";
    public static final String ATTRIBUTION_PLATFORM_APPSFLYER = "AppsFlyer";
    public static final String ATTRIBUTION_PLATFORM_APP_METRICA = "AppMetrica";
    public static final String ATTRIBUTION_PLATFORM_APSALAR = "Apsalar";
    public static final String ATTRIBUTION_PLATFORM_BRANCH = "Branch";
    public static final String ATTRIBUTION_PLATFORM_DATA_EYE = "DataEye";
    public static final String ATTRIBUTION_PLATFORM_FOX = "Fox";
    public static final String ATTRIBUTION_PLATFORM_JUST_TRACK = "JustTrack";
    public static final String ATTRIBUTION_PLATFORM_KOCHAVA = "Kochava";
    public static final String ATTRIBUTION_PLATFORM_MY_TRACKER = "MyTracker";
    public static final String ATTRIBUTION_PLATFORM_REYUN = "Reyun";
    public static final String ATTRIBUTION_PLATFORM_SINGULAR = "Singular";
    public static final String ATTRIBUTION_PLATFORM_SOLAR_ENGINE = "SolarEngine";
    public static final String ATTRIBUTION_PLATFORM_TALKING_DATA = "TalkingData";
    public static final String ATTRIBUTION_PLATFORM_TENJIN = "Tenjin";
    public static final String ATTRIBUTION_PLATFORM_UMENG = "Umeng";
    private JSONObject eventInfoJsonObject;
    private String mediationName;
    private String mmpName;
    private String mmpUserId;
    private String traceId;

    @Retention(RetentionPolicy.SOURCE)
    public @interface AttributionPlatform {
    }

    public MBridgeRevenueParamsEntity(String r3, String r4) {
        this.eventInfoJsonObject = new JSONObject();
        setMmpName(r3);
        setMmpUserId(r4);
        setTraceId(v0.d());
    }

    public String getMediationName() {
        return this.mediationName;
    }

    protected String getMmpName() {
        return this.mmpName;
    }

    protected String getMmpUserId() {
        return this.mmpUserId;
    }

    protected String getReportData() {
        return "event_info=" + URLEncoder.encode(this.eventInfoJsonObject.toString(), "utf-8");
    L4:
        e = move-exception;
        e.printStackTrace();
        return "";
    }

    protected String getTraceId() {
        return this.traceId;
    }

    protected void setAdType(String r3) {
        this.eventInfoJsonObject.put("mediation_ad_type", r3);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    protected void setBidType(Boolean r3) {
        this.eventInfoJsonObject.put("bid_type", r3);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    protected void setCurrency(String r3) {
        this.eventInfoJsonObject.put("currency", r3);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    protected void setDspInfo(String r3, String r4) {
        this.eventInfoJsonObject.put("dsp_name", r3);     // Catch: Exception -> L4
        this.eventInfoJsonObject.put("dsp_id", r4);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    protected void setEventTime(String r3) {
        this.eventInfoJsonObject.put("event_time", r3);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    protected void setExtData(JSONObject r3) {
        this.eventInfoJsonObject.put("extra_data", r3);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    protected void setMediationName(String r3) {
        this.mediationName = r3;     // Catch: Exception -> L4
        this.eventInfoJsonObject.put("mediation_name", r3);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    protected void setMediationUnitId(String r3) {
        this.eventInfoJsonObject.put("mediation_unit_id", r3);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    protected void setMmpName(String r3) {
        this.mmpName = r3;
        this.eventInfoJsonObject.put("mmp_name", r3);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    protected void setMmpUserId(String r3) {
        this.mmpUserId = r3;
        this.eventInfoJsonObject.put("mmp_user_id", r3);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    protected void setNetworkInfo(JSONObject r3) {
        JSONObject r4 = this.eventInfoJsonObject;     // Catch: Exception -> L5
        if (r3 != null) goto L7;
        String r5 = "{}";
    L8:
        r4.put("network_unit_info", r5);     // Catch: Exception -> L5
        return;
    L7:
        r5 = r3.toString();     // Catch: Exception -> L5
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    protected void setNetworkName(String r3) {
        this.eventInfoJsonObject.put("network_name", r3);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    protected void setPrecision(String r3) {
        this.eventInfoJsonObject.put("precision", r3);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    protected void setRevenue(String r5) {
        this.eventInfoJsonObject.put("revenue", r5);     // Catch: Exception -> L4
        setEventTime((System.currentTimeMillis() / 1000) + "");     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    protected void setSourceData(String r3, String r4) {
        JSONObject r5 = new JSONObject();     // Catch: Exception -> L4
        r5.put("mediation_source_data", r3);     // Catch: Exception -> L4
        r5.put("adNetwork_source_data", r4);     // Catch: Exception -> L4
        this.eventInfoJsonObject.put("all_info", r5);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    protected void setTraceId(String r3) {
        this.traceId = r3;
        this.eventInfoJsonObject.put("trace_id", r3);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }
}
