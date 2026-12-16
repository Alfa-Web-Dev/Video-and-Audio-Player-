package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class DataSpec {
    public static final int FLAG_ALLOW_CACHING_UNKNOWN_LENGTH = 2;
    public static final int FLAG_ALLOW_GZIP = 1;
    public final long absoluteStreamPosition;
    public final int flags;

    @Nullable
    public final String key;
    public final long length;
    public final long position;

    @Nullable
    public final byte[] postBody;
    public final Uri uri;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public DataSpec(Uri r3) {
        this(r3, 0);
    }

    public boolean isFlagSet(int r3) {
        if ((this.flags & r3) != r3) goto L6;
        return true;
    L6:
        return false;
    }

    public DataSpec subrange(long r6) {
        long r3 = this.length;
        long r4 = -1;
        if (r3 == (-1)) goto L7;
        r4 = r3 - r6;
    L7:
        return subrange(r6, r4);
    }

    public String toString() {
        return "DataSpec[" + this.uri + ", " + Arrays.toString(this.postBody) + ", " + this.absoluteStreamPosition + ", " + this.position + ", " + this.length + ", " + this.key + ", " + this.flags + "]";
    }

    public DataSpec withUri(Uri r12) {
        return new DataSpec(r12, this.postBody, this.absoluteStreamPosition, this.position, this.length, this.key, this.flags);
    }

    public DataSpec(Uri r9, int r10) {
        this(r9, 0, -1, null, r10);
    }

    public DataSpec subrange(long r13, long r15) {
        if (r13 != 0) goto L8;
        if (this.length != r15) goto L8;
        return this;
    L8:
        return new DataSpec(this.uri, this.postBody, this.absoluteStreamPosition + r13, this.position + r13, r15, this.key, this.flags);
    }

    public DataSpec(Uri r11, long r12, long r14, @Nullable String r16) {
        this(r11, r12, r12, r14, r16, 0);
    }

    public DataSpec(Uri r11, long r12, long r14, @Nullable String r16, int r17) {
        this(r11, r12, r12, r14, r16, r17);
    }

    public DataSpec(Uri r12, long r13, long r15, long r17, @Nullable String r19, int r20) {
        this(r12, null, r13, r15, r17, r19, r20);
    }

    public DataSpec(Uri r6, @Nullable byte[] r7, long r8, long r10, long r12, @Nullable String r14, int r15) {
        boolean r3 = false;
        if (r8 < 0) goto L5;
        boolean r4 = true;
    L6:
        Assertions.checkArgument(r4);
        if (r10 < 0) goto L9;
        boolean r5 = true;
    L10:
        Assertions.checkArgument(r5);
        if (r12 <= 0) goto L13;
    L14:
        r3 = true;
    L15:
        Assertions.checkArgument(r3);
        this.uri = r6;
        this.postBody = r7;
        this.absoluteStreamPosition = r8;
        this.position = r10;
        this.length = r12;
        this.key = r14;
        this.flags = r15;
        return;
    L13:
        if (r12 != (-1)) goto L15;
    L9:
        r5 = false;
        goto L10
    L5:
        r4 = false;
        goto L6
    }
}
