package dagger.hilt.android.internal.managers;

import android.os.Bundle;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.MutableCreationExtras;
import dagger.hilt.android.internal.ThreadUtil;
import dagger.hilt.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class SavedStateHandleHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CreationExtras f81580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SavedStateHandle f81581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f81582c;

    public SavedStateHandleHolder(CreationExtras r3) {
        if (r3 == null) goto L5;
        boolean r4 = true;
    L6:
        this.f81582c = r4;
        this.f81580a = r3;
        return;
    L5:
        r4 = false;
        goto L6
    }

    public void a() {
        this.f81580a = null;
    }

    public SavedStateHandle b() {
        ThreadUtil.a();
        Preconditions.c(this.f81582c, "Activity that does not extend ComponentActivity cannot use SavedStateHandle", new Object[0]);
        SavedStateHandle r3 = this.f81581b;
        if (r3 == null) goto L5;
        return r3;
    L5:
        Preconditions.b(this.f81580a, "The first access to SavedStateHandle should happen between super.onCreate() and super.onDestroy()");
        MutableCreationExtras r4 = new MutableCreationExtras(this.f81580a);
        r4.set(SavedStateHandleSupport.DEFAULT_ARGS_KEY, Bundle.EMPTY);
        this.f81580a = r4;
        SavedStateHandle r5 = SavedStateHandleSupport.createSavedStateHandle(r4);
        this.f81581b = r5;
        this.f81580a = null;
        return r5;
    }

    public boolean c() {
        if (this.f81581b == null) goto L5;
        return false;
    L5:
        if (this.f81580a != null) goto L10;
        return true;
    L10:
        return false;
    }

    public void d(CreationExtras r4) {
        Preconditions.c(this.f81582c, "setExtras should only be called for an Activity that extends ComponentActivity", new Object[0]);
        if (this.f81581b == null) goto L5;
        return;
    L5:
        this.f81580a = r4;
    }
}
