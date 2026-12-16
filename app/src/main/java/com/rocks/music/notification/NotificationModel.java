package com.rocks.music.notification;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public class NotificationModel implements Serializable {

    @SerializedName("app_version")
    public String app_version;

    @SerializedName("big_image")
    public String big_image;

    @SerializedName("body")
    public String body;

    @SerializedName("gradient_colors")
    public String gradientColors;

    @SerializedName(CampaignEx.JSON_KEY_LANDING_TYPE)
    public String landing_type;

    @SerializedName("landing_value")
    public String landing_value;

    @SerializedName("large_icon")
    public String large_icon;

    @SerializedName("title")
    public String title;

    @SerializedName("toolbar_title")
    public String toolbar_title;

    public NotificationModel() {
        this.title = "";
        this.body = "";
        this.big_image = "";
        this.landing_type = "";
        this.landing_value = "";
        this.app_version = "";
        this.toolbar_title = "";
        this.large_icon = "";
        this.gradientColors = "";
    }

    public String d() {
        return this.app_version;
    }

    public String g() {
        return this.big_image;
    }

    public String h() {
        return this.body;
    }

    public String i() {
        return this.gradientColors;
    }

    public String j() {
        return this.large_icon;
    }

    public String k() {
        return this.title;
    }

    public String toString() {
        return "NotificationModel{title='" + this.title + "', body='" + this.body + "', big_image='" + this.big_image + "', landing_type='" + this.landing_type + "', landing_value='" + this.landing_value + "', app_version='" + this.app_version + "'}";
    }
}
