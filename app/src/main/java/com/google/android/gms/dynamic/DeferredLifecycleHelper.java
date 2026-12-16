package com.google.android.gms.dynamic;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.dynamic.LifecycleDelegate;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public abstract class DeferredLifecycleHelper<T extends LifecycleDelegate> {
    private LifecycleDelegate zaa;

    @Nullable
    private Bundle zab;
    private LinkedList zac;
    private final OnDelegateCreatedListener zad;

    @KeepForSdk
    public DeferredLifecycleHelper() {
        this.zad = new zaa(this);
    }

    @KeepForSdk
    public static void showGooglePlayUnavailableMessage(@NonNull FrameLayout r8) {
        GoogleApiAvailability r3 = GoogleApiAvailability.getInstance();
        Context r4 = r8.getContext();
        int r5 = r3.isGooglePlayServicesAvailable(r4);
        String r6 = com.google.android.gms.common.internal.zaf.zac(r4, r5);
        String r7 = com.google.android.gms.common.internal.zaf.zae(r4, r5);
        LinearLayout r9 = new LinearLayout(r8.getContext());
        r9.setOrientation(1);
        r9.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        r8.addView(r9);
        TextView r10 = new TextView(r8.getContext());
        r10.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        r10.setText(r6);
        r9.addView(r10);
        Intent r11 = r3.getErrorResolutionIntent(r4, r5, null);
        if (r11 == null) goto L6;
        Button r12 = new Button(r4);
        r12.setId(R.id.button1);
        r12.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        r12.setText(r7);
        r9.addView(r12);
        r12.setOnClickListener(new zae(r4, r11));
        return;
    }

    private final void zae(int r3) {
    L3:
        if (this.zac.isEmpty() == true) goto L7;
        if (((zah) this.zac.getLast()).zaa() < r3) goto L10;
        this.zac.removeLast();
        goto L3
    L10:
        return;
    }

    private final void zaf(@Nullable Bundle r3, zah r4) {
        LifecycleDelegate r5 = this.zaa;
        if (r5 == null) goto L7;
        r4.zab(r5);
        return;
    L7:
        if (this.zac != null) goto L9;
        this.zac = new LinkedList();
    L9:
        this.zac.add(r4);
        if (r3 == null) goto L15;
        Bundle r6 = this.zab;
        if (r6 != null) goto L14;
        this.zab = (Bundle) r3.clone();
        goto L15
    L14:
        r6.putAll(r3);
    L15:
        createDelegate(this.zad);
    }

    @KeepForSdk
    protected abstract void createDelegate(@NonNull OnDelegateCreatedListener<T> r3);

    @NonNull
    @KeepForSdk
    public T getDelegate() {
        return (T) this.zaa;
    }

    @KeepForSdk
    protected void handleGooglePlayUnavailable(@NonNull FrameLayout r3) {
        showGooglePlayUnavailableMessage(r3);
    }

    @KeepForSdk
    public void onCreate(@Nullable Bundle r3) {
        zaf(r3, new zac(this, r3));
    }

    @NonNull
    @KeepForSdk
    public View onCreateView(@NonNull LayoutInflater r7, @Nullable ViewGroup r8, @Nullable Bundle r9) {
        FrameLayout r3 = new FrameLayout(r7.getContext());
        zaf(r9, new zad(this, r3, r7, r8, r9));
        if (this.zaa != null) goto L5;
        handleGooglePlayUnavailable(r3);
    L5:
        return r3;
    }

    @KeepForSdk
    public void onDestroy() {
        LifecycleDelegate r3 = this.zaa;
        if (r3 == null) goto L6;
        r3.onDestroy();
        return;
    L6:
        zae(1);
    }

    @KeepForSdk
    public void onDestroyView() {
        LifecycleDelegate r3 = this.zaa;
        if (r3 == null) goto L6;
        r3.onDestroyView();
        return;
    L6:
        zae(2);
    }

    @KeepForSdk
    public void onInflate(@NonNull Activity r3, @NonNull Bundle r4, @Nullable Bundle r5) {
        zaf(r5, new zab(this, r3, r4, r5));
    }

    @KeepForSdk
    public void onLowMemory() {
        LifecycleDelegate r3 = this.zaa;
        if (r3 == null) goto L6;
        r3.onLowMemory();
        return;
    }

    @KeepForSdk
    public void onPause() {
        LifecycleDelegate r3 = this.zaa;
        if (r3 == null) goto L6;
        r3.onPause();
        return;
    L6:
        zae(5);
    }

    @KeepForSdk
    public void onResume() {
        zaf(null, new zag(this));
    }

    @KeepForSdk
    public void onSaveInstanceState(@NonNull Bundle r3) {
        LifecycleDelegate r4 = this.zaa;
        if (r4 == null) goto L6;
        r4.onSaveInstanceState(r3);
        return;
    L6:
        Bundle r5 = this.zab;
        if (r5 == null) goto L10;
        r3.putAll(r5);
        return;
    }

    @KeepForSdk
    public void onStart() {
        zaf(null, new zaf(this));
    }

    @KeepForSdk
    public void onStop() {
        LifecycleDelegate r3 = this.zaa;
        if (r3 == null) goto L6;
        r3.onStop();
        return;
    L6:
        zae(4);
    }

    final /* synthetic */ LifecycleDelegate zaa() {
        return this.zaa;
    }

    final /* synthetic */ void zab(LifecycleDelegate r3) {
        this.zaa = r3;
    }

    final /* synthetic */ void zac(Bundle r3) {
        this.zab = null;
    }

    final /* synthetic */ LinkedList zad() {
        return this.zac;
    }
}
