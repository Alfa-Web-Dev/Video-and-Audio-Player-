package ads_mobile_sdk;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class jn3 extends CancellationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7996a;

    public jn3(String r3) {
        Intrinsics.h(r3, PglCryptUtils.KEY_MESSAGE);
        super(r3);
        this.f7996a = r3;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f7996a;
    }
}
