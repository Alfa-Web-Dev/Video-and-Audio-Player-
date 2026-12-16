package org.slf4j.helpers;

import java.io.ObjectStreamException;
import java.io.Serializable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes4.dex */
abstract class NamedLoggerBase implements Logger, Serializable {
    private static final long serialVersionUID = 7535258609338176893L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f99707a;

    NamedLoggerBase() {
    }

    @Override // org.slf4j.Logger
    public String getName() {
        return this.f99707a;
    }

    protected Object readResolve() throws ObjectStreamException {
        return LoggerFactory.j(getName());
    }
}
