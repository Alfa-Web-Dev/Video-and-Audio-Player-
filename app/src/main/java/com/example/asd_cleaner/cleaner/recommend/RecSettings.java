package com.example.asd_cleaner.cleaner.recommend;

import android.content.Context;
import com.example.asd_cleaner.cleaner.utils.PreferencesManager;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/example/asd_cleaner/cleaner/recommend/RecSettings;", "", "", "largeVideoMb", "voiceMonths", "<init>", "(II)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "Companion", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecSettings {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Companion f27270c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f27271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f27272b;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/example/asd_cleaner/cleaner/recommend/RecSettings$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/example/asd_cleaner/cleaner/recommend/RecSettings;", "a", "(Landroid/content/Context;)Lcom/example/asd_cleaner/cleaner/recommend/RecSettings;", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final RecSettings a(Context r6) {
            Intrinsics.h(r6, "context");
            PreferencesManager r3 = PreferencesManager.f27349a;
            return new RecSettings(r3.a(r6, "filter_video", 1), r3.a(r6, "filter_audio", 1));
        }

        private Companion() {
        }
    }

    static {
        f27270c = new Companion(null);
    }

    public RecSettings(int r3, int r4) {
        this.f27271a = r3;
        this.f27272b = r4;
    }

    public final int a() {
        return this.f27271a;
    }

    public final int b() {
        return this.f27272b;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof RecSettings) == true) goto L8;
        return false;
    L8:
        RecSettings r6 = (RecSettings) r5;
        if (this.f27271a == r6.f27271a) goto L12;
        return false;
    L12:
        if (this.f27272b == r6.f27272b) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f27271a) * 31) + Integer.hashCode(this.f27272b);
    }

    public String toString() {
        return "RecSettings(largeVideoMb=" + this.f27271a + ", voiceMonths=" + this.f27272b + ")";
    }
}
