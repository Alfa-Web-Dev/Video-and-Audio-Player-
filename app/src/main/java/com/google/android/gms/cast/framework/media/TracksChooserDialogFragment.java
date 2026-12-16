package com.google.android.gms.cast.framework.media;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.TabHost;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.DialogFragment;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaStatus;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.cast.framework.CastContext;
import com.google.android.gms.cast.framework.CastSession;
import com.google.android.gms.cast.framework.R;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class TracksChooserDialogFragment extends DialogFragment {

    @VisibleForTesting
    boolean zza;

    @VisibleForTesting
    List zzb;

    @VisibleForTesting
    List zzc;

    @Nullable
    private long[] zzd;

    @Nullable
    private Dialog zze;

    @Nullable
    private RemoteMediaClient zzf;

    @Nullable
    private MediaInfo zzg;
    private long[] zzh;

    @Deprecated
    public TracksChooserDialogFragment() {
    }

    @NonNull
    public static TracksChooserDialogFragment newInstance() {
        return new TracksChooserDialogFragment();
    }

    static /* bridge */ /* synthetic */ Dialog zza(TracksChooserDialogFragment r3) {
        return r3.zze;
    }

    static /* bridge */ /* synthetic */ void zzb(TracksChooserDialogFragment r3, Dialog r4) {
        r3.zze = null;
    }

    static /* bridge */ /* synthetic */ void zzc(TracksChooserDialogFragment r7, zzbu r8, zzbu r9) {
        if (r7.zza == true) goto L6;
        r7.zzf();
        return;
    L6:
        RemoteMediaClient r3 = (RemoteMediaClient) Preconditions.checkNotNull(r7.zzf);
        if (r3.hasMediaSession() == true) goto L10;
        r7.zzf();
        return;
    L10:
        ArrayList r4 = new ArrayList();
        MediaTrack r10 = r8.zza();
        if (r10 != null) goto L13;
    L15:
        MediaTrack r11 = r9.zza();
        if (r11 == null) goto L18;
        r4.add(Long.valueOf(r11.getId()));
    L18:
        long[] r12 = r7.zzd;
        int r13 = 0;
        if (r12 != null) goto L21;
    L36:
        long[] r14 = new long[r4.size()];
    L38:
        if (r13 >= r4.size()) goto L40;
        r14[r13] = ((Long) r4.get(r13)).longValue();
        r13 = r13 + 1;
        goto L38
    L40:
        Arrays.sort(r14);
        r3.setActiveMediaTracks(r14);
        r7.zzf();
        return;
    L21:
        if (r12.length <= 0) goto L36;
        HashSet r5 = new HashSet();
        Iterator r6 = r7.zzc.iterator();
    L24:
        if (r6.hasNext() == false) goto L26;
        r5.add(Long.valueOf(((MediaTrack) r6.next()).getId()));
        goto L24
    L26:
        Iterator r15 = r7.zzb.iterator();
    L28:
        if (r15.hasNext() == false) goto L30;
        r5.add(Long.valueOf(((MediaTrack) r15.next()).getId()));
        goto L28
    L30:
        int r16 = r12.length;
        int r17 = 0;
    L31:
        if (r17 >= r16) goto L36;
        Long r18 = Long.valueOf(r12[r17]);
        if (r5.contains(r18) == true) goto L35;
        r4.add(r18);
    L35:
        r17 = r17 + 1;
        goto L31
    L13:
        if (r10.getId() == (-1)) goto L15;
        r4.add(Long.valueOf(r10.getId()));
        goto L15
    }

    private static int zzd(List r7, @Nullable long[] r8, int r9) {
        if (r8 == null) goto L15;
        if (r7 == null) goto L15;
        int r3 = 0;
    L6:
        if (r3 >= r7.size()) goto L15;
        int r4 = 0;
    L9:
        if (r4 >= r8.length) goto L14;
        if (r8[r4] == ((MediaTrack) r7.get(r3)).getId()) goto L12;
        r4 = r4 + 1;
        goto L9
    L12:
        return r3;
    L14:
        r3 = r3 + 1;
    L15:
        return r9;
    }

    private static ArrayList zze(List r3, int r4) {
        ArrayList r5 = new ArrayList();
        Iterator r6 = r3.iterator();
    L4:
        if (r6.hasNext() == false) goto L8;
        MediaTrack r7 = (MediaTrack) r6.next();
        if (r7.getType() != r4) goto L4;
        r5.add(r7);
        goto L4
    L8:
        return r5;
    }

    private final void zzf() {
        Dialog r3 = this.zze;
        if (r3 == null) goto L6;
        r3.cancel();
        this.zze = null;
        return;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle r7) {
        super.onCreate(r7);
        this.zza = true;
        this.zzc = new ArrayList();
        this.zzb = new ArrayList();
        this.zzd = new long[0];
        CastSession r3 = CastContext.getSharedInstance(getContext()).getSessionManager().getCurrentCastSession();
        if (r3 != null) goto L5;
    L37:
        this.zza = false;
        return;
    L5:
        if (r3.isConnected() == false) goto L37;
        RemoteMediaClient r4 = r3.getRemoteMediaClient();
        this.zzf = r4;
        if (r4 != null) goto L10;
    L35:
        this.zza = false;
        return;
    L10:
        if (r4.hasMediaSession() == false) goto L35;
        if (this.zzf.getMediaInfo() == null) goto L35;
        RemoteMediaClient r5 = this.zzf;
        long[] r6 = this.zzh;
        if (r6 == null) goto L17;
        this.zzd = r6;
    L20:
        MediaInfo r8 = this.zzg;
        if (r8 != null) goto L24;
        r8 = r5.getMediaInfo();
    L24:
        if (r8 != null) goto L27;
        this.zza = false;
        return;
    L27:
        List<MediaTrack> r9 = r8.getMediaTracks();
        if (r9 != null) goto L31;
        this.zza = false;
        return;
    L31:
        this.zzc = zze(r9, 2);
        ArrayList r10 = zze(r9, 1);
        this.zzb = r10;
        if (r10.isEmpty() == true) goto L39;
        List r11 = this.zzb;
        MediaTrack.Builder r12 = new MediaTrack.Builder(-1, 1);
        r12.setName(getActivity().getString(R.string.cast_tracks_chooser_dialog_none));
        r12.setSubtype(2);
        r12.setContentId("");
        r11.add(0, r12.build());
        return;
    L39:
        return;
    L17:
        MediaStatus r13 = r5.getMediaStatus();
        if (r13 == null) goto L20;
        this.zzd = r13.getActiveTrackIds();
        goto L20
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle r11) {
        int r12 = zzd(this.zzb, this.zzd, 0);
        int r3 = zzd(this.zzc, this.zzd, -1);
        zzbu r4 = new zzbu(getActivity(), this.zzb, r12);
        zzbu r13 = new zzbu(getActivity(), this.zzc, r3);
        AlertDialog.Builder r5 = new AlertDialog.Builder(getActivity());
        View r6 = getActivity().getLayoutInflater().inflate(R.layout.cast_tracks_chooser_dialog_layout, null);
        ListView r7 = (ListView) r6.findViewById(R.id.text_list_view);
        ListView r8 = (ListView) r6.findViewById(R.id.audio_list_view);
        TabHost r9 = (TabHost) r6.findViewById(R.id.tab_host);
        r9.setup();
        if (r4.getCount() != 0) goto L5;
        r7.setVisibility(4);
    L7:
        if (r13.getCount() > 1) goto L9;
        r8.setVisibility(4);
    L10:
        r5.setView(r6).setPositiveButton(getActivity().getString(R.string.cast_tracks_chooser_dialog_ok), new zzbr(this, r4, r13)).setNegativeButton(R.string.cast_tracks_chooser_dialog_cancel, new zzbq(this));
        Dialog r14 = this.zze;
        if (r14 == null) goto L13;
        r14.cancel();
        this.zze = null;
    L13:
        AlertDialog r15 = r5.create();
        this.zze = r15;
        return r15;
    L9:
        r8.setAdapter(r13);
        TabHost.TabSpec r10 = r9.newTabSpec("audioTab");
        r10.setContent(R.id.audio_list_view);
        r10.setIndicator(getActivity().getString(R.string.cast_tracks_chooser_dialog_audio));
        r9.addTab(r10);
        goto L10
    L5:
        r7.setAdapter(r4);
        TabHost.TabSpec r16 = r9.newTabSpec("textTab");
        r16.setContent(R.id.text_list_view);
        r16.setIndicator(getActivity().getString(R.string.cast_tracks_chooser_dialog_subtitles));
        r9.addTab(r16);
        goto L7
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        Dialog r3 = getDialog();
        if (r3 != null) goto L5;
    L7:
        super.onDestroyView();
        return;
    L5:
        if (getRetainInstance() == false) goto L7;
        r3.setDismissMessage(null);
        goto L7
    }

    private TracksChooserDialogFragment(MediaInfo r3, long[] r4) {
        this.zzg = r3;
        this.zzh = r4;
    }

    @NonNull
    @Deprecated
    public static TracksChooserDialogFragment newInstance(@NonNull MediaInfo r3, @NonNull long[] r4) {
        return new TracksChooserDialogFragment(r3, r4);
    }
}
