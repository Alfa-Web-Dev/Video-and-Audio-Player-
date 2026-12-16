package androidx.test.internal.platform.app;

import android.app.Activity;
import android.app.Instrumentation;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.test.platform.app.InstrumentationRegistry;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface ActivityInvoker {
    void finishActivity(Activity r3);

    Instrumentation.ActivityResult getActivityResult();

    default Intent getIntentForActivity(Class<? extends Activity> r4) {
        Intent r3 = Intent.makeMainActivity(new ComponentName(InstrumentationRegistry.getInstrumentation().getTargetContext(), r4));
        if (InstrumentationRegistry.getInstrumentation().getTargetContext().getPackageManager().resolveActivity(r3, 0) == null) goto L6;
        return r3;
    L6:
        return Intent.makeMainActivity(new ComponentName(InstrumentationRegistry.getInstrumentation().getContext(), r4));
    }

    void pauseActivity(Activity r3);

    void recreateActivity(Activity r3);

    void resumeActivity(Activity r3);

    void startActivity(Intent r3);

    void startActivity(Intent r3, @Nullable Bundle r4);

    void startActivityForResult(Intent r3);

    void startActivityForResult(Intent r3, @Nullable Bundle r4);

    void stopActivity(Activity r3);
}
