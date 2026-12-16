package com.google.firebase.analytics.connector.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.analytics.connector.AnalyticsConnectorImpl;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.events.Subscriber;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@KeepForSdk
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    public AnalyticsConnectorRegistrar() {
    }

    private static /* synthetic */ AnalyticsConnector lambda$getComponents$0(ComponentContainer r3) {
        return AnalyticsConnectorImpl.h((FirebaseApp) r3.a(FirebaseApp.class), (Context) r3.a(Context.class), (Subscriber) r3.a(Subscriber.class));
    }

    static /* synthetic */ AnalyticsConnector zza(ComponentContainer r3) {
        return lambda$getComponents$0(r3);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    @Keep
    @SuppressLint({"MissingPermission"})
    @KeepForSdk
    public List<Component<?>> getComponents() {
        return Arrays.asList(new Component[]{Component.e(AnalyticsConnector.class).b(Dependency.l(FirebaseApp.class)).b(Dependency.l(Context.class)).b(Dependency.l(Subscriber.class)).f(zzb.f41776a).e().d(), LibraryVersionComponent.b("fire-analytics", "23.0.0")});
    }
}
