package com.google.android.gms.cast.framework.media;

import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.cast.MediaMetadata;
import com.google.android.gms.common.images.WebImage;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public interface zzd extends IInterface {
    @Nullable
    WebImage zze(MediaMetadata r3, int r4) throws RemoteException;

    @Nullable
    WebImage zzf(MediaMetadata r3, ImageHints r4) throws RemoteException;

    IObjectWrapper zzg() throws RemoteException;
}
