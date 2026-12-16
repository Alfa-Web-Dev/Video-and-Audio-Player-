package com.facebook.appevents.cloudbridge;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/facebook/appevents/cloudbridge/ConversionsAPISection;", "", "rawValue", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "USER_DATA", "APP_DATA", "CUSTOM_DATA", "CUSTOM_EVENTS", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final enum ConversionsAPISection extends Enum<ConversionsAPISection> {
    private static final /* synthetic */ ConversionsAPISection[] $VALUES = null;
    public static final ConversionsAPISection APP_DATA = null;
    public static final ConversionsAPISection CUSTOM_DATA = null;
    public static final ConversionsAPISection CUSTOM_EVENTS = null;
    public static final ConversionsAPISection USER_DATA = null;

    @NotNull
    private final String rawValue;

    private static final /* synthetic */ ConversionsAPISection[] $values() {
        return new ConversionsAPISection[]{USER_DATA, APP_DATA, CUSTOM_DATA, CUSTOM_EVENTS};
    }

    static {
        USER_DATA = new ConversionsAPISection("USER_DATA", 0, "user_data");
        APP_DATA = new ConversionsAPISection("APP_DATA", 1, "app_data");
        CUSTOM_DATA = new ConversionsAPISection("CUSTOM_DATA", 2, "custom_data");
        CUSTOM_EVENTS = new ConversionsAPISection("CUSTOM_EVENTS", 3, "custom_events");
        $VALUES = $values();
    }

    private ConversionsAPISection(String r3, int r4, String r5) {
        super(r3, r4);
        this.rawValue = r5;
    }

    public static ConversionsAPISection valueOf(String r3) {
        return (ConversionsAPISection) Enum.valueOf(ConversionsAPISection.class, r3);
    }

    public static ConversionsAPISection[] values() {
        return (ConversionsAPISection[]) $VALUES.clone();
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
