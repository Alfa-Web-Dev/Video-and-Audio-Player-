package com.tiktok.appevents.contents;

import android.text.TextUtils;
import com.tiktok.util.JSON;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class TTContentParams {
    private String brand;
    private String contentCategory;
    private String contentId;
    private String contentName;
    private float price;
    private boolean priceAvailable;
    private int quantity;
    private boolean quantityAvailable;

    public static class Builder {
        private String brand;
        private String contentCategory;
        private String contentId;
        private String contentName;
        private float price;
        private boolean priceAvailable;
        private int quantity;
        private boolean quantityAvailable;

        public Builder() {
            this.price = Float.NaN;
            this.quantity = -1;
            this.priceAvailable = false;
            this.quantityAvailable = false;
        }

        public TTContentParams build() {
            TTContentParams r3 = new TTContentParams();
            TTContentParams.access$002(r3, this.price);
            TTContentParams.access$102(r3, this.priceAvailable);
            TTContentParams.access$202(r3, this.quantity);
            TTContentParams.access$302(r3, this.quantityAvailable);
            TTContentParams.access$402(r3, this.contentId);
            TTContentParams.access$502(r3, this.contentCategory);
            TTContentParams.access$602(r3, this.contentName);
            TTContentParams.access$702(r3, this.brand);
            return r3;
        }

        public Builder setBrand(String r3) {
            this.brand = r3;
            return this;
        }

        public Builder setContentCategory(String r3) {
            this.contentCategory = r3;
            return this;
        }

        public Builder setContentId(String r3) {
            this.contentId = r3;
            return this;
        }

        public Builder setContentName(String r3) {
            this.contentName = r3;
            return this;
        }

        public Builder setPrice(float r3) {
            this.price = r3;
            this.priceAvailable = true;
            return this;
        }

        public Builder setQuantity(int r3) {
            this.quantity = r3;
            this.quantityAvailable = true;
            return this;
        }
    }

    public TTContentParams() {
        this.priceAvailable = false;
        this.quantityAvailable = false;
    }

    static /* synthetic */ float access$002(TTContentParams r3, float r4) {
        r3.price = r4;
        return r4;
    }

    static /* synthetic */ boolean access$102(TTContentParams r3, boolean r4) {
        r3.priceAvailable = r4;
        return r4;
    }

    static /* synthetic */ int access$202(TTContentParams r3, int r4) {
        r3.quantity = r4;
        return r4;
    }

    static /* synthetic */ boolean access$302(TTContentParams r3, boolean r4) {
        r3.quantityAvailable = r4;
        return r4;
    }

    static /* synthetic */ String access$402(TTContentParams r3, String r4) {
        r3.contentId = r4;
        return r4;
    }

    static /* synthetic */ String access$502(TTContentParams r3, String r4) {
        r3.contentCategory = r4;
        return r4;
    }

    static /* synthetic */ String access$602(TTContentParams r3, String r4) {
        r3.contentName = r4;
        return r4;
    }

    static /* synthetic */ String access$702(TTContentParams r3, String r4) {
        r3.brand = r4;
        return r4;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public JSONObject toJSONObject() {
        JSONObject r3 = JSON.build();     // Catch: Throwable -> L24
        if (this.quantityAvailable == false) goto L7;
        JSON.putInt(r3, "quantity", this.quantity);     // Catch: Throwable -> L26
    L7:
        if (TextUtils.isEmpty(this.contentId) == true) goto L10;
        JSON.putObject(r3, "content_id", this.contentId);     // Catch: Throwable -> L26
    L10:
        if (TextUtils.isEmpty(this.contentCategory) == true) goto L13;
        JSON.putObject(r3, "content_category", this.contentCategory);     // Catch: Throwable -> L26
    L13:
        if (TextUtils.isEmpty(this.contentName) == true) goto L16;
        JSON.putObject(r3, "content_name", this.contentName);     // Catch: Throwable -> L26
    L16:
        if (TextUtils.isEmpty(this.brand) == true) goto L19;
        JSON.putObject(r3, "brand", this.brand);     // Catch: Throwable -> L26
    L19:
        if (this.priceAvailable == true) goto L21;
    L23:
        return r3;
    L21:
        if (Float.isNaN(this.price) == true) goto L23;
        JSON.putObject(r3, "price", String.valueOf(this.price));     // Catch: Throwable -> L26
    L31:
        return r3;
    L24:
        return null;
    }
}
