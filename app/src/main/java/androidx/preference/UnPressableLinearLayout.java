package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class UnPressableLinearLayout extends LinearLayout {
    public UnPressableLinearLayout(Context r3) {
        this(r3, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSetPressed(boolean r3) {
    }

    public UnPressableLinearLayout(Context r3, AttributeSet r4) {
        super(r3, r4);
    }
}
