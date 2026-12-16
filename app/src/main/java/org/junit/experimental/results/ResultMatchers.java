package org.junit.experimental.results;

import org.hamcrest.BaseMatcher;
import org.hamcrest.Description;
import org.hamcrest.Matcher;
import org.hamcrest.TypeSafeMatcher;
import org.junit.runner.notification.Failure;

/* JADX INFO: loaded from: classes6.dex */
public class ResultMatchers {

    /* JADX INFO: renamed from: org.junit.experimental.results.ResultMatchers$2, reason: invalid class name */
    final class AnonymousClass2 extends BaseMatcher<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f99280a;

        @Override // org.hamcrest.SelfDescribing
        public void a(Description r3) {
            r3.b("has single failure containing " + this.f99280a);
        }

        @Override // org.hamcrest.Matcher
        public boolean c(Object r3) {
            if (r3.toString().contains(this.f99280a) == true) goto L5;
            return false;
        L5:
            if (ResultMatchers.a(1).c(r3) == false) goto L9;
            return true;
        L9:
            return false;
        }
    }

    /* JADX INFO: renamed from: org.junit.experimental.results.ResultMatchers$3, reason: invalid class name */
    final class AnonymousClass3 extends TypeSafeMatcher<PrintableResult> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Matcher f99281c;

        @Override // org.hamcrest.SelfDescribing
        public void a(Description r3) {
            r3.b("has failure with exception matching ");
            this.f99281c.a(r3);
        }

        @Override // org.hamcrest.TypeSafeMatcher
        public /* bridge */ /* synthetic */ boolean f(Object r3) {
            return g((PrintableResult) r3);
        }

        public boolean g(PrintableResult r4) {
            if (r4.a() == 1) goto L5;
        L7:
            return false;
        L5:
            if (this.f99281c.c(((Failure) r4.b().get(0)).g()) == false) goto L7;
            return true;
        }
    }

    /* JADX INFO: renamed from: org.junit.experimental.results.ResultMatchers$4, reason: invalid class name */
    final class AnonymousClass4 extends TypeSafeMatcher<PrintableResult> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f99282c;

        @Override // org.hamcrest.SelfDescribing
        public void a(Description r3) {
            r3.b("has failure containing " + this.f99282c);
        }

        @Override // org.hamcrest.TypeSafeMatcher
        public /* bridge */ /* synthetic */ boolean f(Object r3) {
            return g((PrintableResult) r3);
        }

        public boolean g(PrintableResult r3) {
            if (r3.a() > 0) goto L5;
            return false;
        L5:
            if (r3.toString().contains(this.f99282c) == false) goto L10;
            return true;
        L10:
            return false;
        }
    }

    public static Matcher a(final int r3) {
        return new AnonymousClass1(r3);
    }
}
