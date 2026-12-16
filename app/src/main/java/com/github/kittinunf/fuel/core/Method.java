package com.github.kittinunf.fuel.core;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import cz.msebera.android.httpclient.client.methods.HttpPatch;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/github/kittinunf/fuel/core/Method;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "e", "f", "g", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "fuel"}, k = 1, mv = {1, 4, 0})
public final enum Method extends Enum<Method> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Method f32270b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Method f32271c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Method f32272d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Method f32273e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Method f32274f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Method f32275g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Method f32276h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Method f32277i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ Method[] f32278j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f32279a;

    static {
        Method r3 = new Method("GET", 0, "GET");
        f32270b = r3;
        Method r4 = new Method("HEAD", 1, "HEAD");
        f32271c = r4;
        Method r5 = new Method("POST", 2, "POST");
        f32272d = r5;
        Method r6 = new Method("PUT", 3, "PUT");
        f32273e = r6;
        Method r7 = new Method("DELETE", 4, "DELETE");
        f32274f = r7;
        Method r8 = new Method("OPTIONS", 5, "OPTIONS");
        f32275g = r8;
        Method r9 = new Method("TRACE", 6, "TRACE");
        f32276h = r9;
        Method r10 = new Method(HttpPatch.METHOD_NAME, 7, HttpPatch.METHOD_NAME);
        f32277i = r10;
        f32278j = new Method[]{r3, r4, r5, r6, r7, r8, r9, r10};
    }

    private Method(String r3, int r4, String r5) {
        super(r3, r4);
        this.f32279a = r5;
    }

    public static Method valueOf(String r3) {
        return (Method) Enum.valueOf(Method.class, r3);
    }

    public static Method[] values() {
        return (Method[]) f32278j.clone();
    }

    public final String d() {
        return this.f32279a;
    }
}
