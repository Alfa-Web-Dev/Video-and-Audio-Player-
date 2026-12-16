package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.UiThread;
import com.facebook.internal.NativeProtocol;
import java.io.ByteArrayOutputStream;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class zzcd implements zzd {
    private final Application zza;
    private final zzbz zzb;
    private final Handler zzc;
    private final Executor zzd;
    private final zze zze;
    private final zzao zzf;
    private final zzbe zzg;
    private final zzaq zzh;

    zzcd(Application r3, zzbz r4, Handler r5, Executor r6, zze r7, zzao r8, zzbe r9, zzaq r10) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r7;
        this.zzf = r8;
        this.zzg = r9;
        this.zzh = r10;
    }

    public static /* synthetic */ void zzc(zzcd r8) {
        JSONObject r3 = new JSONObject();
        Application r4 = r8.zza;
        r3.put(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, r4.getPackageManager().getApplicationLabel(r4.getApplicationInfo()).toString());     // Catch: JSONException -> L18
        Drawable r5 = r4.getPackageManager().getApplicationIcon(r4.getApplicationInfo());     // Catch: JSONException -> L18
        String r6 = null;
        if (r5 != null) goto L6;
    L11:
        r3.put("app_icon", r6);     // Catch: JSONException -> L18
        JSONObject r7 = new JSONObject();     // Catch: JSONException -> L18
        zzaq r9 = r8.zzh;     // Catch: JSONException -> L18
        Iterator r10 = r9.zzc().keySet().iterator();     // Catch: JSONException -> L18
    L13:
        if (r10.hasNext() == false) goto L15;
        String r11 = (String) r10.next();     // Catch: JSONException -> L18
        r7.put(r11, r9.zzc().get(r11));     // Catch: JSONException -> L18
        goto L13
    L15:
        r3.put("stored_infos_map", r7);     // Catch: JSONException -> L18
        goto L16
    L6:
        if (r5.getIntrinsicWidth() <= 0) goto L11;
        if (r5.getIntrinsicHeight() <= 0) goto L11;
        Bitmap r12 = Bitmap.createBitmap(r5.getIntrinsicWidth(), r5.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);     // Catch: JSONException -> L18
        Canvas r13 = new Canvas(r12);     // Catch: JSONException -> L18
        r5.setBounds(0, 0, r13.getWidth(), r13.getHeight());     // Catch: JSONException -> L18
        r5.draw(r13);     // Catch: JSONException -> L18
        ByteArrayOutputStream r14 = new ByteArrayOutputStream();     // Catch: JSONException -> L18
        r12.compress(Bitmap.CompressFormat.PNG, 100, r14);     // Catch: JSONException -> L18
        r6 = "data:image/png;base64,".concat(String.valueOf(Base64.encodeToString(r14.toByteArray(), 2)));     // Catch: JSONException -> L18
    L16:
        r8.zzg.zzc().zzd("UMP_configureFormWithAppAssets", r3.toString());
    }

    @UiThread
    private final void zzg(JSONObject r5) {
        String r6 = r5.optString("url");
        if (TextUtils.isEmpty(r6) == false) goto L5;
        Log.d("UserMessagingPlatform", "Action[browser]: empty url.");
    L5:
        Uri r3 = Uri.parse(r6);
        if (r3.getScheme() != null) goto L13;
        Log.d("UserMessagingPlatform", "Action[browser]: empty scheme: ".concat(String.valueOf(r6)));
    L13:
        Intent r4 = new Intent("android.intent.action.VIEW", r3);     // Catch: ActivityNotFoundException -> L10
        this.zzb.startActivity(r4);     // Catch: ActivityNotFoundException -> L10
        return;
    L10:
        e = move-exception;
        Log.d("UserMessagingPlatform", "Action[browser]: can not open url: ".concat(String.valueOf(r6)), e);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzd
    public final Executor zza() {
        final Handler r3 = this.zzc;
        Objects.requireNonNull(r3);
        return new zzcb(r3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzd
    @UiThread
    public final boolean zzb(String r3, JSONObject r4) {
        switch(r3.hashCode()) {
            case -1370505102: goto L40;
            case -278739366: goto L36;
            case 150940456: goto L32;
            case 1671672458: goto L6;
            default: goto L48;
        };
    L48:
        return false;
    L6:
        if (r3.equals("dismiss") == false) goto L43;
        String r5 = r4.optString("status");
        switch(r5.hashCode()) {
            case -954325659: goto L26;
            case -258041904: goto L23;
            case 429411856: goto L20;
            case 467888915: goto L17;
            case 1666911234: goto L14;
            case 1725474845: goto L11;
            default: goto L29;
        };
    L29:
        this.zzg.zzh(new zzg(1, "We are getting something wrong with the webview."));
    L30:
        return true;
    L11:
        if (r5.equals("CONSENT_SIGNAL_NOT_REQUIRED") == false) goto L29;
        int r6 = 1;
    L28:
        this.zzg.zzg(r6);
        goto L30
    L14:
        if (r5.equals("non_personalized") == false) goto L29;
    L27:
        r6 = 3;
        goto L28
    L17:
        if (r5.equals("CONSENT_SIGNAL_PERSONALIZED_ADS") == false) goto L29;
    L20:
        if (r5.equals("CONSENT_SIGNAL_SUFFICIENT") == false) goto L29;
    L23:
        if (r5.equals("personalized") == false) goto L29;
    L26:
        if (r5.equals("CONSENT_SIGNAL_NON_PERSONALIZED_ADS") == false) goto L29;
    L43:
        return false;
    L32:
        if (r3.equals("browser") == false) goto L45;
        zzg(r4);
        return true;
    L45:
        return false;
    L36:
        if (r3.equals("configure_app_assets") == false) goto L46;
        zzd();
        return true;
    L46:
        return false;
    L40:
        if (r3.equals("load_complete") == false) goto L47;
        this.zzg.zzi();
        return true;
    L47:
        return false;
    }

    @UiThread
    public final void zzd() {
        Runnable r3 = new zzcc(this);
        this.zzd.execute(r3);
    }

    final void zze(String r5) {
        Log.d("UserMessagingPlatform", "Receive consent action: ".concat(String.valueOf(r5)));
        Uri r6 = Uri.parse(r5);
        this.zze.zzb(r6.getQueryParameter("action"), r6.getQueryParameter("args"), new zzd[]{this, this.zzf});
    }

    final void zzf(int r3, String r4, String r5) {
        zzg r6 = new zzg(2, String.format(Locale.US, "WebResourceError(%d, %s): %s", new Object[]{Integer.valueOf(r3), r5, r4}));
        this.zzg.zzj(r6);
    }
}
