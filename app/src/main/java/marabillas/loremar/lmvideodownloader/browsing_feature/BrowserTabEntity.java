package marabillas.loremar.lmvideodownloader.browsing_feature;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Entity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Entity
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u001d\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0005R\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\t\"\u0004\b\u0015\u0010\u0005R$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0007\u001a\u0004\b\u0017\u0010\t\"\u0004\b\u0018\u0010\u0005R$\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0007\u001a\u0004\b\u001b\u0010\t\"\u0004\b\u001c\u0010\u0005R$\u0010!\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0007\u001a\u0004\b\u001f\u0010\t\"\u0004\b \u0010\u0005R$\u0010$\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0007\u001a\u0004\b\"\u0010\t\"\u0004\b#\u0010\u0005R$\u0010'\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0007\u001a\u0004\b%\u0010\t\"\u0004\b&\u0010\u0005¨\u0006("}, d2 = {"Lmarabillas/loremar/lmvideodownloader/browsing_feature/BrowserTabEntity;", "Ljava/io/Serializable;", "", "url", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "n", "()Ljava/lang/String;", "setUrl", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", CampaignEx.JSON_KEY_AD_K, "()I", "t", "(I)V", "id", "c", "d", "o", "bitmapPath", CmcdData.OBJECT_TYPE_MANIFEST, "u", "title", "e", "j", CmcdData.STREAMING_FORMAT_SS, "favicon", "f", "g", "p", "extra1", CmcdData.STREAMING_FORMAT_HLS, CampaignEx.JSON_KEY_AD_Q, "extra2", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "r", "extra3", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BrowserTabEntity implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f94120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f94121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f94122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f94123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f94124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f94125f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f94126g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f94127h;

    public BrowserTabEntity(String r3) {
        this.f94120a = r3;
        this.f94122c = "";
        this.f94123d = "";
        this.f94124e = "";
        this.f94125f = "";
        this.f94126g = "";
        this.f94127h = "";
    }

    public final String d() {
        return this.f94122c;
    }

    public final String g() {
        return this.f94125f;
    }

    public final String h() {
        return this.f94126g;
    }

    public final String i() {
        return this.f94127h;
    }

    public final String j() {
        return this.f94124e;
    }

    public final int k() {
        return this.f94121b;
    }

    public final String m() {
        return this.f94123d;
    }

    public final String n() {
        return this.f94120a;
    }

    public final void o(String r3) {
        this.f94122c = r3;
    }

    public final void p(String r3) {
        this.f94125f = r3;
    }

    public final void q(String r3) {
        this.f94126g = r3;
    }

    public final void r(String r3) {
        this.f94127h = r3;
    }

    public final void s(String r3) {
        this.f94124e = r3;
    }

    public final void t(int r3) {
        this.f94121b = r3;
    }

    public final void u(String r3) {
        this.f94123d = r3;
    }
}
