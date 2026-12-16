package com.google.android.gms.internal.cast;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.mediarouter.app.MediaRouteChooserDialog;
import androidx.mediarouter.media.MediaRouteSelector;
import androidx.mediarouter.media.MediaRouter;
import com.google.android.gms.cast.framework.CastContext;
import com.google.android.gms.cast.framework.R;
import com.google.android.gms.cast.internal.Logger;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzy extends MediaRouteChooserDialog implements ViewTreeObserver.OnGlobalLayoutListener {
    private static final Logger zzh = null;

    @Nullable
    TextView zza;

    @Nullable
    ListView zzb;

    @Nullable
    View zzc;

    @Nullable
    LinearLayout zzd;

    @Nullable
    LinearLayout zze;

    @Nullable
    LinearLayout zzf;

    @Nullable
    RelativeLayout zzg;
    private final zzw zzi;
    private final List zzj;
    private final long zzk;
    private final boolean zzl;
    private MediaRouter zzm;
    private zzdy zzn;
    private MediaRouteSelector zzo;
    private ArrayAdapter zzp;
    private boolean zzq;
    private Runnable zzr;
    private MediaRouter.RouteInfo zzs;

    static {
        zzh = new Logger("DeviceChooserDialog");
    }

    public zzy(Context r3, int r4) {
        super(r3, 0);
        this.zzj = new CopyOnWriteArrayList();
        this.zzo = MediaRouteSelector.EMPTY;
        this.zzi = new zzw(this);
        this.zzk = zzac.zza();
        this.zzl = zzac.zzc();
    }

    static /* bridge */ /* synthetic */ List zza(zzy r3) {
        return r3.zzj;
    }

    static /* bridge */ /* synthetic */ void zzb(zzy r3, MediaRouter.RouteInfo r4) {
        r3.zzs = r4;
    }

    static /* bridge */ /* synthetic */ void zzc(zzy r3) {
        r3.zzf();
    }

    private final void zzf() {
        MediaRouter r3 = this.zzm;
        if (r3 == null) goto L8;
        ArrayList r4 = new ArrayList(r3.getRoutes());
        onFilterRoutes(r4);
        Collections.sort(r4, zzx.zza);
        Iterator r5 = this.zzj.iterator();
    L6:
        if (r5.hasNext() == false) goto L10;
        ((zzv) r5.next()).zza(r4);
        goto L6
    L10:
        return;
    }

    private final void zzg() {
        Logger r3 = zzh;
        r3.d("startDiscovery", new Object[0]);
        MediaRouter r4 = this.zzm;
        if (r4 != null) goto L6;
        r3.d("Can't start discovery. setUpMediaRouter needs to be called first", new Object[0]);
        return;
    L6:
        r4.addCallback(this.zzo, this.zzi, 1);
        Iterator r5 = this.zzj.iterator();
    L8:
        if (r5.hasNext() == false) goto L10;
        ((zzv) r5.next()).zzc(1);
        goto L8
    }

    private final void zzh() {
        Logger r3 = zzh;
        r3.d("stopDiscovery", new Object[0]);
        MediaRouter r4 = this.zzm;
        if (r4 != null) goto L6;
        r3.d("Can't stop discovery. setUpMediaRouter needs to be called first", new Object[0]);
        return;
    L6:
        r4.removeCallback(this.zzi);
        this.zzm.addCallback(this.zzo, this.zzi, 0);
        Iterator r5 = this.zzj.iterator();
    L8:
        if (r5.hasNext() == false) goto L10;
        ((zzv) r5.next()).zzd();
        goto L8
    }

    private final void zzi(int r4) {
        if (this.zzd != null) goto L5;
        return;
    L5:
        if (this.zze != null) goto L7;
        return;
    L7:
        if (this.zzf != null) goto L9;
        return;
    L9:
        if (this.zzg == null) goto L30;
        CastContext r3 = CastContext.getSharedInstance();
        if (this.zzl == false) goto L17;
        if (r3 == null) goto L17;
        if (r3.zzf().zza() == true) goto L17;
        r4 = 3;
    L17:
        int r5 = r4 - 1;
        if (r5 != 0) goto L20;
        setTitle(R.string.cast_device_chooser_title);
        ((LinearLayout) Preconditions.checkNotNull(this.zzd)).setVisibility(0);
        ((LinearLayout) Preconditions.checkNotNull(this.zze)).setVisibility(8);
        ((LinearLayout) Preconditions.checkNotNull(this.zzf)).setVisibility(8);
        ((RelativeLayout) Preconditions.checkNotNull(this.zzg)).setVisibility(8);
        return;
    L20:
        if (r5 == 1) goto L23;
        setTitle(R.string.cast_wifi_warning_title);
        ((LinearLayout) Preconditions.checkNotNull(this.zzd)).setVisibility(8);
        ((LinearLayout) Preconditions.checkNotNull(this.zze)).setVisibility(8);
        ((LinearLayout) Preconditions.checkNotNull(this.zzf)).setVisibility(0);
        ((RelativeLayout) Preconditions.checkNotNull(this.zzg)).setVisibility(0);
        return;
    L23:
        setTitle(R.string.cast_device_chooser_title);
        ((LinearLayout) Preconditions.checkNotNull(this.zzd)).setVisibility(8);
        ((LinearLayout) Preconditions.checkNotNull(this.zze)).setVisibility(0);
        ((LinearLayout) Preconditions.checkNotNull(this.zzf)).setVisibility(8);
        ((RelativeLayout) Preconditions.checkNotNull(this.zzg)).setVisibility(0);
        return;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    @CallSuper
    public final void dismiss() {
        super.dismiss();
        zzdy r3 = this.zzn;
        if (r3 == null) goto L5;
        r3.removeCallbacks(this.zzr);
    L5:
        View r4 = this.zzc;
        if (r4 == null) goto L8;
        r4.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    L8:
        Iterator r5 = this.zzj.iterator();
    L10:
        if (r5.hasNext() == false) goto L12;
        ((zzv) r5.next()).zzb(this.zzs);
        goto L10
    L12:
        this.zzj.clear();
    }

    @Override // androidx.mediarouter.app.MediaRouteChooserDialog
    public final MediaRouteSelector getRouteSelector() {
        return this.zzo;
    }

    @Override // androidx.mediarouter.app.MediaRouteChooserDialog, android.app.Dialog, android.view.Window.Callback
    @CallSuper
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.zzq = true;
        zzg();
        zzf();
    }

    @Override // androidx.mediarouter.app.MediaRouteChooserDialog, androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    protected final void onCreate(@Nullable Bundle r4) {
        super.onCreate(r4);
        ListView r5 = (ListView) super.findViewById(androidx.mediarouter.R.id.mr_chooser_list);
        if (r5 != null) goto L5;
        return;
    L5:
        setContentView(R.layout.cast_device_chooser_dialog);
        this.zzp = (ArrayAdapter) r5.getAdapter();
        ListView r3 = (ListView) findViewById(R.id.cast_device_chooser_list);
        this.zzb = r3;
        if (r3 == null) goto L8;
        r3.setAdapter(this.zzp);
        this.zzb.setOnItemClickListener(r5.getOnItemClickListener());
    L8:
        this.zza = (TextView) findViewById(R.id.cast_device_chooser_title);
        this.zzd = (LinearLayout) findViewById(R.id.cast_device_chooser_searching);
        this.zze = (LinearLayout) findViewById(R.id.cast_device_chooser_zero_devices);
        this.zzf = (LinearLayout) findViewById(R.id.cast_device_chooser_wifi_warning);
        this.zzg = (RelativeLayout) findViewById(R.id.footer);
        TextView r6 = (TextView) findViewById(R.id.cast_device_chooser_learn_more);
        TextView r7 = (TextView) findViewById(R.id.cast_device_chooser_wifi_warning_description);
        zzt r8 = new zzt(this);
        if (r6 == null) goto L11;
        r6.setMovementMethod(LinkMovementMethod.getInstance());
        r6.setOnClickListener(r8);
    L11:
        if (r7 == null) goto L13;
        r7.setMovementMethod(LinkMovementMethod.getInstance());
        r7.setOnClickListener(r8);
    L13:
        Button r9 = (Button) findViewById(R.id.done_button);
        if (r9 == null) goto L16;
        r9.setOnClickListener(new zzu(this));
    L16:
        View r10 = findViewById(android.R.id.empty);
        this.zzc = r10;
        if (this.zzb == null) goto L20;
        if (r10 == null) goto L20;
        ((View) Preconditions.checkNotNull(r10)).getViewTreeObserver().addOnGlobalLayoutListener(this);
        ((ListView) Preconditions.checkNotNull(this.zzb)).setEmptyView((View) Preconditions.checkNotNull(this.zzc));
    L20:
        this.zzr = new zzs(this);
    }

    @Override // androidx.mediarouter.app.MediaRouteChooserDialog, android.app.Dialog, android.view.Window.Callback
    @CallSuper
    public final void onDetachedFromWindow() {
        this.zzq = false;
        super.onDetachedFromWindow();
        zzh();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        View r3 = this.zzc;
        if (r3 == null) goto L18;
        Object r4 = r3.getTag();
        int r5 = this.zzc.getVisibility();
        if (r4 != null) goto L8;
    L11:
        if (r5 != 0) goto L15;
        zzi(1);
        zzdy r6 = this.zzn;
        if (r6 == null) goto L16;
        r6.removeCallbacks(this.zzr);
        this.zzn.postDelayed(this.zzr, this.zzk);
    L16:
        ((View) Preconditions.checkNotNull(this.zzc)).setTag(Integer.valueOf(r5));
        return;
    L15:
        setTitle(R.string.cast_device_chooser_title);
        goto L16
    L8:
        if (((Integer) r4).intValue() != r5) goto L11;
        return;
    }

    @Override // androidx.mediarouter.app.MediaRouteChooserDialog
    public final void refreshRoutes() {
        super.refreshRoutes();
        zzf();
    }

    @Override // androidx.mediarouter.app.MediaRouteChooserDialog
    public final void setRouteSelector(MediaRouteSelector r3) {
        if (r3 == null) goto L11;
        super.setRouteSelector(r3);
        if (this.zzo.equals(r3) == true) goto L12;
        this.zzo = r3;
        zzh();
        if (this.zzq == false) goto L8;
        zzg();
    L8:
        zzf();
        return;
    L12:
        return;
    L11:
        throw new IllegalArgumentException("selector must not be null");
    }

    @Override // androidx.mediarouter.app.MediaRouteChooserDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public final void setTitle(int r3) {
        TextView r4 = this.zza;
        if (r4 == null) goto L6;
        r4.setText(r3);
        return;
    }

    final /* synthetic */ void zzd() {
        zzi(2);
        Iterator r3 = this.zzj.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        zzv r4 = (zzv) r3.next();
        goto L4
    }

    public final void zze() {
        this.zzm = MediaRouter.getInstance(getContext());
        this.zzn = new zzdy(Looper.getMainLooper());
        zzv r3 = zzp.zza();
        if (r3 == null) goto L6;
        this.zzj.add(r3);
        return;
    }

    @Override // androidx.mediarouter.app.MediaRouteChooserDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public final void setTitle(@Nullable CharSequence r3) {
        TextView r4 = this.zza;
        if (r4 == null) goto L6;
        r4.setText(r3);
        return;
    }
}
