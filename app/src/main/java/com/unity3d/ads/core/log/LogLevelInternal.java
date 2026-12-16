package com.unity3d.ads.core.log;

import com.google.android.gms.cast.MediaError;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\r\u001a\u00020\u0003R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/unity3d/ads/core/log/LogLevelInternal;", "", "level", "", "<init>", "(Ljava/lang/String;II)V", "getLevel$unity_ads_defaultRelease", "()I", "DISABLED", MediaError.ERROR_TYPE_ERROR, "INFO", "DEBUG", "TRACE", "toAndroidLogLevel", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum LogLevelInternal extends Enum<LogLevelInternal> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ LogLevelInternal[] $VALUES = null;
    public static final LogLevelInternal DEBUG = null;
    public static final LogLevelInternal DISABLED = null;
    public static final LogLevelInternal ERROR = null;
    public static final LogLevelInternal INFO = null;
    public static final LogLevelInternal TRACE = null;
    private final int level;

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r3 = new int[LogLevelInternal.values().length];
            r3[LogLevelInternal.DISABLED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r3[LogLevelInternal.ERROR.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r3[LogLevelInternal.INFO.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r3[LogLevelInternal.DEBUG.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r3[LogLevelInternal.TRACE.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            $EnumSwitchMapping$0 = r3;
        }
    }

    private static final /* synthetic */ LogLevelInternal[] $values() {
        return new LogLevelInternal[]{DISABLED, ERROR, INFO, DEBUG, TRACE};
    }

    static {
        DISABLED = new LogLevelInternal("DISABLED", 0, 0);
        ERROR = new LogLevelInternal(MediaError.ERROR_TYPE_ERROR, 1, 1);
        INFO = new LogLevelInternal("INFO", 2, 2);
        DEBUG = new LogLevelInternal("DEBUG", 3, 3);
        TRACE = new LogLevelInternal("TRACE", 4, 4);
        LogLevelInternal[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private LogLevelInternal(String r3, int r4, int r5) {
        super(r3, r4);
        this.level = r5;
    }

    @NotNull
    public static EnumEntries<LogLevelInternal> getEntries() {
        return $ENTRIES;
    }

    public static LogLevelInternal valueOf(String r3) {
        return (LogLevelInternal) Enum.valueOf(LogLevelInternal.class, r3);
    }

    public static LogLevelInternal[] values() {
        return (LogLevelInternal[]) $VALUES.clone();
    }

    public final int getLevel$unity_ads_defaultRelease() {
        return this.level;
    }

    public final int toAndroidLogLevel() {
        int r3 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (r3 != 1) goto L5;
        return Integer.MAX_VALUE;
    L5:
        if (r3 != 2) goto L7;
        return 6;
    L7:
        if (r3 == 3) goto L15;
        if (r3 != 4) goto L10;
        return 3;
    L10:
        if (r3 != 5) goto L13;
        return 2;
    L13:
        throw new NoWhenBranchMatchedException();
    L15:
        return 4;
    }
}
