package org.junit.runner.notification;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.junit.runner.Description;
import org.junit.runner.Result;

/* JADX INFO: loaded from: classes4.dex */
public class RunListener {

    @Target({ElementType.TYPE})
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    public @interface ThreadSafe {
    }

    public RunListener() {
    }

    public void a(Failure r3) {
    }

    public void b(Failure r3) {
    }

    public void c(Description r3) {
    }

    public void d(Description r3) {
    }

    public void e(Result r3) {
    }

    public void f(Description r3) {
    }

    public void g(Description r3) {
    }

    public void h(Description r3) {
    }

    public void i(Description r3) {
    }
}
