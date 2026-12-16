package com.google.firebase.database.logging;

import android.util.Log;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class AndroidLogger extends DefaultLogger {
    public AndroidLogger(Logger.Level r3, List r4) {
        super(r3, r4);
    }

    @Override // com.google.firebase.database.logging.DefaultLogger
    protected String b(Logger.Level r3, String r4, String r5, long r6) {
        return r5;
    }

    @Override // com.google.firebase.database.logging.DefaultLogger
    protected void c(String r3, String r4) {
        Log.d(r3, r4);
    }

    @Override // com.google.firebase.database.logging.DefaultLogger
    protected void d(String r3, String r4) {
        Log.e(r3, r4);
    }

    @Override // com.google.firebase.database.logging.DefaultLogger
    protected void e(String r3, String r4) {
        Log.i(r3, r4);
    }

    @Override // com.google.firebase.database.logging.DefaultLogger
    protected void g(String r3, String r4) {
        Log.w(r3, r4);
    }
}
