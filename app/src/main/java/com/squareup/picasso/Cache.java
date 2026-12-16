package com.squareup.picasso;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes6.dex */
public interface Cache {
    public static final Cache NONE = null;

    static {
        NONE = new AnonymousClass1();
    }

    void clear();

    void clearKeyUri(String r3);

    Bitmap get(String r3);

    int maxSize();

    void set(String r3, Bitmap r4);

    int size();
}
