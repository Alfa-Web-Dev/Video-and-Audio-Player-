package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.appevents.internal.Constants;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class ProductDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JSONObject f23559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f23560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f23561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f23562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f23563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f23564g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f23565h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f23566i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f23567j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f23568k;

    @zzm
    public static final class InstallmentPlanDetails {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f23569a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f23570b;

        InstallmentPlanDetails(JSONObject r3) {
            this.f23569a = r3.getInt("commitmentPaymentsCount");
            this.f23570b = r3.optInt("subsequentCommitmentPaymentsCount");
        }

        @zzm
        public int getInstallmentPlanCommitmentPaymentsCount() {
            return this.f23569a;
        }

        @zzm
        public int getSubsequentInstallmentPlanCommitmentPaymentsCount() {
            return this.f23570b;
        }
    }

    public static final class OneTimePurchaseOfferDetails {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f23571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f23572b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f23573c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f23574d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f23575e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f23576f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final List f23577g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Long f23578h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final DiscountDisplayInfo f23579i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final ValidTimeWindow f23580j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final LimitedQuantityInfo f23581k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final String f23582l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final PreorderDetails f23583m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final RentalDetails f23584n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final zzec f23585o;

        @zzq
        public static final class DiscountDisplayInfo {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Integer f23586a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final DiscountAmount f23587b;

            @zzq
            public static final class DiscountAmount {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final String f23588a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final long f23589b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private final String f23590c;

                DiscountAmount(JSONObject r3) {
                    this.f23588a = r3.optString("formattedDiscountAmount");
                    this.f23589b = r3.optLong("discountAmountMicros");
                    this.f23590c = r3.optString("discountAmountCurrencyCode");
                }

                @NonNull
                public String getDiscountAmountCurrencyCode() {
                    return this.f23590c;
                }

                public long getDiscountAmountMicros() {
                    return this.f23589b;
                }

                @NonNull
                public String getFormattedDiscountAmount() {
                    return this.f23588a;
                }
            }

            DiscountDisplayInfo(JSONObject r4) {
                DiscountAmount r3 = null;
                if (r4.has("percentageDiscount") == false) goto L5;
                Integer r5 = Integer.valueOf(r4.optInt("percentageDiscount"));
            L6:
                this.f23586a = r5;
                JSONObject r6 = r4.optJSONObject("discountAmount");
                if (r6 == null) goto L10;
                r3 = new DiscountAmount(r6);
            L10:
                this.f23587b = r3;
                return;
            L5:
                r5 = null;
                goto L6
            }

            @Nullable
            @zzq
            public DiscountAmount getDiscountAmount() {
                return this.f23587b;
            }

            @Nullable
            @zzq
            public Integer getPercentageDiscount() {
                return this.f23586a;
            }
        }

        @zzq
        public static final class LimitedQuantityInfo {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f23591a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f23592b;

            LimitedQuantityInfo(JSONObject r3) {
                this.f23591a = r3.getInt("maximumQuantity");
                this.f23592b = r3.getInt("remainingQuantity");
            }

            @zzq
            public int getMaximumQuantity() {
                return this.f23591a;
            }

            @zzq
            public int getRemainingQuantity() {
                return this.f23592b;
            }
        }

        @zzr
        public static final class PreorderDetails {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final long f23593a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final long f23594b;

            PreorderDetails(JSONObject r3) {
                this.f23593a = r3.getLong("preorderReleaseTimeMillis");
                this.f23594b = r3.getLong("preorderPresaleEndTimeMillis");
            }

            @zzr
            public long getPreorderPresaleEndTimeMillis() {
                return this.f23594b;
            }

            @zzr
            public long getPreorderReleaseTimeMillis() {
                return this.f23593a;
            }
        }

        @zzs
        public static final class RentalDetails {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f23595a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f23596b;

            RentalDetails(JSONObject r3) {
                this.f23595a = r3.getString("rentalPeriod");
                String r4 = r3.optString("rentalExpirationPeriod");
                if (true != r4.isEmpty()) goto L5;
                r4 = null;
            L5:
                this.f23596b = r4;
            }

            @Nullable
            @zzs
            public String getRentalExpirationPeriod() {
                return this.f23596b;
            }

            @NonNull
            @zzs
            public String getRentalPeriod() {
                return this.f23595a;
            }
        }

        @zzq
        public static final class ValidTimeWindow {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Long f23597a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Long f23598b;

            ValidTimeWindow(JSONObject r4) {
                Long r3 = null;
                if (r4.has("startTimeMillis") == false) goto L5;
                Long r5 = Long.valueOf(r4.optLong("startTimeMillis"));
            L6:
                this.f23597a = r5;
                if (r4.has("endTimeMillis") == false) goto L9;
                r3 = Long.valueOf(r4.optLong("endTimeMillis"));
            L9:
                this.f23598b = r3;
                return;
            L5:
                r5 = null;
                goto L6
            }

            @Nullable
            @zzq
            public Long getEndTimeMillis() {
                return this.f23598b;
            }

            @Nullable
            @zzq
            public Long getStartTimeMillis() {
                return this.f23597a;
            }
        }

        OneTimePurchaseOfferDetails(JSONObject r6) {
            this.f23571a = r6.optString("formattedPrice");
            this.f23572b = r6.optLong(Constants.GP_IAP_PRICE_AMOUNT_MICROS_V5V7);
            this.f23573c = r6.optString(Constants.GP_IAP_PRICE_CURRENCY_CODE_V5V7);
            String r3 = r6.optString("offerIdToken");
            zzec r4 = null;
            if (true != r3.isEmpty()) goto L5;
            r3 = null;
        L5:
            this.f23574d = r3;
            String r5 = r6.optString(Constants.GP_IAP_OFFER_ID);
            if (true != r5.isEmpty()) goto L8;
            r5 = null;
        L8:
            this.f23575e = r5;
            String r7 = r6.optString("purchaseOptionId");
            if (true != r7.isEmpty()) goto L11;
            r7 = null;
        L11:
            this.f23576f = r7;
            r6.optInt("offerType");
            JSONArray r8 = r6.optJSONArray("offerTags");
            this.f23577g = new ArrayList();
            if (r8 == null) goto L18;
            int r9 = 0;
        L15:
            if (r9 >= r8.length()) goto L18;
            this.f23577g.add(r8.getString(r9));
            r9 = r9 + 1;
        L18:
            if (r6.has("fullPriceMicros") == false) goto L20;
            Long r10 = Long.valueOf(r6.optLong("fullPriceMicros"));
        L21:
            this.f23578h = r10;
            JSONObject r11 = r6.optJSONObject("discountDisplayInfo");
            if (r11 != null) goto L24;
            DiscountDisplayInfo r12 = null;
        L25:
            this.f23579i = r12;
            JSONObject r13 = r6.optJSONObject("validTimeWindow");
            if (r13 != null) goto L28;
            ValidTimeWindow r14 = null;
        L29:
            this.f23580j = r14;
            JSONObject r15 = r6.optJSONObject("limitedQuantityInfo");
            if (r15 != null) goto L32;
            LimitedQuantityInfo r16 = null;
        L33:
            this.f23581k = r16;
            this.f23582l = r6.optString("serializedDocid");
            JSONObject r17 = r6.optJSONObject("preorderDetails");
            if (r17 != null) goto L36;
            PreorderDetails r18 = null;
        L37:
            this.f23583m = r18;
            JSONObject r19 = r6.optJSONObject("rentalDetails");
            if (r19 != null) goto L40;
            RentalDetails r20 = null;
        L41:
            this.f23584n = r20;
            JSONObject r21 = r6.optJSONObject("autoPayDetails");
            if (r21 == null) goto L45;
            r4 = new zzec(r21);
        L45:
            this.f23585o = r4;
            JSONArray r22 = r6.optJSONArray(Constants.GP_IAP_SUBSCRIPTION_PRICING_PHASES);
            if (r22 != null) goto L48;
            return;
        L48:
            new PricingPhases(r22);
            return;
        L40:
            r20 = new RentalDetails(r19);
            goto L41
        L36:
            r18 = new PreorderDetails(r17);
            goto L37
        L32:
            r16 = new LimitedQuantityInfo(r15);
            goto L33
        L28:
            r14 = new ValidTimeWindow(r13);
            goto L29
        L24:
            r12 = new DiscountDisplayInfo(r11);
            goto L25
        L20:
            r10 = null;
            goto L21
        }

        final String a() {
            return this.f23582l;
        }

        @Nullable
        @zzq
        public DiscountDisplayInfo getDiscountDisplayInfo() {
            return this.f23579i;
        }

        @NonNull
        public String getFormattedPrice() {
            return this.f23571a;
        }

        @Nullable
        @zzq
        public Long getFullPriceMicros() {
            return this.f23578h;
        }

        @Nullable
        @zzq
        public LimitedQuantityInfo getLimitedQuantityInfo() {
            return this.f23581k;
        }

        @Nullable
        @zzs
        @zzq
        public String getOfferId() {
            return this.f23575e;
        }

        @Nullable
        @zzq
        public List<String> getOfferTags() {
            return this.f23577g;
        }

        @Nullable
        @zzs
        @zzq
        public String getOfferToken() {
            return this.f23574d;
        }

        @Nullable
        @zzr
        public PreorderDetails getPreorderDetails() {
            return this.f23583m;
        }

        public long getPriceAmountMicros() {
            return this.f23572b;
        }

        @NonNull
        public String getPriceCurrencyCode() {
            return this.f23573c;
        }

        @Nullable
        @zzs
        public String getPurchaseOptionId() {
            return this.f23576f;
        }

        @Nullable
        @zzs
        public RentalDetails getRentalDetails() {
            return this.f23584n;
        }

        @Nullable
        @zzq
        public ValidTimeWindow getValidTimeWindow() {
            return this.f23580j;
        }

        @Nullable
        public final zzec zza() {
            return this.f23585o;
        }
    }

    public static final class PricingPhase {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f23599a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f23600b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f23601c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f23602d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f23603e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f23604f;

        PricingPhase(JSONObject r3) {
            this.f23602d = r3.optString(Constants.GP_IAP_BILLING_PERIOD);
            this.f23601c = r3.optString(Constants.GP_IAP_PRICE_CURRENCY_CODE_V5V7);
            this.f23599a = r3.optString("formattedPrice");
            this.f23600b = r3.optLong(Constants.GP_IAP_PRICE_AMOUNT_MICROS_V5V7);
            this.f23604f = r3.optInt(Constants.GP_IAP_RECURRENCE_MODE);
            this.f23603e = r3.optInt("billingCycleCount");
        }

        public int getBillingCycleCount() {
            return this.f23603e;
        }

        @NonNull
        public String getBillingPeriod() {
            return this.f23602d;
        }

        @NonNull
        public String getFormattedPrice() {
            return this.f23599a;
        }

        public long getPriceAmountMicros() {
            return this.f23600b;
        }

        @NonNull
        public String getPriceCurrencyCode() {
            return this.f23601c;
        }

        public int getRecurrenceMode() {
            return this.f23604f;
        }
    }

    public static class PricingPhases {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f23605a;

        PricingPhases(JSONArray r5) {
            ArrayList r3 = new ArrayList();
            if (r5 == null) goto L11;
            int r4 = 0;
        L6:
            if (r4 >= r5.length()) goto L11;
            JSONObject r6 = r5.optJSONObject(r4);
            if (r6 == null) goto L10;
            r3.add(new PricingPhase(r6));
        L10:
            r4 = r4 + 1;
        L11:
            this.f23605a = r3;
        }

        @NonNull
        public List<PricingPhase> getPricingPhaseList() {
            return this.f23605a;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RecurrenceMode {
        public static final int FINITE_RECURRING = 2;
        public static final int INFINITE_RECURRING = 1;
        public static final int NON_RECURRING = 3;
    }

    public static final class SubscriptionOfferDetails {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f23606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f23607b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f23608c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final PricingPhases f23609d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List f23610e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final InstallmentPlanDetails f23611f;

        SubscriptionOfferDetails(JSONObject r6) {
            this.f23606a = r6.optString(Constants.GP_IAP_BASE_PLAN_ID);
            String r3 = r6.optString(Constants.GP_IAP_OFFER_ID);
            InstallmentPlanDetails r4 = null;
            if (true != r3.isEmpty()) goto L5;
            r3 = null;
        L5:
            this.f23607b = r3;
            this.f23608c = r6.getString("offerIdToken");
            this.f23609d = new PricingPhases(r6.getJSONArray(Constants.GP_IAP_SUBSCRIPTION_PRICING_PHASES));
            JSONObject r5 = r6.optJSONObject("installmentPlanDetails");
            if (r5 == null) goto L9;
            r4 = new InstallmentPlanDetails(r5);
        L9:
            this.f23611f = r4;
            JSONObject r7 = r6.optJSONObject("transitionPlanDetails");
            if (r7 == null) goto L15;
            r7.getString("productId");
            r7.optString("title");
            r7.optString("name");
            r7.optString("description");
            r7.optString(Constants.GP_IAP_BASE_PLAN_ID);
            JSONObject r8 = r7.optJSONObject("pricingPhase");
            if (r8 == null) goto L15;
            new PricingPhase(r8);
        L15:
            ArrayList r9 = new ArrayList();
            JSONArray r10 = r6.optJSONArray("offerTags");
            if (r10 == null) goto L21;
            int r11 = 0;
        L19:
            if (r11 >= r10.length()) goto L21;
            r9.add(r10.getString(r11));
            r11 = r11 + 1;
        L21:
            this.f23610e = r9;
        }

        @NonNull
        public String getBasePlanId() {
            return this.f23606a;
        }

        @Nullable
        @zzm
        public InstallmentPlanDetails getInstallmentPlanDetails() {
            return this.f23611f;
        }

        @Nullable
        public String getOfferId() {
            return this.f23607b;
        }

        @NonNull
        public List<String> getOfferTags() {
            return this.f23610e;
        }

        @NonNull
        public String getOfferToken() {
            return this.f23608c;
        }

        @NonNull
        public PricingPhases getPricingPhases() {
            return this.f23609d;
        }
    }

    ProductDetails(String r7) {
        this.f23558a = r7;
        JSONObject r3 = new JSONObject(r7);
        this.f23559b = r3;
        String r8 = r3.optString("productId");
        this.f23560c = r8;
        String r4 = r3.optString("type");
        this.f23561d = r4;
        if (TextUtils.isEmpty(r8) == true) goto L36;
        if (TextUtils.isEmpty(r4) == true) goto L34;
        this.f23562e = r3.optString("title");
        this.f23563f = r3.optString("name");
        this.f23564g = r3.optString("description");
        r3.optString("packageDisplayName");
        r3.optString("iconUrl");
        this.f23565h = r3.optString("skuDetailsToken");
        this.f23566i = r3.optString("serializedDocid");
        JSONArray r9 = r3.optJSONArray(Constants.GP_IAP_SUBSCRIPTION_OFFER_DETAILS);
        int r5 = 0;
        if (r9 == null) goto L14;
        ArrayList r6 = new ArrayList();
        int r10 = 0;
    L10:
        if (r10 >= r9.length()) goto L12;
        r6.add(new SubscriptionOfferDetails(r9.getJSONObject(r10)));
        r10 = r10 + 1;
        goto L10
    L12:
        this.f23567j = r6;
    L21:
        JSONObject r11 = this.f23559b.optJSONObject(Constants.GP_IAP_ONE_TIME_PURCHASE_OFFER_DETAILS);
        JSONArray r12 = this.f23559b.optJSONArray(Constants.GP_IAP_ONE_TIME_PURCHASE_OFFER_DETAILS_LIST);
        ArrayList r13 = new ArrayList();
        if (r12 != null) goto L24;
        if (r11 == null) goto L31;
        r13.add(new OneTimePurchaseOfferDetails(r11));
        this.f23568k = r13;
        return;
    L31:
        this.f23568k = null;
        return;
    L24:
        if (r5 >= r12.length()) goto L26;
        r13.add(new OneTimePurchaseOfferDetails(r12.getJSONObject(r5)));
        r5 = r5 + 1;
        goto L24
    L26:
        this.f23568k = r13;
        return;
    L14:
        if (r4.equals(BillingClient.ProductType.SUBS) == false) goto L16;
    L19:
        ArrayList r14 = new ArrayList();
    L20:
        this.f23567j = r14;
        goto L21
    L16:
        if (r4.equals("play_pass_subs") == true) goto L19;
        r14 = null;
        goto L20
    L34:
        throw new IllegalArgumentException("Product type cannot be empty.");
    L36:
        throw new IllegalArgumentException("Product id cannot be empty.");
    }

    final String a() {
        return this.f23565h;
    }

    final String b(String r4) {
        if (TextUtils.isEmpty(r4) == true) goto L18;
        List r3 = this.f23568k;
        if (r3 == null) goto L18;
        if (r3.isEmpty() == true) goto L18;
        Iterator r5 = r3.iterator();
    L10:
        if (r5.hasNext() == false) goto L18;
        OneTimePurchaseOfferDetails r6 = (OneTimePurchaseOfferDetails) r5.next();
        if (TextUtils.isEmpty(r6.a()) == true) goto L10;
        if (Objects.equals(r6.getOfferToken(), r4) == false) goto L10;
        return r6.a();
    L18:
        return this.f23566i;
    }

    public boolean equals(@Nullable Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof ProductDetails) == true) goto L10;
        return false;
    L10:
        return TextUtils.equals(this.f23558a, ((ProductDetails) r3).f23558a);
    }

    @NonNull
    public String getDescription() {
        return this.f23564g;
    }

    @NonNull
    public String getName() {
        return this.f23563f;
    }

    @Nullable
    public OneTimePurchaseOfferDetails getOneTimePurchaseOfferDetails() {
        List r3 = this.f23568k;
        if (r3 != null) goto L5;
        return null;
    L5:
        if (r3.isEmpty() == false) goto L7;
        return null;
    L7:
        return (OneTimePurchaseOfferDetails) r3.get(0);
    }

    @Nullable
    @zzs
    @zzq
    public List<OneTimePurchaseOfferDetails> getOneTimePurchaseOfferDetailsList() {
        return this.f23568k;
    }

    @NonNull
    public String getProductId() {
        return this.f23560c;
    }

    @NonNull
    public String getProductType() {
        return this.f23561d;
    }

    @Nullable
    public List<SubscriptionOfferDetails> getSubscriptionOfferDetails() {
        return this.f23567j;
    }

    @NonNull
    public String getTitle() {
        return this.f23562e;
    }

    public int hashCode() {
        return this.f23558a.hashCode();
    }

    @NonNull
    public String toString() {
        List r3 = this.f23567j;
        return "ProductDetails{jsonString='" + this.f23558a + "', parsedJson=" + this.f23559b.toString() + ", productId='" + this.f23560c + "', productType='" + this.f23561d + "', title='" + this.f23562e + "', productDetailsToken='" + this.f23565h + "', subscriptionOfferDetails=" + String.valueOf(r3) + "}";
    }

    @NonNull
    public final String zza() {
        return this.f23559b.optString("packageName");
    }
}
