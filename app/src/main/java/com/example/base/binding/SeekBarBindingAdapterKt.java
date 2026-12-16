package com.example.base.binding;

import android.widget.SeekBar;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\t\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Landroid/widget/SeekBar;", "seekBar", "", "value", "", "c", "(Landroid/widget/SeekBar;I)V", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/widget/SeekBar;Landroid/widget/SeekBar$OnSeekBarChangeListener;)V", "a", "base_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SeekBarBindingAdapterKt {
    public static final void a(SeekBar r3, SeekBar.OnSeekBarChangeListener r4) {
        Intrinsics.h(r3, "seekBar");
        r3.setOnSeekBarChangeListener(r4);
    }

    public static final void b(SeekBar r3, SeekBar.OnSeekBarChangeListener r4) {
        Intrinsics.h(r3, "seekBar");
        r3.setOnSeekBarChangeListener(r4);
    }

    public static final void c(SeekBar r3, int r4) {
        Intrinsics.h(r3, "seekBar");
        r3.setProgress(r4);
    }
}
