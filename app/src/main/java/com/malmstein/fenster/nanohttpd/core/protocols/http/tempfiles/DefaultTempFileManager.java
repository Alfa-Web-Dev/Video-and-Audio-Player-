package com.malmstein.fenster.nanohttpd.core.protocols.http.tempfiles;

import com.malmstein.fenster.nanohttpd.core.protocols.http.NanoHTTPD;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultTempFileManager implements ITempFileManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f50736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f50737b;

    public DefaultTempFileManager() {
        File r3 = new File(System.getProperty("java.io.tmpdir"));
        this.f50736a = r3;
        if (r3.exists() == true) goto L5;
        r3.mkdirs();
    L5:
        this.f50737b = new ArrayList();
    }

    @Override // com.malmstein.fenster.nanohttpd.core.protocols.http.tempfiles.ITempFileManager
    public void clear() {
        Iterator r3 = this.f50737b.iterator();
    L4:
        if (r3.hasNext() == false) goto L10;
        ((ITempFile) r3.next()).delete();     // Catch: Exception -> L8
    L8:
        e = move-exception;
        NanoHTTPD.f50644m.d(Level.WARNING, "could not delete file ", e);
        goto L4
    L10:
        this.f50737b.clear();
    }
}
