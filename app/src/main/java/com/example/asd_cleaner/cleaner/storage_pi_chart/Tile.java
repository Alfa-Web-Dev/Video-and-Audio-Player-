package com.example.asd_cleaner.cleaner.storage_pi_chart;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\nR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0006\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/example/asd_cleaner/cleaner/storage_pi_chart/Tile;", "", "", "label", "colorHex", "", "isVisible", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "Z", "()Z", "setVisible", "(Z)V", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Tile {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f27340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f27341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f27342c;

    public Tile(String r3, String r4, boolean r5) {
        Intrinsics.h(r4, "colorHex");
        this.f27340a = r3;
        this.f27341b = r4;
        this.f27342c = r5;
    }

    public final String a() {
        return this.f27341b;
    }

    public final String b() {
        return this.f27340a;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Tile) == true) goto L8;
        return false;
    L8:
        Tile r6 = (Tile) r5;
        if (Intrinsics.c(this.f27340a, r6.f27340a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f27341b, r6.f27341b) == true) goto L15;
        return false;
    L15:
        if (this.f27342c == r6.f27342c) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        String r3 = this.f27340a;
        if (r3 != null) goto L5;
        int r4 = 0;
    L7:
        return (((r4 * 31) + this.f27341b.hashCode()) * 31) + Boolean.hashCode(this.f27342c);
    L5:
        r4 = r3.hashCode();
        goto L7
    }

    public String toString() {
        return "Tile(label=" + this.f27340a + ", colorHex=" + this.f27341b + ", isVisible=" + this.f27342c + ")";
    }
}
