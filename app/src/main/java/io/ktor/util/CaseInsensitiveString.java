package io.ktor.util;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lio/ktor/util/CaseInsensitiveString;", "", "", HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT, "<init>", "(Ljava/lang/String;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "hash", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CaseInsensitiveString {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f83842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f83843b;

    public CaseInsensitiveString(String r3) {
        Intrinsics.h(r3, HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT);
        this.f83842a = r3;
        String r4 = r3.toLowerCase(Locale.ROOT);
        Intrinsics.g(r4, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        this.f83843b = r4.hashCode();
    }

    public final String a() {
        return this.f83842a;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof CaseInsensitiveString) == false) goto L5;
        CaseInsensitiveString r5 = (CaseInsensitiveString) r4;
    L7:
        if (r5 == null) goto L13;
        String r6 = r5.f83842a;
        if (r6 == null) goto L13;
        if (StringsKt.L(r6, this.f83842a, true) != true) goto L13;
        return true;
    L13:
        return false;
    L5:
        r5 = null;
        goto L7
    }

    public int hashCode() {
        return this.f83843b;
    }

    public String toString() {
        return this.f83842a;
    }
}
