package com.rareprob.core_pulgin.plugins.reward.presentation.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rareprob.core_pulgin.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import z0.e;
import z0.f;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/rareprob/core_pulgin/plugins/reward/presentation/dialog/RewardExchangeFailDialog;", "Landroid/app/Dialog;", "Landroid/app/Activity;", "activity", "Lkotlin/Function0;", "", "unlockForFreeCallback", "<init>", "(Landroid/app/Activity;Lkotlin/jvm/functions/Function0;)V", "c", "()V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "a", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function0;", "getUnlockForFreeCallback", "()Lkotlin/jvm/functions/Function0;", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RewardExchangeFailDialog extends Dialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f59635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function0 f59636b;

    public RewardExchangeFailDialog(Activity r3, Function0 r4) {
        Intrinsics.h(r3, "activity");
        Intrinsics.h(r4, "unlockForFreeCallback");
        super(r3);
        this.f59635a = r3;
        this.f59636b = r4;
    }

    public static /* synthetic */ void a(RewardExchangeFailDialog r3, View r4) {
        d(r3, r4);
    }

    public static /* synthetic */ void b(RewardExchangeFailDialog r3, View r4) {
        e(r3, r4);
    }

    private final void c() {
        setContentView(R.layout.reward_dialog_exchange_fail);
        TextView r3 = (TextView) findViewById(R.id.tvCancel);
        ((ImageView) findViewById(R.id.img_cancel)).setOnClickListener(new e(this));
        r3.setOnClickListener(new f(this));
    }

    private static final void d(RewardExchangeFailDialog r3, View r4) {
        r3.dismiss();
    }

    private static final void e(RewardExchangeFailDialog r3, View r4) {
        Activity r5 = r3.f59635a;
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.isFinishing() == true) goto L9;
        r3.dismiss();
        r3.f59636b.invoke();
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
