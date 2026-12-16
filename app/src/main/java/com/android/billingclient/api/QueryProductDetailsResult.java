package com.android.billingclient.api;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@zzu
public final class QueryProductDetailsResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f23647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f23648b;

    QueryProductDetailsResult(List r3, List r4) {
        this.f23647a = r3;
        this.f23648b = r4;
    }

    @NonNull
    public static QueryProductDetailsResult create(@NonNull List<ProductDetails> r3, @NonNull List<UnfetchedProduct> r4) {
        return new QueryProductDetailsResult(r3, r4);
    }

    @NonNull
    @zzu
    public List<ProductDetails> getProductDetailsList() {
        return this.f23647a;
    }

    @NonNull
    @zzu
    public List<UnfetchedProduct> getUnfetchedProductList() {
        return this.f23648b;
    }
}
