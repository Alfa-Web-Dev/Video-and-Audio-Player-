package com.rocks.music.paid;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.android.billingclient.api.Purchase;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lcom/rocks/music/paid/BillingViewmodelListener;", "", "Lcom/android/billingclient/api/Purchase;", "purchase", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/android/billingclient/api/Purchase;)V", CmcdData.STREAMING_FORMAT_HLS, "p", "()V", CampaignEx.JSON_KEY_AD_Q, "f", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface BillingViewmodelListener {
    void f();

    void h(Purchase r3);

    void m(Purchase r3);

    void p();

    void q();
}
