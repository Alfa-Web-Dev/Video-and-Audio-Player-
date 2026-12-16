package com.facebook.appevents.iap;

import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.util.Currency;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/facebook/appevents/iap/InAppPurchase;", "", "eventName", "", RewardPlus.AMOUNT, "", "currency", "Ljava/util/Currency;", "(Ljava/lang/String;DLjava/util/Currency;)V", "getAmount", "()D", "getCurrency", "()Ljava/util/Currency;", "getEventName", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InAppPurchase {
    private final double amount;

    @NotNull
    private final Currency currency;

    @NotNull
    private final String eventName;

    public InAppPurchase(@NotNull String r3, double r4, @NotNull Currency r5) {
        Intrinsics.h(r3, "eventName");
        Intrinsics.h(r5, "currency");
        this.eventName = r3;
        this.amount = r4;
        this.currency = r5;
    }

    public static /* synthetic */ InAppPurchase copy$default(InAppPurchase r3, String r4, double r5, Currency r6, int r7, Object r8) {
        if ((r7 & 1) == 0) goto L6;
        r4 = r3.eventName;
    L6:
        if ((r7 & 2) == 0) goto L9;
        r5 = r3.amount;
    L9:
        if ((r7 & 4) == 0) goto L12;
        r6 = r3.currency;
    L12:
        return r3.copy(r4, r5, r6);
    }

    @NotNull
    public final String component1() {
        return this.eventName;
    }

    public final double component2() {
        return this.amount;
    }

    @NotNull
    public final Currency component3() {
        return this.currency;
    }

    @NotNull
    public final InAppPurchase copy(@NotNull String r3, double r4, @NotNull Currency r5) {
        Intrinsics.h(r3, "eventName");
        Intrinsics.h(r5, "currency");
        return new InAppPurchase(r3, r4, r5);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof InAppPurchase) == true) goto L8;
        return false;
    L8:
        InAppPurchase r9 = (InAppPurchase) r8;
        if (Intrinsics.c(this.eventName, r9.eventName) == true) goto L12;
        return false;
    L12:
        if (Double.compare(this.amount, r9.amount) == 0) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.currency, r9.currency) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final double getAmount() {
        return this.amount;
    }

    @NotNull
    public final Currency getCurrency() {
        return this.currency;
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    public int hashCode() {
        return (((this.eventName.hashCode() * 31) + Double.hashCode(this.amount)) * 31) + this.currency.hashCode();
    }

    @NotNull
    public String toString() {
        return "InAppPurchase(eventName=" + this.eventName + ", amount=" + this.amount + ", currency=" + this.currency + ')';
    }
}
