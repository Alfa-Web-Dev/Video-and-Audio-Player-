package androidx.appcompat.text;

import android.content.Context;
import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import androidx.annotation.RestrictTo;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class AllCapsTransformationMethod implements TransformationMethod {
    private Locale mLocale;

    public AllCapsTransformationMethod(Context r3) {
        this.mLocale = r3.getResources().getConfiguration().locale;
    }

    @Override // android.text.method.TransformationMethod
    public CharSequence getTransformation(CharSequence r3, View r4) {
        if (r3 != null) goto L4;
        return null;
    L4:
        return r3.toString().toUpperCase(this.mLocale);
    }

    @Override // android.text.method.TransformationMethod
    public void onFocusChanged(View r3, CharSequence r4, boolean r5, int r6, Rect r7) {
    }
}
