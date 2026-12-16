package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: loaded from: classes8.dex */
@IgnoreJRERequirement
final class CompletableFutureCallAdapterFactory extends CallAdapter.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final CallAdapter.Factory f99901a = null;

    @IgnoreJRERequirement
    private static final class BodyCallAdapter<R> implements CallAdapter<R, CompletableFuture<R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Type f99902a;

        @IgnoreJRERequirement
        private class BodyCallback implements Callback<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CompletableFuture f99903a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ BodyCallAdapter f99904b;

            public BodyCallback(BodyCallAdapter r3, CompletableFuture r4) {
                this.f99904b = r3;
                this.f99903a = r4;
            }

            @Override // retrofit2.Callback
            public void a(Call r3, Throwable r4) {
                this.f99903a.completeExceptionally(r4);
            }

            @Override // retrofit2.Callback
            public void b(Call r3, Response r4) {
                if (r4.e() == false) goto L6;
                this.f99903a.complete(r4.a());
                return;
            L6:
                this.f99903a.completeExceptionally(new HttpException(r4));
            }
        }

        BodyCallAdapter(Type r3) {
            this.f99902a = r3;
        }

        @Override // retrofit2.CallAdapter
        public Type a() {
            return this.f99902a;
        }

        @Override // retrofit2.CallAdapter
        public /* bridge */ /* synthetic */ Object b(Call r3) {
            return c(r3);
        }

        public CompletableFuture c(Call r3) {
            CallCancelCompletableFuture r4 = new CallCancelCompletableFuture(r3);
            r3.d(new BodyCallback(this, r4));
            return r4;
        }
    }

    @IgnoreJRERequirement
    private static final class CallCancelCompletableFuture<T> extends CompletableFuture<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Call f99905a;

        CallCancelCompletableFuture(Call r3) {
            this.f99905a = r3;
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public boolean cancel(boolean r3) {
            if (r3 == false) goto L5;
            this.f99905a.cancel();
        L5:
            return super.cancel(r3);
        }
    }

    @IgnoreJRERequirement
    private static final class ResponseCallAdapter<R> implements CallAdapter<R, CompletableFuture<Response<R>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Type f99906a;

        @IgnoreJRERequirement
        private class ResponseCallback implements Callback<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CompletableFuture f99907a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ResponseCallAdapter f99908b;

            public ResponseCallback(ResponseCallAdapter r3, CompletableFuture r4) {
                this.f99908b = r3;
                this.f99907a = r4;
            }

            @Override // retrofit2.Callback
            public void a(Call r3, Throwable r4) {
                this.f99907a.completeExceptionally(r4);
            }

            @Override // retrofit2.Callback
            public void b(Call r3, Response r4) {
                this.f99907a.complete(r4);
            }
        }

        ResponseCallAdapter(Type r3) {
            this.f99906a = r3;
        }

        @Override // retrofit2.CallAdapter
        public Type a() {
            return this.f99906a;
        }

        @Override // retrofit2.CallAdapter
        public /* bridge */ /* synthetic */ Object b(Call r3) {
            return c(r3);
        }

        public CompletableFuture c(Call r3) {
            CallCancelCompletableFuture r4 = new CallCancelCompletableFuture(r3);
            r3.d(new ResponseCallback(this, r4));
            return r4;
        }
    }

    static {
        f99901a = new CompletableFutureCallAdapterFactory();
    }

    CompletableFutureCallAdapterFactory() {
    }

    @Override // retrofit2.CallAdapter.Factory
    public CallAdapter a(Type r3, Annotation[] r4, Retrofit r5) {
        if (CallAdapter.Factory.c(r3) == CompletableFuture.class) goto L7;
        return null;
    L7:
        if ((r3 instanceof ParameterizedType) == false) goto L19;
        Type r6 = CallAdapter.Factory.b(0, (ParameterizedType) r3);
        if (CallAdapter.Factory.c(r6) == Response.class) goto L13;
        return new BodyCallAdapter(r6);
    L13:
        if ((r6 instanceof ParameterizedType) == false) goto L17;
        return new ResponseCallAdapter(CallAdapter.Factory.b(0, (ParameterizedType) r6));
    L17:
        throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
    L19:
        throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
    }
}
