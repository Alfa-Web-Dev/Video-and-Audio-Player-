package com.google.android.libraries.ads.mobile.sdk.initialization;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u000eR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/initialization/AdapterStatus;", "", "description", "", "getDescription", "()Ljava/lang/String;", "initializationState", "Lcom/google/android/libraries/ads/mobile/sdk/initialization/AdapterStatus$InitializationState;", "getInitializationState", "()Lcom/google/android/libraries/ads/mobile/sdk/initialization/AdapterStatus$InitializationState;", "latency", "", "getLatency", "()I", "InitializationState", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface AdapterStatus {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/initialization/AdapterStatus$InitializationState;", "", "", "a", "I", "getState", "()I", "state", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "e", "f", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final enum InitializationState extends Enum<InitializationState> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final InitializationState f33833b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final InitializationState f33834c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final InitializationState f33835d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final InitializationState f33836e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final InitializationState f33837f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ InitializationState[] f33838g = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f33839a;

        static {
            InitializationState r3 = new InitializationState("NOT_STARTED", 0, 0);
            f33833b = r3;
            InitializationState r4 = new InitializationState("INITIALIZING", 1, 1);
            f33834c = r4;
            InitializationState r5 = new InitializationState("COMPLETE", 2, 2);
            f33835d = r5;
            InitializationState r6 = new InitializationState("TIMED_OUT", 3, 3);
            f33836e = r6;
            InitializationState r7 = new InitializationState("FAILED", 4, 4);
            f33837f = r7;
            InitializationState[] r8 = {r3, r4, r5, r6, r7};
            f33838g = r8;
            EnumEntriesKt.a(r8);
        }

        private InitializationState(String r3, int r4, int r5) {
            super(r3, r4);
            this.f33839a = r5;
        }

        public static InitializationState[] values() {
            return (InitializationState[]) f33838g.clone();
        }
    }

    String getDescription();

    InitializationState getInitializationState();

    int getLatency();
}
