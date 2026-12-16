package com.inmobi.media;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class I3 extends Exception {
    public I3(String r3) {
        Intrinsics.h(r3, PglCryptUtils.KEY_MESSAGE);
        super(r3);
    }
}
