package com.google.android.gms.ads.mediation;

import android.os.Bundle;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bg\u0018\u0000 \u00072\u00020\u0001:\u0002\u0006\u0007J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/google/android/gms/ads/mediation/MediationAdapter;", "Lcom/google/android/gms/ads/mediation/MediationExtrasReceiver;", "onDestroy", "", "onPause", "onResume", "AdapterInfoBuilder", "Companion", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface MediationAdapter extends MediationExtrasReceiver {
    public static final int CAPABILITIES_DELAYED_IMPRESSIONS = 1;
    public static final int CAPABILITIES_FLOOR_CPM = 2;
    public static final int CAPABILITIES_RETURNS_CPM = 4;

    @NotNull
    public static final Companion Companion = null;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/google/android/gms/ads/mediation/MediationAdapter$AdapterInfoBuilder;", "", "", "capabilities", "setCapabilities", "(I)Lcom/google/android/gms/ads/mediation/MediationAdapter$AdapterInfoBuilder;", "Landroid/os/Bundle;", InAppPurchaseConstants.METHOD_BUILD, "()Landroid/os/Bundle;", "<init>", "()V", "Companion", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    @SourceDebugExtension
    public static final class AdapterInfoBuilder {

        @NotNull
        public static final Companion Companion = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f33438a;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/google/android/gms/ads/mediation/MediationAdapter$AdapterInfoBuilder$Companion;", "", "()V", "CAPABILITIES", "", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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

        public AdapterInfoBuilder() {
        }

        @NotNull
        public final Bundle build() {
            Bundle r3 = new Bundle();
            r3.putInt("capabilities", this.f33438a);
            return r3;
        }

        @NotNull
        public final AdapterInfoBuilder setCapabilities(int r3) {
            this.f33438a = r3;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/google/android/gms/ads/mediation/MediationAdapter$Companion;", "", "", "CAPABILITIES_DELAYED_IMPRESSIONS", "I", "CAPABILITIES_FLOOR_CPM", "CAPABILITIES_RETURNS_CPM", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        public static final int CAPABILITIES_DELAYED_IMPRESSIONS = 1;
        public static final int CAPABILITIES_FLOOR_CPM = 2;
        public static final int CAPABILITIES_RETURNS_CPM = 4;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f33439a = null;

        static {
            f33439a = new Companion();
        }

        private Companion() {
        }
    }

    static {
        Companion = Companion.f33439a;
    }

    void onDestroy();

    void onPause();

    void onResume();
}
