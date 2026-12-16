package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes8.dex */
public final class Retrofit {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f100061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final okhttp3.Call.Factory f100062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final HttpUrl f100063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final List f100064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final List f100065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Executor f100066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final boolean f100067g;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Platform f100072a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private okhttp3.Call.Factory f100073b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private HttpUrl f100074c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f100075d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List f100076e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Executor f100077f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f100078g;

        Builder(Platform r3) {
            this.f100075d = new ArrayList();
            this.f100076e = new ArrayList();
            this.f100072a = r3;
        }

        public Builder a(Converter.Factory r3) {
            List r4 = this.f100075d;
            Objects.requireNonNull(r3, "factory == null");
            r4.add(r3);
            return this;
        }

        public Builder b(String r3) {
            Objects.requireNonNull(r3, "baseUrl == null");
            return c(HttpUrl.h(r3));
        }

        public Builder c(HttpUrl r4) {
            Objects.requireNonNull(r4, "baseUrl == null");
            List r3 = r4.m();
            if ("".equals(r3.get(r3.size() - 1)) == false) goto L7;
            this.f100074c = r4;
            return this;
        L7:
            throw new IllegalArgumentException("baseUrl must end in /: " + r4);
        }

        public Retrofit d() {
            if (this.f100074c == null) goto L13;
            okhttp3.Call.Factory r3 = this.f100073b;
            if (r3 != null) goto L7;
            r3 = new OkHttpClient();
        L7:
            okhttp3.Call.Factory r4 = r3;
            Executor r5 = this.f100077f;
            if (r5 != null) goto L10;
            r5 = this.f100072a.b();
        L10:
            Executor r6 = r5;
            ArrayList r7 = new ArrayList(this.f100076e);
            r7.addAll(this.f100072a.a(r6));
            ArrayList r8 = new ArrayList((this.f100075d.size() + 1) + this.f100072a.d());
            r8.add(new BuiltInConverters());
            r8.addAll(this.f100075d);
            r8.addAll(this.f100072a.c());
            return new Retrofit(r4, this.f100074c, Collections.unmodifiableList(r8), Collections.unmodifiableList(r7), r6, this.f100078g);
        L13:
            throw new IllegalStateException("Base URL required.");
        }

        public Builder e(okhttp3.Call.Factory r3) {
            Objects.requireNonNull(r3, "factory == null");
            this.f100073b = r3;
            return this;
        }

        public Builder f(OkHttpClient r3) {
            Objects.requireNonNull(r3, "client == null");
            return e(r3);
        }

