package pub.devrel.easypermissions;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import com.facebook.internal.NativeProtocol;

/* JADX INFO: loaded from: classes5.dex */
class RationaleDialogConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f99775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f99776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f99777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f99778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f99779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String[] f99780f;

    RationaleDialogConfig(String r3, String r4, String r5, int r6, int r7, String[] r8) {
        this.f99775a = r3;
        this.f99776b = r4;
        this.f99779e = r5;
        this.f99777c = r6;
        this.f99778d = r7;
        this.f99780f = r8;
    }

    AlertDialog a(Context r3, DialogInterface.OnClickListener r4) {
        if (this.f99777c <= 0) goto L5;
        AlertDialog.Builder r5 = new AlertDialog.Builder(r3, this.f99777c);
    L7:
        return r5.setCancelable(false).setPositiveButton(this.f99775a, r4).setNegativeButton(this.f99776b, r4).setMessage(this.f99779e).create();
    L5:
        r5 = new AlertDialog.Builder(r3);
        goto L7
    }

    androidx.appcompat.app.AlertDialog b(Context r3, DialogInterface.OnClickListener r4) {
        int r5 = this.f99777c;
        if (r5 <= 0) goto L5;
        androidx.appcompat.app.AlertDialog.Builder r6 = new androidx.appcompat.app.AlertDialog.Builder(r3, r5);
    L7:
        return r6.setCancelable(false).setPositiveButton(this.f99775a, r4).setNegativeButton(this.f99776b, r4).setMessage(this.f99779e).create();
    L5:
        r6 = new androidx.appcompat.app.AlertDialog.Builder(r3);
        goto L7
    }

    Bundle c() {
        Bundle r3 = new Bundle();
        r3.putString("positiveButton", this.f99775a);
        r3.putString("negativeButton", this.f99776b);
        r3.putString("rationaleMsg", this.f99779e);
        r3.putInt("theme", this.f99777c);
        r3.putInt("requestCode", this.f99778d);
        r3.putStringArray(NativeProtocol.RESULT_ARGS_PERMISSIONS, this.f99780f);
        return r3;
    }

    RationaleDialogConfig(Bundle r3) {
        this.f99775a = r3.getString("positiveButton");
        this.f99776b = r3.getString("negativeButton");
        this.f99779e = r3.getString("rationaleMsg");
        this.f99777c = r3.getInt("theme");
        this.f99778d = r3.getInt("requestCode");
        this.f99780f = r3.getStringArray(NativeProtocol.RESULT_ARGS_PERMISSIONS);
    }
}
