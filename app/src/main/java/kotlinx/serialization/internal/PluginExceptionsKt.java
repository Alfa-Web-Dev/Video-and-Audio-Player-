package kotlinx.serialization.internal;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "seen", "goldenMask", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "", "a", "(IILkotlinx/serialization/descriptors/SerialDescriptor;)V", "kotlinx-serialization-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PluginExceptionsKt {
    public static final void a(int r3, int r4, SerialDescriptor r5) {
        Intrinsics.h(r5, "descriptor");
        ArrayList r6 = new ArrayList();
        int r7 = (~r3) & r4;
        int r8 = 0;
    L4:
        if (r8 >= 32) goto L10;
        if ((r7 & 1) == 0) goto L8;
        r6.add(r5.f(r8));
    L8:
        r7 = r7 >>> 1;
        r8 = r8 + 1;
        goto L4
    L10:
        throw new MissingFieldException(r6, r5.h());
    }
}
