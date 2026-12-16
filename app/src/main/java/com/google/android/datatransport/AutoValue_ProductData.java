package com.google.android.datatransport;

/* JADX INFO: loaded from: classes3.dex */
final class AutoValue_ProductData extends ProductData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f32811a;

    AutoValue_ProductData(Integer r3) {
        this.f32811a = r3;
    }

    @Override // com.google.android.datatransport.ProductData
    public Integer a() {
        return this.f32811a;
    }

    public boolean equals(Object r4) {
        if (r4 != this) goto L6;
        return true;
    L6:
        if ((r4 instanceof ProductData) == false) goto L14;
        Integer r3 = this.f32811a;
        Integer r5 = ((ProductData) r4).a();
        if (r3 != null) goto L13;
        if (r5 != null) goto L11;
        return true;
    L11:
        return false;
    L13:
        return r3.equals(r5);
    L14:
        return false;
    }

    public int hashCode() {
        Integer r3 = this.f32811a;
        if (r3 != null) goto L5;
        int r4 = 0;
    L7:
        return r4 ^ 1000003;
    L5:
        r4 = r3.hashCode();
        goto L7
    }

    public String toString() {
        return "ProductData{productId=" + this.f32811a + "}";
    }
}
