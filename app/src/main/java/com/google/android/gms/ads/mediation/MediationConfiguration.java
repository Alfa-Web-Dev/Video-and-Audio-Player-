package com.google.android.gms.ads.mediation;

import android.os.Bundle;
import com.google.android.gms.ads.AdFormat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/google/android/gms/ads/mediation/MediationConfiguration;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/google/android/gms/ads/AdFormat;", "a", "Lcom/google/android/gms/ads/AdFormat;", "getFormat", "()Lcom/google/android/gms/ads/AdFormat;", IjkMediaMeta.IJKM_KEY_FORMAT, "Landroid/os/Bundle;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/os/Bundle;", "getServerParameters", "()Landroid/os/Bundle;", "serverParameters", "<init>", "(Lcom/google/android/gms/ads/AdFormat;Landroid/os/Bundle;)V", "Companion", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class MediationConfiguration {

    @NotNull
    public static final String CUSTOM_EVENT_SERVER_PARAMETER_FIELD = "parameter";

    @NotNull
    public static final Companion Companion = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AdFormat f33461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Bundle f33462b;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/google/android/gms/ads/mediation/MediationConfiguration$Companion;", "", "()V", "CUSTOM_EVENT_SERVER_PARAMETER_FIELD", "", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(0);
    }

    public MediationConfiguration(@NotNull AdFormat r3, @NotNull Bundle r4) {
        Intrinsics.h(r3, IjkMediaMeta.IJKM_KEY_FORMAT);
        Intrinsics.h(r4, "serverParameters");
        this.f33461a = r3;
        this.f33462b = r4;
    }

    public boolean equals(@Nullable Object r3) {
        if ((r3 instanceof MediationConfiguration) == false) goto L10;
        MediationConfiguration r4 = (MediationConfiguration) r3;
        if (this.f33461a == r4.f33461a) goto L7;
        return false;
    L7:
        if (Intrinsics.c(this.f33462b, r4.f33462b) == false) goto L13;
        return true;
    L13:
        return false;
    L10:
        return false;
    }

    @NotNull
    public final AdFormat getFormat() {
        return this.f33461a;
    }

    @NotNull
    public final Bundle getServerParameters() {
        return this.f33462b;
    }
}
