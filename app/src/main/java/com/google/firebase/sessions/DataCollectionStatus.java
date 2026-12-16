package com.google.firebase.sessions;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/google/firebase/sessions/DataCollectionStatus;", "", "Lcom/google/firebase/sessions/DataCollectionState;", "performance", "crashlytics", "", "sessionSamplingRate", "<init>", "(Lcom/google/firebase/sessions/DataCollectionState;Lcom/google/firebase/sessions/DataCollectionState;D)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/google/firebase/sessions/DataCollectionState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/google/firebase/sessions/DataCollectionState;", "c", "D", "()D", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DataCollectionStatus {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DataCollectionState f44777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataCollectionState f44778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f44779c;

    public DataCollectionStatus(DataCollectionState r3, DataCollectionState r4, double r5) {
        Intrinsics.h(r3, "performance");
        Intrinsics.h(r4, "crashlytics");
        this.f44777a = r3;
        this.f44778b = r4;
        this.f44779c = r5;
    }

    public final DataCollectionState a() {
        return this.f44778b;
    }

    public final DataCollectionState b() {
        return this.f44777a;
    }

    public final double c() {
        return this.f44779c;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof DataCollectionStatus) == true) goto L8;
        return false;
    L8:
        DataCollectionStatus r9 = (DataCollectionStatus) r8;
        if (this.f44777a == r9.f44777a) goto L12;
        return false;
    L12:
        if (this.f44778b == r9.f44778b) goto L15;
        return false;
    L15:
        if (Double.compare(this.f44779c, r9.f44779c) == 0) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.f44777a.hashCode() * 31) + this.f44778b.hashCode()) * 31) + Double.hashCode(this.f44779c);
    }

    public String toString() {
        return "DataCollectionStatus(performance=" + this.f44777a + ", crashlytics=" + this.f44778b + ", sessionSamplingRate=" + this.f44779c + ')';
    }
}
