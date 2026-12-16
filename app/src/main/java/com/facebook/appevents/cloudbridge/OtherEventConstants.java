package com.facebook.appevents.cloudbridge;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/facebook/appevents/cloudbridge/OtherEventConstants;", "", "rawValue", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "EVENT", "ACTION_SOURCE", "APP", "MOBILE_APP_INSTALL", "INSTALL_EVENT_TIME", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final enum OtherEventConstants extends Enum<OtherEventConstants> {
    private static final /* synthetic */ OtherEventConstants[] $VALUES = null;
    public static final OtherEventConstants ACTION_SOURCE = null;
    public static final OtherEventConstants APP = null;
    public static final OtherEventConstants EVENT = null;
    public static final OtherEventConstants INSTALL_EVENT_TIME = null;
    public static final OtherEventConstants MOBILE_APP_INSTALL = null;

    @NotNull
    private final String rawValue;

    private static final /* synthetic */ OtherEventConstants[] $values() {
        return new OtherEventConstants[]{EVENT, ACTION_SOURCE, APP, MOBILE_APP_INSTALL, INSTALL_EVENT_TIME};
    }

    static {
        EVENT = new OtherEventConstants("EVENT", 0, NotificationCompat.CATEGORY_EVENT);
        ACTION_SOURCE = new OtherEventConstants("ACTION_SOURCE", 1, "action_source");
        APP = new OtherEventConstants("APP", 2, MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        MOBILE_APP_INSTALL = new OtherEventConstants("MOBILE_APP_INSTALL", 3, "MobileAppInstall");
        INSTALL_EVENT_TIME = new OtherEventConstants("INSTALL_EVENT_TIME", 4, "install_timestamp");
        $VALUES = $values();
    }

    private OtherEventConstants(String r3, int r4, String r5) {
        super(r3, r4);
        this.rawValue = r5;
    }

    public static OtherEventConstants valueOf(String r3) {
        return (OtherEventConstants) Enum.valueOf(OtherEventConstants.class, r3);
    }

    public static OtherEventConstants[] values() {
        return (OtherEventConstants[]) $VALUES.clone();
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
