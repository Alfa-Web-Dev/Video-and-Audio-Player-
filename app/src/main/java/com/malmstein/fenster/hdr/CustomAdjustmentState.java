package com.malmstein.fenster.hdr;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0013\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u001a\u0004\b\u0005\u0010\b\"\u0004\b\r\u0010\nR\"\u0010\u0011\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\u0010\u0010\nR\"\u0010\u0014\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0006\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR\"\u0010\u0016\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0015\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/malmstein/fenster/hdr/CustomAdjustmentState;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "a", "()F", "e", "(F)V", "brightness", "c", "f", "contrast", "d", "g", "saturation", "getSharpness", CmcdData.STREAMING_FORMAT_HLS, "sharpness", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "temperature", "texture_library_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomAdjustmentState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CustomAdjustmentState f50582a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static float f50583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static float f50584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static float f50585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static float f50586e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static float f50587f;

    static {
        f50582a = new CustomAdjustmentState();
        f50584c = 1.0f;
        f50585d = 1.0f;
    }

    private CustomAdjustmentState() {
    }

    public final float a() {
        return f50583b;
    }

    public final float b() {
        return f50584c;
    }

    public final float c() {
        return f50585d;
    }

    public final float d() {
        return f50587f;
    }

    public final void e(float r3) {
        f50583b = r3;
    }

    public final void f(float r3) {
        f50584c = r3;
    }

    public final void g(float r3) {
        f50585d = r3;
    }

    public final void h(float r3) {
        f50586e = r3;
    }

    public final void i(float r3) {
        f50587f = r3;
    }
}
