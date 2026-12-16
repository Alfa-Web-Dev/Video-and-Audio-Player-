package com.rocks.music.paid.billingstorage;

import androidx.room.Entity;
import androidx.room.TypeConverters;
import com.android.billingclient.api.Purchase;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@TypeConverters({PurchaseTypeConverter.class})
@Entity(tableName = "purchase_table")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\"\u0010\u0014\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u001a\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u001e\u001a\n \u001b*\u0004\u0018\u00010\u00150\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019¨\u0006\u001f"}, d2 = {"Lcom/rocks/music/paid/billingstorage/CachedPurchase;", "", "Lcom/android/billingclient/api/Purchase;", "data", "<init>", "(Lcom/android/billingclient/api/Purchase;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Lcom/android/billingclient/api/Purchase;", "()Lcom/android/billingclient/api/Purchase;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "setId", "(I)V", "id", "", "c", "Ljava/lang/String;", "getPurchaseToken", "()Ljava/lang/String;", "purchaseToken", "kotlin.jvm.PlatformType", "d", "getSku", "sku", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CachedPurchase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Purchase f67349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f67350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f67351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f67352d;

    public CachedPurchase(Purchase r3) {
        Intrinsics.h(r3, "data");
        this.f67349a = r3;
        String r4 = r3.getPurchaseToken();
        Intrinsics.g(r4, "getPurchaseToken(...)");
        this.f67351c = r4;
        this.f67352d = r3.getProducts().get(0);
    }

    public final Purchase a() {
        return this.f67349a;
    }

    public final int b() {
        return this.f67350b;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof CachedPurchase) == false) goto L7;
        return this.f67349a.equals(((CachedPurchase) r3).f67349a);
    L7:
        if ((r3 instanceof Purchase) == true) goto L9;
        return false;
    L9:
        return this.f67349a.equals(r3);
    }

    public int hashCode() {
        return this.f67349a.hashCode();
    }
}
