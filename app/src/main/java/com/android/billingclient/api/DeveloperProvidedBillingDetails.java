package com.android.billingclient.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class DeveloperProvidedBillingDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JSONObject f23516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f23517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f23518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f23519e;

    public static class Product {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f23520a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f23521b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f23522c;

        /* synthetic */ Product(JSONObject r3, zzdo r4) {
            this.f23520a = r3.optString("productId");
            this.f23521b = r3.optString("productType");
            String r5 = r3.optString("offerToken");
            if (true != r5.isEmpty()) goto L5;
            r5 = null;
        L5:
            this.f23522c = r5;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof Product) == true) goto L8;
            return false;
        L8:
            Product r6 = (Product) r5;
            if (this.f23520a.equals(r6.getId()) == true) goto L11;
        L15:
            return false;
        L11:
            if (this.f23521b.equals(r6.getType()) == false) goto L15;
            if (Objects.equals(this.f23522c, r6.getOfferToken()) == false) goto L15;
            return true;
        }

        @NonNull
        public String getId() {
            return this.f23520a;
        }

        @Nullable
        public String getOfferToken() {
            return this.f23522c;
        }

        @NonNull
        public String getType() {
            return this.f23521b;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{this.f23520a, this.f23521b, this.f23522c});
        }

        @NonNull
        public String toString() {
            return String.format("{id: %s, type: %s, offer token: %s}", new Object[]{this.f23520a, this.f23521b, this.f23522c});
        }
    }

    DeveloperProvidedBillingDetails(String r6) {
        this.f23515a = r6;
        JSONObject r3 = new JSONObject(r6);
        this.f23516b = r3;
        JSONArray r7 = r3.optJSONArray("products");
        ArrayList r4 = new ArrayList();
        if (r7 == null) goto L11;
        int r5 = 0;
    L6:
        if (r5 >= r7.length()) goto L11;
        JSONObject r8 = r7.optJSONObject(r5);
        if (r8 == null) goto L10;
        r4.add(new Product(r8, null));
    L10:
        r5 = r5 + 1;
    L11:
        this.f23517c = r4;
        this.f23518d = a("originalExternalTransactionId");
        this.f23519e = a("externalTransactionToken");
    }

    private final String a(String r3) {
        String r4 = this.f23516b.optString(r3);
        if (r4.isEmpty() == false) goto L6;
        return null;
    L6:
        return r4;
    }

    @Nullable
    @zze
    public String getExternalTransactionToken() {
        return this.f23519e;
    }

    @Nullable
    public String getLinkUri() {
        return this.f23516b.optString("linkUri");
    }

    @Nullable
    public String getOriginalExternalTransactionId() {
        return this.f23518d;
    }

    @NonNull
    public List<Product> getProducts() {
        return this.f23517c;
    }
}
