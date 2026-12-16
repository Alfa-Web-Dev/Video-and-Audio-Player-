package com.example.asd_cleaner.cleaner.storage_pi_chart;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/example/asd_cleaner/cleaner/storage_pi_chart/StorageByteDataClass;", "", "", "type", "", "byte", "<init>", "(Ljava/lang/String;J)V", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "J", "()J", "setByte", "(J)V", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StorageByteDataClass {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f27334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f27335b;

    public StorageByteDataClass(String r3, long r4) {
        Intrinsics.h(r3, "type");
        this.f27334a = r3;
        this.f27335b = r4;
    }

    public final long a() {
        return this.f27335b;
    }

    public final String b() {
        return this.f27334a;
    }
}
