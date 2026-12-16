package kotlinx.serialization.json.internal;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\bJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u0011H\u0016¢\u0006\u0004\b*\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b+\u0010,R*\u00100\u001a\u00020&2\u0006\u0010)\u001a\u00020&8\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010-\u001a\u0004\b+\u0010.\"\u0004\b/\u0010(¨\u00061"}, d2 = {"Lkotlinx/serialization/json/internal/Composer;", "", "Lkotlinx/serialization/json/internal/InternalJsonWriter;", "writer", "<init>", "(Lkotlinx/serialization/json/internal/InternalJsonWriter;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", CampaignEx.JSON_KEY_AD_Q, "c", "d", "p", "", "v", "f", "(C)V", "", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/String;)V", "", CmcdData.STREAMING_FORMAT_HLS, "(F)V", "", "g", "(D)V", "", "e", "(B)V", "", CmcdData.STREAM_TYPE_LIVE, "(S)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(I)V", "", "j", "(J)V", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Z)V", "value", "n", "a", "Lkotlinx/serialization/json/internal/InternalJsonWriter;", "Z", "()Z", "o", "writingFirst", "kotlinx-serialization-json"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class Composer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InternalJsonWriter f93277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f93278b;

    public Composer(InternalJsonWriter r3) {
        Intrinsics.h(r3, "writer");
        this.f93277a = r3;
        this.f93278b = true;
    }

    public final boolean a() {
        return this.f93278b;
    }

    public void b() {
        this.f93278b = true;
    }

    public void c() {
        this.f93278b = false;
    }

    public void d() {
        this.f93278b = false;
    }

    public void e(byte r4) {
        this.f93277a.writeLong(r4);
    }

    public final void f(char r3) {
        this.f93277a.a(r3);
    }

    public void g(double r3) {
        this.f93277a.c(String.valueOf(r3));
    }

    public void h(float r3) {
        this.f93277a.c(String.valueOf(r3));
    }

    public void i(int r4) {
        this.f93277a.writeLong(r4);
    }

    public void j(long r3) {
        this.f93277a.writeLong(r3);
    }

    public final void k(String r3) {
        Intrinsics.h(r3, "v");
        this.f93277a.c(r3);
    }

    public void l(short r4) {
        this.f93277a.writeLong(r4);
    }

    public void m(boolean r3) {
        this.f93277a.c(String.valueOf(r3));
    }

    public void n(String r3) {
        Intrinsics.h(r3, "value");
        this.f93277a.b(r3);
    }

    protected final void o(boolean r3) {
        this.f93278b = r3;
    }

    public void p() {
    }

    public void q() {
    }
}
