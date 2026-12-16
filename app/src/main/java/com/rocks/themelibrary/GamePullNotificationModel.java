package com.rocks.themelibrary;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001d\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\u0006\"\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\u000bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\b\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\u000bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\u000bR$\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\u000bR$\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\b\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\u000bR$\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\b\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\u000bR$\u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\b\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\u000b¨\u0006!"}, d2 = {"Lcom/rocks/themelibrary/GamePullNotificationModel;", "Ljava/io/Serializable;", "<init>", "()V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "title", "Ljava/lang/String;", CmcdData.OBJECT_TYPE_MANIFEST, "setTitle", "(Ljava/lang/String;)V", "body", CmcdData.STREAMING_FORMAT_HLS, "setBody", "bigImage", "g", "setBigImage", "landingValue", "j", "setLandingValue", "toolbarTitle", "n", "setToolbarTitle", "largeIcon", CampaignEx.JSON_KEY_AD_K, "setLargeIcon", "appVersion", "d", "setAppVersion", "gradientColors", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "setGradientColors", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GamePullNotificationModel implements Serializable {

    @SerializedName("app_version")
    @Nullable
    private String appVersion;

    @SerializedName("big_image")
    @Nullable
    private String bigImage;

    @SerializedName("body")
    @Nullable
    private String body;

    @SerializedName("gradient_colors")
    @Nullable
    private String gradientColors;

    @SerializedName("landing_value")
    @Nullable
    private String landingValue;

    @SerializedName("large_icon")
    @Nullable
    private String largeIcon;

    @SerializedName("title")
    @Nullable
    private String title;

    @SerializedName("toolbar_title")
    @Nullable
    private String toolbarTitle;

    public GamePullNotificationModel() {
        this.title = "";
        this.body = "";
        this.bigImage = "";
        this.landingValue = "";
        this.toolbarTitle = "";
        this.largeIcon = "";
        this.appVersion = "";
        this.gradientColors = "";
    }

    public final String d() {
        return this.appVersion;
    }

    public final String g() {
        return this.bigImage;
    }

    public final String h() {
        return this.body;
    }

    public final String i() {
        return this.gradientColors;
    }

    public final String j() {
        return this.landingValue;
    }

    public final String k() {
        return this.largeIcon;
    }

    public final String m() {
        return this.title;
    }

    public final String n() {
        return this.toolbarTitle;
    }

    public String toString() {
        return "GamePullNotificationModel{title='" + this.title + "', body='" + this.body + "', big_image='" + this.bigImage + "', landingValue='" + this.landingValue + "', largeIcon='" + this.largeIcon + "'}";
    }
}
