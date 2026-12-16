package dagger.hilt.android.internal.builders;

import android.app.Service;
import dagger.hilt.DefineComponent;
import dagger.hilt.android.components.ServiceComponent;

/* JADX INFO: loaded from: classes6.dex */
@DefineComponent.Builder
public interface ServiceComponentBuilder {
    ServiceComponentBuilder a(Service r3);

    ServiceComponent build();
}
