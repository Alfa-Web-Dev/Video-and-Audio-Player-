package com.example.common_player.subtitle_translation;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/example/common_player/subtitle_translation/LanguageOption;", "", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "displayName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LanguageOption {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29943b;

    public LanguageOption(String r3, String r4) {
        Intrinsics.h(r3, TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE);
        Intrinsics.h(r4, "displayName");
        this.f29942a = r3;
        this.f29943b = r4;
    }

    public final String a() {
        return this.f29942a;
    }

    public final String b() {
        return this.f29943b;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof LanguageOption) == true) goto L8;
        return false;
    L8:
        LanguageOption r6 = (LanguageOption) r5;
        if (Intrinsics.c(this.f29942a, r6.f29942a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f29943b, r6.f29943b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.f29942a.hashCode() * 31) + this.f29943b.hashCode();
    }

    public String toString() {
        return "LanguageOption(code=" + this.f29942a + ", displayName=" + this.f29943b + ")";
    }
}
