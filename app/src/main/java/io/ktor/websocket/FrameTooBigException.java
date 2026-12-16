package io.ktor.websocket;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import io.ktor.util.internal.ExceptionUtilsJvmKt;
import kotlin.Metadata;
import kotlinx.coroutines.CopyableThrowable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lio/ktor/websocket/FrameTooBigException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lkotlinx/coroutines/CopyableThrowable;", "", "frameSize", "<init>", "(J)V", "g", "()Lio/ktor/websocket/FrameTooBigException;", "a", "J", "getFrameSize", "()J", "", "getMessage", "()Ljava/lang/String;", PglCryptUtils.KEY_MESSAGE, "ktor-websockets"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FrameTooBigException extends Exception implements CopyableThrowable<FrameTooBigException> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f85114a;

    public FrameTooBigException(long r3) {
        this.f85114a = r3;
    }

    @Override // kotlinx.coroutines.CopyableThrowable
    public /* bridge */ /* synthetic */ Throwable d() {
        return g();
    }

    public FrameTooBigException g() {
        FrameTooBigException r3 = new FrameTooBigException(this.f85114a);
        ExceptionUtilsJvmKt.a(r3, this);
        return r3;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return "Frame is too big: " + this.f85114a;
    }
}
