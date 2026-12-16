package io.ktor.util.pipeline;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import io.ktor.util.KtorDsl;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@KtorDsl
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0003\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004Bi\u0012\u0006\u0010\u0005\u001a\u00028\u0001\u0012H\u0010\u000b\u001aD\u0012@\u0012>\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007j\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\n0\u0006\u0012\u0006\u0010\f\u001a\u00028\u0000\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0015\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0012J\u001b\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00028\u0000H\u0090@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0016RV\u0010\u000b\u001aD\u0012@\u0012>\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007j\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\n0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001aR\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\"\u0010\f\u001a\u00028\u00008\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010&\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006("}, d2 = {"Lio/ktor/util/pipeline/DebugPipelineContext;", "", "TSubject", "TContext", "Lio/ktor/util/pipeline/PipelineContext;", "context", "", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", "", "Lio/ktor/util/pipeline/PipelineInterceptorFunction;", "interceptors", "subject", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "<init>", "(Ljava/lang/Object;Ljava/util/List;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "g", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "initial", "a", "Ljava/util/List;", "c", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "d", "Ljava/lang/Object;", "e", "()Ljava/lang/Object;", "j", "(Ljava/lang/Object;)V", "", "I", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DebugPipelineContext<TSubject, TContext> extends PipelineContext<TSubject, TContext> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f84063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CoroutineContext f84064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f84065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f84066e;

    public DebugPipelineContext(Object r3, List r4, Object r5, CoroutineContext r6) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "interceptors");
        Intrinsics.h(r5, "subject");
        Intrinsics.h(r6, "coroutineContext");
        super(r3);
        this.f84063b = r4;
        this.f84064c = r6;
        this.f84065d = r5;
    }

    public static final /* synthetic */ Object h(DebugPipelineContext r3, Continuation r4) {
        return r3.i(r4);
    }

    private final Object i(Continuation r7) {
        if ((r7 instanceof DebugPipelineContext$proceedLoop$1) == false) goto L7;
        DebugPipelineContext$proceedLoop$1 r3 = (DebugPipelineContext$proceedLoop$1) r7;
        int r4 = r3.f84070w;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.f84070w = r4 - Integer.MIN_VALUE;
    L8:
        Object r8 = r3.f84068u;
        Object r5 = IntrinsicsKt.g();
        int r6 = r3.f84070w;
        if (r6 == 0) goto L14;
        if (r6 != 1) goto L13;
        DebugPipelineContext<TSubject, TContext> r9 = (DebugPipelineContext) r3.f84067t;
        ResultKt.b(r8);
    L15:
        int r10 = r9.f84066e;
        if (r10 == (-1)) goto L22;
        List r11 = r9.f84063b;
        if (r10 >= r11.size()) goto L20;
        Function3 r12 = (Function3) r11.get(r10);
        r9.f84066e = r10 + 1;
        Object r13 = r9.e();
        r3.f84067t = r9;
        r3.f84070w = 1;
        if (r12.invoke(r9, r13, r3) != r5) goto L15;
        return r5;
    L20:
        r9.b();
    L22:
        return r9.e();
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.b(r8);
        r9 = this;
    L7:
        r3 = new DebugPipelineContext$proceedLoop$1(this, r7);
        goto L8
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    public Object a(Object r3, Continuation r4) {
        this.f84066e = 0;
        j(r3);
        return f(r4);
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    public void b() {
        this.f84066e = -1;
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    public Object e() {
        return this.f84065d;
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    public Object f(Continuation r3) {
        int r4 = this.f84066e;
        if (r4 >= 0) goto L7;
        return e();
    L7:
        if (r4 < this.f84063b.size()) goto L11;
        b();
        return e();
    L11:
        return i(r3);
    }

    @Override // io.ktor.util.pipeline.PipelineContext
    public Object g(Object r3, Continuation r4) {
        j(r3);
        return f(r4);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.f84064c;
    }

    public void j(Object r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f84065d = r3;
    }
}
