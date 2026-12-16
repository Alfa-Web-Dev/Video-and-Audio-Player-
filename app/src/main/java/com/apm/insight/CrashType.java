package com.apm.insight;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.facebook.internal.AnalyticsEvents;
import com.rocks.smartplaylist.data.SmartPlaylistEntity;

/* JADX INFO: loaded from: classes2.dex */
public final enum CrashType extends Enum<CrashType> {
    private static final /* synthetic */ CrashType[] $VALUES = null;
    public static final CrashType ALL = null;
    public static final CrashType ANR = null;
    public static final CrashType ASAN = null;
    public static final CrashType BLOCK = null;
    public static final CrashType CUSTOM_JAVA = null;
    public static final CrashType DART = null;
    public static final CrashType ENSURE = null;
    public static final CrashType JAVA = null;
    public static final CrashType LAUNCH = null;
    public static final CrashType NATIVE = null;
    public static final CrashType OOM = null;
    public static final CrashType TSAN = null;
    private String mName;

    static {
        CrashType r3 = new CrashType("LAUNCH", 0, "launch");
        LAUNCH = r3;
        CrashType r4 = new CrashType("JAVA", 1, "java");
        JAVA = r4;
        CrashType r5 = new CrashType(SmartPlaylistEntity.ORIGIN_NATIVE, 2, AnalyticsEvents.PARAMETER_SHARE_DIALOG_SHOW_NATIVE);
        NATIVE = r5;
        CrashType r6 = new CrashType("ASAN", 3, "asan");
        ASAN = r6;
        CrashType r7 = new CrashType("TSAN", 4, "tsan");
        TSAN = r7;
        CrashType r8 = new CrashType("ANR", 5, "anr");
        ANR = r8;
        CrashType r9 = new CrashType("BLOCK", 6, "block");
        BLOCK = r9;
        CrashType r10 = new CrashType("ENSURE", 7, "ensure");
        ENSURE = r10;
        CrashType r11 = new CrashType("DART", 8, "dart");
        DART = r11;
        CrashType r12 = new CrashType("CUSTOM_JAVA", 9, "custom_java");
        CUSTOM_JAVA = r12;
        CrashType r13 = new CrashType("OOM", 10, "oom");
        OOM = r13;
        CrashType r14 = new CrashType("ALL", 11, TtmlNode.COMBINE_ALL);
        ALL = r14;
        $VALUES = new CrashType[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14};
    }

    private CrashType(String r3, int r4, String r5) {
        super(r3, r4);
        this.mName = r5;
    }

    public static CrashType valueOf(String r3) {
        return (CrashType) Enum.valueOf(CrashType.class, r3);
    }

    public static CrashType[] values() {
        return (CrashType[]) $VALUES.clone();
    }

    public final String getName() {
        return this.mName;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return getName();
    }
}
