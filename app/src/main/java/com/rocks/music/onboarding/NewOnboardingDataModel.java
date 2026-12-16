package com.rocks.music.onboarding;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0014\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/rocks/music/onboarding/NewOnboardingDataModel;", "", "", "title", CampaignEx.JSON_KEY_DESC, "", "image", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NewOnboardingDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f67154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f67155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f67156c;

    public NewOnboardingDataModel(String r3, String r4, int r5) {
        Intrinsics.h(r3, "title");
        Intrinsics.h(r4, CampaignEx.JSON_KEY_DESC);
        this.f67154a = r3;
        this.f67155b = r4;
        this.f67156c = r5;
    }

    public final String a() {
        return this.f67155b;
    }

    public final int b() {
        return this.f67156c;
    }

    public final String c() {
        return this.f67154a;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof NewOnboardingDataModel) == true) goto L8;
        return false;
    L8:
        NewOnboardingDataModel r6 = (NewOnboardingDataModel) r5;
        if (Intrinsics.c(this.f67154a, r6.f67154a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f67155b, r6.f67155b) == true) goto L15;
        return false;
    L15:
        if (this.f67156c == r6.f67156c) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.f67154a.hashCode() * 31) + this.f67155b.hashCode()) * 31) + Integer.hashCode(this.f67156c);
    }

    public String toString() {
        return "NewOnboardingDataModel(title=" + this.f67154a + ", desc=" + this.f67155b + ", image=" + this.f67156c + ")";
    }
}
