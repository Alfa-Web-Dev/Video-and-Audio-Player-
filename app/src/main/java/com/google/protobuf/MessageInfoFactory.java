package com.google.protobuf;

/* JADX INFO: loaded from: classes5.dex */
@CheckReturnValue
interface MessageInfoFactory {
    boolean isSupported(Class r3);

    MessageInfo messageInfoFor(Class r3);
}
