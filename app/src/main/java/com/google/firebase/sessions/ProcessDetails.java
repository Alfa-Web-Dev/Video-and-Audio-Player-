package com.google.firebase.sessions;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/google/firebase/sessions/ProcessDetails;", "", "", "processName", "", "pid", "importance", "", "isDefaultProcess", "<init>", "(Ljava/lang/String;IIZ)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "d", "Z", "()Z", "com.google.firebase-firebase-sessions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProcessDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f44833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f44834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f44835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f44836d;

    public ProcessDetails(String r3, int r4, int r5, boolean r6) {
        Intrinsics.h(r3, "processName");
        this.f44833a = r3;
        this.f44834b = r4;
        this.f44835c = r5;
        this.f44836d = r6;
    }

    public final int a() {
        return this.f44835c;
    }

    public final int b() {
        return this.f44834b;
    }

    public final String c() {
        return this.f44833a;
    }

    public final boolean d() {
        return this.f44836d;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ProcessDetails) == true) goto L8;
        return false;
    L8:
        ProcessDetails r6 = (ProcessDetails) r5;
        if (Intrinsics.c(this.f44833a, r6.f44833a) == true) goto L12;
        return false;
    L12:
        if (this.f44834b == r6.f44834b) goto L15;
        return false;
    L15:
        if (this.f44835c == r6.f44835c) goto L18;
        return false;
    L18:
        if (this.f44836d == r6.f44836d) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((this.f44833a.hashCode() * 31) + Integer.hashCode(this.f44834b)) * 31) + Integer.hashCode(this.f44835c)) * 31) + Boolean.hashCode(this.f44836d);
    }

    public String toString() {
        return "ProcessDetails(processName=" + this.f44833a + ", pid=" + this.f44834b + ", importance=" + this.f44835c + ", isDefaultProcess=" + this.f44836d + ')';
    }
}
