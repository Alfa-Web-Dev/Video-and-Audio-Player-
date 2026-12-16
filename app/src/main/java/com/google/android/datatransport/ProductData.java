package com.google.android.datatransport;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class ProductData {
    public ProductData() {
    }

    public static ProductData b(Integer r3) {
        return new AutoValue_ProductData(r3);
    }

    public abstract Integer a();
}
