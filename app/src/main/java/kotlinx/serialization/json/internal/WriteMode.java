package kotlinx.serialization.json.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\f\n\u0002\b\f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lkotlinx/serialization/json/internal/WriteMode;", "", "", "begin", "end", "<init>", "(Ljava/lang/String;ICC)V", "a", "C", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "e", "f", "kotlinx-serialization-json"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final enum WriteMode extends Enum<WriteMode> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final WriteMode f93376c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final WriteMode f93377d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final WriteMode f93378e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final WriteMode f93379f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ WriteMode[] f93380g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f93381h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f93382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char f93383b;

    static {
        f93376c = new WriteMode("OBJ", 0, '{', '}');
        f93377d = new WriteMode("LIST", 1, '[', ']');
        f93378e = new WriteMode("MAP", 2, '{', '}');
        f93379f = new WriteMode("POLY_OBJ", 3, '[', ']');
        WriteMode[] r3 = d();
        f93380g = r3;
        f93381h = EnumEntriesKt.a(r3);
    }

    private WriteMode(String r3, int r4, char r5, char r6) {
        super(r3, r4);
        this.f93382a = r5;
        this.f93383b = r6;
    }

    private static final /* synthetic */ WriteMode[] d() {
        return new WriteMode[]{f93376c, f93377d, f93378e, f93379f};
    }

    public static EnumEntries h() {
        return f93381h;
    }

    public static WriteMode valueOf(String r3) {
        return (WriteMode) Enum.valueOf(WriteMode.class, r3);
    }

    public static WriteMode[] values() {
        return (WriteMode[]) f93380g.clone();
    }
}
