package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class DefaultDataSource implements DataSource {
    private static final String SCHEME_ASSET = "asset";
    private static final String SCHEME_CONTENT = "content";
    private static final String SCHEME_RAW = "rawresource";
    private static final String SCHEME_RTMP = "rtmp";
    private static final String TAG = "DefaultDataSource";
    private DataSource assetDataSource;
    private final DataSource baseDataSource;
    private DataSource contentDataSource;
    private final Context context;
    private DataSource dataSchemeDataSource;
    private DataSource dataSource;
    private DataSource fileDataSource;
    private final TransferListener<? super DataSource> listener;
    private DataSource rawResourceDataSource;
    private DataSource rtmpDataSource;

    public DefaultDataSource(Context r8, TransferListener<? super DataSource> r9, String r10, boolean r11) {
        this(r8, r9, r10, 8000, 8000, r11);
    }

    private DataSource getAssetDataSource() {
        if (this.assetDataSource != null) goto L6;
        this.assetDataSource = new AssetDataSource(this.context, this.listener);
    L6:
        return this.assetDataSource;
    }

    private DataSource getContentDataSource() {
        if (this.contentDataSource != null) goto L6;
        this.contentDataSource = new ContentDataSource(this.context, this.listener);
    L6:
        return this.contentDataSource;
    }

    private DataSource getDataSchemeDataSource() {
        if (this.dataSchemeDataSource != null) goto L6;
        this.dataSchemeDataSource = new DataSchemeDataSource();
    L6:
        return this.dataSchemeDataSource;
    }

    private DataSource getFileDataSource() {
        if (this.fileDataSource != null) goto L6;
        this.fileDataSource = new FileDataSource(this.listener);
    L6:
        return this.fileDataSource;
    }

    private DataSource getRawResourceDataSource() {
        if (this.rawResourceDataSource != null) goto L6;
        this.rawResourceDataSource = new RawResourceDataSource(this.context, this.listener);
    L6:
        return this.rawResourceDataSource;
    }

    private DataSource getRtmpDataSource() {
        if (this.rtmpDataSource != null) goto L14;
        this.rtmpDataSource = (DataSource) Class.forName("com.mbridge.msdk.playercommon.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);     // Catch: Exception -> L6 ClassNotFoundException -> L9
    L11:
        if (this.rtmpDataSource != null) goto L14;
        this.rtmpDataSource = this.baseDataSource;
    L9:
        Log.w(TAG, "Attempting to play RTMP stream without depending on the RTMP extension");
    L6:
        e = move-exception;
        throw new RuntimeException("Error instantiating RTMP extension", e);
    L14:
        return this.rtmpDataSource;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public void close() throws IOException {
        DataSource r3 = this.dataSource;
        if (r3 != null) goto L12;
        return;
    L12:
        r3.close();     // Catch: Throwable -> L8
        this.dataSource = null;
        return;
    L8:
        th = move-exception;
        this.dataSource = null;
        throw th;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public Uri getUri() {
        DataSource r3 = this.dataSource;
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.getUri();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public long open(DataSpec r3) throws IOException {
        if (this.dataSource != null) goto L5;
        boolean r4 = true;
    L6:
        Assertions.checkState(r4);
        String r5 = r3.uri.getScheme();
        if (Util.isLocalFileUri(r3.uri) == false) goto L13;
        if (r3.uri.getPath().startsWith("/android_asset/") == false) goto L11;
        this.dataSource = getAssetDataSource();
    L29:
        return this.dataSource.open(r3);
    L11:
        this.dataSource = getFileDataSource();
        goto L29
    L13:
        if (SCHEME_ASSET.equals(r5) == false) goto L16;
        this.dataSource = getAssetDataSource();
        goto L29
    L16:
        if ("content".equals(r5) == false) goto L19;
        this.dataSource = getContentDataSource();
        goto L29
    L19:
        if (SCHEME_RTMP.equals(r5) == false) goto L22;
        this.dataSource = getRtmpDataSource();
        goto L29
    L22:
        if ("data".equals(r5) == false) goto L25;
        this.dataSource = getDataSchemeDataSource();
        goto L29
    L25:
        if ("rawresource".equals(r5) == false) goto L27;
        this.dataSource = getRawResourceDataSource();
        goto L29
    L27:
        this.dataSource = this.baseDataSource;
        goto L29
    L5:
        r4 = false;
        goto L6
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public int read(byte[] r3, int r4, int r5) throws IOException {
        return this.dataSource.read(r3, r4, r5);
    }

    public DefaultDataSource(Context r9, TransferListener<? super DataSource> r10, String r11, int r12, int r13, boolean r14) {
        this(r9, r10, new DefaultHttpDataSource(r11, null, r10, r12, r13, r14, null));
    }

    public DefaultDataSource(Context r3, TransferListener<? super DataSource> r4, DataSource r5) {
        this.context = r3.getApplicationContext();
        this.listener = r4;
        this.baseDataSource = (DataSource) Assertions.checkNotNull(r5);
    }
}
