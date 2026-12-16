package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(api = 28)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class CoreComponentFactory extends android.app.AppComponentFactory {

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public interface CompatWrapped {
        Object getWrapper();
    }

    public CoreComponentFactory() {
    }

    static <T> T checkCompatWrapper(T r3) {
        if ((r3 instanceof CompatWrapped) == false) goto L7;
        T r4 = (T) ((CompatWrapped) r3).getWrapper();
        if (r4 == null) goto L7;
        return r4;
    L7:
        return r3;
    }

    @NonNull
    public Activity instantiateActivity(@NonNull ClassLoader r3, @NonNull String r4, @Nullable Intent r5) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        return (Activity) checkCompatWrapper(super.instantiateActivity(r3, r4, r5));
    }

    @NonNull
    public Application instantiateApplication(@NonNull ClassLoader r3, @NonNull String r4) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        return (Application) checkCompatWrapper(super.instantiateApplication(r3, r4));
    }

    @NonNull
    public ContentProvider instantiateProvider(@NonNull ClassLoader r3, @NonNull String r4) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        return (ContentProvider) checkCompatWrapper(super.instantiateProvider(r3, r4));
    }

    @NonNull
    public BroadcastReceiver instantiateReceiver(@NonNull ClassLoader r3, @NonNull String r4, @Nullable Intent r5) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        return (BroadcastReceiver) checkCompatWrapper(super.instantiateReceiver(r3, r4, r5));
    }

    @NonNull
    public Service instantiateService(@NonNull ClassLoader r3, @NonNull String r4, @Nullable Intent r5) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        return (Service) checkCompatWrapper(super.instantiateService(r3, r4, r5));
    }
}
