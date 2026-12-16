package com.unity3d.ads.core.data.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/unity3d/ads/core/data/model/UnityAdsShowResult;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_INITIALIZED", "NOT_READY", "VIDEO_PLAYER_ERROR", "INVALID_ARGUMENT", "NO_CONNECTION", "ALREADY_SHOWING", "INTERNAL_ERROR", "TIMEOUT", "SUCCESS", "FAILURE", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum UnityAdsShowResult extends Enum<UnityAdsShowResult> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ UnityAdsShowResult[] $VALUES = null;
    public static final UnityAdsShowResult ALREADY_SHOWING = null;
    public static final UnityAdsShowResult FAILURE = null;
    public static final UnityAdsShowResult INTERNAL_ERROR = null;
    public static final UnityAdsShowResult INVALID_ARGUMENT = null;
    public static final UnityAdsShowResult NOT_INITIALIZED = null;
    public static final UnityAdsShowResult NOT_READY = null;
    public static final UnityAdsShowResult NO_CONNECTION = null;
    public static final UnityAdsShowResult SUCCESS = null;
    public static final UnityAdsShowResult TIMEOUT = null;
    public static final UnityAdsShowResult VIDEO_PLAYER_ERROR = null;

    private static final /* synthetic */ UnityAdsShowResult[] $values() {
        return new UnityAdsShowResult[]{NOT_INITIALIZED, NOT_READY, VIDEO_PLAYER_ERROR, INVALID_ARGUMENT, NO_CONNECTION, ALREADY_SHOWING, INTERNAL_ERROR, TIMEOUT, SUCCESS, FAILURE};
    }

    static {
        NOT_INITIALIZED = new UnityAdsShowResult("NOT_INITIALIZED", 0);
        NOT_READY = new UnityAdsShowResult("NOT_READY", 1);
        VIDEO_PLAYER_ERROR = new UnityAdsShowResult("VIDEO_PLAYER_ERROR", 2);
        INVALID_ARGUMENT = new UnityAdsShowResult("INVALID_ARGUMENT", 3);
        NO_CONNECTION = new UnityAdsShowResult("NO_CONNECTION", 4);
        ALREADY_SHOWING = new UnityAdsShowResult("ALREADY_SHOWING", 5);
        INTERNAL_ERROR = new UnityAdsShowResult("INTERNAL_ERROR", 6);
        TIMEOUT = new UnityAdsShowResult("TIMEOUT", 7);
        SUCCESS = new UnityAdsShowResult("SUCCESS", 8);
        FAILURE = new UnityAdsShowResult("FAILURE", 9);
        UnityAdsShowResult[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private UnityAdsShowResult(String r3, int r4) {
        super(r3, r4);
    }

    @NotNull
    public static EnumEntries<UnityAdsShowResult> getEntries() {
        return $ENTRIES;
    }

    public static UnityAdsShowResult valueOf(String r3) {
        return (UnityAdsShowResult) Enum.valueOf(UnityAdsShowResult.class, r3);
    }

    public static UnityAdsShowResult[] values() {
        return (UnityAdsShowResult[]) $VALUES.clone();
    }
}
