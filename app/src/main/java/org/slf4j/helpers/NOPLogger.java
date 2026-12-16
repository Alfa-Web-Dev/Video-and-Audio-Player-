package org.slf4j.helpers;

/* JADX INFO: loaded from: classes4.dex */
public class NOPLogger extends MarkerIgnoringBase {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final NOPLogger f99706b = null;
    private static final long serialVersionUID = -517220405410904473L;

    static {
        f99706b = new NOPLogger();
    }

    protected NOPLogger() {
    }

    @Override // org.slf4j.Logger
    public final void a(String r3) {
    }

    @Override // org.slf4j.Logger
    public final void b(String r3) {
    }

    @Override // org.slf4j.Logger
    public final void error(String r3, Throwable r4) {
    }

    @Override // org.slf4j.helpers.MarkerIgnoringBase, org.slf4j.helpers.NamedLoggerBase, org.slf4j.Logger
    public String getName() {
        return "NOP";
    }

    @Override // org.slf4j.Logger
    public final void info(String r3) {
    }
}
