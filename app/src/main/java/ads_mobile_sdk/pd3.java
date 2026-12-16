package ads_mobile_sdk;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lads_mobile_sdk/pd3;", "", "", "a", "Ljava/lang/String;", "adapterClassName", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "adapterVersion", "c", "sdkVersion", "d", "signals", "e", "signalErrorMessage", "", "f", "Ljava/lang/Integer;", "signalErrorCode", "", "g", "Ljava/lang/Long;", "latency", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class pd3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("name")
    @JvmField
    @Nullable
    public final String f12282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("adapter_version")
    @JvmField
    @Nullable
    public final String f12283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("sdk_version")
    @JvmField
    @Nullable
    public final String f12284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("signals")
    @JvmField
    @Nullable
    public String f12285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("signal_error")
    @JvmField
    @Nullable
    public String f12286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("signal_error_code")
    @JvmField
    @Nullable
    public Integer f12287f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("latency")
    @JvmField
    @Nullable
    public Long f12288g;

    public pd3() {
        String r3 = null;
        String r4 = null;
        String r5 = null;
        String r6 = null;
        this(r3, r4, r5, r6, null, 127);
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof pd3) == true) goto L8;
        return false;
    L8:
        pd3 r6 = (pd3) r5;
        if (Intrinsics.c(this.f12282a, r6.f12282a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f12283b, r6.f12283b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f12284c, r6.f12284c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f12285d, r6.f12285d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f12286e, r6.f12286e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f12287f, r6.f12287f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.f12288g, r6.f12288g) == true) goto L29;
        return false;
    L29:
        return true;
    }

    public final int hashCode() {
        String r3 = this.f12282a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.f12283b;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.f12284c;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        String r13 = this.f12285d;
        if (r13 != null) goto L17;
        int r14 = 0;
    L18:
        int r15 = (r12 + r14) * 31;
        String r16 = this.f12286e;
        if (r16 != null) goto L21;
        int r17 = 0;
    L22:
        int r18 = (r15 + r17) * 31;
        Integer r19 = this.f12287f;
        if (r19 != null) goto L25;
        int r20 = 0;
    L26:
        int r21 = (r18 + r20) * 31;
        Long r22 = this.f12288g;
        if (r22 == null) goto L31;
        r4 = r22.hashCode();
    L31:
        return r21 + r4;
    L25:
        r20 = r19.hashCode();
        goto L26
    L21:
        r17 = r16.hashCode();
        goto L22
    L17:
        r14 = r13.hashCode();
        goto L18
    L13:
        r11 = r10.hashCode();
        goto L14
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        return "RtbAdapterData(adapterClassName=" + this.f12282a + ", adapterVersion=" + this.f12283b + ", sdkVersion=" + this.f12284c + ", signals=" + this.f12285d + ", signalErrorMessage=" + this.f12286e + ", signalErrorCode=" + this.f12287f + ", latency=" + this.f12288g + ")";
    }

    public /* synthetic */ pd3(String r11, String r12, String r13, String r14, Integer r15, int r16) {
        if ((r16 & 1) == 0) goto L5;
        String r3 = null;
    L7:
        if ((r16 & 2) == 0) goto L9;
        String r4 = null;
    L11:
        if ((r16 & 4) == 0) goto L13;
        String r5 = null;
    L15:
        if ((r16 & 16) == 0) goto L17;
        String r7 = null;
    L19:
        if ((r16 & 32) == 0) goto L21;
        Integer r8 = null;
    L22:
        this(r3, r4, r5, null, r7, r8, null);
        return;
    L21:
        r8 = r15;
        goto L22
    L17:
        r7 = r14;
        goto L19
    L13:
        r5 = r13;
        goto L15
    L9:
        r4 = r12;
        goto L11
    L5:
        r3 = r11;
        goto L7
    }

    public pd3(String r3, String r4, String r5, String r6, String r7, Integer r8, Long r9) {
        this.f12282a = r3;
        this.f12283b = r4;
        this.f12284c = r5;
        this.f12285d = r6;
        this.f12286e = r7;
        this.f12287f = r8;
        this.f12288g = r9;
    }
}
