package com.android.billingclient.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@zzv
public final class UserChoiceDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JSONObject f23659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f23660c;

    @zzv
    public static class Product {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f23661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f23662b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f23663c;

        /* synthetic */ Product(JSONObject r3, zzew r4) {
            this(r3);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof Product) == true) goto L8;
            return false;
        L8:
            Product r6 = (Product) r5;
            if (this.f23661a.equals(r6.getId()) == true) goto L11;
        L15:
            return false;
        L11:
            if (this.f23662b.equals(r6.getType()) == false) goto L15;
            if (Objects.equals(this.f23663c, r6.getOfferToken()) == false) goto L15;
            return true;
        }

        @NonNull
        public String getId() {
            return this.f23661a;
        }

        @Nullable
        public String getOfferToken() {
            return this.f23663c;
        }

        @NonNull
        public String getType() {
            return this.f23662b;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{this.f23661a, this.f23662b, this.f23663c});
        }

        @NonNull
        public String toString() {
            return String.format("{id: %s, type: %s, offer token: %s}", new Object[]{this.f23661a, this.f23662b, this.f23663c});
        }

        private Product(JSONObject r3) {
            this.f23661a = r3.optString("productId");
            this.f23662b = r3.optString("productType");
            String r4 = r3.optString("offerToken");
            if (true != r4.isEmpty()) goto L5;
            r4 = null;
        L5:
            this.f23663c = r4;
        }
    }

    UserChoiceDetails(String r3) {
        this.f23658a = r3;
        JSONObject r4 = new JSONObject(r3);
        this.f23659b = r4;
        this.f23660c = a(r4.optJSONArray("products"));
    }

    private static List a(JSONArray r5) {
        ArrayList r3 = new ArrayList();
        if (r5 == null) goto L11;
        int r4 = 0;
    L6:
        if (r4 >= r5.length()) goto L11;
        JSONObject r6 = r5.optJSONObject(r4);
        if (r6 == null) goto L10;
        r3.add(new Product(r6, null));
    L10:
        r4 = r4 + 1;
    L11:
        return r3;
    }

    @NonNull
    public String getExternalTransactionToken() {
        return this.f23659b.optString("externalTransactionToken");
    }

    @Nullable
    public String getOriginalExternalTransactionId() {
        String r3 = this.f23659b.optString("originalExternalTransactionId");
        if (r3.isEmpty() == false) goto L6;
        return null;
    L6:
        return r3;
    }

    @NonNull
    public List<Product> getProducts() {
        return this.f23660c;
    }
}
