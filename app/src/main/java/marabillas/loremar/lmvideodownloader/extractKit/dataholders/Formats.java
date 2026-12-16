package marabillas.loremar.lmvideodownloader.extractKit.dataholders;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0092\u0001\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010!\u001a\u0004\b\"\u0010\u001a\"\u0004\b#\u0010$R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010!\u001a\u0004\b%\u0010\u001a\"\u0004\b&\u0010$R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010!\u001a\u0004\b(\u0010\u001a\"\u0004\b)\u0010$R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u0016R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0006¢\u0006\f\n\u0004\b-\u0010+\u001a\u0004\b.\u0010\u0016R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0006¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b*\u0010\u0016R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00068\u0006¢\u0006\f\n\u0004\b(\u0010+\u001a\u0004\b-\u0010\u0016R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010/\u001a\u0004\b4\u00101\"\u0004\b5\u00103R$\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010/\u001a\u0004\b6\u00101\"\u0004\b7\u00103¨\u00068"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Formats;", "", "", "title", "url", "src", "", "Lcom/rocks/video/downloader/extractKit/dataholders/VideoResource;", "videoData", "Lcom/rocks/video/downloader/extractKit/dataholders/ImageResource;", "imageData", "Lcom/rocks/video/downloader/extractKit/dataholders/AudioResource;", "audioData", "Lio/ktor/http/Cookie;", "cookies", "", "selectedVideoIndex", "selectedAudioIndex", "selectedThumbnailIndex", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "a", "()Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Formats;", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_MANIFEST, "c", "g", CampaignEx.JSON_KEY_AD_K, "d", "Ljava/util/List;", "j", "e", "f", "Ljava/lang/Integer;", "getSelectedVideoIndex", "()Ljava/lang/Integer;", "setSelectedVideoIndex", "(Ljava/lang/Integer;)V", "getSelectedAudioIndex", "setSelectedAudioIndex", "getSelectedThumbnailIndex", "setSelectedThumbnailIndex", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Formats {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f95379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f95380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f95381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f95382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f95383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f95384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f95385g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Integer f95386h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Integer f95387i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Integer f95388j;

    public Formats(String r3, String r4, String r5, List r6, List r7, List r8, List r9, Integer r10, Integer r11, Integer r12) {
        Intrinsics.h(r3, "title");
        Intrinsics.h(r4, "url");
        Intrinsics.h(r5, "src");
        Intrinsics.h(r6, "videoData");
        Intrinsics.h(r7, "imageData");
        Intrinsics.h(r8, "audioData");
        Intrinsics.h(r9, "cookies");
        this.f95379a = r3;
        this.f95380b = r4;
        this.f95381c = r5;
        this.f95382d = r6;
        this.f95383e = r7;
        this.f95384f = r8;
        this.f95385g = r9;
        this.f95386h = r10;
        this.f95387i = r11;
        this.f95388j = r12;
    }

    public static /* synthetic */ Formats c(Formats r3, String r4, String r5, String r6, List r7, List r8, List r9, List r10, Integer r11, Integer r12, Integer r13, int r14, Object r15) {
        if ((r14 & 1) == 0) goto L6;
        r4 = r3.f95379a;
    L6:
        if ((r14 & 2) == 0) goto L9;
        r5 = r3.f95380b;
    L9:
        if ((r14 & 4) == 0) goto L12;
        r6 = r3.f95381c;
    L12:
        if ((r14 & 8) == 0) goto L15;
        r7 = r3.f95382d;
    L15:
        if ((r14 & 16) == 0) goto L18;
        r8 = r3.f95383e;
    L18:
        if ((r14 & 32) == 0) goto L21;
        r9 = r3.f95384f;
    L21:
        if ((r14 & 64) == 0) goto L24;
        r10 = r3.f95385g;
    L24:
        if ((r14 & 128) == 0) goto L27;
        r11 = r3.f95386h;
    L27:
        if ((r14 & 256) == 0) goto L30;
        r12 = r3.f95387i;
    L30:
        if ((r14 & 512) == 0) goto L32;
        r13 = r3.f95388j;
    L32:
        Integer r16 = r12;
        Integer r17 = r13;
        List r18 = r10;
        Integer r19 = r11;
        List r20 = r8;
        List r21 = r9;
        String r22 = r6;
        List r23 = r7;
        return r3.b(r4, r5, r22, r23, r20, r21, r18, r19, r16, r17);
    }

    public final List a() {
        return this.f95382d;
    }

    public final Formats b(String r13, String r14, String r15, List r16, List r17, List r18, List r19, Integer r20, Integer r21, Integer r22) {
        Intrinsics.h(r13, "title");
        Intrinsics.h(r14, "url");
        Intrinsics.h(r15, "src");
        Intrinsics.h(r16, "videoData");
        Intrinsics.h(r17, "imageData");
        Intrinsics.h(r18, "audioData");
        Intrinsics.h(r19, "cookies");
        return new Formats(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22);
    }

    public final List d() {
        return this.f95384f;
    }

    public final List e() {
        return this.f95385g;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Formats) == true) goto L8;
        return false;
    L8:
        Formats r6 = (Formats) r5;
        if (Intrinsics.c(this.f95379a, r6.f95379a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f95380b, r6.f95380b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f95381c, r6.f95381c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f95382d, r6.f95382d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f95383e, r6.f95383e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f95384f, r6.f95384f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.f95385g, r6.f95385g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.f95386h, r6.f95386h) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.f95387i, r6.f95387i) == true) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.f95388j, r6.f95388j) == true) goto L38;
        return false;
    L38:
        return true;
    }

    public final List f() {
        return this.f95383e;
    }

    public final String g() {
        return this.f95381c;
    }

    public final String h() {
        return this.f95379a;
    }

    public int hashCode() {
        int r3 = ((((((((((((this.f95379a.hashCode() * 31) + this.f95380b.hashCode()) * 31) + this.f95381c.hashCode()) * 31) + this.f95382d.hashCode()) * 31) + this.f95383e.hashCode()) * 31) + this.f95384f.hashCode()) * 31) + this.f95385g.hashCode()) * 31;
        Integer r4 = this.f95386h;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        Integer r8 = this.f95387i;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (r7 + r9) * 31;
        Integer r11 = this.f95388j;
        if (r11 == null) goto L15;
        r5 = r11.hashCode();
    L15:
        return r10 + r5;
    L9:
        r9 = r8.hashCode();
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final String i() {
        return this.f95380b;
    }

    public final List j() {
        return this.f95382d;
    }

    public final void k(String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f95381c = r3;
    }

    public final void l(String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f95379a = r3;
    }

    public final void m(String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f95380b = r3;
    }

    public String toString() {
        return "Formats(title=" + this.f95379a + ", url=" + this.f95380b + ", src=" + this.f95381c + ", videoData=" + this.f95382d + ", imageData=" + this.f95383e + ", audioData=" + this.f95384f + ", cookies=" + this.f95385g + ", selectedVideoIndex=" + this.f95386h + ", selectedAudioIndex=" + this.f95387i + ", selectedThumbnailIndex=" + this.f95388j + ")";
    }

    public /* synthetic */ Formats(String r3, String r4, String r5, List r6, List r7, List r8, List r9, Integer r10, Integer r11, Integer r12, int r13, DefaultConstructorMarker r14) {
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
        r6 = new ArrayList();
    L15:
        if ((r13 & 16) == 0) goto L18;
        r7 = new ArrayList();
    L18:
        if ((r13 & 32) == 0) goto L21;
        r8 = new ArrayList();
    L21:
        if ((r13 & 64) == 0) goto L24;
        r9 = new ArrayList();
    L24:
        if ((r13 & 128) == 0) goto L27;
        r10 = null;
    L27:
        if ((r13 & 256) == 0) goto L30;
        r11 = null;
    L30:
        if ((r13 & 512) == 0) goto L33;
        Integer r15 = null;
    L32:
        Integer r16 = r11;
        Integer r17 = r10;
        List r18 = r9;
        List r19 = r8;
        List r20 = r7;
        List r21 = r6;
        String r22 = r5;
        this(r3, r4, r22, r21, r20, r19, r18, r17, r16, r15);
        return;
    L33:
        r15 = r12;
        goto L32
    }
}
