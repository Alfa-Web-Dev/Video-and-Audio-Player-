package kotlin.reflect.jvm.internal.impl.descriptors;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class InvalidModuleException extends IllegalStateException {
    public InvalidModuleException(String r3) {
        Intrinsics.h(r3, PglCryptUtils.KEY_MESSAGE);
        super(r3);
    }
}
