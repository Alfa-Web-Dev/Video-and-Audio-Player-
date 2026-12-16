package androidx.test.internal.platform.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import androidx.annotation.RestrictTo;
import androidx.test.platform.app.InstrumentationRegistry;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class ActivityInvoker$$CC {
    private ActivityInvoker$$CC() {
    }

    public static Intent getIntentForActivity$$dflt$$(ActivityInvoker r3, Class<? extends Activity> r4) {
        Intent r5 = Intent.makeMainActivity(new ComponentName(InstrumentationRegistry.getInstrumentation().getTargetContext(), r4));
        if (InstrumentationRegistry.getInstrumentation().getTargetContext().getPackageManager().resolveActivity(r5, 0) == null) goto L6;
        return r5;
    L6:
        return Intent.makeMainActivity(new ComponentName(InstrumentationRegistry.getInstrumentation().getContext(), r4));
    }
}
