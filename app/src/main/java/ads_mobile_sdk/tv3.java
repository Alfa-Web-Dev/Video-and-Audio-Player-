package ads_mobile_sdk;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class tv3 implements f03 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b34 f15661a;

    public tv3(b34 r3) {
        this.f15661a = r3;
    }

    @Override // ads_mobile_sdk.f03
    public final boolean a(sz2 r3) {
        return false;
    }

    @Override // ads_mobile_sdk.f03
    public final boolean b(sz2 r6) {
        if (r6 != null) goto L5;
    L13:
        this.f15661a.b(is0.r3);
        return false;
    L5:
        if (r6.equals(sz2.x()) == true) goto L13;
        short r3 = (short) r6.z().y().w();
        int r7 = r6.z().y().x();
        byte[] r4 = o84.b();
        Intrinsics.h(r4, "versionArray");
        ByteBuffer r5 = ByteBuffer.allocate(6);
        r5.order(ByteOrder.LITTLE_ENDIAN);
        r5.putShort(r3);
        r5.putInt(r7);
        byte[] r8 = r5.array();
        Intrinsics.g(r8, "array(...)");
        if (Arrays.equals(r8, r4) == true) goto L11;
        this.f15661a.b(is0.t3);
        return false;
    L11:
        return true;
    }
}
