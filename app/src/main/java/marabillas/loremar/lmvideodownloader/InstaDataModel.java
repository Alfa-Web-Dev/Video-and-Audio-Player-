package marabillas.loremar.lmvideodownloader;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0019\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u001a\u0010\rR\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u001b\u0010\rR\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u001c\u0010\r¨\u0006\u001d"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/InstaDataModel;", "", "", "audio", "videoQuality1", "videoQuality2", "videoQuality3", "videoQuality4", "videoQuality5", "x1080", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "e", "f", "g", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InstaDataModel {

    @SerializedName("Audio")
    @NotNull
    private final String audio;

    @SerializedName("Video Quality 720")
    @NotNull
    private final String videoQuality1;

    @SerializedName("Video Quality 640")
    @NotNull
    private final String videoQuality2;

    @SerializedName("Video Quality 540")
    @NotNull
    private final String videoQuality3;

    @SerializedName("Video Quality 480")
    @NotNull
    private final String videoQuality4;

    @SerializedName("Video Quality 360")
    @NotNull
    private final String videoQuality5;

    @SerializedName("1080")
    @NotNull
    private final String x1080;

    public InstaDataModel() {
        String r3 = null;
        String r4 = null;
        String r5 = null;
        String r6 = null;
        String r7 = null;
        String r8 = null;
        String r9 = null;
        this(r3, r4, r5, r6, r7, r8, r9, 127, null);
    }

    public final String a() {
        return this.audio;
    }

    public final String b() {
        return this.videoQuality1;
    }

    public final String c() {
        return this.videoQuality2;
    }

    public final String d() {
        return this.videoQuality3;
    }

    public final String e() {
        return this.videoQuality4;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof InstaDataModel) == true) goto L8;
        return false;
    L8:
        InstaDataModel r6 = (InstaDataModel) r5;
        if (Intrinsics.c(this.audio, r6.audio) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.videoQuality1, r6.videoQuality1) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.videoQuality2, r6.videoQuality2) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.videoQuality3, r6.videoQuality3) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.videoQuality4, r6.videoQuality4) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.videoQuality5, r6.videoQuality5) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.x1080, r6.x1080) == true) goto L29;
        return false;
    L29:
        return true;
    }

    public final String f() {
        return this.videoQuality5;
    }

    public final String g() {
        return this.x1080;
    }

    public int hashCode() {
        return (((((((((((this.audio.hashCode() * 31) + this.videoQuality1.hashCode()) * 31) + this.videoQuality2.hashCode()) * 31) + this.videoQuality3.hashCode()) * 31) + this.videoQuality4.hashCode()) * 31) + this.videoQuality5.hashCode()) * 31) + this.x1080.hashCode();
    }

    public String toString() {
        return "InstaDataModel(audio=" + this.audio + ", videoQuality1=" + this.videoQuality1 + ", videoQuality2=" + this.videoQuality2 + ", videoQuality3=" + this.videoQuality3 + ", videoQuality4=" + this.videoQuality4 + ", videoQuality5=" + this.videoQuality5 + ", x1080=" + this.x1080 + ")";
    }

    public InstaDataModel(String r3, String r4, String r5, String r6, String r7, String r8, String r9) {
        Intrinsics.h(r3, "audio");
        Intrinsics.h(r4, "videoQuality1");
        Intrinsics.h(r5, "videoQuality2");
        Intrinsics.h(r6, "videoQuality3");
        Intrinsics.h(r7, "videoQuality4");
        Intrinsics.h(r8, "videoQuality5");
        Intrinsics.h(r9, "x1080");
        this.audio = r3;
        this.videoQuality1 = r4;
        this.videoQuality2 = r5;
        this.videoQuality3 = r6;
        this.videoQuality4 = r7;
        this.videoQuality5 = r8;
        this.x1080 = r9;
    }

    public /* synthetic */ InstaDataModel(String r3, String r4, String r5, String r6, String r7, String r8, String r9, int r10, DefaultConstructorMarker r11) {
        if ((r10 & 1) == 0) goto L6;
        r3 = "";
    L6:
        if ((r10 & 2) == 0) goto L9;
        r4 = "";
    L9:
        if ((r10 & 4) == 0) goto L12;
        r5 = "";
    L12:
        if ((r10 & 8) == 0) goto L15;
        r6 = "";
    L15:
        if ((r10 & 16) == 0) goto L18;
        r7 = "";
    L18:
        if ((r10 & 32) == 0) goto L21;
        r8 = "";
    L21:
        if ((r10 & 64) == 0) goto L24;
        String r12 = "";
    L23:
        String r13 = r8;
        String r14 = r7;
        String r15 = r6;
        String r16 = r5;
        String r17 = r4;
        this(r3, r17, r16, r15, r14, r13, r12);
        return;
    L24:
        r12 = r9;
        goto L23
    }
}
