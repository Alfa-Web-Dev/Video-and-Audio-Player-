package com.google.crypto.tink.internal;

import com.google.crypto.tink.KeysetHandleInterface;

/* JADX INFO: loaded from: classes4.dex */
public interface PrimitiveWrapper<B, P> {

    public interface PrimitiveFactory<B> {
        Object a(KeysetHandleInterface.Entry r3);
    }

    Class a();

    Object b(KeysetHandleInterface r3, PrimitiveFactory r4);

    Class c();
}
