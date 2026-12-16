package com.rareprob.core_pulgin.plugins.reward.presentation.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rareprob.core_pulgin.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import z0.a;
import z0.b;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/reward/presentation/dialog/EarnCoinInfoDialog;", "Landroid/app/Dialog;", "", "c", "()V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Activity;", "a", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "activity", "Lkotlin/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function0;", "getUnlockForFreeCallback", "()Lkotlin/jvm/functions/Function0;", "unlockForFreeCallback", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EarnCoinInfoDialog extends Dialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f59629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function0 f59630b;

    public static /* synthetic */ void a(EarnCoinInfoDialog r3, View r4) {
        e(r3, r4);
    }

    public static /* synthetic */ void b(EarnCoinInfoDialog r3, View r4) {
        d(r3, r4);
    }

    private final void c() {
        setContentView(R.layout.reward_view_earn_coin_info_dialog);
        ((ImageView) findViewById(R.id.ivCancelIcon)).setOnClickListener(new a(this));
        ((LinearLayout) findViewById(R.id.btnLayout)).setOnClickListener(new b(this));
    }

    private static final void d(EarnCoinInfoDialog r3, View r4) {
        Activity r5 = r3.f59629a;
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.isFinishing() == true) goto L9;
        r3.dismiss();
        return;
    }

    private static final void e(EarnCoinInfoDialog r3, View r4) {
        Activity r5 = r3.f59629a;
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.isFinishing() == true) goto L9;
        r3.dismiss();
        r3.f59630b.invoke();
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
    }
}
