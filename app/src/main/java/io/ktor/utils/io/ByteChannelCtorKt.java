package io.ktor.utils.io;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT, "Lio/ktor/utils/io/ByteReadChannel;", "a", "([B)Lio/ktor/utils/io/ByteReadChannel;", "ktor-io"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class ByteChannelCtorKt {
    public static final ByteReadChannel a(byte[] r3) {
        Intrinsics.h(r3, HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT);
        return ByteChannelKt.e(r3, 0, r3.length);
    }
}
