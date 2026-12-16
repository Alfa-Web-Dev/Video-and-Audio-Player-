package com.malmstein.fenster.hdr;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/malmstein/fenster/hdr/HDRSchedulerMode;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "texture_library_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum HDRSchedulerMode extends Enum<HDRSchedulerMode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HDRSchedulerMode f50588a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HDRSchedulerMode f50589b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HDRSchedulerMode f50590c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ HDRSchedulerMode[] f50591d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f50592e = null;

    static {
        f50588a = new HDRSchedulerMode("NIGHT", 0);
        f50589b = new HDRSchedulerMode("INDOOR", 1);
        f50590c = new HDRSchedulerMode("LOW_BRIGHTNESS", 2);
        HDRSchedulerMode[] r3 = d();
        f50591d = r3;
        f50592e = EnumEntriesKt.a(r3);
    }

    private HDRSchedulerMode(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ HDRSchedulerMode[] d() {
        return new HDRSchedulerMode[]{f50588a, f50589b, f50590c};
    }

    public static HDRSchedulerMode valueOf(String r3) {
        return (HDRSchedulerMode) Enum.valueOf(HDRSchedulerMode.class, r3);
    }

    public static HDRSchedulerMode[] values() {
        return (HDRSchedulerMode[]) f50591d.clone();
    }
}
