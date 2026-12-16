package com.unity3d.ads.core.data.model;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\n"}, d2 = {"Lcom/unity3d/ads/core/data/model/InitializationState;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_INITIALIZED", "INITIALIZING", "INITIALIZED", "FAILED", InAppPurchaseConstants.METHOD_TO_STRING, "", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum InitializationState extends Enum<InitializationState> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ InitializationState[] $VALUES = null;
    public static final InitializationState FAILED = null;
    public static final InitializationState INITIALIZED = null;
    public static final InitializationState INITIALIZING = null;
    public static final InitializationState NOT_INITIALIZED = null;

    private static final /* synthetic */ InitializationState[] $values() {
        return new InitializationState[]{NOT_INITIALIZED, INITIALIZING, INITIALIZED, FAILED};
    }

    static {
        NOT_INITIALIZED = new InitializationState("NOT_INITIALIZED", 0);
        INITIALIZING = new InitializationState("INITIALIZING", 1);
        INITIALIZED = new InitializationState("INITIALIZED", 2);
        FAILED = new InitializationState("FAILED", 3);
        InitializationState[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private InitializationState(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<InitializationState> getEntries() {
        return $ENTRIES;
    }

    public static InitializationState valueOf(String r3) {
        return (InitializationState) Enum.valueOf(InitializationState.class, r3);
    }

    public static InitializationState[] values() {
        return (InitializationState[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        String r3 = super.toString();
        Locale r4 = Locale.ROOT;
        Intrinsics.g(r4, "ROOT");
        String r5 = r3.toLowerCase(r4);
        Intrinsics.g(r5, "toLowerCase(...)");
        return r5;
    }
}
