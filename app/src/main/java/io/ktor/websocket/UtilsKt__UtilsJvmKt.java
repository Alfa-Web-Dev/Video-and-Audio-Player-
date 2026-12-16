package io.ktor.websocket;

import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ljava/nio/ByteBuffer;", "other", "", "a", "(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;)V", "ktor-websockets"}, k = 5, mv = {1, 6, 0}, xi = 48, xs = "io/ktor/websocket/UtilsKt")
final /* synthetic */ class UtilsKt__UtilsJvmKt {
    public static final void a(ByteBuffer r5, ByteBuffer r6) {
        Intrinsics.h(r5, "<this>");
        Intrinsics.h(r6, "other");
        ByteBuffer r7 = r5.slice();
        ByteBuffer r8 = r6.slice();
        int r3 = r8.remaining();
        int r4 = r7.remaining();
        int r9 = 0;
    L3:
        if (r9 >= r4) goto L5;
        r7.put(r9, (byte) (r7.get(r9) ^ r8.get(r9 % r3)));
        r9 = r9 + 1;
        goto L3
    }
}
