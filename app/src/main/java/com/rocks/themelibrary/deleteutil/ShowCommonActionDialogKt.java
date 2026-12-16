package com.rocks.themelibrary.deleteutil;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.material.internal.ViewUtils;
import com.rocks.themelibrary.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import n1.e;
import n1.f;
import n1.g;
import n1.h;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u001au\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroid/app/Activity;", "activity", "", "iconResId", "", "title", PglCryptUtils.KEY_MESSAGE, "actionText", "cancelText", "Lkotlin/Function0;", "", "actionListener", "negativeClick", "iconBgColor", "iconTint", "g", "(Landroid/app/Activity;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/Integer;Ljava/lang/Integer;)V", "e", "(Landroid/app/Activity;)I", "themelibrary_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ShowCommonActionDialogKt {
    public static /* synthetic */ void a(Dialog r3, Activity r4, View r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12, int r13) {
        i(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    }

    public static /* synthetic */ void b(Function0 r3, Dialog r4, View r5) {
        l(r3, r4, r5);
    }

    public static /* synthetic */ void c(View r3, View.OnLayoutChangeListener r4, DialogInterface r5) {
        j(r3, r4, r5);
    }

    public static /* synthetic */ void d(Function0 r3, Dialog r4, View r5) {
        k(r3, r4, r5);
    }

    private static final int e(Activity r3) {
        Window r4 = r3.getWindow();
        if (r4 == null) goto L7;
        View r5 = r4.getDecorView();
        if (r5 == null) goto L7;
        int r6 = r5.getWidth();
    L8:
        if (r6 > 0) goto L12;
        r6 = r3.getResources().getDisplayMetrics().widthPixels;
    L12:
        return Math.min((int) (r6 * 0.88f), (int) (400 * r3.getResources().getDisplayMetrics().density));
    L7:
        r6 = 0;
        goto L8
    }

    public static final void f(Activity r13, int r14, String r15, String r16, String r17, String r18, Function0 r19, Function0 r20) {
        Intrinsics.h(r13, "activity");
        Intrinsics.h(r15, "title");
        Intrinsics.h(r16, PglCryptUtils.KEY_MESSAGE);
        Intrinsics.h(r17, "actionText");
        Intrinsics.h(r18, "cancelText");
        Intrinsics.h(r19, "actionListener");
        Intrinsics.h(r20, "negativeClick");
        h(r13, r14, r15, r16, r17, r18, r19, r20, null, null, ViewUtils.EDGE_TO_EDGE_FLAGS, null);
    }

    public static final void g(final Activity r16, int r17, String r18, String r19, String r20, String r21, final Function0 r22, final Function0 r23, Integer r24, Integer r25) {
        Intrinsics.h(r16, "activity");
        Intrinsics.h(r18, "title");
        Intrinsics.h(r19, PglCryptUtils.KEY_MESSAGE);
        Intrinsics.h(r20, "actionText");
        Intrinsics.h(r21, "cancelText");
        Intrinsics.h(r22, "actionListener");
        Intrinsics.h(r23, "negativeClick");
        final Dialog r7 = new Dialog(r16);
        View r8 = r16.getLayoutInflater().inflate(R.layout.dialog_remove_history, null);
        r7.setContentView(r8);
        Window r9 = r7.getWindow();
        if (r9 == null) goto L5;
        r9.setBackgroundDrawableResource(android.R.color.transparent);
        WindowManager.LayoutParams r11 = r9.getAttributes();
        r11.width = e(r16);
        r11.height = -2;
        r9.setAttributes(r11);
    L5:
        Window r10 = r16.getWindow();
        if (r10 == null) goto L8;
        final View r12 = r10.getDecorView();
    L9:
        final View.OnLayoutChangeListener r13 = new e(r7, r16);
        if (r12 == null) goto L12;
        r12.addOnLayoutChangeListener(r13);
    L12:
        r7.setOnDismissListener(new f(r12, r13));
        r7.setCanceledOnTouchOutside(true);
        ImageView r14 = (ImageView) r8.findViewById(R.id.iv_trash);
        TextView r15 = (TextView) r8.findViewById(R.id.tv_title);
        TextView r110 = (TextView) r8.findViewById(R.id.tv_message);
        TextView r111 = (TextView) r8.findViewById(R.id.btn_cancel);
        TextView r112 = (TextView) r8.findViewById(R.id.btn_remove);
        View r26 = r8.findViewById(R.id.icon_bg);
        r14.setImageResource(r17);
        if (r24 == null) goto L15;
        r26.setBackgroundTintList(ColorStateList.valueOf(r24.intValue()));
    L15:
        if (r25 != null) goto L17;
    L20:
        r15.setText(r18);
        r110.setText(r19);
        r111.setText(r21);
        r112.setText(r20);
        TextView[] r3 = {r111, r112};
        int r4 = 0;
    L22:
        if (r4 >= 2) goto L24;
        TextViewCompat.setAutoSizeTextTypeUniformWithConfiguration(r3[r4], 11, 16, 1, 2);
        r4 = r4 + 1;
        goto L22
    L24:
        r111.setOnClickListener(new g(r23, r7));
        r112.setOnClickListener(new h(r22, r7));
        r7.show();
        return;
    L17:
        if (r25.intValue() != 0) goto L19;
        r14.setImageTintList(null);
        r14.clearColorFilter();
        goto L20
    L19:
        r14.setImageTintList(ColorStateList.valueOf(r25.intValue()));
        goto L20
    L8:
        r12 = null;
        goto L9
    }

    public static /* synthetic */ void h(Activity r3, int r4, String r5, String r6, String r7, String r8, Function0 r9, Function0 r10, Integer r11, Integer r12, int r13, Object r14) {
        if ((r13 & 256) == 0) goto L6;
        r11 = null;
    L6:
        if ((r13 & 512) == 0) goto L8;
        r12 = null;
    L8:
        g(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    private static final void i(Dialog r3, Activity r4, View r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12, int r13) {
        if ((r8 - r6) != (r12 - r10)) goto L5;
        return;
    L5:
        if (r3.isShowing() == false) goto L11;
        Window r14 = r3.getWindow();
        if (r14 == null) goto L12;
        r14.setLayout(e(r4), -2);
        return;
    L12:
        return;
    }

    private static final void j(View r3, View.OnLayoutChangeListener r4, DialogInterface r5) {
        if (r3 == null) goto L5;
        r3.removeOnLayoutChangeListener(r4);
        return;
    }

    private static final void k(Function0 r3, Dialog r4, View r5) {
        r3.invoke();
        r4.dismiss();
    }

    private static final void l(Function0 r3, Dialog r4, View r5) {
        r3.invoke();
        r4.dismiss();
    }
}
