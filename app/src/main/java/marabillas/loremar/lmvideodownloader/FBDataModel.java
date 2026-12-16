package marabillas.loremar.lmvideodownloader;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u001d\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u001e\u0010\u0010R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u001f\u0010\u0010R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b \u0010\u0010R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b!\u0010\u0010R\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\"\u0010\u0010¨\u0006#"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/FBDataModel;", "", "", "nullX", "x360", "x540", "x720", "x1080", "x144", "x244", "x480", "x640", "xAV", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "c", "e", "g", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getX144", "getX244", "d", "f", CmcdData.STREAMING_FORMAT_HLS, "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FBDataModel {

    @SerializedName("null")
    @NotNull
    private final String nullX;

    @SerializedName("1080")
    @NotNull
    private final String x1080;

    @SerializedName("144")
    @NotNull
    private final String x144;

    @SerializedName("244")
    @NotNull
    private final String x244;

    @SerializedName("360")
    @NotNull
    private final String x360;

    @SerializedName("480")
    @NotNull
    private final String x480;

    @SerializedName("540")
    @NotNull
    private final String x540;

    @SerializedName("640")
    @NotNull
    private final String x640;

    @SerializedName("720")
    @NotNull
    private final String x720;

    @SerializedName("AV")
    @NotNull
    private final String xAV;

    public FBDataModel() {
        String r3 = null;
        String r4 = null;
        String r5 = null;
        String r6 = null;
        String r7 = null;
        String r8 = null;
        String r9 = null;
        String r10 = null;
        String r11 = null;
        String r12 = null;
        this(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
    }

    public final String a() {
        return this.nullX;
    }

    public final String b() {
        return this.x1080;
    }

    public final String c() {
        return this.x360;
    }

    public final String d() {
        return this.x480;
    }

    public final String e() {
        return this.x540;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof FBDataModel) == true) goto L8;
        return false;
    L8:
        FBDataModel r6 = (FBDataModel) r5;
        if (Intrinsics.c(this.nullX, r6.nullX) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.x360, r6.x360) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.x540, r6.x540) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.x720, r6.x720) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.x1080, r6.x1080) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.x144, r6.x144) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.x244, r6.x244) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.x480, r6.x480) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.x640, r6.x640) == true) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.xAV, r6.xAV) == true) goto L38;
        return false;
    L38:
        return true;
    }

    public final String f() {
        return this.x640;
    }

    public final String g() {
        return this.x720;
    }

    public final String h() {
        return this.xAV;
    }

    public int hashCode() {
        return (((((((((((((((((this.nullX.hashCode() * 31) + this.x360.hashCode()) * 31) + this.x540.hashCode()) * 31) + this.x720.hashCode()) * 31) + this.x1080.hashCode()) * 31) + this.x144.hashCode()) * 31) + this.x244.hashCode()) * 31) + this.x480.hashCode()) * 31) + this.x640.hashCode()) * 31) + this.xAV.hashCode();
    }

    public String toString() {
        return "FBDataModel(nullX=" + this.nullX + ", x360=" + this.x360 + ", x540=" + this.x540 + ", x720=" + this.x720 + ", x1080=" + this.x1080 + ", x144=" + this.x144 + ", x244=" + this.x244 + ", x480=" + this.x480 + ", x640=" + this.x640 + ", xAV=" + this.xAV + ")";
    }

    public FBDataModel(String r3, String r4, String r5, String r6, String r7, String r8, String r9, String r10, String r11, String r12) {
        Intrinsics.h(r3, "nullX");
        Intrinsics.h(r4, "x360");
        Intrinsics.h(r5, "x540");
        Intrinsics.h(r6, "x720");
        Intrinsics.h(r7, "x1080");
        Intrinsics.h(r8, "x144");
        Intrinsics.h(r9, "x244");
        Intrinsics.h(r10, "x480");
        Intrinsics.h(r11, "x640");
        Intrinsics.h(r12, "xAV");
        this.nullX = r3;
        this.x360 = r4;
        this.x540 = r5;
        this.x720 = r6;
        this.x1080 = r7;
        this.x144 = r8;
        this.x244 = r9;
        this.x480 = r10;
        this.x640 = r11;
        this.xAV = r12;
    }

    public /* synthetic */ FBDataModel(String r3, String r4, String r5, String r6, String r7, String r8, String r9, String r10, String r11, String r12, int r13, DefaultConstructorMarker r14) {
        if ((r13 & 1) == 0) goto L6;
        r3 = "";
    L6:
        if ((r13 & 2) == 0) goto L9;
        r4 = "";
    L9:
        if ((r13 & 4) == 0) goto L12;
        r5 = "";
    L12:
        if ((r13 & 8) == 0) goto L15;
        r6 = "";
    L15:
        if ((r13 & 16) == 0) goto L18;
        r7 = "";
    L18:
        if ((r13 & 32) == 0) goto L21;
        r8 = "";
    L21:
        if ((r13 & 64) == 0) goto L24;
        r9 = "";
    L24:
        if ((r13 & 128) == 0) goto L27;
        r10 = "";
    L27:
        if ((r13 & 256) == 0) goto L30;
        r11 = "";
    L30:
        if ((r13 & 512) == 0) goto L33;
        String r15 = "";
    L32:
        String r16 = r11;
        String r17 = r10;
        String r18 = r9;
        String r19 = r8;
        String r20 = r7;
        String r21 = r6;
        String r22 = r5;
        String r23 = r4;
        this(r3, r23, r22, r21, r20, r19, r18, r17, r16, r15);
        return;
    L33:
        r15 = r12;
        goto L32
    }
}
