package com.example.asd_cleaner.cleaner.recommend;

import android.content.Context;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rocks.themelibrary.R;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\u000b\u001a\u00020\u0005*\u00020\b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/example/asd_cleaner/cleaner/recommend/RecKind;", "Lcom/example/asd_cleaner/cleaner/recommend/RecStyle;", "a", "(Lcom/example/asd_cleaner/cleaner/recommend/RecKind;)Lcom/example/asd_cleaner/cleaner/recommend/RecStyle;", "", "", "c", "(J)Ljava/lang/String;", "Lcom/example/asd_cleaner/cleaner/recommend/Recommendation;", "Landroid/content/Context;", "context", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/example/asd_cleaner/cleaner/recommend/Recommendation;Landroid/content/Context;)Ljava/lang/String;", "asd_cleaner_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RecommendationCardAdapterKt {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f27289a = null;

        static {
            int[] r3 = new int[RecKind.values().length];
            r3[RecKind.f27261b.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L19:
            r3[RecKind.f27262c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L27:
            r3[RecKind.f27263d.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L21:
            r3[RecKind.f27264e.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L23:
            r3[RecKind.f27265f.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L17:
            r3[RecKind.f27266g.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L9:
            f27289a = r3;
        }
    }

    public static final RecStyle a(RecKind r4) {
        Intrinsics.h(r4, "<this>");
        switch(WhenMappings.f27289a[r4.ordinal()]) {
            case 1: goto L17;
            case 2: goto L15;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L7;
            default: goto L5;
        };
    L5:
        throw new NoWhenBranchMatchedException();
    L7:
        return new RecStyle(R.string.rec_gifs_stickers, com.example.asd_cleaner.R.drawable.ic_rec_sticker, -137226, -2408508);
    L9:
        return new RecStyle(R.string.rec_large_documents, com.example.asd_cleaner.R.drawable.ic_rec_doc, -1773828, -14782488);
    L11:
        return new RecStyle(R.string.rec_old_voice_notes, com.example.asd_cleaner.R.drawable.ic_rec_mic, -1053955, -8630785);
    L13:
        return new RecStyle(R.string.rec_large_photos, com.example.asd_cleaner.R.drawable.ic_rec_photo, -2034444, -15754084);
    L15:
        return new RecStyle(R.string.rec_old_sent_media, com.example.asd_cleaner.R.drawable.ic_rec_clock, -1772052, -15358884);
    L17:
        return new RecStyle(R.string.rec_large_videos, com.example.asd_cleaner.R.drawable.ic_rec_video, -136982, -1027492);
    }

    public static final String b(Recommendation r4, Context r5) {
        Intrinsics.h(r4, "<this>");
        Intrinsics.h(r5, "context");
        if (r4.c() != RecKind.f27262c) goto L6;
        String r6 = r5.getString(R.string.rec_days_size, new Object[]{30, c(r4.a())});
        Intrinsics.e(r6);
        return r6;
    L6:
        String r7 = r5.getString(R.string.rec_files_size, new Object[]{Integer.valueOf(r4.b()), c(r4.a())});
        Intrinsics.e(r7);
        return r7;
    }

    public static final String c(long r11) {
        double r3 = 1024;
        double r4 = r3 * 1024.0d;
        double r5 = r3 * r4;
        double r6 = r11;
        if (r6 < r5) goto L7;
        StringCompanionObject r12 = StringCompanionObject.f86636a;
        String r13 = String.format(Locale.US, "%.1f GB", Arrays.copyOf(new Object[]{Double.valueOf(r6 / r5)}, 1));
        Intrinsics.g(r13, "format(...)");
        return r13;
    L7:
        if (r6 < r4) goto L11;
        StringCompanionObject r14 = StringCompanionObject.f86636a;
        String r15 = String.format(Locale.US, "%d MB", Arrays.copyOf(new Object[]{Long.valueOf(Math.round(r6 / r4))}, 1));
        Intrinsics.g(r15, "format(...)");
        return r15;
    L11:
        if (r6 < 1024.0d) goto L15;
        StringCompanionObject r16 = StringCompanionObject.f86636a;
        String r17 = String.format(Locale.US, "%d KB", Arrays.copyOf(new Object[]{Long.valueOf(Math.round(r6 / 1024.0d))}, 1));
        Intrinsics.g(r17, "format(...)");
        return r17;
    L15:
        return r11 + " B";
    }
}
