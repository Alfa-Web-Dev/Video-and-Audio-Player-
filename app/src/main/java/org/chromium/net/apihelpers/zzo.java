package org.chromium.net.apihelpers;

import java.util.Objects;
import org.chromium.net.CronetException;

/* JADX INFO: loaded from: classes7.dex */
final class zzo extends CronetException {
    zzo(zzp r3, String r4, Throwable r5) {
        Objects.requireNonNull(r3);
        super("The request was canceled!", null);
    }
}
