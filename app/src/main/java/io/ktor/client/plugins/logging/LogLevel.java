package io.ktor.client.plugins.logging;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.rareprob.adsengine.ListAdTypeShortCode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000bj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u000f¨\u0006\u0014"}, d2 = {"Lio/ktor/client/plugins/logging/LogLevel;", "", "", "info", "headers", "body", "<init>", "(Ljava/lang/String;IZZZ)V", "a", "Z", CampaignEx.JSON_KEY_AD_K, "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "c", CmcdData.STREAMING_FORMAT_HLS, "d", "e", "f", "g", "ktor-client-logging"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final enum LogLevel extends Enum<LogLevel> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LogLevel f82963d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final LogLevel f82964e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final LogLevel f82965f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final LogLevel f82966g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final LogLevel f82967h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ LogLevel[] f82968i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f82969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f82970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f82971c;

    static {
        f82963d = new LogLevel("ALL", 0, true, true, true);
        f82964e = new LogLevel("HEADERS", 1, true, true, false);
        f82965f = new LogLevel("BODY", 2, true, false, true);
        f82966g = new LogLevel("INFO", 3, true, false, false);
        f82967h = new LogLevel(ListAdTypeShortCode.NONE, 4, false, false, false);
        f82968i = d();
    }

    private LogLevel(String r3, int r4, boolean r5, boolean r6, boolean r7) {
        super(r3, r4);
        this.f82969a = r5;
        this.f82970b = r6;
        this.f82971c = r7;
    }

    private static final /* synthetic */ LogLevel[] d() {
        return new LogLevel[]{f82963d, f82964e, f82965f, f82966g, f82967h};
    }

    public static LogLevel valueOf(String r3) {
        return (LogLevel) Enum.valueOf(LogLevel.class, r3);
    }

    public static LogLevel[] values() {
        return (LogLevel[]) f82968i.clone();
    }

    public final boolean h() {
        return this.f82971c;
    }

    public final boolean i() {
        return this.f82970b;
    }

    public final boolean k() {
        return this.f82969a;
    }
}
