package marabillas.loremar.lmvideodownloader.utils;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.ViewGroup;
import android.widget.EditText;
import com.rocks.themelibrary.R;

/* JADX INFO: loaded from: classes7.dex */
public abstract class RenameDialog implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private EditText f96043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f96044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AlertDialog f96045c;

    protected RenameDialog(Context r4, String r5) {
        this.f96044b = r4;
        EditText r3 = new EditText(r4);
        this.f96043a = r3;
        r3.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.f96043a.setHint(r5);
        AlertDialog r6 = new AlertDialog.Builder(r4).setView(this.f96043a).setMessage(r4.getString(R.string.type_new_name)).setPositiveButton(r4.getString(R.string.ok), this).setNegativeButton(r4.getString(R.string.cancel), this).create();
        this.f96045c = r6;
        r6.show();
    }

    public void a() {
        this.f96045c.dismiss();
    }

    public boolean b() {
        return this.f96045c.isShowing();
    }

    public abstract void c(String r3);

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface r3, int r4) {
        Utils.e((Activity) this.f96044b, this.f96043a.getWindowToken());
        if (r4 != (-1)) goto L6;
        c(this.f96043a.getText().toString());
        return;
    }
}
