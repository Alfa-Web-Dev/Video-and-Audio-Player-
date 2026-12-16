package marabillas.loremar.lmvideodownloader.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import marabillas.loremar.lmvideodownloader.R;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ScriptTypeHelperBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f94929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f94930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f94931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f94932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f94933e;

    protected ScriptTypeHelperBinding(Object r3, View r4, int r5, LinearLayout r6, ImageView r7, ImageView r8, TextView r9, TextView r10) {
        super(r3, r4, r5);
        this.f94929a = r6;
        this.f94930b = r7;
        this.f94931c = r8;
        this.f94932d = r9;
        this.f94933e = r10;
    }

    public static ScriptTypeHelperBinding c(LayoutInflater r3, ViewGroup r4, boolean r5) {
        return d(r3, r4, r5, DataBindingUtil.getDefaultComponent());
    }

    public static ScriptTypeHelperBinding d(LayoutInflater r3, ViewGroup r4, boolean r5, Object r6) {
        return (ScriptTypeHelperBinding) ViewDataBinding.inflateInternal(r3, R.layout.script_type_helper, r4, r5, r6);
    }
}