        public Builder() {
            this(Platform.f());
        }
    }

    Retrofit(okhttp3.Call.Factory r3, HttpUrl r4, List r5, List r6, Executor r7, boolean r8) {
        this.f100061a = new ConcurrentHashMap();
        this.f100062b = r3;
        this.f100063c = r4;
        this.f100064d = r5;
        this.f100065e = r6;
        this.f100066f = r7;
        this.f100067g = r8;
    }

    private void j(Class r6) {
        if (r6.isInterface() == false) goto L27;
        ArrayDeque r3 = new ArrayDeque(1);
        r3.add(r6);
    L6:
        if (r3.isEmpty() == true) goto L16;
        Class r4 = (Class) r3.removeFirst();
        if (r4.getTypeParameters().length != 0) goto L9;
        Collections.addAll(r3, r4.getInterfaces());
        goto L6
    L9:
        StringBuilder r5 = new StringBuilder("Type parameters are unsupported on ");
        r5.append(r4.getName());
        if (r4 == r6) goto L13;
        r5.append(" which is an interface of ");
        r5.append(r6.getName());
    L13:
        throw new IllegalArgumentException(r5.toString());
    L16:
        if (this.f100067g == false) goto L25;
        Platform r7 = Platform.f();
        Method[] r8 = r6.getDeclaredMethods();
        int r9 = r8.length;
        int r10 = 0;
    L18:
        if (r10 >= r9) goto L34;
        Method r11 = r8[r10];
        if (r7.h(r11) == true) goto L24;
        if (Modifier.isStatic(r11.getModifiers()) == true) goto L24;
        c(r11);
    L24:
        r10 = r10 + 1;
        goto L18
    L34:
        return;
    L25:
        return;
    L27:
        throw new IllegalArgumentException("API declarations must be interfaces.");
    }

    public CallAdapter a(Type r3, Annotation[] r4) {
        return d(null, r3, r4);
    }

    public Object b(final Class r4) {
        j(r4);
        return Proxy.newProxyInstance(r4.getClassLoader(), new Class[]{r4}, new AnonymousClass1(this, r4));
    }

    ServiceMethod c(Method r4) {
        ServiceMethod r3 = (ServiceMethod) this.f100061a.get(r4);
        if (r3 == null) goto L5;
        return r3;
    L5:
        Map r5 = this.f100061a;
        monitor-enter(r5);
        ServiceMethod r6 = (ServiceMethod) this.f100061a.get(r4);     // Catch: Throwable -> L10
        if (r6 != null) goto L12;
        r6 = ServiceMethod.b(this, r4);     // Catch: Throwable -> L10
        this.f100061a.put(r4, r6);     // Catch: Throwable -> L10
    L12:
        monitor-exit(r5);     // Catch: Throwable -> L10
        return r6;
    L10:
        th = move-exception;
        throw th;
    }

    public CallAdapter d(CallAdapter.Factory r5, Type r6, Annotation[] r7) {
        Objects.requireNonNull(r6, "returnType == null");
        Objects.requireNonNull(r7, "annotations == null");
        int r3 = this.f100065e.indexOf(r5) + 1;
        int r4 = this.f100065e.size();
        int r8 = r3;
    L3:
        if (r8 >= r4) goto L8;
        CallAdapter r9 = ((CallAdapter.Factory) this.f100065e.get(r8)).a(r6, r7, this);
        if (r9 != null) goto L6;
        r8 = r8 + 1;
        goto L3
    L6:
        return r9;
    L8:
        StringBuilder r10 = new StringBuilder("Could not locate call adapter for ");
        r10.append(r6);
        r10.append(".\n");
        if (r5 == null) goto L14;
        r10.append("  Skipped:");
        int r11 = 0;
    L11:
        if (r11 >= r3) goto L13;
        r10.append("\n   * ");
        r10.append(((CallAdapter.Factory) this.f100065e.get(r11)).getClass().getName());
        r11 = r11 + 1;
        goto L11
    L13:
        r10.append('\n');
    L14:
        r10.append("  Tried:");
        int r12 = this.f100065e.size();
    L15:
        if (r3 >= r12) goto L18;
        r10.append("\n   * ");
        r10.append(((CallAdapter.Factory) this.f100065e.get(r3)).getClass().getName());
        r3 = r3 + 1;
        goto L15
    L18:
        throw new IllegalArgumentException(r10.toString());
    }

    public Converter e(Converter.Factory r5, Type r6, Annotation[] r7, Annotation[] r8) {
        Objects.requireNonNull(r6, "type == null");
        Objects.requireNonNull(r7, "parameterAnnotations == null");
        Objects.requireNonNull(r8, "methodAnnotations == null");
        int r3 = this.f100064d.indexOf(r5) + 1;
        int r4 = this.f100064d.size();
        int r9 = r3;
    L3:
        if (r9 >= r4) goto L8;
        Converter r10 = ((Converter.Factory) this.f100064d.get(r9)).c(r6, r7, r8, this);
        if (r10 != null) goto L6;
        r9 = r9 + 1;
        goto L3
    L6:
        return r10;
    L8:
        StringBuilder r11 = new StringBuilder("Could not locate RequestBody converter for ");
        r11.append(r6);
        r11.append(".\n");
        if (r5 == null) goto L14;
        r11.append("  Skipped:");
        int r12 = 0;
    L11:
        if (r12 >= r3) goto L13;
        r11.append("\n   * ");
        r11.append(((Converter.Factory) this.f100064d.get(r12)).getClass().getName());
        r12 = r12 + 1;
        goto L11
    L13:
        r11.append('\n');
    L14:
        r11.append("  Tried:");
        int r13 = this.f100064d.size();
    L15:
        if (r3 >= r13) goto L18;
        r11.append("\n   * ");
        r11.append(((Converter.Factory) this.f100064d.get(r3)).getClass().getName());
        r3 = r3 + 1;
        goto L15
    L18:
        throw new IllegalArgumentException(r11.toString());
    }

    public Converter f(Converter.Factory r5, Type r6, Annotation[] r7) {
        Objects.requireNonNull(r6, "type == null");
        Objects.requireNonNull(r7, "annotations == null");
        int r3 = this.f100064d.indexOf(r5) + 1;
        int r4 = this.f100064d.size();
        int r8 = r3;
    L3:
        if (r8 >= r4) goto L8;
        Converter r9 = ((Converter.Factory) this.f100064d.get(r8)).d(r6, r7, this);
        if (r9 != null) goto L6;
        r8 = r8 + 1;
        goto L3
    L6:
        return r9;
    L8:
        StringBuilder r10 = new StringBuilder("Could not locate ResponseBody converter for ");
        r10.append(r6);
        r10.append(".\n");
        if (r5 == null) goto L14;
        r10.append("  Skipped:");
        int r11 = 0;
    L11:
        if (r11 >= r3) goto L13;
        r10.append("\n   * ");
        r10.append(((Converter.Factory) this.f100064d.get(r11)).getClass().getName());
        r11 = r11 + 1;
        goto L11
    L13:
        r10.append('\n');
    L14:
        r10.append("  Tried:");
        int r12 = this.f100064d.size();
    L15:
        if (r3 >= r12) goto L18;
        r10.append("\n   * ");
        r10.append(((Converter.Factory) this.f100064d.get(r3)).getClass().getName());
        r3 = r3 + 1;
        goto L15
    L18:
        throw new IllegalArgumentException(r10.toString());
    }

    public Converter g(Type r3, Annotation[] r4, Annotation[] r5) {
        return e(null, r3, r4, r5);
    }

    public Converter h(Type r3, Annotation[] r4) {
        return f(null, r3, r4);
    }

    public Converter i(Type r4, Annotation[] r5) {
        Objects.requireNonNull(r4, "type == null");
        Objects.requireNonNull(r5, "annotations == null");
        int r3 = this.f100064d.size();
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L9;
        Converter r7 = ((Converter.Factory) this.f100064d.get(r6)).e(r4, r5, this);
        if (r7 != null) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L9:
        return BuiltInConverters.ToStringConverter.f99898a;
    }
}
