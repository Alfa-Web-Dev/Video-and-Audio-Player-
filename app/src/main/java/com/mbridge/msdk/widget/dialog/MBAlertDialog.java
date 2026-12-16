package com.mbridge.msdk.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.view.InputDeviceCompat;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.f1;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.y0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class MBAlertDialog extends Dialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Button f58495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Button f58496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f58497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.mbridge.msdk.widget.dialog.b f58498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f58499e;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.widget.dialog.b f58500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MBAlertDialog f58501b;

        a(MBAlertDialog r3, com.mbridge.msdk.widget.dialog.b r4) {
            this.f58501b = r3;
            this.f58500a = r4;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            com.mbridge.msdk.widget.dialog.b r4 = this.f58500a;
            if (r4 == null) goto L5;
            r4.b();
        L5:
            this.f58501b.cancel();
            this.f58501b.clear();
        }
    }

    class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.widget.dialog.b f58502a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MBAlertDialog f58503b;

        b(MBAlertDialog r3, com.mbridge.msdk.widget.dialog.b r4) {
            this.f58503b = r3;
            this.f58502a = r4;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            com.mbridge.msdk.widget.dialog.b r4 = this.f58502a;
            if (r4 == null) goto L5;
            r4.a();
        L5:
            this.f58503b.cancel();
            this.f58503b.clear();
        }
    }

    public MBAlertDialog(Context r7, com.mbridge.msdk.widget.dialog.b r8) {
        super(r7);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        requestWindowFeature(1);
        View r3 = LayoutInflater.from(r7).inflate(i0.a(r7, "mbridge_cm_alertview", "layout"), null);
        this.f58498d = r8;
        if (r3 == null) goto L13;
        setContentView(r3);
        this.f58499e = (TextView) r3.findViewById(i0.a(r7, "mbridge_video_common_alertview_titleview", "id"));     // Catch: Exception -> L7
    L23:
        this.f58497c = (TextView) r3.findViewById(i0.a(r7, "mbridge_video_common_alertview_contentview", "id"));     // Catch: Exception -> L11
        this.f58496b = (Button) r3.findViewById(i0.a(r7, "mbridge_video_common_alertview_confirm_button", "id"));     // Catch: Exception -> L11
        this.f58495a = (Button) r3.findViewById(i0.a(r7, "mbridge_video_common_alertview_cancel_button", "id"));     // Catch: Exception -> L11
    L11:
        e = move-exception;
        q0.a("MBAlertDialog", e.getMessage());
    L7:
        e = move-exception;
        q0.a("MBAlertDialog", e.getMessage());
    L13:
        Button r9 = this.f58495a;
        if (r9 == null) goto L16;
        r9.setOnClickListener(new a(this, r8));
    L16:
        Button r10 = this.f58496b;
        if (r10 == null) goto L19;
        r10.setOnClickListener(new b(this, r8));
    L19:
        setCanceledOnTouchOutside(false);
        setCancelable(false);
    }

    private void a(int r3) {
        String r4 = Locale.getDefault().getLanguage();
        if (TextUtils.isEmpty(r4) == true) goto L21;
        if (r4.equals("zh") == false) goto L21;
        if (r3 != com.mbridge.msdk.foundation.same.a.H) goto L9;
        String r5 = "确认关闭？";
    L10:
        setTitle(r5);
        if (r3 != com.mbridge.msdk.foundation.same.a.H) goto L13;
        String r6 = "如果你选择继续，结束后将会获得奖励。确认关闭吗？";
    L14:
        setContent(r6);
        if (r3 != com.mbridge.msdk.foundation.same.a.H) goto L17;
        String r7 = "确认关闭";
    L18:
        setConfirmText(r7);
        setCancelText("继续");
        return;
    L17:
        r7 = "取消";
        goto L18
    L13:
        r6 = "如果你选择继续，结束后将会获得奖励。是否继续？";
        goto L14
    L9:
        r5 = "提示";
    L21:
        if (r3 != com.mbridge.msdk.foundation.same.a.H) goto L23;
        String r8 = "Confirm";
    L24:
        setTitle(r8);
        if (r3 != com.mbridge.msdk.foundation.same.a.H) goto L27;
        String r9 = "If you choose to continue, you will receive a reward after the end. Confirm closed?";
    L28:
        setContent(r9);
        if (r3 != com.mbridge.msdk.foundation.same.a.H) goto L31;
        String r10 = "Close";
    L32:
        setConfirmText(r10);
        setCancelText("Continue");
        return;
    L31:
        r10 = "Cancel";
        goto L32
    L27:
        r9 = "If you choose to continue, you will receive a reward after the end. Whether to continue?";
        goto L28
    L23:
        r8 = "Tips";
        goto L24
    }

    private void b() {
        String r3 = Locale.getDefault().getLanguage();
        if (TextUtils.isEmpty(r3) == false) goto L5;
    L8:
        setTitle("Confirm to close? ");
        setContent("You will not be rewarded after closing the window");
        setConfirmText("Close it");
        setCancelText("Continue");
        return;
    L5:
        if (r3.equals("zh") == false) goto L8;
        setTitle("确认关闭？");
        setContent("关闭后您将不会获得任何奖励噢~ ");
        setConfirmText("确认关闭");
        setCancelText("继续观看");
    }

    public void clear() {
        if (this.f58498d == null) goto L6;
        this.f58498d = null;
        return;
    }

    public com.mbridge.msdk.widget.dialog.b getListener() {
        return this.f58498d;
    }

    public void hideNavigationBar(Window r3) {
        if (r3 == null) goto L5;
        r3.setFlags(1024, 1024);
        r3.addFlags(67108864);
        r3.getDecorView().setSystemUiVisibility(InputDeviceCompat.SOURCE_TOUCHSCREEN);
        f1.c(r3);
        r3.setBackgroundDrawable(new ColorDrawable(0));
        r3.setLayout(-1, -1);
        r3.setGravity(17);
        return;
    }

    public void makeDownloadAlert(String r3) {
        com.mbridge.msdk.widget.dialog.a.a(this, r3);
    }

    public void makeIVAlertView(int r8, String r9) {
        String r3 = y0.a(getContext(), "MBridge_ConfirmTitle" + r9, "").toString();     // Catch: Exception -> L13
        String r4 = y0.a(getContext(), "MBridge_ConfirmContent" + r9, "").toString();     // Catch: Exception -> L13
        String r5 = y0.a(getContext(), "MBridge_CancelText" + r9, "").toString();     // Catch: Exception -> L13
        String r10 = y0.a(getContext(), "MBridge_ConfirmText" + r9, "").toString();     // Catch: Exception -> L13
        if (TextUtils.isEmpty(r3) == true) goto L6;
    L15:
        a(r3, r4, r5, r10);     // Catch: Exception -> L13
        return;
    L6:
        if (TextUtils.isEmpty(r4) == false) goto L15;
        if (TextUtils.isEmpty(r5) == false) goto L15;
        if (TextUtils.isEmpty(r10) == false) goto L15;
        a(r8);     // Catch: Exception -> L13
        return;
    L13:
        e = move-exception;
        q0.a("MBAlertDialog", e.getMessage());
    }

    public void makeInsAlert(String r3) {
        com.mbridge.msdk.widget.dialog.a.b(this, r3);
    }

    public void makePlayableAlertView() {
        g r3 = h.b().d(c.n().b());
        if (r3 == null) goto L6;
        a(r3.t(), r3.r(), r3.s(), r3.p());
        return;
    L6:
        a();
    }

    public void makeRVAlertView(String r8) {
        String r3 = y0.a(getContext(), "MBridge_ConfirmTitle" + r8, "").toString();     // Catch: Exception -> L14
        String r4 = y0.a(getContext(), "MBridge_ConfirmContent" + r8, "").toString();     // Catch: Exception -> L14
        String r5 = y0.a(getContext(), "MBridge_CancelText" + r8, "").toString();     // Catch: Exception -> L14
        String r9 = y0.a(getContext(), "MBridge_ConfirmText" + r8, "").toString();     // Catch: Exception -> L14
        g r6 = h.b().d(c.n().b());     // Catch: Exception -> L14
        if (TextUtils.isEmpty(r3) == true) goto L6;
    L18:
        String r7 = Locale.getDefault().getLanguage();     // Catch: Exception -> L14
        if (TextUtils.isEmpty(r3) == false) goto L30;
        if (r6 == null) goto L24;
        r3 = r6.t();     // Catch: Exception -> L14
        goto L30
    L24:
        if (TextUtils.isEmpty(r7) == false) goto L26;
    L28:
        setTitle("Confirm to close? ");     // Catch: Exception -> L14
        goto L30
    L26:
        if (r7.equals("zh") == false) goto L28;
        setTitle("确认关闭？");     // Catch: Exception -> L14
    L30:
        if (TextUtils.isEmpty(r4) == false) goto L40;
        if (r6 == null) goto L34;
        r4 = r6.r();     // Catch: Exception -> L14
        goto L40
    L34:
        if (TextUtils.isEmpty(r7) == false) goto L36;
    L38:
        setContent("You will not be rewarded after closing the window");     // Catch: Exception -> L14
        goto L40
    L36:
        if (r7.equals("zh") == false) goto L38;
        setContent("关闭后您将不会获得任何奖励噢~ ");     // Catch: Exception -> L14
    L40:
        if (TextUtils.isEmpty(r9) == false) goto L50;
        if (r6 == null) goto L44;
        r9 = r6.s();     // Catch: Exception -> L14
        goto L50
    L44:
        if (TextUtils.isEmpty(r7) == false) goto L46;
    L48:
        setConfirmText("Close it");     // Catch: Exception -> L14
        goto L50
    L46:
        if (r7.equals("zh") == false) goto L48;
        setConfirmText("确认关闭");     // Catch: Exception -> L14
    L50:
        if (TextUtils.isEmpty(r5) == false) goto L59;
        if (r6 == null) goto L54;
        r5 = r6.q();     // Catch: Exception -> L14
        goto L59
    L54:
        if (TextUtils.isEmpty(r7) == false) goto L56;
    L58:
        setCancelText("Continue");     // Catch: Exception -> L14
        goto L59
    L56:
        if (r7.equals("zh") == false) goto L58;
        setCancelText("继续观看");     // Catch: Exception -> L14
    L59:
        a(r3, r4, r9, r5);     // Catch: Exception -> L14
        return;
    L6:
        if (TextUtils.isEmpty(r4) == false) goto L18;
        if (TextUtils.isEmpty(r5) == false) goto L18;
        if (TextUtils.isEmpty(r9) == false) goto L18;
        if (r6 == null) goto L16;
        a(r6.t(), r6.r(), r6.s(), r6.q());     // Catch: Exception -> L14
        return;
    L16:
        b();     // Catch: Exception -> L14
        return;
    L14:
        e = move-exception;
        q0.a("MBAlertDialog", e.getMessage());
    }

    public void onlyShow() {
        super.show();
    }

    public void setCancelText(String r3) {
        Button r4 = this.f58495a;
        if (r4 == null) goto L6;
        r4.setText(r3);
        return;
    }

    public void setConfirmText(String r3) {
        Button r4 = this.f58496b;
        if (r4 == null) goto L6;
        r4.setText(r3);
        return;
    }

    public void setContent(String r3) {
        TextView r4 = this.f58497c;
        if (r4 == null) goto L6;
        r4.setText(r3);
        return;
    }

    public void setTitle(String r3) {
        TextView r4 = this.f58499e;
        if (r4 == null) goto L6;
        r4.setText(r3);
        return;
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        getWindow().setFlags(8, 8);     // Catch: Exception -> L5
        super.show();     // Catch: Exception -> L5
        hideNavigationBar(getWindow());     // Catch: Exception -> L5
        getWindow().clearFlags(8);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        q0.b("MBAlertDialog", e.getMessage());
        super.show();
    }

    private void a(String r3, String r4, String r5, String r6) {
        setTitle(r3);
        setContent(r4);
        setConfirmText(r5);
        setCancelText(r6);
    }

    private void a() {
        String r3 = Locale.getDefault().getLanguage();
        if (TextUtils.isEmpty(r3) == false) goto L5;
    L8:
        setTitle("Confirm to close? ");
        setContent("You will not be rewarded after closing the window");
        setConfirmText("Close it");
        setCancelText("Continue");
        return;
    L5:
        if (r3.equals("zh") == false) goto L8;
        setTitle("确认关闭？");
        setContent("关闭后您将不会获得任何奖励噢~ ");
        setConfirmText("确认关闭");
        setCancelText("继续试玩");
    }
}
