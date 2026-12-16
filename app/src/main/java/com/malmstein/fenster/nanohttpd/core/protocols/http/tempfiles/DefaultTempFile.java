package com.malmstein.fenster.nanohttpd.core.protocols.http.tempfiles;

import com.malmstein.fenster.nanohttpd.core.protocols.http.NanoHTTPD;
import java.io.File;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultTempFile implements ITempFile {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f50734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final OutputStream f50735b;

    @Override // com.malmstein.fenster.nanohttpd.core.protocols.http.tempfiles.ITempFile
    public void delete() {
        NanoHTTPD.l(this.f50735b);
        if (this.f50734a.delete() == false) goto L6;
        return;
    L6:
        throw new Exception("could not delete temporary file: " + this.f50734a.getAbsolutePath());
    }
}
