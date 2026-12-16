package com.example.asd_cleaner.cleaner.recommend;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0012\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/example/asd_cleaner/cleaner/recommend/RecStyle;", "", "", "title", "icon", "cardColor", "accentColor", "<init>", "(IIII)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getCardColor", "d", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f27273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f27274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f27275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f27276d;

    public RecStyle(int r3, int r4, int r5, int r6) {
        this.f27273a = r3;
        this.f27274b = r4;
        this.f27275c = r5;
        this.f27276d = r6;
    }

    public final int a() {
        return this.f27276d;
    }

    public final int b() {
        return this.f27274b;
    }

    public final int c() {
        return this.f27273a;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof RecStyle) == true) goto L8;
        return false;
    L8:
        RecStyle r6 = (RecStyle) r5;
        if (this.f27273a == r6.f27273a) goto L12;
        return false;
    L12:
        if (this.f27274b == r6.f27274b) goto L15;
        return false;
    L15:
        if (this.f27275c == r6.f27275c) goto L18;
        return false;
    L18:
        if (this.f27276d == r6.f27276d) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f27273a) * 31) + Integer.hashCode(this.f27274b)) * 31) + Integer.hashCode(this.f27275c)) * 31) + Integer.hashCode(this.f27276d);
    }

    public String toString() {
        return "RecStyle(title=" + this.f27273a + ", icon=" + this.f27274b + ", cardColor=" + this.f27275c + ", accentColor=" + this.f27276d + ")";
    }
}
