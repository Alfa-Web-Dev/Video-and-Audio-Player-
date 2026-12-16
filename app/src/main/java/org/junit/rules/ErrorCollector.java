package org.junit.rules;

import java.util.List;
import java.util.concurrent.Callable;
import org.hamcrest.Matcher;
import org.junit.Assert;
import org.junit.runners.model.MultipleFailureException;

/* JADX INFO: loaded from: classes7.dex */
public class ErrorCollector extends Verifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f99402a;

    /* JADX INFO: renamed from: org.junit.rules.ErrorCollector$1, reason: invalid class name */
    class AnonymousClass1 implements Callable<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f99403a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f99404b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Matcher f99405c;

        @Override // java.util.concurrent.Callable
        public Object call() {
            Assert.d(this.f99403a, this.f99404b, this.f99405c);
            return this.f99404b;
        }
    }

    @Override // org.junit.rules.Verifier
    protected void a() {
        MultipleFailureException.a(this.f99402a);
    }
}
