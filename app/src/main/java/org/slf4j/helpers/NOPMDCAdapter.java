package org.slf4j.helpers;

import java.util.Map;
import org.slf4j.spi.MDCAdapter;

/* JADX INFO: loaded from: classes4.dex */
public class NOPMDCAdapter implements MDCAdapter {
    public NOPMDCAdapter() {
    }

    @Override // org.slf4j.spi.MDCAdapter
    public Map a() {
        return null;
    }

    @Override // org.slf4j.spi.MDCAdapter
    public void b(Map r3) {
    }

    @Override // org.slf4j.spi.MDCAdapter
    public void clear() {
    }

    @Override // org.slf4j.spi.MDCAdapter
    public void remove(String r3) {
    }
}
