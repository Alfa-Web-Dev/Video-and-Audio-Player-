package com.facebook.appevents.cloudbridge;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/facebook/appevents/cloudbridge/AppEventType;", "", "(Ljava/lang/String;I)V", "MOBILE_APP_INSTALL", "CUSTOM", "OTHER", "Companion", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final enum AppEventType extends Enum<AppEventType> {
    private static final /* synthetic */ AppEventType[] $VALUES = null;
    public static final AppEventType CUSTOM = null;

    @NotNull
    public static final Companion Companion = null;
    public static final AppEventType MOBILE_APP_INSTALL = null;
    public static final AppEventType OTHER = null;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0011\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0086\u0002¨\u0006\u0007"}, d2 = {"Lcom/facebook/appevents/cloudbridge/AppEventType$Companion;", "", "()V", "invoke", "Lcom/facebook/appevents/cloudbridge/AppEventType;", "rawValue", "", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        @NotNull
        public final AppEventType invoke(@NotNull String r3) {
            Intrinsics.h(r3, "rawValue");
            if (Intrinsics.c(r3, "MOBILE_APP_INSTALL") == false) goto L7;
            return AppEventType.MOBILE_APP_INSTALL;
        L7:
            if (Intrinsics.c(r3, "CUSTOM_APP_EVENTS") == false) goto L11;
            return AppEventType.CUSTOM;
        L11:
            return AppEventType.OTHER;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ AppEventType[] $values() {
        return new AppEventType[]{MOBILE_APP_INSTALL, CUSTOM, OTHER};
    }

    static {
        MOBILE_APP_INSTALL = new AppEventType("MOBILE_APP_INSTALL", 0);
        CUSTOM = new AppEventType("CUSTOM", 1);
        OTHER = new AppEventType("OTHER", 2);
        $VALUES = $values();
        Companion = new Companion(null);
    }

    private AppEventType(String r3, int r4) {
        super(r3, r4);
    }

    public static AppEventType valueOf(String r3) {
        return (AppEventType) Enum.valueOf(AppEventType.class, r3);
    }

    public static AppEventType[] values() {
        return (AppEventType[]) $VALUES.clone();
    }
}
