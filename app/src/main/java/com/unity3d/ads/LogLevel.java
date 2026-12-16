package com.unity3d.ads;

import com.google.android.gms.cast.MediaError;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/unity3d/ads/LogLevel;", "", "level", "", "<init>", "(Ljava/lang/String;II)V", "getLevel$unity_ads_defaultRelease", "()I", "DISABLED", MediaError.ERROR_TYPE_ERROR, "INFO", "DEBUG", "TRACE", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum LogLevel extends Enum<LogLevel> {
    private static final /* synthetic */ EnumEntries $ENTRIES = null;
    private static final /* synthetic */ LogLevel[] $VALUES = null;
    public static final LogLevel DEBUG = null;
    public static final LogLevel DISABLED = null;
    public static final LogLevel ERROR = null;
    public static final LogLevel INFO = null;
    public static final LogLevel TRACE = null;
    private final int level;

    private static final /* synthetic */ LogLevel[] $values() {
        return new LogLevel[]{DISABLED, ERROR, INFO, DEBUG, TRACE};
    }

    static {
        DISABLED = new LogLevel("DISABLED", 0, 0);
        ERROR = new LogLevel(MediaError.ERROR_TYPE_ERROR, 1, 1);
        INFO = new LogLevel("INFO", 2, 2);
        DEBUG = new LogLevel("DEBUG", 3, 3);
        TRACE = new LogLevel("TRACE", 4, 4);
        LogLevel[] r3 = $values();
        $VALUES = r3;
        $ENTRIES = EnumEntriesKt.a(r3);
    }

    private LogLevel(String r3, int r4, int r5) {
        super(r3, r4);
        this.level = r5;
    }

    @NotNull
    public static EnumEntries<LogLevel> getEntries() {
        return $ENTRIES;
    }

    public static LogLevel valueOf(String r3) {
        return (LogLevel) Enum.valueOf(LogLevel.class, r3);
    }

    public static LogLevel[] values() {
        return (LogLevel[]) $VALUES.clone();
    }

    public final int getLevel$unity_ads_defaultRelease() {
        return this.level;
    }
}
