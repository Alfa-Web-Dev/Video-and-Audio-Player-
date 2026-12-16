package ads_mobile_sdk;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class at1 extends Exception {
    public /* synthetic */ at1(String r3) {
        this(r3, null);
    }

    public at1(String r3, Throwable r4) {
        Intrinsics.h(r3, PglCryptUtils.KEY_MESSAGE);
        super(r3, r4);
    }
}
