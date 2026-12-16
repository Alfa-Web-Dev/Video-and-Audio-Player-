package com.example.asd_cleaner.cleaner.recommend;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/example/asd_cleaner/cleaner/recommend/RecCategory;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum RecCategory extends Enum<RecCategory> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RecCategory f27256a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final RecCategory f27257b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final RecCategory f27258c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ RecCategory[] f27259d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f27260e = null;

    static {
        f27256a = new RecCategory("SAFE", 0);
        f27257b = new RecCategory("LARGE", 1);
        f27258c = new RecCategory("OLD", 2);
        RecCategory[] r3 = d();
        f27259d = r3;
        f27260e = EnumEntriesKt.a(r3);
    }

    private RecCategory(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ RecCategory[] d() {
        return new RecCategory[]{f27256a, f27257b, f27258c};
    }

    public static RecCategory valueOf(String r3) {
        return (RecCategory) Enum.valueOf(RecCategory.class, r3);
    }

    public static RecCategory[] values() {
        return (RecCategory[]) f27259d.clone();
    }
}
