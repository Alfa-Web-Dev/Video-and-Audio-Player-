package com.mbridge.msdk.playercommon.exoplayer2.offline;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class ProgressiveDownloadAction extends DownloadAction {
    public static final DownloadAction.Deserializer DESERIALIZER = null;
    private static final String TYPE = "progressive";
    private static final int VERSION = 0;

    @Nullable
    public final String customCacheKey;

    static {
        final String r3 = TYPE;
        final int r4 = 0;
        DESERIALIZER = new AnonymousClass1(r3, r4);
    }

    public ProgressiveDownloadAction(Uri r7, boolean r8, @Nullable byte[] r9, @Nullable String r10) {
        super(TYPE, 0, r7, r8, r9);
        this.customCacheKey = r10;
    }

    private String getCacheKey() {
        String r3 = this.customCacheKey;
        if (r3 == null) goto L6;
        return r3;
    L6:
        return CacheUtil.generateKey(this.uri);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadAction
    protected /* bridge */ /* synthetic */ Downloader createDownloader(DownloaderConstructorHelper r3) {
        return createDownloader(r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadAction
    public boolean equals(@Nullable Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if (super.equals(r3) == true) goto L10;
        return false;
    L10:
        return Util.areEqual(this.customCacheKey, ((ProgressiveDownloadAction) r3).customCacheKey);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadAction
    public int hashCode() {
        int r3 = super.hashCode() * 31;
        String r4 = this.customCacheKey;
        if (r4 == null) goto L5;
        int r5 = r4.hashCode();
    L7:
        return r3 + r5;
    L5:
        r5 = 0;
        goto L7
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadAction
    public boolean isSameMedia(DownloadAction r3) {
        if ((r3 instanceof ProgressiveDownloadAction) == true) goto L5;
        return false;
    L5:
        if (getCacheKey().equals(((ProgressiveDownloadAction) r3).getCacheKey()) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadAction
    protected void writeToStream(DataOutputStream r3) throws IOException {
        r3.writeUTF(this.uri.toString());
        r3.writeBoolean(this.isRemoveAction);
        r3.writeInt(this.data.length);
        r3.write(this.data);
        if (this.customCacheKey == null) goto L5;
        boolean r4 = true;
    L6:
        r3.writeBoolean(r4);
        if (r4 == false) goto L10;
        r3.writeUTF(this.customCacheKey);
        return;
    L10:
        return;
    L5:
        r4 = false;
        goto L6
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadAction
    protected ProgressiveDownloader createDownloader(DownloaderConstructorHelper r4) {
        return new ProgressiveDownloader(this.uri, this.customCacheKey, r4);
    }
}
