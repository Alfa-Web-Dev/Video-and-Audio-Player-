package com.simplemobiletools.filemanager.pro.filterduplicate;

import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \f2\u00020\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/simplemobiletools/filemanager/pro/filterduplicate/FilterDuplicateNativeAdSingeleton;", "", "<init>", "()V", "Lcom/google/android/libraries/ads/mobile/sdk/nativead/NativeAd;", "ad", "", "c", "(Lcom/google/android/libraries/ads/mobile/sdk/nativead/NativeAd;)V", "a", "Lcom/google/android/libraries/ads/mobile/sdk/nativead/NativeAd;", "mNativeAd", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "file-manager_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FilterDuplicateNativeAdSingeleton {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f79241b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static FilterDuplicateNativeAdSingeleton f79242c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NativeAd f79243a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\u0006\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/simplemobiletools/filemanager/pro/filterduplicate/FilterDuplicateNativeAdSingeleton$Companion;", "", "<init>", "()V", "Lcom/simplemobiletools/filemanager/pro/filterduplicate/FilterDuplicateNativeAdSingeleton;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/simplemobiletools/filemanager/pro/filterduplicate/FilterDuplicateNativeAdSingeleton;", "filterDuplicateNativeAdSingeleton", "Lcom/simplemobiletools/filemanager/pro/filterduplicate/FilterDuplicateNativeAdSingeleton;", "a", "c", "(Lcom/simplemobiletools/filemanager/pro/filterduplicate/FilterDuplicateNativeAdSingeleton;)V", "file-manager_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final FilterDuplicateNativeAdSingeleton a() {
            return FilterDuplicateNativeAdSingeleton.a();
        }

        public final FilterDuplicateNativeAdSingeleton b() {
            if (a() != null) goto L5;
            c(new FilterDuplicateNativeAdSingeleton(null));
        L5:
            FilterDuplicateNativeAdSingeleton r3 = a();
            Intrinsics.e(r3);
            return r3;
        }

        public final void c(FilterDuplicateNativeAdSingeleton r3) {
            FilterDuplicateNativeAdSingeleton.b(r3);
        }

        private Companion() {
        }
    }

    static {
        f79241b = new Companion(null);
    }

    public /* synthetic */ FilterDuplicateNativeAdSingeleton(DefaultConstructorMarker r3) {
        this();
    }

    public static final /* synthetic */ FilterDuplicateNativeAdSingeleton a() {
        return f79242c;
    }

    public static final /* synthetic */ void b(FilterDuplicateNativeAdSingeleton r3) {
        f79242c = r3;
    }

    public final void c(NativeAd r3) {
        this.f79243a = r3;
    }

    private FilterDuplicateNativeAdSingeleton() {
    }
}
