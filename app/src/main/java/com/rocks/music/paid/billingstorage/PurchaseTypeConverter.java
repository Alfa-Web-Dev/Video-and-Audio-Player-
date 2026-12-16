package com.rocks.music.paid.billingstorage;

import com.android.billingclient.api.Purchase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/rocks/music/paid/billingstorage/PurchaseTypeConverter;", "", "<init>", "()V", "Lcom/android/billingclient/api/Purchase;", "purchase", "", "a", "(Lcom/android/billingclient/api/Purchase;)Ljava/lang/String;", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PurchaseTypeConverter {
    public PurchaseTypeConverter() {
    }

    public final String a(Purchase r3) {
        Intrinsics.h(r3, "purchase");
        return r3.getOriginalJson() + "|" + r3.getSignature();
    }
}
