package com.mbridge.msdk.foundation.download.core;

import android.content.Context;
import com.mbridge.msdk.foundation.download.MBDownloadConfig;
import com.mbridge.msdk.foundation.download.database.DatabaseHelper;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.download.database.IDatabaseHelper;
import com.mbridge.msdk.foundation.download.utils.ILogger;
import com.mbridge.msdk.foundation.download.utils.Objects;
import com.mbridge.msdk.thrid.okhttp.i;
import com.mbridge.msdk.thrid.okhttp.internal.c;
import com.mbridge.msdk.thrid.okhttp.m;
import com.mbridge.msdk.thrid.okhttp.v;
import com.mbridge.msdk.thrid.okhttp.w;
import java.util.ArrayList;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class GlobalComponent {
    private static volatile GlobalComponent INSTANCE;
    private int byteBufferSize;
    private MBDownloadConfig config;
    private Context context;
    private IDatabaseHelper databaseHelper;
    private String databaseTableName;
    private ILogger logger;
    private volatile v okHttpClient;

    private GlobalComponent() {
        this.byteBufferSize = 4096;
        this.databaseTableName = DownloadModel.TABLE_NAME;
    }

    public static GlobalComponent getInstance() {
        if (Objects.isNull(INSTANCE) == false) goto L16;
        monitor-enter(GlobalComponent.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (Objects.isNull(INSTANCE) == false) goto L11;
        INSTANCE = new GlobalComponent();     // Catch: Throwable -> L9
    L11:
        monitor-exit(GlobalComponent.class);     // Catch: Throwable -> L9
    L16:
        return INSTANCE;
    }

    public int getByteBufferSize() {
        return this.byteBufferSize;
    }

    public Context getContext() {
        return this.context;
    }

    public IDatabaseHelper getDatabaseHelper() {
        return this.databaseHelper;
    }

    public String getDatabaseTableName() {
        return this.databaseTableName;
    }

    public ILogger getLogger() {
        if (this.logger != null) goto L6;
        this.logger = new AnonymousClass1(this);
    L6:
        return this.logger;
    }

    public v getOkHttpClient() {
        if (this.okHttpClient != null) goto L6;
        ArrayList r3 = new ArrayList();
        r3.add(w.f56843c);
        m r4 = new m(new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), c.a("OkHttp Dispatcher", false)));
        r4.a(this.config.getMaxRequests());
        r4.b(this.config.getMaxRequestsPerHost());
        v.b r5 = new v.b();
        long r6 = this.config.getDefaultConnectTimeout();
        TimeUnit r7 = TimeUnit.MILLISECONDS;
        this.okHttpClient = r5.b(r6, r7).d(this.config.getDefaultConnectTimeout(), r7).e(this.config.getDefaultWriteTimeout(), r7).a(r4).c(this.config.getDefaultPingInterval(), r7).b(true).a(new i(32, 5, TimeUnit.MINUTES)).a(r3).a();
    L6:
        return this.okHttpClient;
    }

    public void initialize(Context r3, MBDownloadConfig r4) {
        this.context = r3.getApplicationContext();
        this.logger = r4.getLogger();
        this.config = r4;
        if (r4.getDatabaseHandler() != null) goto L5;
    L8:
        this.databaseHelper = new AnonymousClass2(this);
        return;
    L5:
        if (r4.getDatabaseHelper() == null) goto L8;
        this.databaseHelper = new DatabaseHelper(r3, r4.getDatabaseHandler(), r4.getDatabaseHelper());
    }
}
