package com.malmstein.fenster.nanohttpd.core.protocols.http.tempfiles;

import com.malmstein.fenster.nanohttpd.core.util.IFactory;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultTempFileManagerFactory implements IFactory<ITempFileManager> {
    public DefaultTempFileManagerFactory() {
    }

    public ITempFileManager a() {
        return new DefaultTempFileManager();
    }

    @Override // com.malmstein.fenster.nanohttpd.core.util.IFactory
    public /* bridge */ /* synthetic */ Object create() {
        return a();
    }
}
