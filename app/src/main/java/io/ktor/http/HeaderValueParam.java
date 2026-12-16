package io.ktor.http;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0014\u0010\u000f¨\u0006\u0015"}, d2 = {"Lio/ktor/http/HeaderValueParam;", "", "", "name", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, InAppPurchaseConstants.METHOD_TO_STRING, "Ljava/lang/String;", "c", "d", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class HeaderValueParam {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f83507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f83508b;

    public HeaderValueParam(String r3, String r4) {
        Intrinsics.h(r3, "name");
        Intrinsics.h(r4, "value");
        this.f83507a = r3;
        this.f83508b = r4;
    }

    public final String a() {
        return this.f83507a;
    }

    public final String b() {
        return this.f83508b;
    }

    public final String c() {
        return this.f83507a;
    }

    public final String d() {
        return this.f83508b;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof HeaderValueParam) == false) goto L9;
        HeaderValueParam r5 = (HeaderValueParam) r4;
        if (StringsKt.L(r5.f83507a, this.f83507a, true) == true) goto L7;
        return false;
    L7:
        if (StringsKt.L(r5.f83508b, this.f83508b, true) == false) goto L12;
        return true;
    L12:
        return false;
    L9:
        return false;
    }

    public int hashCode() {
        String r3 = this.f83507a;
        Locale r4 = Locale.ROOT;
        String r5 = r3.toLowerCase(r4);
        Intrinsics.g(r5, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        int r6 = r5.hashCode();
        String r7 = this.f83508b.toLowerCase(r4);
        Intrinsics.g(r7, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return r6 + ((r6 * 31) + r7.hashCode());
    }

    public String toString() {
        return "HeaderValueParam(name=" + this.f83507a + ", value=" + this.f83508b + ')';
    }
}
