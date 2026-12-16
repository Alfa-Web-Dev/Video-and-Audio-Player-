package io.ktor.utils.io.internal;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.utils.io.LookAheadSuspendSession;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Lio/ktor/utils/io/internal/TerminatedLookAhead;", "Lio/ktor/utils/io/LookAheadSuspendSession;", "<init>", "()V", "", "n", "", CampaignEx.JSON_KEY_AD_Q, "(I)V", "skip", "atLeast", "Ljava/nio/ByteBuffer;", "a", "(II)Ljava/nio/ByteBuffer;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class TerminatedLookAhead implements LookAheadSuspendSession {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final TerminatedLookAhead f84911b = null;

    static {
        f84911b = new TerminatedLookAhead();
    }

    private TerminatedLookAhead() {
    }

    @Override // io.ktor.utils.io.LookAheadSession
    public ByteBuffer a(int r3, int r4) {
        return null;
    }

    @Override // io.ktor.utils.io.LookAheadSuspendSession
    public Object i(int r3, Continuation r4) {
        if (r3 < 0) goto L10;
        if (r3 > 4088) goto L8;
        return Boxing.a(false);
    L8:
        throw new IllegalArgumentException(("atLeast parameter shouldn't be larger than max buffer size of 4088: " + r3).toString());
    L10:
        throw new IllegalArgumentException(("atLeast parameter shouldn't be negative: " + r3).toString());
    }

    @Override // io.ktor.utils.io.LookAheadSession
    public void q(int r4) {
        if (r4 > 0) goto L5;
        return;
    L5:
        throw new IllegalStateException("Unable to mark " + r4 + " bytes consumed for already terminated channel");
    }
}
