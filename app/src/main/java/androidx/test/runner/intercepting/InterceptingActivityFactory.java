package androidx.test.runner.intercepting;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface InterceptingActivityFactory {
    Activity create(ClassLoader r3, String r4, Intent r5);

    boolean shouldIntercept(ClassLoader r3, String r4, Intent r5);
}
