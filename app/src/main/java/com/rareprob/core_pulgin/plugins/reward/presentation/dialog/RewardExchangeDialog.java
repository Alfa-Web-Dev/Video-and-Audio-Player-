package com.rareprob.core_pulgin.plugins.reward.presentation.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rareprob.core_pulgin.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import z0.c;
import z0.d;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/reward/presentation/dialog/RewardExchangeDialog;", "Landroid/app/Dialog;", "", "currentThemeCoinCount", "Landroid/app/Activity;", "activity", "Lkotlin/Function0;", "", "redeemSuccessCallback", "redeemFailureCallback", "<init>", "(JLandroid/app/Activity;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "c", "()V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "a", "J", "getCurrentThemeCoinCount", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "Lkotlin/jvm/functions/Function0;", "getRedeemSuccessCallback", "()Lkotlin/jvm/functions/Function0;", "d", "getRedeemFailureCallback", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RewardExchangeDialog extends Dialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f59631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Activity f59632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function0 f59633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function0 f59634d;

    public RewardExchangeDialog(long r3, Activity r4, Function0 r5, Function0 r6) {
        Intrinsics.h(r4, "activity");
        Intrinsics.h(r5, "redeemSuccessCallback");
        Intrinsics.h(r6, "redeemFailureCallback");
        super(r4);
        this.f59631a = r3;
        this.f59632b = r4;
        this.f59633c = r5;
        this.f59634d = r6;
    }

    public static /* synthetic */ void a(RewardExchangeDialog r3, View r4) {
        d(r3, r4);
    }

    public static /* synthetic */ void b(RewardExchangeDialog r3, View r4) {
        e(r3, r4);
    }

    private final void c() {
        setContentView(R.layout.reward_dialog_exchange);
        ((TextView) findViewById(R.id.tvCancel)).setOnClickListener(new c(this));
        TextView r3 = (TextView) findViewById(R.id.tvApplyExchangeReward);
        ((TextView) findViewById(R.id.tvMsg)).setText(this.f59632b.getString(R.string.core_unlock_theme_confirmation_consume, new Object[]{Long.valueOf(this.f59631a)}));
        r3.setOnClickListener(new d(this));
    }

    private static final void d(RewardExchangeDialog r3, View r4) {
        Activity r5 = r3.f59632b;
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.isFinishing() == true) goto L9;
        r3.dismiss();
        r3.f59634d.invoke();
        return;
    }

    private static final void e(RewardExchangeDialog r3, View r4) {
        Activity r5 = r3.f59632b;
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.isFinishing() == true) goto L9;
        r3.dismiss();
        r3.f59633c.invoke();
        return;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle r4) {
        super.onCreate(r4);
        requestWindowFeature(1);
        Window r3 = getWindow();
        if (r3 == null) goto L5;
        r3.setBackgroundDrawable(new ColorDrawable(0));
    L5:
        setCanceledOnTouchOutside(true);
        c();
        DisplayMetrics r5 = getContext().getResources().getDisplayMetrics();
        Intrinsics.g(r5, "getDisplayMetrics(...)");
        int r6 = r5.widthPixels;
        Window r7 = getWindow();
        if (r7 == null) goto L9;
        r7.setLayout(r6, -2);
        return;
    }
}
