package androidx.test.ext.junit.rules;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a3\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0086\b¨\u0006\b"}, d2 = {"activityScenarioRule", "Landroidx/test/ext/junit/rules/ActivityScenarioRule;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/app/Activity;", "intent", "Landroid/content/Intent;", "activityOptions", "Landroid/os/Bundle;", "ktx_ext_junit_java_androidx_test_ext_junit-junit_kt"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ActivityScenarioRuleKt {
    public static final /* synthetic */ <A extends Activity> ActivityScenarioRule<A> activityScenarioRule(Intent r3, Bundle r4) {
        if (r3 != null) goto L6;
        Intrinsics.n(4, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
        return new ActivityScenarioRule(Activity.class, r4);
    L6:
        return new ActivityScenarioRule(r3, r4);
    }

    public static /* synthetic */ ActivityScenarioRule activityScenarioRule$default(Intent r3, Bundle r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r3 = null;
    L6:
        if ((r5 & 2) == 0) goto L8;
        r4 = null;
    L8:
        if (r3 != null) goto L12;
        Intrinsics.n(4, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
        return new ActivityScenarioRule(Activity.class, r4);
    L12:
        return new ActivityScenarioRule(r3, r4);
    }
}
