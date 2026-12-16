package marabillas.loremar.lmvideodownloader.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import marabillas.loremar.lmvideodownloader.R;

/* JADX INFO: loaded from: classes7.dex */
public class ScriptTypeHelperBindingImpl extends ScriptTypeHelperBinding {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ViewDataBinding.IncludedLayouts f94934h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final SparseIntArray f94935i = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final FrameLayout f94936f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f94937g;

    static {
        SparseIntArray r3 = new SparseIntArray();
        f94935i = r3;
        r3.put(R.id.cardScript, 1);
        r3.put(R.id.scriptP, 2);
        r3.put(R.id.scriptSize, 3);
        r3.put(R.id.hasAudio, 4);
        r3.put(R.id.check_sign, 5);
    }

    public ScriptTypeHelperBindingImpl(DataBindingComponent r4, View r5) {
        this(r4, r5, ViewDataBinding.mapBindings(r4, r5, 6, f94934h, f94935i));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        monitor-enter(this);
        this.f94937g = 0;     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.f94937g != 0) goto L6;
        monitor-exit(this);     // Catch: Throwable -> L8
        return false;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        monitor-enter(this);
        this.f94937g = 1;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        requestRebind();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int r3, Object r4, int r5) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int r3, Object r4) {
        return true;
    }

    private ScriptTypeHelperBindingImpl(DataBindingComponent r11, View r12, Object[] r13) {
        super(r11, r12, 0, (LinearLayout) r13[1], (ImageView) r13[5], (ImageView) r13[4], (TextView) r13[2], (TextView) r13[3]);
        this.f94937g = -1;
        FrameLayout r14 = (FrameLayout) r13[0];
        this.f94936f = r14;
        r14.setTag(null);
        setRootTag(r12);
        invalidateAll();
    }
}
