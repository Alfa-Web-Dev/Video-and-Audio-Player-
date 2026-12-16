package com.example.asd_cleaner.cleaner.recommend;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/example/asd_cleaner/cleaner/recommend/RecKind;", "", "", "Lcom/example/asd_cleaner/cleaner/recommend/RecCategory;", "categories", "<init>", "(Ljava/lang/String;ILjava/util/Set;)V", "a", "Ljava/util/Set;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/util/Set;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "e", "f", "g", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum RecKind extends Enum<RecKind> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final RecKind f27261b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final RecKind f27262c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final RecKind f27263d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final RecKind f27264e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final RecKind f27265f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final RecKind f27266g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ RecKind[] f27267h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f27268i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f27269a;

    static {
        RecCategory r3 = RecCategory.f27257b;
        f27261b = new RecKind("LARGE_VIDEOS", 0, SetsKt.d(r3));
        RecCategory r4 = RecCategory.f27256a;
        RecCategory r5 = RecCategory.f27258c;
        f27262c = new RecKind("OLD_SENT_MEDIA", 1, SetsKt.j(new RecCategory[]{r4, r5}));
        f27263d = new RecKind("LARGE_PHOTOS", 2, SetsKt.d(r3));
        f27264e = new RecKind("OLD_VOICE_NOTES", 3, SetsKt.d(r5));
        f27265f = new RecKind("LARGE_DOCUMENTS", 4, SetsKt.d(r3));
        f27266g = new RecKind("GIFS_STICKERS", 5, SetsKt.d(r4));
        RecKind[] r6 = d();
        f27267h = r6;
        f27268i = EnumEntriesKt.a(r6);
    }

    private RecKind(String r3, int r4, Set r5) {
        super(r3, r4);
        this.f27269a = r5;
    }

    private static final /* synthetic */ RecKind[] d() {
        return new RecKind[]{f27261b, f27262c, f27263d, f27264e, f27265f, f27266g};
    }

    public static RecKind valueOf(String r3) {
        return (RecKind) Enum.valueOf(RecKind.class, r3);
    }

    public static RecKind[] values() {
        return (RecKind[]) f27267h.clone();
    }

    public final Set h() {
        return this.f27269a;
    }
}
