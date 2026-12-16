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

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(28)
public class AppComponentFactory extends android.app.AppComponentFactory {
    public AppComponentFactory() {
    }

    @NonNull
    public final Activity instantiateActivity(@NonNull ClassLoader r3, @NonNull String r4, @Nullable Intent r5) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        return (Activity) CoreComponentFactory.checkCompatWrapper(instantiateActivityCompat(r3, r4, r5));
    }

    @NonNull
    public Activity instantiateActivityCompat(@NonNull ClassLoader r3, @NonNull String r4, @Nullable Intent r5) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        return (Activity) Class.forName(r4, false, r3).asSubclass(Activity.class).getDeclaredConstructor(null).newInstance(null);
    L7:
        e = move-exception;
        throw new RuntimeException("Couldn't call constructor", e);
    }

    @NonNull
    public final Application instantiateApplication(@NonNull ClassLoader r3, @NonNull String r4) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        return (Application) CoreComponentFactory.checkCompatWrapper(instantiateApplicationCompat(r3, r4));
    }

    @NonNull
    public Application instantiateApplicationCompat(@NonNull ClassLoader r3, @NonNull String r4) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        return (Application) Class.forName(r4, false, r3).asSubclass(Application.class).getDeclaredConstructor(null).newInstance(null);
    L7:
        e = move-exception;
        throw new RuntimeException("Couldn't call constructor", e);
    }

    @NonNull
    public final ContentProvider instantiateProvider(@NonNull ClassLoader r3, @NonNull String r4) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        return (ContentProvider) CoreComponentFactory.checkCompatWrapper(instantiateProviderCompat(r3, r4));
    }

    @NonNull
    public ContentProvider instantiateProviderCompat(@NonNull ClassLoader r3, @NonNull String r4) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        return (ContentProvider) Class.forName(r4, false, r3).asSubclass(ContentProvider.class).getDeclaredConstructor(null).newInstance(null);
    L7:
        e = move-exception;
        throw new RuntimeException("Couldn't call constructor", e);
    }

    @NonNull
    public final BroadcastReceiver instantiateReceiver(@NonNull ClassLoader r3, @NonNull String r4, @Nullable Intent r5) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        return (BroadcastReceiver) CoreComponentFactory.checkCompatWrapper(instantiateReceiverCompat(r3, r4, r5));
    }

    @NonNull
    public BroadcastReceiver instantiateReceiverCompat(@NonNull ClassLoader r3, @NonNull String r4, @Nullable Intent r5) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        return (BroadcastReceiver) Class.forName(r4, false, r3).asSubclass(BroadcastReceiver.class).getDeclaredConstructor(null).newInstance(null);
    L7:
        e = move-exception;
        throw new RuntimeException("Couldn't call constructor", e);
    }

    @NonNull
    public final Service instantiateService(@NonNull ClassLoader r3, @NonNull String r4, @Nullable Intent r5) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        return (Service) CoreComponentFactory.checkCompatWrapper(instantiateServiceCompat(r3, r4, r5));
    }

    @NonNull
    public Service instantiateServiceCompat(@NonNull ClassLoader r3, @NonNull String r4, @Nullable Intent r5) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        return (Service) Class.forName(r4, false, r3).asSubclass(Service.class).getDeclaredConstructor(null).newInstance(null);
    L7:
        e = move-exception;
        throw new RuntimeException("Couldn't call constructor", e);
    }
}
