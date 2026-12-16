package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@zzu
public final class UnfetchedProduct {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f23654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f23655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f23656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f23657e;

    @Retention(RetentionPolicy.SOURCE)
    public @interface StatusCode {

        @zzu
        public static final int INVALID_PRODUCT_ID_FORMAT = 2;

        @zzu
        public static final int NO_ELIGIBLE_OFFER = 4;

        @zzu
        public static final int PRODUCT_NOT_FOUND = 3;

        @zzu
        public static final int UNKNOWN = 0;
    }

    UnfetchedProduct(String r4) {
        this.f23653a = r4;
        JSONObject r3 = new JSONObject(r4);
        this.f23654b = r3.optString("productId");
        String r5 = r3.optString("type");
        this.f23655c = r5;
        if (r3.has("statusCode") == false) goto L5;
        int r6 = r3.optInt("statusCode");
    L6:
        this.f23656d = r6;
        if (TextUtils.isEmpty(r5) == true) goto L11;
        this.f23657e = r3.optString("serializedDocid");
        return;
    L11:
        throw new IllegalArgumentException("Product type cannot be empty.");
    L5:
        r6 = 0;
        goto L6
    }

    @NonNull
    @VisibleForTesting
    public static UnfetchedProduct fromJson(@NonNull String r3) throws JSONException {
        return new UnfetchedProduct(r3);
    }

    public boolean equals(@Nullable Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof UnfetchedProduct) == true) goto L10;
        return false;
    L10:
        return TextUtils.equals(this.f23653a, ((UnfetchedProduct) r3).f23653a);
    }

    @NonNull
    @zzu
    public String getProductId() {
        return this.f23654b;
    }

    @NonNull
    @zzu
    public String getProductType() {
        return this.f23655c;
    }

    @Nullable
    public String getSerializedDocid() {
        return this.f23657e;
    }

    @zzu
    public int getStatusCode() {
        return this.f23656d;
    }

    public int hashCode() {
        return this.f23653a.hashCode();
    }

    @NonNull
    public String toString() {
        return "UnfetchedProduct{productId='" + this.f23654b + "', productType='" + this.f23655c + "', statusCode=" + this.f23656d + "}";
    }
}
