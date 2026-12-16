package io.ktor.util.date;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.metadata.MediationMetaData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lio/ktor/util/date/WeekDay;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "a", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "c", "d", "e", "f", "g", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final enum WeekDay extends Enum<WeekDay> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f84021b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final WeekDay f84022c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final WeekDay f84023d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final WeekDay f84024e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final WeekDay f84025f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final WeekDay f84026g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final WeekDay f84027h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final WeekDay f84028i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ WeekDay[] f84029j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f84030a;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/ktor/util/date/WeekDay$Companion;", "", "<init>", "()V", "", MediationMetaData.KEY_ORDINAL, "Lio/ktor/util/date/WeekDay;", "a", "(I)Lio/ktor/util/date/WeekDay;", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final WeekDay a(int r3) {
            return WeekDay.values()[r3];
        }

        private Companion() {
        }
    }

    static {
        f84022c = new WeekDay("MONDAY", 0, "Mon");
        f84023d = new WeekDay("TUESDAY", 1, "Tue");
        f84024e = new WeekDay("WEDNESDAY", 2, "Wed");
        f84025f = new WeekDay("THURSDAY", 3, "Thu");
        f84026g = new WeekDay("FRIDAY", 4, "Fri");
        f84027h = new WeekDay("SATURDAY", 5, "Sat");
        f84028i = new WeekDay("SUNDAY", 6, "Sun");
        f84029j = d();
        f84021b = new Companion(null);
    }

    private WeekDay(String r3, int r4, String r5) {
        super(r3, r4);
        this.f84030a = r5;
    }

    private static final /* synthetic */ WeekDay[] d() {
        return new WeekDay[]{f84022c, f84023d, f84024e, f84025f, f84026g, f84027h, f84028i};
    }

    public static WeekDay valueOf(String r3) {
        return (WeekDay) Enum.valueOf(WeekDay.class, r3);
    }

    public static WeekDay[] values() {
        return (WeekDay[]) f84029j.clone();
    }
}
