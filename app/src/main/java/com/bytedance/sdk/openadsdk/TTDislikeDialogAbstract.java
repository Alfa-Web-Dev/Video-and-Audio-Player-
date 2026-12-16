package com.bytedance.sdk.openadsdk;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.lej.nih;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TTDislikeDialogAbstract extends Dialog implements nih.nf {
    protected final nih lej;
    protected List<FilterWord> nf;
    protected String qam;
    private View sh;

    public TTDislikeDialogAbstract(@NonNull Context r3) {
        super(r3);
        nih r4 = new nih();
        this.lej = r4;
        r4.qam(this);
    }

    public void destroy() {
        nih r3 = this.lej;
        if (r3 == null) goto L6;
        r3.qam();
        return;
    }

    public nih getDislikeManager() {
        return this.lej;
    }

    public abstract ViewGroup.LayoutParams getLayoutParams();

    public abstract View getLayoutView();

    @Override // android.app.Dialog
    protected void onCreate(Bundle r3) {
        super.onCreate(r3);
        this.sh = getLayoutView();
        ViewGroup.LayoutParams r4 = getLayoutParams();
        View r5 = this.sh;
        if (r4 != null) goto L6;
        r4 = new ViewGroup.LayoutParams(-1, -1);
    L6:
        setContentView(r5, r4);
    }

    public void onSuggestionSubmit(String r3) {
        nih r4 = this.lej;
        if (r4 == null) goto L6;
        r4.lej(r3);
        return;
    }

    public void setMaterialMeta(String r3, List<FilterWord> r4) {
        this.qam = r3;
        this.nf = r4;
        this.lej.qam(r3);
        this.lej.qam(this.nf);
    }

    public TTDislikeDialogAbstract(@NonNull Context r3, int r4) {
        super(r3, r4);
        nih r5 = new nih();
        this.lej = r5;
        r5.qam(this);
    }
}
