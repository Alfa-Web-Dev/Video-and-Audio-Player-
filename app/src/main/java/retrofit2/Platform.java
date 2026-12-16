package retrofit2;

import ads_mobile_sdk.oi4;
import ads_mobile_sdk.qi4;
import ads_mobile_sdk.si4;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes8.dex */
class Platform {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Platform f100003c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f100004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Constructor f100005b;

    static final class Android extends Platform {

        static final class MainThreadExecutor implements Executor {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Handler f100006a;

            MainThreadExecutor() {
                this.f100006a = new Handler(Looper.getMainLooper());
            }

            @Override // java.util.concurrent.Executor
            public void execute(Runnable r3) {
                this.f100006a.post(r3);
            }
        }

        Android() {
            super(true);
        }

        @Override // retrofit2.Platform
        public Executor b() {
            return new MainThreadExecutor();
        }

        @Override // retrofit2.Platform
        Object g(Method r3, Class r4, Object r5, Object... r6) {
            if (Build.VERSION.SDK_INT < 26) goto L7;
            return super.g(r3, r4, r5, r6);
        L7:
            throw new UnsupportedOperationException("Calling default methods on API 24 and 25 is not supported");
        }
    }

    static {
        f100003c = e();
    }

    Platform(boolean r4) {
        this.f100004a = r4;
        Constructor r3 = null;
        if (r4 == true) goto L8;
    L5:
        this.f100005b = r3;
        return;
    L8:
        r3 = c.a().getDeclaredConstructor(new Class[]{Class.class, Integer.TYPE});     // Catch: Throwable -> L7
        r3.setAccessible(true);     // Catch: Throwable -> L7
        goto L5
    }

    private static Platform e() {
        if ("Dalvik".equals(System.getProperty("java.vm.name")) == false) goto L7;
        return new Android();
    L7:
        return new Platform(true);
    }

    static Platform f() {
        return f100003c;
    }

    List a(Executor r4) {
        DefaultCallAdapterFactory r3 = new DefaultCallAdapterFactory(r4);
        if (this.f100004a == false) goto L7;
        return Arrays.asList(new CallAdapter.Factory[]{CompletableFutureCallAdapterFactory.f99901a, r3});
    L7:
        return Collections.singletonList(r3);
    }

    Executor b() {
        return null;
    }

    List c() {
        if (this.f100004a == false) goto L7;
        return Collections.singletonList(OptionalConverterFactory.f99956a);
    L7:
        return Collections.EMPTY_LIST;
    }

    int d() {
        return this.f100004a ? 1 : 0;
    }

    Object g(Method r3, Class r4, Object r5, Object... r6) {
        Constructor r7 = this.f100005b;
        if (r7 == null) goto L5;
        MethodHandles.Lookup r8 = d.a(r7.newInstance(new Object[]{r4, -1}));
    L7:
        return si4.a(qi4.a(e.a(r8, r3, r4), r5), r6);
    L5:
        r8 = oi4.a();
        goto L7
    }

    boolean h(Method r3) {
        if (this.f100004a == true) goto L5;
        return false;
    L5:
        if (r3.isDefault() == false) goto L10;
        return true;
    L10:
        return false;
    }
}
