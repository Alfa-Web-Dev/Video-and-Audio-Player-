package com.malmstein.fenster;

import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0017\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0002\"#B+\b\u0002\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0004\u001a\u00028\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011R*\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00058\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u0018\u0010\u001cR.\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b\u001d\u0010!¨\u0006$"}, d2 = {"Lcom/malmstein/fenster/DraggableView;", "Landroid/view/View;", "T", "", "targetView", "Lcom/malmstein/fenster/DraggableView$Mode;", "sticky", "", "animated", "Lcom/malmstein/fenster/DraggableListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Landroid/view/View;Lcom/malmstein/fenster/DraggableView$Mode;ZLcom/malmstein/fenster/DraggableListener;)V", "", "a", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/view/View;", "value", "Lcom/malmstein/fenster/DraggableView$Mode;", "getSticky", "()Lcom/malmstein/fenster/DraggableView$Mode;", "e", "(Lcom/malmstein/fenster/DraggableView$Mode;)V", "c", "Z", "getAnimated", "()Z", "(Z)V", "d", "Lcom/malmstein/fenster/DraggableListener;", "getListener", "()Lcom/malmstein/fenster/DraggableListener;", "(Lcom/malmstein/fenster/DraggableListener;)V", "Builder", "Mode", "texture_library_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DraggableView<T extends View> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f50288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Mode f50289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f50290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DraggableListener f50291d;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0004\u001a\u00028\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/malmstein/fenster/DraggableView$Builder;", "Landroid/view/View;", "VIEW", "", "targetView", "<init>", "(Landroid/view/View;)V", "Lcom/malmstein/fenster/DraggableView$Mode;", "mode", "d", "(Lcom/malmstein/fenster/DraggableView$Mode;)Lcom/malmstein/fenster/DraggableView$Builder;", "", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Z)Lcom/malmstein/fenster/DraggableView$Builder;", "Lcom/malmstein/fenster/DraggableListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "c", "(Lcom/malmstein/fenster/DraggableListener;)Lcom/malmstein/fenster/DraggableView$Builder;", "Lcom/malmstein/fenster/DraggableView;", "a", "()Lcom/malmstein/fenster/DraggableView;", "Landroid/view/View;", "Lcom/malmstein/fenster/DraggableView$Mode;", "stickyMode", "Z", "animated", "Lcom/malmstein/fenster/DraggableListener;", "texture_library_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Builder<VIEW extends View> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private View f50292a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Mode f50293b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f50294c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private DraggableListener f50295d;

        public Builder(View r3) {
            Intrinsics.h(r3, "targetView");
            this.f50292a = r3;
            this.f50293b = Mode.f50296a;
            this.f50294c = true;
        }

        public final DraggableView a() {
            return new DraggableView(this.f50292a, this.f50293b, this.f50294c, this.f50295d, null);
        }

        public final Builder b(boolean r3) {
            this.f50294c = r3;
            return this;
        }

        public final Builder c(DraggableListener r3) {
            this.f50295d = r3;
            return this;
        }

        public final Builder d(Mode r3) {
            Intrinsics.h(r3, "mode");
            this.f50293b = r3;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/malmstein/fenster/DraggableView$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "texture_library_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Mode extends Enum<Mode> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Mode f50296a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Mode f50297b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Mode f50298c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Mode f50299d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ Mode[] f50300e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f50301f = null;

        static {
            f50296a = new Mode("NON_STICKY", 0);
            f50297b = new Mode("STICKY_X", 1);
            f50298c = new Mode("STICKY_Y", 2);
            f50299d = new Mode("STICKY_XY", 3);
            Mode[] r3 = d();
            f50300e = r3;
            f50301f = EnumEntriesKt.a(r3);
        }

        private Mode(String r3, int r4) {
            super(r3, r4);
        }

        private static final /* synthetic */ Mode[] d() {
            return new Mode[]{f50296a, f50297b, f50298c, f50299d};
        }

        public static Mode valueOf(String r3) {
            return (Mode) Enum.valueOf(Mode.class, r3);
        }

        public static Mode[] values() {
            return (Mode[]) f50300e.clone();
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50302a = null;

        static {
            int[] r3 = new int[Mode.values().length];
            r3[Mode.f50297b.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r3[Mode.f50298c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            f50302a = r3;
        }
    }

    public /* synthetic */ DraggableView(View r3, Mode r4, boolean r5, DraggableListener r6, DefaultConstructorMarker r7) {
        this(r3, r4, r5, r6);
    }

    public final void a() {
        this.f50288a.setOnTouchListener(null);
    }

    public final void b() {
        MarginStartKt.n(this.f50288a, this.f50289b, this.f50290c, this.f50291d);
    }

    public final void c(boolean r3) {
        this.f50290c = r3;
        b();
    }

    public final void d(DraggableListener r3) {
        this.f50291d = r3;
        b();
    }

    public final void e(Mode r3) {
        Intrinsics.h(r3, "value");
        this.f50289b = r3;
        b();
    }

    private DraggableView(View r3, Mode r4, boolean r5, DraggableListener r6) {
        this.f50288a = r3;
        this.f50289b = Mode.f50296a;
        this.f50290c = true;
        e(r4);
        c(r5);
        d(r6);
        b();
    }
}
