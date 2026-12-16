package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;
import java.util.concurrent.Executor;
import okhttp3.Request;

/* JADX INFO: loaded from: classes8.dex */
final class DefaultCallAdapterFactory extends CallAdapter.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f99909a;

    static final class ExecutorCallbackCall<T> implements Call<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Executor f99913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Call f99914b;

        /* JADX INFO: renamed from: retrofit2.DefaultCallAdapterFactory$ExecutorCallbackCall$1, reason: invalid class name */
        class AnonymousClass1 implements Callback<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Callback f99915a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ExecutorCallbackCall f99916b;

            AnonymousClass1(ExecutorCallbackCall r3, Callback r4) {
                this.f99916b = r3;
                this.f99915a = r4;
            }

            public static /* synthetic */ void c(AnonymousClass1 r3, Callback r4, Throwable r5) {
                r4.a(r3.f99916b, r5);
            }

            public static /* synthetic */ void d(AnonymousClass1 r3, Callback r4, Response r5) {
                if (r3.f99916b.f99914b.I() == false) goto L6;
                r4.a(r3.f99916b, new IOException("Canceled"));
                return;
            L6:
                r4.b(r3.f99916b, r5);
            }

            @Override // retrofit2.Callback
            public void a(Call r3, final Throwable r4) {
                Executor r5 = this.f99916b.f99913a;
                final Callback r6 = this.f99915a;
                r5.execute(new b(this, r6, r4));
            }

            @Override // retrofit2.Callback
            public void b(Call r3, final Response r4) {
                Executor r5 = this.f99916b.f99913a;
                final Callback r6 = this.f99915a;
                r5.execute(new a(this, r6, r4));
            }
        }

        ExecutorCallbackCall(Executor r3, Call r4) {
            this.f99913a = r3;
            this.f99914b = r4;
        }

        @Override // retrofit2.Call
        public Request H() {
            return this.f99914b.H();
        }

        @Override // retrofit2.Call
        public boolean I() {
            return this.f99914b.I();
        }

        @Override // retrofit2.Call
        public void cancel() {
            this.f99914b.cancel();
        }

        public /* bridge */ /* synthetic */ Object clone() {
            return mo483clone();
        }

        @Override // retrofit2.Call
        public void d(Callback r3) {
            Objects.requireNonNull(r3, "callback == null");
            this.f99914b.d(new AnonymousClass1(this, r3));
        }

        @Override // retrofit2.Call
        /* JADX INFO: renamed from: clone, reason: collision with other method in class */
        public Call mo483clone() {
            return new ExecutorCallbackCall(this.f99913a, this.f99914b.mo483clone());
        }
    }

    DefaultCallAdapterFactory(Executor r3) {
        this.f99909a = r3;
    }

    @Override // retrofit2.CallAdapter.Factory
    public CallAdapter a(Type r3, Annotation[] r4, Retrofit r5) {
        final Executor r6 = null;
        if (CallAdapter.Factory.c(r3) == Call.class) goto L6;
        return null;
    L6:
        if ((r3 instanceof ParameterizedType) == false) goto L14;
        final Type r7 = Utils.g(0, (ParameterizedType) r3);
        if (Utils.l(r4, SkipCallbackExecutor.class) == true) goto L12;
        r6 = this.f99909a;
    L12:
        return new AnonymousClass1(this, r7, r6);
    L14:
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
