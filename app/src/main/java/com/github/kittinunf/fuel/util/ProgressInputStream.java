package com.github.kittinunf.fuel.util;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.FilterInputStream;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\u000e\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001bR'\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/github/kittinunf/fuel/util/ProgressInputStream;", "Ljava/io/FilterInputStream;", "Ljava/io/InputStream;", "stream", "Lkotlin/Function1;", "", "", "Lcom/github/kittinunf/fuel/util/ReadProgress;", "onProgress", "<init>", "(Ljava/io/InputStream;Lkotlin/jvm/functions/Function1;)V", "", "readlimit", "mark", "(I)V", "reset", "()V", "n", "skip", "(J)J", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "off", "len", "read", "([BII)I", "a", "J", "position", "markedPosition", "c", "Lkotlin/jvm/functions/Function1;", "getOnProgress", "()Lkotlin/jvm/functions/Function1;", "fuel"}, k = 1, mv = {1, 4, 0})
public final class ProgressInputStream extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f32476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f32477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function1 f32478c;

    public ProgressInputStream(InputStream r3, Function1 r4) {
        Intrinsics.h(r3, "stream");
        Intrinsics.h(r4, "onProgress");
        super(r3);
        this.f32478c = r4;
        this.f32477b = -1;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int r3) {
        super.mark(r3);
        this.f32477b = this.f32476a;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] r3, int r4, int r5) {
        int r6 = super.read(r3, r4, r5);
        long r7 = this.f32476a + ((long) Math.max(r6, 0));
        this.f32476a = r7;
        this.f32478c.invoke(Long.valueOf(r7));
        return r6;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() {
        super.reset();
        this.f32476a = this.f32477b;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long r3) {
        return super.skip(r3);
    }
}
