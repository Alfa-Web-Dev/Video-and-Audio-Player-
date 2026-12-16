package com.bumptech.glide.load;

import java.nio.charset.Charset;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public interface Key {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f24562a = null;

    static {
        f24562a = Charset.forName("UTF-8");
    }

    void b(MessageDigest r3);

    boolean equals(Object r3);

    int hashCode();
}
