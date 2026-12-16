package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class EngineKeyFactory {
    EngineKeyFactory() {
    }

    EngineKey a(Object r10, Key r11, int r12, int r13, Map r14, Class r15, Class r16, Options r17) {
        return new EngineKey(r10, r11, r12, r13, r14, r15, r16, r17);
    }
}
