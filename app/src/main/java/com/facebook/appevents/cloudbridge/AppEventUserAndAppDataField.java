package com.facebook.appevents.cloudbridge;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0086\u0001\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0019B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u001a"}, d2 = {"Lcom/facebook/appevents/cloudbridge/AppEventUserAndAppDataField;", "", "rawValue", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "ANON_ID", "APP_USER_ID", "ADVERTISER_ID", "PAGE_ID", "PAGE_SCOPED_USER_ID", "USER_DATA", "ADV_TE", "APP_TE", "CONSIDER_VIEWS", "DEVICE_TOKEN", "EXT_INFO", "INCLUDE_DWELL_DATA", "INCLUDE_VIDEO_DATA", "INSTALL_REFERRER", "INSTALLER_PACKAGE", "RECEIPT_DATA", "URL_SCHEMES", "ADD_TO_MESSAGING_CUSTOMER_BASE_FOR_WHATSAPP", "Companion", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final enum AppEventUserAndAppDataField extends Enum<AppEventUserAndAppDataField> {
    private static final /* synthetic */ AppEventUserAndAppDataField[] $VALUES = null;
    public static final AppEventUserAndAppDataField ADD_TO_MESSAGING_CUSTOMER_BASE_FOR_WHATSAPP = null;
    public static final AppEventUserAndAppDataField ADVERTISER_ID = null;
    public static final AppEventUserAndAppDataField ADV_TE = null;
    public static final AppEventUserAndAppDataField ANON_ID = null;
    public static final AppEventUserAndAppDataField APP_TE = null;
    public static final AppEventUserAndAppDataField APP_USER_ID = null;
    public static final AppEventUserAndAppDataField CONSIDER_VIEWS = null;

    @NotNull
    public static final Companion Companion = null;
    public static final AppEventUserAndAppDataField DEVICE_TOKEN = null;
    public static final AppEventUserAndAppDataField EXT_INFO = null;
    public static final AppEventUserAndAppDataField INCLUDE_DWELL_DATA = null;
    public static final AppEventUserAndAppDataField INCLUDE_VIDEO_DATA = null;
    public static final AppEventUserAndAppDataField INSTALLER_PACKAGE = null;
    public static final AppEventUserAndAppDataField INSTALL_REFERRER = null;
    public static final AppEventUserAndAppDataField PAGE_ID = null;
    public static final AppEventUserAndAppDataField PAGE_SCOPED_USER_ID = null;
    public static final AppEventUserAndAppDataField RECEIPT_DATA = null;
    public static final AppEventUserAndAppDataField URL_SCHEMES = null;
    public static final AppEventUserAndAppDataField USER_DATA = null;

    @NotNull
    private final String rawValue;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0086\u0002¨\u0006\u0007"}, d2 = {"Lcom/facebook/appevents/cloudbridge/AppEventUserAndAppDataField$Companion;", "", "()V", "invoke", "Lcom/facebook/appevents/cloudbridge/AppEventUserAndAppDataField;", "rawValue", "", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        @Nullable
        public final AppEventUserAndAppDataField invoke(@NotNull String r6) {
            Intrinsics.h(r6, "rawValue");
            AppEventUserAndAppDataField[] r3 = AppEventUserAndAppDataField.values();
            int r4 = r3.length;
            int r5 = 0;
        L3:
            if (r5 >= r4) goto L8;
            AppEventUserAndAppDataField r7 = r3[r5];
            if (Intrinsics.c(r7.getRawValue(), r6) == true) goto L6;
            r5 = r5 + 1;
            goto L3
        L6:
            return r7;
        L8:
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ AppEventUserAndAppDataField[] $values() {
        return new AppEventUserAndAppDataField[]{ANON_ID, APP_USER_ID, ADVERTISER_ID, PAGE_ID, PAGE_SCOPED_USER_ID, USER_DATA, ADV_TE, APP_TE, CONSIDER_VIEWS, DEVICE_TOKEN, EXT_INFO, INCLUDE_DWELL_DATA, INCLUDE_VIDEO_DATA, INSTALL_REFERRER, INSTALLER_PACKAGE, RECEIPT_DATA, URL_SCHEMES, ADD_TO_MESSAGING_CUSTOMER_BASE_FOR_WHATSAPP};
    }

    static {
        ANON_ID = new AppEventUserAndAppDataField("ANON_ID", 0, "anon_id");
        APP_USER_ID = new AppEventUserAndAppDataField("APP_USER_ID", 1, "app_user_id");
        ADVERTISER_ID = new AppEventUserAndAppDataField("ADVERTISER_ID", 2, "advertiser_id");
        PAGE_ID = new AppEventUserAndAppDataField("PAGE_ID", 3, "page_id");
        PAGE_SCOPED_USER_ID = new AppEventUserAndAppDataField("PAGE_SCOPED_USER_ID", 4, "page_scoped_user_id");
        USER_DATA = new AppEventUserAndAppDataField("USER_DATA", 5, "ud");
        ADV_TE = new AppEventUserAndAppDataField("ADV_TE", 6, "advertiser_tracking_enabled");
        APP_TE = new AppEventUserAndAppDataField("APP_TE", 7, "application_tracking_enabled");
        CONSIDER_VIEWS = new AppEventUserAndAppDataField("CONSIDER_VIEWS", 8, "consider_views");
        DEVICE_TOKEN = new AppEventUserAndAppDataField("DEVICE_TOKEN", 9, "device_token");
        EXT_INFO = new AppEventUserAndAppDataField("EXT_INFO", 10, "extInfo");
        INCLUDE_DWELL_DATA = new AppEventUserAndAppDataField("INCLUDE_DWELL_DATA", 11, "include_dwell_data");
        INCLUDE_VIDEO_DATA = new AppEventUserAndAppDataField("INCLUDE_VIDEO_DATA", 12, "include_video_data");
        INSTALL_REFERRER = new AppEventUserAndAppDataField("INSTALL_REFERRER", 13, "install_referrer");
        INSTALLER_PACKAGE = new AppEventUserAndAppDataField("INSTALLER_PACKAGE", 14, "installer_package");
        RECEIPT_DATA = new AppEventUserAndAppDataField("RECEIPT_DATA", 15, "receipt_data");
        URL_SCHEMES = new AppEventUserAndAppDataField("URL_SCHEMES", 16, "url_schemes");
        ADD_TO_MESSAGING_CUSTOMER_BASE_FOR_WHATSAPP = new AppEventUserAndAppDataField("ADD_TO_MESSAGING_CUSTOMER_BASE_FOR_WHATSAPP", 17, "add_to_messaging_customer_base_for_whatsapp");
        $VALUES = $values();
        Companion = new Companion(null);
    }

    private AppEventUserAndAppDataField(String r3, int r4, String r5) {
        super(r3, r4);
        this.rawValue = r5;
    }

    public static AppEventUserAndAppDataField valueOf(String r3) {
        return (AppEventUserAndAppDataField) Enum.valueOf(AppEventUserAndAppDataField.class, r3);
    }

    public static AppEventUserAndAppDataField[] values() {
        return (AppEventUserAndAppDataField[]) $VALUES.clone();
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
