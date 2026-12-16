package com.example.asd_cleaner.cleaner.storage_pi_chart;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0019\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0007¨\u0006\u001a"}, d2 = {"Lcom/example/asd_cleaner/cleaner/storage_pi_chart/UsageItem;", "", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getLabel", "label", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "getValue", "()F", "value", "c", "I", "getColor", "color", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UsageItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f27343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f27344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f27345c;

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof UsageItem) == true) goto L8;
        return false;
    L8:
        UsageItem r6 = (UsageItem) r5;
        if (Intrinsics.c(this.f27343a, r6.f27343a) == true) goto L12;
        return false;
    L12:
        if (Float.compare(this.f27344b, r6.f27344b) == 0) goto L15;
        return false;
    L15:
        if (this.f27345c == r6.f27345c) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.f27343a.hashCode() * 31) + Float.hashCode(this.f27344b)) * 31) + Integer.hashCode(this.f27345c);
    }

    public String toString() {
        return "UsageItem(label=" + this.f27343a + ", value=" + this.f27344b + ", color=" + this.f27345c + ")";
    }
}
