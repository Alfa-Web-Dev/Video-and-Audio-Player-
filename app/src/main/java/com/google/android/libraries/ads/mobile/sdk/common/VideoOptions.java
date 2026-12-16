package com.google.android.libraries.ads.mobile.sdk.common;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Objects;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\u000eJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\u000b\u0010\tR\u0017\u0010\r\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\u0007\u001a\u0004\b\u0006\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/VideoOptions;", "", "", "hashCode", "()I", "", "a", "Z", "c", "()Z", "startMuted", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "customControlsRequested", "clickToExpandRequested", "Builder", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class VideoOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f33784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f33785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f33786c;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/VideoOptions$Builder;", "", "<init>", "()V", "", "startMuted", "d", "(Z)Lcom/google/android/libraries/ads/mobile/sdk/common/VideoOptions$Builder;", "customControlsRequested", "c", "clickToExpandRequested", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/google/android/libraries/ads/mobile/sdk/common/VideoOptions;", "a", "()Lcom/google/android/libraries/ads/mobile/sdk/common/VideoOptions;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f33787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f33788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f33789c;

        public Builder() {
            this.f33787a = true;
        }

        public final VideoOptions a() {
            return new VideoOptions(this.f33787a, this.f33788b, this.f33789c, 0);
        }

        public final Builder b(boolean r3) {
            this.f33789c = r3;
            return this;
        }

        public final Builder c(boolean r3) {
            this.f33788b = r3;
            return this;
        }

        public final Builder d(boolean r3) {
            this.f33787a = r3;
            return this;
        }
    }

    public /* synthetic */ VideoOptions(boolean r3, boolean r4, boolean r5, int r6) {
        this(r3, r4, r5);
    }

    public final boolean a() {
        return this.f33786c;
    }

    public final boolean b() {
        return this.f33785b;
    }

    public final boolean c() {
        return this.f33784a;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Boolean.valueOf(this.f33784a), Boolean.valueOf(this.f33785b), Boolean.valueOf(this.f33786c)});
    }

    private VideoOptions(boolean r3, boolean r4, boolean r5) {
        this.f33784a = r3;
        this.f33785b = r4;
        this.f33786c = r5;
    }
}
