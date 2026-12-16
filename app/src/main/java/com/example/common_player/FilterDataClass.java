package com.example.common_player;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.malmstein.fenster.VideoFilter;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u0011R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\t\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001d\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010 R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b\u001b\u0010\u0011¨\u0006#"}, d2 = {"Lcom/example/common_player/FilterDataClass;", "", "Lcom/malmstein/fenster/VideoFilter;", "filter", "", "title", "", "img", "", "isSelected", "isFree", "itemHeight", "<init>", "(Lcom/malmstein/fenster/VideoFilter;Ljava/lang/String;IZZI)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/malmstein/fenster/VideoFilter;", "()Lcom/malmstein/fenster/VideoFilter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "d", "c", "I", "Z", "()Z", "setSelected", "(Z)V", "e", "f", "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FilterDataClass {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final VideoFilter f28032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f28034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f28035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f28036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f28037f;

    public FilterDataClass(VideoFilter r3, String r4, int r5, boolean r6, boolean r7, int r8) {
        Intrinsics.h(r3, "filter");
        Intrinsics.h(r4, "title");
        this.f28032a = r3;
        this.f28033b = r4;
        this.f28034c = r5;
        this.f28035d = r6;
        this.f28036e = r7;
        this.f28037f = r8;
    }

    public final VideoFilter a() {
        return this.f28032a;
    }

    public final int b() {
        return this.f28034c;
    }

    public final int c() {
        return this.f28037f;
    }

    public final String d() {
        return this.f28033b;
    }

    public final boolean e() {
        return this.f28036e;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof FilterDataClass) == true) goto L8;
        return false;
    L8:
        FilterDataClass r6 = (FilterDataClass) r5;
        if (this.f28032a == r6.f28032a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f28033b, r6.f28033b) == true) goto L15;
        return false;
    L15:
        if (this.f28034c == r6.f28034c) goto L18;
        return false;
    L18:
        if (this.f28035d == r6.f28035d) goto L21;
        return false;
    L21:
        if (this.f28036e == r6.f28036e) goto L24;
        return false;
    L24:
        if (this.f28037f == r6.f28037f) goto L26;
        return false;
    L26:
        return true;
    }

    public final void f(boolean r3) {
        this.f28036e = r3;
    }

    public int hashCode() {
        return (((((((((this.f28032a.hashCode() * 31) + this.f28033b.hashCode()) * 31) + Integer.hashCode(this.f28034c)) * 31) + Boolean.hashCode(this.f28035d)) * 31) + Boolean.hashCode(this.f28036e)) * 31) + Integer.hashCode(this.f28037f);
    }

    public String toString() {
        return "FilterDataClass(filter=" + this.f28032a + ", title=" + this.f28033b + ", img=" + this.f28034c + ", isSelected=" + this.f28035d + ", isFree=" + this.f28036e + ", itemHeight=" + this.f28037f + ")";
    }
}
