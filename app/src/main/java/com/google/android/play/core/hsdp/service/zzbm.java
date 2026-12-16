package com.google.android.play.core.hsdp.service;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.google.android.play.core.hsdp.R;

/* JADX INFO: loaded from: classes4.dex */
final class zzbm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f34472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WindowManager f34473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    View f34474c;

    zzbm(Activity r3) {
        this.f34474c = null;
        this.f34472a = r3;
        this.f34473b = (WindowManager) r3.getSystemService("window");
    }

    public static /* synthetic */ void a(zzbm r3, View r4) {
        Log.i("HsdpLoadingPanel", "hideLoading");
    L7:
        e = move-exception;
        Log.e("HsdpLoadingPanel", "Error removing view from WindowManager", e);
    L9:
        r3.f34474c = null;
        return;
    L4:
        if (r4.getParent() == null) goto L9;
        r3.f34473b.removeView(r4);     // Catch: RuntimeException -> L7
        goto L9
    }

    private final boolean e() {
        if ((this.f34472a.getResources().getConfiguration().uiMode & 48) != 32) goto L6;
        return true;
    L6:
        return false;
    }

    final void b() {
        Log.i("HsdpLoadingPanel", "try to hideLoading");
        final View r3 = this.f34474c;
        if (r3 != null) goto L5;
        return;
    L5:
        this.f34472a.runOnUiThread(new zzbj(this, r3));
    }

    final void c() {
        Log.i("HsdpLoadingPanel", "try to showLoading");
        if (this.f34474c != null) goto L97;
        Log.i("HsdpLoadingPanel", "showLoading");
        Activity r3 = this.f34472a;
        View r4 = LayoutInflater.from(r3).inflate(R.layout.sdk_loading_panel, null);
        if (r4 != null) goto L9;
        Log.e("HsdpLoadingPanel", "Failed to inflate loading panel layout.");
        return;
    L9:
        this.f34474c = r4;
        ((HsdpLoadingPanelContainer) r4).setOnConfigurationChangedListener(new zzbk(this));
        View r5 = r4.findViewById(R.id.hsdp_service_prism_with_loading_indicator);
        if (r5 == null) goto L88;
        r5.setVisibility(0);
    L88:
        Resources r6 = r3.getPackageManager().getResourcesForApplication("com.android.vending");     // Catch: Exception -> L14
    L16:
        ImageView r7 = (ImageView) r4.findViewById(R.id.play_prism);
        if (r7 == null) goto L27;
        if (r6 == null) goto L94;
        int r8 = r6.getIdentifier("product_logo_play_prism_color_24", "drawable", "com.android.vending");     // Catch: RuntimeException -> L24
        if (r8 == 0) goto L94;
        r7.setImageDrawable(r6.getDrawable(r8, this.f34472a.getTheme()));     // Catch: RuntimeException -> L24
        Log.i("HsdpLoadingPanel", "Successfully loaded Play Prism icon as drawable from com.android.vending.");     // Catch: RuntimeException -> L24
    L24:
        e = move-exception;
        Log.e("HsdpLoadingPanel", "Error loading Play Prism icon from com.android.vending.", e);
    L94:
        r7.setImageResource(R.drawable.logo_play_prism_24dp);     // Catch: RuntimeException -> L84
        Log.i("HsdpLoadingPanel", "Successfully loaded Play Prism icon from local resources.");     // Catch: RuntimeException -> L84
    L84:
        e = move-exception;
        Log.e("HsdpLoadingPanel", "Error loading Play Prism icon from local resources.", e);
        Log.e("HsdpLoadingPanel", "Failed to load Play Prism icon.");
        this.f34474c = null;
        return;
    L27:
        ImageButton r9 = (ImageButton) r4.findViewById(R.id.sdk_dismiss_button);
        if (r9 == null) goto L60;
        Activity r10 = this.f34472a;
        if (e() == false) goto L33;
        int r11 = R.color.dismiss_icon_grey_500;
    L34:
        int r12 = ContextCompat.getColor(r10, r11);
        if (r6 != null) goto L87;
    L50:
        Drawable r13 = null;
        boolean r14 = false;
    L52:
        if (r13 != null) goto L54;
        r13 = AppCompatResources.getDrawable(this.f34472a, android.R.drawable.ic_menu_close_clear_cancel);
        r14 = false;
    L54:
        if (r13 == null) goto L82;
        Drawable r15 = DrawableCompat.wrap(r13);
        DrawableCompat.setTint(r15, r12);
        r9.setImageDrawable(r15);
        r9.setOnClickListener(new zzbl(this));
        if (true == r14) goto L58;
        String r16 = "local resources.";
    L59:
        Log.i("HsdpLoadingPanel", "Successfully loaded and tinted dismiss icon from ".concat(r16));
        goto L60
    L58:
        r16 = "com.android.vending.";
        goto L59
    L82:
        Log.e("HsdpLoadingPanel", "Failed to load dismiss button.");
        this.f34474c = null;
        return;
    L87:
    L47:
        e = move-exception;
        Log.e("HsdpLoadingPanel", "Error loading dismiss icon from com.android.vending.", e);
        goto L50
    L37:
        if (e() == false) goto L39;
        String r17 = "grey_500";
    L40:
        int r18 = r6.getIdentifier(r17, "color", "com.android.vending");     // Catch: RuntimeException -> L47
        if (r18 == 0) goto L43;
        r12 = r6.getColor(r18, r10.getTheme());     // Catch: RuntimeException -> L47
    L44:
        int r19 = r6.getIdentifier("gs_close_rond100_vd_theme_24", "drawable", "com.android.vending");     // Catch: RuntimeException -> L47
        if (r19 == 0) goto L49;
        r13 = r6.getDrawable(r19, r10.getTheme());     // Catch: RuntimeException -> L47
        r14 = true;
        goto L52
    L49:
        Log.w("HsdpLoadingPanel", "Drawable resource 'gs_close_rond100_vd_theme_24' not found in com.android.vending");     // Catch: RuntimeException -> L47
        goto L50
    L43:
        Log.w("HsdpLoadingPanel", "Could not load grey_500/grey_700 color from com.android.vending, falling back to local resources.");     // Catch: RuntimeException -> L47
        goto L44
    L39:
        r17 = "grey_700";
        goto L40
    L33:
        r11 = R.color.dismiss_icon_grey_700;
    L60:
        FrameLayout r20 = (FrameLayout) r4.findViewById(R.id.content_frame);
        if (r20 != null) goto L63;
        Log.e("HsdpLoadingPanel", "content_frame not found in the layout.");
    L68:
        View r21 = r4.findViewById(R.id.placeholder_loading);
        if (r21 == null) goto L92;
        r21.setVisibility(0);
    L92:
        Activity r22 = this.f34472a;     // Catch: RuntimeException -> L74
        int r23 = zza.b(r22);     // Catch: RuntimeException -> L74
        int r24 = r22.getResources().getDimensionPixelSize(R.dimen.sdk_hsdp_loading_ui_height);     // Catch: RuntimeException -> L74
        WindowManager.LayoutParams r25 = new WindowManager.LayoutParams(-1, -2, 2, 40, -3);     // Catch: RuntimeException -> L74
        r25.height = Math.min(r22.getResources().getDimensionPixelSize(R.dimen.sdk_hsdp_loading_ui_height), (int) (zza.b(r22) * 0.6f));     // Catch: RuntimeException -> L74
        if (r22.getResources().getConfiguration().screenWidthDp <= 640) goto L76;
        r25.width = zza.a(r22, 640);     // Catch: RuntimeException -> L74
    L76:
        r25.gravity = 81;     // Catch: RuntimeException -> L74
        Log.i("HsdpLoadingPanel", "screenHeight: " + r23 + ", loadingUiHeight: " + r24 + ", wmParams.y: " + r25.y);     // Catch: RuntimeException -> L74
        this.f34473b.addView(r4, r25);     // Catch: RuntimeException -> L74
        Log.i("HsdpLoadingPanel", "Successfully added view to WindowManager. loadingView size: " + r4.getWidth() + 'x' + r4.getHeight());     // Catch: RuntimeException -> L74
        FrameLayout r26 = (FrameLayout) r4.findViewById(R.id.content_frame);     // Catch: RuntimeException -> L74
        if (r26 == null) goto L96;
        Log.i("HsdpLoadingPanel", "contentFrame size: " + r26.getWidth() + 'x' + r26.getHeight());     // Catch: RuntimeException -> L74
        return;
    L96:
        return;
    L74:
        e = move-exception;
        Log.e("HsdpLoadingPanel", "Error adding view to WindowManager", e);
        this.f34474c = null;
        return;
    L63:
        GradientDrawable r27 = new GradientDrawable();
        r27.setShape(0);
        Activity r28 = this.f34472a;
        r27.setCornerRadii(new float[]{zza.a(r28, 28), zza.a(r28, 28), zza.a(r28, 28), zza.a(r28, 28), 0.0f, 0.0f, 0.0f, 0.0f});
        if (e() == false) goto L66;
        int r29 = R.color.background_dark;
    L67:
        r27.setColor(ContextCompat.getColor(r28, r29));
        r20.setBackground(r27);
        r20.setClipToOutline(true);
        goto L68
    L66:
        r29 = R.color.background_light;
    L14:
        e = move-exception;
        Log.e("HsdpLoadingPanel", "Error getting resources for com.android.vending", e);
        r6 = null;
        goto L16
    }

    final void d() {
        View r3 = this.f34474c;
        if (r3 == null) goto L24;
        Activity r4 = this.f34472a;
        if (r4.isInPictureInPictureMode() == false) goto L21;
        b();
        return;
    L21:
        WindowManager.LayoutParams r5 = (WindowManager.LayoutParams) r3.getLayoutParams();     // Catch: RuntimeException -> L14
        if (r5 == null) goto L23;
        r5.height = Math.min(r4.getResources().getDimensionPixelSize(R.dimen.sdk_hsdp_loading_ui_height), (int) (zza.b(r4) * 0.6f));     // Catch: RuntimeException -> L14
        if (r4.getResources().getConfiguration().screenWidthDp <= 640) goto L16;
        r5.width = zza.a(r4, 640);     // Catch: RuntimeException -> L14
    L17:
        this.f34473b.updateViewLayout(r3, r5);     // Catch: RuntimeException -> L14
        Log.i("HsdpLoadingPanel", "updateLoadingView: updated window size.");     // Catch: RuntimeException -> L14
        return;
    L16:
        r5.width = -1;     // Catch: RuntimeException -> L14
        goto L17
    L23:
        return;
    L14:
        e = move-exception;
        Log.e("HsdpLoadingPanel", "updateLoadingView: error updating window size.", e);
        return;
    }
}
