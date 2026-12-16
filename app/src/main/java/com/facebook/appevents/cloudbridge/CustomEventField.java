package com.facebook.appevents.cloudbridge;

import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.internal.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jaudiotagger.audio.asf.data.ContentDescription;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0086\u0001\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0018B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0019"}, d2 = {"Lcom/facebook/appevents/cloudbridge/CustomEventField;", "", "rawValue", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "EVENT_TIME", "EVENT_NAME", "VALUE_TO_SUM", "CONTENT_IDS", "CONTENTS", "CONTENT_TYPE", ContentDescription.KEY_DESCRIPTION, "LEVEL", "MAX_RATING_VALUE", "NUM_ITEMS", "PAYMENT_INFO_AVAILABLE", "REGISTRATION_METHOD", "SEARCH_STRING", "SUCCESS", "ORDER_ID", "AD_TYPE", "CURRENCY", "Companion", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final enum CustomEventField extends Enum<CustomEventField> {
    private static final /* synthetic */ CustomEventField[] $VALUES = null;
    public static final CustomEventField AD_TYPE = null;
    public static final CustomEventField CONTENTS = null;
    public static final CustomEventField CONTENT_IDS = null;
    public static final CustomEventField CONTENT_TYPE = null;
    public static final CustomEventField CURRENCY = null;

    @NotNull
    public static final Companion Companion = null;
    public static final CustomEventField DESCRIPTION = null;
    public static final CustomEventField EVENT_NAME = null;
    public static final CustomEventField EVENT_TIME = null;
    public static final CustomEventField LEVEL = null;
    public static final CustomEventField MAX_RATING_VALUE = null;
    public static final CustomEventField NUM_ITEMS = null;
    public static final CustomEventField ORDER_ID = null;
    public static final CustomEventField PAYMENT_INFO_AVAILABLE = null;
    public static final CustomEventField REGISTRATION_METHOD = null;
    public static final CustomEventField SEARCH_STRING = null;
    public static final CustomEventField SUCCESS = null;
    public static final CustomEventField VALUE_TO_SUM = null;

    @NotNull
    private final String rawValue;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0086\u0002¨\u0006\u0007"}, d2 = {"Lcom/facebook/appevents/cloudbridge/CustomEventField$Companion;", "", "()V", "invoke", "Lcom/facebook/appevents/cloudbridge/CustomEventField;", "rawValue", "", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        @Nullable
        public final CustomEventField invoke(@NotNull String r6) {
            Intrinsics.h(r6, "rawValue");
            CustomEventField[] r3 = CustomEventField.values();
            int r4 = r3.length;
            int r5 = 0;
        L3:
            if (r5 >= r4) goto L8;
            CustomEventField r7 = r3[r5];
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

    private static final /* synthetic */ CustomEventField[] $values() {
        return new CustomEventField[]{EVENT_TIME, EVENT_NAME, VALUE_TO_SUM, CONTENT_IDS, CONTENTS, CONTENT_TYPE, DESCRIPTION, LEVEL, MAX_RATING_VALUE, NUM_ITEMS, PAYMENT_INFO_AVAILABLE, REGISTRATION_METHOD, SEARCH_STRING, SUCCESS, ORDER_ID, AD_TYPE, CURRENCY};
    }

    static {
        EVENT_TIME = new CustomEventField("EVENT_TIME", 0, Constants.LOG_TIME_APP_EVENT_KEY);
        EVENT_NAME = new CustomEventField("EVENT_NAME", 1, Constants.EVENT_NAME_EVENT_KEY);
        VALUE_TO_SUM = new CustomEventField("VALUE_TO_SUM", 2, AppEventsConstants.EVENT_PARAM_VALUE_TO_SUM);
        CONTENT_IDS = new CustomEventField("CONTENT_IDS", 3, AppEventsConstants.EVENT_PARAM_CONTENT_ID);
        CONTENTS = new CustomEventField("CONTENTS", 4, AppEventsConstants.EVENT_PARAM_CONTENT);
        CONTENT_TYPE = new CustomEventField("CONTENT_TYPE", 5, AppEventsConstants.EVENT_PARAM_CONTENT_TYPE);
        DESCRIPTION = new CustomEventField(ContentDescription.KEY_DESCRIPTION, 6, AppEventsConstants.EVENT_PARAM_DESCRIPTION);
        LEVEL = new CustomEventField("LEVEL", 7, AppEventsConstants.EVENT_PARAM_LEVEL);
        MAX_RATING_VALUE = new CustomEventField("MAX_RATING_VALUE", 8, AppEventsConstants.EVENT_PARAM_MAX_RATING_VALUE);
        NUM_ITEMS = new CustomEventField("NUM_ITEMS", 9, AppEventsConstants.EVENT_PARAM_NUM_ITEMS);
        PAYMENT_INFO_AVAILABLE = new CustomEventField("PAYMENT_INFO_AVAILABLE", 10, AppEventsConstants.EVENT_PARAM_PAYMENT_INFO_AVAILABLE);
        REGISTRATION_METHOD = new CustomEventField("REGISTRATION_METHOD", 11, AppEventsConstants.EVENT_PARAM_REGISTRATION_METHOD);
        SEARCH_STRING = new CustomEventField("SEARCH_STRING", 12, AppEventsConstants.EVENT_PARAM_SEARCH_STRING);
        SUCCESS = new CustomEventField("SUCCESS", 13, AppEventsConstants.EVENT_PARAM_SUCCESS);
        ORDER_ID = new CustomEventField("ORDER_ID", 14, AppEventsConstants.EVENT_PARAM_ORDER_ID);
        AD_TYPE = new CustomEventField("AD_TYPE", 15, "ad_type");
        CURRENCY = new CustomEventField("CURRENCY", 16, AppEventsConstants.EVENT_PARAM_CURRENCY);
        $VALUES = $values();
        Companion = new Companion(null);
    }

    private CustomEventField(String r3, int r4, String r5) {
        super(r3, r4);
        this.rawValue = r5;
    }

    public static CustomEventField valueOf(String r3) {
        return (CustomEventField) Enum.valueOf(CustomEventField.class, r3);
    }

    public static CustomEventField[] values() {
        return (CustomEventField[]) $VALUES.clone();
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
