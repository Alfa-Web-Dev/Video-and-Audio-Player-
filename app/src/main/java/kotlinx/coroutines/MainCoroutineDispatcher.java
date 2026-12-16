package kotlinx.coroutines;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlinx.coroutines.internal.LimitedDispatcherKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0005¢\u0006\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lkotlinx/coroutines/MainCoroutineDispatcher;", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "()V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "parallelism", "name", "limitedParallelism", "(ILjava/lang/String;)Lkotlinx/coroutines/CoroutineDispatcher;", "n", CmcdData.STREAM_TYPE_LIVE, "()Lkotlinx/coroutines/MainCoroutineDispatcher;", "immediate", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class MainCoroutineDispatcher extends CoroutineDispatcher {
    public MainCoroutineDispatcher() {
    }

    public abstract MainCoroutineDispatcher l();

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public CoroutineDispatcher limitedParallelism(int r3, String r4) {
        LimitedDispatcherKt.a(r3);
        return LimitedDispatcherKt.b(this, r4);
    }

    protected final String n() {
        MainCoroutineDispatcher r3 = Dispatchers.c();
        if (this != r3) goto L14;
        return "Dispatchers.Main";
    L14:
        MainCoroutineDispatcher r4 = r3.l();     // Catch: UnsupportedOperationException -> L9
    L10:
        if (this != r4) goto L13;
        return "Dispatchers.Main.immediate";
    L13:
        return null;
    L9:
        r4 = null;
        goto L10
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public String toString() {
        String r3 = n();
        if (r3 == null) goto L5;
        return r3;
    L5:
        return DebugStringsKt.a(this) + '@' + DebugStringsKt.b(this);
    }
}
