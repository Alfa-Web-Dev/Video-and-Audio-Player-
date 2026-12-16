package com.google.android.gms.net;

import android.content.Context;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamite.DynamiteModule;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import javax.annotation.Nullable;
import org.chromium.net.CronetEngine;
import org.chromium.net.CronetProvider;
import org.chromium.net.ExperimentalCronetEngine;
import org.chromium.net.ICronetEngineBuilder;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class PlayServicesCronetProvider extends CronetProvider {
    private static final String NATIVE_CRONET_ENGINE_BUILDER_IMPL = "org.chromium.net.impl.NativeCronetEngineBuilderImpl";
    private static final String TAG = "PlayServicesCronet";

    @UsedByReflection("CronetAPI")
    public PlayServicesCronetProvider(@NonNull Context r3) {
        super(r3);
    }

    private void tryToInstallCronetProvider() {
        CronetProviderInstaller.zzc(this.mContext);     // Catch: GooglePlayServicesNotAvailableException -> L5 GooglePlayServicesRepairableException -> L9
        return;
    L6:
        if (Log.isLoggable(TAG, 4) == false) goto L15;
        Log.i(TAG, "Google-Play-Services-Cronet-Provider is unavailable.");
        return;
    L15:
        return;
    L10:
        if (Log.isLoggable(TAG, 4) == false) goto L16;
        Log.i(TAG, "Google-Play-Services-Cronet-Provider is not installed yet.");
        return;
    }

    @Override // org.chromium.net.CronetProvider
    @NonNull
    @Keep
    public CronetEngine.Builder createBuilder() {
        CronetProviderInstaller.zzc(this.mContext);     // Catch: GooglePlayServicesNotAvailableException -> L21 GooglePlayServicesRepairableException -> L23
        Throwable r3 = null;
        ExperimentalCronetEngine.Builder r4 = new ExperimentalCronetEngine.Builder((ICronetEngineBuilder) ((ClassLoader) Preconditions.checkNotNull(((DynamiteModule) Preconditions.checkNotNull(CronetProviderInstaller.zza())).getModuleContext().getClassLoader())).loadClass(NATIVE_CRONET_ENGINE_BUILDER_IMPL).asSubclass(ICronetEngineBuilder.class).getConstructor(new Class[]{Context.class}).newInstance(new Object[]{this.mContext}));     // Catch: InvocationTargetException -> L6 InstantiationException -> L8 IllegalAccessException -> L10 NoSuchMethodException -> L12 Throwable -> L14
    L16:
        if (r3 != null) goto L20;
        Preconditions.checkNotNull(r4, "The value of the constructed builder should never be null");
        return r4;
    L20:
        throw new RuntimeException("Unable to construct the implementation of the Cronet Engine Builder: org.chromium.net.impl.NativeCronetEngineBuilderImpl", r3);
    L14:
        e = move-exception;
        r4 = null;
        r3 = e;
        goto L16
    L21:
        e = move-exception;
        throw new IllegalStateException("Google Play Services Cronet provider is unavailable on this device.", e);
    L23:
        e = move-exception;
        throw new IllegalStateException("Google Play Services Cronet provider is not enabled. Call com.google.android.gms.net.CronetProviderInstaller.installIfNeeded(Context) to enable it.", e);
    }

    public boolean equals(@Nullable Object r4) {
        if (r4 != this) goto L5;
        return true;
    L5:
        if ((r4 instanceof PlayServicesCronetProvider) == true) goto L7;
    L9:
        return false;
    L7:
        if (this.mContext.equals(((PlayServicesCronetProvider) r4).mContext) == false) goto L9;
        return true;
    }

    @Override // org.chromium.net.CronetProvider
    @NonNull
    @Keep
    public String getName() {
        return CronetProviderInstaller.PROVIDER_NAME;
    }

    @Override // org.chromium.net.CronetProvider
    @NonNull
    @Keep
    public String getVersion() {
        tryToInstallCronetProvider();
        return CronetProviderInstaller.zzb();
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{PlayServicesCronetProvider.class, this.mContext});
    }

    @Override // org.chromium.net.CronetProvider
    @Keep
    public boolean isEnabled() {
        tryToInstallCronetProvider();
        return CronetProviderInstaller.isInstalled();
    }
}
