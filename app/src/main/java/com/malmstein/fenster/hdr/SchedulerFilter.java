package com.malmstein.fenster.hdr;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rareprob.adsengine.ListAdTypeShortCode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/malmstein/fenster/hdr/SchedulerFilter;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "e", "f", "g", CmcdData.STREAMING_FORMAT_HLS, "texture_library_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum SchedulerFilter extends Enum<SchedulerFilter> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SchedulerFilter f50597a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final SchedulerFilter f50598b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final SchedulerFilter f50599c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final SchedulerFilter f50600d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SchedulerFilter f50601e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final SchedulerFilter f50602f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final SchedulerFilter f50603g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final SchedulerFilter f50604h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ SchedulerFilter[] f50605i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f50606j = null;

    static {
        f50597a = new SchedulerFilter("LAST_USED", 0);
        f50598b = new SchedulerFilter("HDR", 1);
        f50599c = new SchedulerFilter("ULTRA_CLEAR", 2);
        f50600d = new SchedulerFilter("WARM_GLOW", 3);
        f50601e = new SchedulerFilter("CINEMATIC", 4);
        f50602f = new SchedulerFilter("ARCTIC_BLUE", 5);
        f50603g = new SchedulerFilter("CLEAR", 6);
        f50604h = new SchedulerFilter(ListAdTypeShortCode.NONE, 7);
        SchedulerFilter[] r3 = d();
        f50605i = r3;
        f50606j = EnumEntriesKt.a(r3);
    }

    private SchedulerFilter(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ SchedulerFilter[] d() {
        return new SchedulerFilter[]{f50597a, f50598b, f50599c, f50600d, f50601e, f50602f, f50603g, f50604h};
    }

    public static SchedulerFilter valueOf(String r3) {
        return (SchedulerFilter) Enum.valueOf(SchedulerFilter.class, r3);
    }

    public static SchedulerFilter[] values() {
        return (SchedulerFilter[]) f50605i.clone();
    }
}
