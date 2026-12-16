package org.slf4j.helpers;

import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class NOPLoggerFactory implements ILoggerFactory {
    public NOPLoggerFactory() {
    }

    @Override // org.slf4j.ILoggerFactory
    public Logger a(String r3) {
        return NOPLogger.f99706b;
    }
}
