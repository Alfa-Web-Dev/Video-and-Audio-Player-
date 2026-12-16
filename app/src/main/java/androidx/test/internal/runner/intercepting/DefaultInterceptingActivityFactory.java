package androidx.test.internal.runner.intercepting;

import android.app.Activity;
import android.content.Intent;
import androidx.test.runner.intercepting.InterceptingActivityFactory;

/* JADX INFO: loaded from: classes2.dex */
public final class DefaultInterceptingActivityFactory implements InterceptingActivityFactory {
    public DefaultInterceptingActivityFactory() {
    }

    @Override // androidx.test.runner.intercepting.InterceptingActivityFactory
    public Activity create(ClassLoader r3, String r4, Intent r5) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.test.runner.intercepting.InterceptingActivityFactory
    public boolean shouldIntercept(ClassLoader r3, String r4, Intent r5) {
        return false;
    }
}
