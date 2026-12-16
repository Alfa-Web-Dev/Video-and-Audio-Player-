package com.rocks.themelibrary;

import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00018\u0000H\u0082@¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH&¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b\u0014\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/rocks/themelibrary/AsyncTaskCoroutine;", "T", "Lkotlinx/coroutines/CoroutineScope;", "", "delay", "<init>", "(J)V", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "result", "", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/Object;)V", "Lkotlinx/coroutines/Job;", "j", "()Lkotlinx/coroutines/Job;", "f", "()Ljava/lang/Object;", CmcdData.STREAM_TYPE_LIVE, "()V", CampaignEx.JSON_KEY_AD_K, "a", "J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/coroutines/Job;", "job", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AsyncTaskCoroutine<T> implements CoroutineScope {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f74193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Job f74194b;

    public AsyncTaskCoroutine(long r3) {
        this.f74193a = r3;
        this.f74194b = JobKt.b(null, 1, null);
    }

    public static /* synthetic */ void a(AsyncTaskCoroutine r3, Object r4) {
        i(r3, r4);
    }

    public static final /* synthetic */ Object b(AsyncTaskCoroutine r3, Continuation r4) {
        return r3.g(r4);
    }

    public static final /* synthetic */ void c(AsyncTaskCoroutine r3, Object r4) {
        r3.h(r4);
    }

    public static final /* synthetic */ long e(AsyncTaskCoroutine r3) {
        return r3.f74193a;
    }

    private final Object g(Continuation r4) {
        return BuildersKt.g(Dispatchers.b(), new AsyncTaskCoroutine$doSomeBackgroundWork$2(this, null), r4);
    }

    private final void h(final Object r3) {
        new Handler(Looper.getMainLooper()).post(new f(this, r3));
    }

    private static final void i(AsyncTaskCoroutine r3, Object r4) {
        r3.k(r4);
    }

    public abstract Object f();

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return Dispatchers.a().plus(this.f74194b);
    }

    public final Job j() {
        return BuildersKt.d(this, null, null, new AsyncTaskCoroutine$execute$1(this, null), 3, null);
    }

    public abstract void k(Object r3);

    public abstract void l();

    public /* synthetic */ AsyncTaskCoroutine(long r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L5;
        r3 = 0;
    L5:
        this(r3);
    }
}
