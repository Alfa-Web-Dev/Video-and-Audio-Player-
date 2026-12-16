package com.github.kittinunf.fuel.util;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.FilterOutputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007¢\u0006\u0004\b\t\u0010\nJ)\u0010\u0010\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0018\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R'\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/github/kittinunf/fuel/util/ProgressOutputStream;", "Ljava/io/FilterOutputStream;", "Ljava/io/OutputStream;", "stream", "Lkotlin/Function1;", "", "", "Lcom/github/kittinunf/fuel/util/WriteProgress;", "onProgress", "<init>", "(Ljava/io/OutputStream;Lkotlin/jvm/functions/Function1;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "off", "len", "write", "([BII)V", "a", "J", "getPosition", "()J", "setPosition", "(J)V", "position", "Lkotlin/jvm/functions/Function1;", "getOnProgress", "()Lkotlin/jvm/functions/Function1;", "fuel"}, k = 1, mv = {1, 4, 0})
public final class ProgressOutputStream extends FilterOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f32479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f32480b;

    public ProgressOutputStream(OutputStream r3, Function1 r4) {
        Intrinsics.h(r3, "stream");
        Intrinsics.h(r4, "onProgress");
        super(r3);
        this.f32480b = r4;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] r3, int r4, int r5) {
        ((FilterOutputStream) this).out.write(r3, r4, r5);
        long r6 = this.f32479a + ((long) r5);
        this.f32479a = r6;
        this.f32480b.invoke(Long.valueOf(r6));
    }
}
