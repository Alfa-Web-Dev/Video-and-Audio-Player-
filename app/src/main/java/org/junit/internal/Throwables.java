package org.junit.internal;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class Throwables {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Method f99320a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f99321b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f99322c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f99323d = null;

    private static abstract enum State extends Enum<State> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final State f99325a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final State f99326b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final State f99327c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final State f99328d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ State[] f99329e = null;

        static {
            final String r3 = "PROCESSING_OTHER_CODE";
            final int r4 = 0;
            State r5 = new AnonymousClass1(r3, r4);
            f99325a = r5;
            final String r6 = "PROCESSING_TEST_FRAMEWORK_CODE";
            final int r7 = 1;
            State r8 = new AnonymousClass2(r6, r7);
            f99326b = r8;
            final String r9 = "PROCESSING_REFLECTION_CODE";
            final int r10 = 2;
            State r11 = new AnonymousClass3(r9, r10);
            f99327c = r11;
            final String r12 = "DONE";
            final int r13 = 3;
            State r14 = new AnonymousClass4(r12, r13);
            f99328d = r14;
            f99329e = new State[]{r5, r8, r11, r14};
        }

        private State(String r3, int r4) {
            super(r3, r4);
        }

        public static State valueOf(String r3) {
            return (State) Enum.valueOf(State.class, r3);
        }

        public static State[] values() {
            return (State[]) f99329e.clone();
        }

        protected abstract State a(String r3);

        public final State b(StackTraceElement r3) {
            return a(r3.getClassName() + "." + r3.getMethodName() + "()");
        }

        /* synthetic */ State(String r3, int r4, AnonymousClass1 r5) {
            this(r3, r4);
        }
    }

    static {
        f99320a = k();
        f99321b = new String[]{"org.junit.runner.", "org.junit.runners.", "org.junit.experimental.runners.", "org.junit.internal.", "junit.extensions", "junit.framework", "junit.runner", "junit.textui"};
        f99322c = new String[]{"org.junit.internal.StackTracesTest"};
        f99323d = new String[]{"sun.reflect.", "java.lang.reflect.", "jdk.internal.reflect.", "org.junit.rules.RunRules.<init>(", "org.junit.rules.RunRules.applyAll(", "org.junit.runners.RuleContainer.apply(", "junit.framework.TestCase.runBare("};
    }

    static /* synthetic */ boolean a(String r3) {
        return n(r3);
    }

    static /* synthetic */ boolean b(String r3) {
        return m(r3);
    }

    private static void c(List r3, StringBuilder r4) {
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r4.append(String.format("%s%n", new Object[]{(String) r5.next()}));
        goto L4
    }

    private static List d(final List r3) {
        return new AnonymousClass1(r3);
    }

    private static List e(Throwable r4) {
        if (r4.getCause() == null) goto L5;
    L6:
        BufferedReader r3 = new BufferedReader(new StringReader(f(r4).substring(r4.toString().length())));
        ArrayList r5 = new ArrayList();
    L22:
        String r6 = r3.readLine();     // Catch: IOException -> L21
        if (r6 == null) goto L20;
        if (r6.startsWith("Caused by: ") == true) goto L13;
        if (r6.trim().startsWith("Suppressed: ") == false) goto L22;
    L13:
        r5.add(r6);     // Catch: IOException -> L21
    L14:
        String r7 = r3.readLine();     // Catch: IOException -> L21
        if (r7 == null) goto L18;
        r5.add(r7);     // Catch: IOException -> L21
        goto L14
    L18:
        return r5;
    L20:
        return Collections.EMPTY_LIST;
    L5:
        if (j(r4) == false) goto L20;
        goto L6
    }

    private static String f(Throwable r3) {
        StringWriter r4 = new StringWriter();
        r3.printStackTrace(new PrintWriter(r4));
        return r4.toString();
    }

    public static String g(Throwable r3) {
        StringWriter r4 = new StringWriter();
        r3.printStackTrace(new PrintWriter(r4));
        return r4.toString();
    }

    public static String h(Throwable r3) {
        List r4 = i(r3);
        if (r4.isEmpty() == true) goto L5;
        StringBuilder r5 = new StringBuilder(r3.toString());
        c(r4, r5);
        c(e(r3), r5);
        return r5.toString();
    L5:
        return f(r3);
    }

    private static List i(Throwable r6) {
        List r3 = Arrays.asList(r6.getStackTrace());
        int r4 = r3.size();
        State r5 = State.f99325a;
        Iterator r7 = d(r3).iterator();
    L4:
        if (r7.hasNext() == false) goto L17;
        r5 = r5.b((StackTraceElement) r7.next());
        if (r5 == State.f99328d) goto L7;
        r4 = r4 - 1;
        goto L4
    L7:
        ArrayList r8 = new ArrayList(r4 + 2);
        r8.add("");
        Iterator r9 = r3.subList(0, r4).iterator();
    L9:
        if (r9.hasNext() == false) goto L12;
        r8.add("\tat " + ((StackTraceElement) r9.next()));
        goto L9
    L12:
        if (r6.getCause() == null) goto L14;
        r8.add("\t... " + (r3.size() - r8.size()) + " trimmed");
    L14:
        return r8;
    L17:
        return Collections.EMPTY_LIST;
    }

    private static boolean j(Throwable r3) {
        Method r4 = f99320a;
        if (r4 != null) goto L12;
        return false;
    L12:
        if (((Throwable[]) r4.invoke(r3, null)).length == 0) goto L10;
        return true;
    L10:
        return false;
    }

    private static Method k() {
        return Throwable.class.getMethod("getSuppressed", null);
    L8:
        return null;
    }

    private static boolean l(String r4, String[] r5) {
        int r3 = r5.length;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L9;
        if (r4.startsWith(r5[r6]) == true) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    private static boolean m(String r3) {
        return l(r3, f99323d);
    }

    private static boolean n(String r3) {
        if (l(r3, f99321b) == true) goto L5;
        return false;
    L5:
        if (l(r3, f99322c) == true) goto L10;
        return true;
    L10:
        return false;
    }

    public static Exception p(Throwable r3) {
        o(r3);
        return null;
    }

    private static void o(Throwable r3) {
        throw r3;
    }
}
