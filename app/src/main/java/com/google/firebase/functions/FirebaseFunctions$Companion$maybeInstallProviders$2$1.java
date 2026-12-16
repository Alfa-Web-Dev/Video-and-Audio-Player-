package com.google.firebase.functions;

import android.content.Intent;
import android.util.Log;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.security.ProviderInstaller;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/google/firebase/functions/FirebaseFunctions$Companion$maybeInstallProviders$2$1", "Lcom/google/android/gms/security/ProviderInstaller$ProviderInstallListener;", "", "onProviderInstalled", "()V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/content/Intent;", "intent", "onProviderInstallFailed", "(ILandroid/content/Intent;)V", "com.google.firebase-firebase-functions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FirebaseFunctions$Companion$maybeInstallProviders$2$1 implements ProviderInstaller.ProviderInstallListener {
    @Override // com.google.android.gms.security.ProviderInstaller.ProviderInstallListener
    public void onProviderInstallFailed(int r3, Intent r4) {
        Log.d("FirebaseFunctions", "Failed to update ssl context");
        FirebaseFunctions.a().setResult(null);
    }

    @Override // com.google.android.gms.security.ProviderInstaller.ProviderInstallListener
    public void onProviderInstalled() {
        FirebaseFunctions.a().setResult(null);
    }
}
