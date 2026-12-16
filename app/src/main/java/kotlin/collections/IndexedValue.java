package kotlin.collections;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00028\u0000HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000f\u0010\tJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\tR\u0017\u0010\u0005\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u0018"}, d2 = {"Lkotlin/collections/IndexedValue;", "T", "", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "value", "<init>", "(ILjava/lang/Object;)V", "a", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/Object;", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "c", "Ljava/lang/Object;", "d", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IndexedValue<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f86252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f86253b;

    public IndexedValue(int r3, Object r4) {
        this.f86252a = r3;
        this.f86253b = r4;
    }

    public final int a() {
        return this.f86252a;
    }

    public final Object b() {
        return this.f86253b;
    }

    public final int c() {
        return this.f86252a;
    }

    public final Object d() {
        return this.f86253b;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof IndexedValue) == true) goto L8;
        return false;
    L8:
        IndexedValue r6 = (IndexedValue) r5;
        if (this.f86252a == r6.f86252a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f86253b, r6.f86253b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        int r3 = Integer.hashCode(this.f86252a) * 31;
        Object r4 = this.f86253b;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return r3 + r5;
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public String toString() {
        return "IndexedValue(index=" + this.f86252a + ", value=" + this.f86253b + ')';
    }
}
