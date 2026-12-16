package com.bumptech.glide.load.data;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import androidx.annotation.RequiresApi;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class ParcelFileDescriptorRewinder implements DataRewinder<ParcelFileDescriptor> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InternalRewinder f24600a;

    @RequiresApi(21)
    public static final class Factory implements DataRewinder.Factory<ParcelFileDescriptor> {
        public Factory() {
        }

        @Override // com.bumptech.glide.load.data.DataRewinder.Factory
        public Class a() {
            return ParcelFileDescriptor.class;
        }

        @Override // com.bumptech.glide.load.data.DataRewinder.Factory
        public /* bridge */ /* synthetic */ DataRewinder b(Object r3) {
            return c((ParcelFileDescriptor) r3);
        }

        public DataRewinder c(ParcelFileDescriptor r3) {
            return new ParcelFileDescriptorRewinder(r3);
        }
    }

    @RequiresApi(21)
    private static final class InternalRewinder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ParcelFileDescriptor f24601a;

        InternalRewinder(ParcelFileDescriptor r3) {
            this.f24601a = r3;
        }

        ParcelFileDescriptor rewind() throws IOException {
            Os.lseek(this.f24601a.getFileDescriptor(), 0, OsConstants.SEEK_SET);     // Catch: ErrnoException -> L5
            return this.f24601a;
        L5:
            e = move-exception;
            throw new IOException(e);
        }
    }

    public ParcelFileDescriptorRewinder(ParcelFileDescriptor r3) {
        this.f24600a = new InternalRewinder(r3);
    }

    public static boolean c() {
        if ("robolectric".equals(Build.FINGERPRINT) == true) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.bumptech.glide.load.data.DataRewinder
    public /* bridge */ /* synthetic */ Object a() {
        return d();
    }

    @Override // com.bumptech.glide.load.data.DataRewinder
    public void b() {
    }

    public ParcelFileDescriptor d() {
        return this.f24600a.rewind();
    }
}
