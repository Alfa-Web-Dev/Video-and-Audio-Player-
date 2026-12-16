package com.google.firebase.abt.component;

import android.content.Context;
import androidx.annotation.Keep;
import b0.a;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class AbtRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-abt";

    public AbtRegistrar() {
    }

    public static /* synthetic */ AbtComponent a(ComponentContainer r3) {
        return new AbtComponent((Context) r3.a(Context.class), r3.c(AnalyticsConnector.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Component<?>> getComponents() {
        return Arrays.asList(new Component[]{Component.e(AbtComponent.class).h(LIBRARY_NAME).b(Dependency.l(Context.class)).b(Dependency.j(AnalyticsConnector.class)).f(new a()).d(), LibraryVersionComponent.b(LIBRARY_NAME, "21.1.1")});
    }
}
