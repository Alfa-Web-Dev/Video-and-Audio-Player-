package io.ktor.http;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.internal.NativeProtocol;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017R\u0017\u0010\u001b\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b\u0015\u0010\u001a¨\u0006\u001c"}, d2 = {"Lio/ktor/http/HeaderValue;", "", "", "value", "", "Lio/ktor/http/HeaderValueParam;", NativeProtocol.WEB_DIALOG_PARAMS, "<init>", "(Ljava/lang/String;Ljava/util/List;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "()Ljava/util/List;", "", "D", "()D", "quality", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HeaderValue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f83504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f83505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f83506c;

    public HeaderValue(String r8, List r9) {
        Intrinsics.h(r8, "value");
        Intrinsics.h(r9, NativeProtocol.WEB_DIALOG_PARAMS);
        this.f83504a = r8;
        this.f83505b = r9;
        Iterator r10 = r9.iterator();
    L3:
        Double r3 = null;
        if (r10.hasNext() == false) goto L8;
        Object r11 = r10.next();
        if (Intrinsics.c(((HeaderValueParam) r11).c(), CampaignEx.JSON_KEY_AD_Q) == false) goto L3;
    L9:
        HeaderValueParam r12 = (HeaderValueParam) r11;
        double r4 = 1.0d;
        if (r12 == null) goto L22;
        String r13 = r12.d();
        if (r13 == null) goto L22;
        Double r14 = StringsKt.v(r13);
        if (r14 == null) goto L22;
        double r5 = r14.doubleValue();
        if (0.0d <= r5) goto L18;
    L20:
        if (r3 == null) goto L22;
        r4 = r3.doubleValue();
        goto L22
    L18:
        if (r5 > 1.0d) goto L20;
        r3 = r14;
    L22:
        this.f83506c = r4;
        return;
    L8:
        r11 = null;
        goto L9
    }

    public final List a() {
        return this.f83505b;
    }

    public final double b() {
        return this.f83506c;
    }

    public final String c() {
        return this.f83504a;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof HeaderValue) == true) goto L8;
        return false;
    L8:
        HeaderValue r6 = (HeaderValue) r5;
        if (Intrinsics.c(this.f83504a, r6.f83504a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f83505b, r6.f83505b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.f83504a.hashCode() * 31) + this.f83505b.hashCode();
    }

    public String toString() {
        return "HeaderValue(value=" + this.f83504a + ", params=" + this.f83505b + ')';
    }

    public /* synthetic */ HeaderValue(String r3, List r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L5;
        r4 = CollectionsKt.n();
    L5:
        this(r3, r4);
    }
}
