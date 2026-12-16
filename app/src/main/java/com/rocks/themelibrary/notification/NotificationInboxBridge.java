package com.rocks.themelibrary.notification;

import android.content.Context;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\f\u0010\rR*\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u000f\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/rocks/themelibrary/notification/NotificationInboxBridge;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "landingType", "title", "body", "landingValue", "", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/rocks/themelibrary/notification/NotificationInboxBridge$Saver;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/rocks/themelibrary/notification/NotificationInboxBridge$Saver;", "getSaver", "()Lcom/rocks/themelibrary/notification/NotificationInboxBridge$Saver;", "(Lcom/rocks/themelibrary/notification/NotificationInboxBridge$Saver;)V", "getSaver$annotations", "saver", "Saver", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NotificationInboxBridge {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final NotificationInboxBridge f76353a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Saver f76354b;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J=\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/rocks/themelibrary/notification/NotificationInboxBridge$Saver;", "", "Landroid/content/Context;", "context", "", "landingType", "title", "body", "landingValue", "", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Saver {
        void a(Context r3, String r4, String r5, String r6, String r7);
    }

    static {
        f76353a = new NotificationInboxBridge();
    }

    private NotificationInboxBridge() {
    }

    public static final void a(Context r7, String r8, String r9, String r10, String r11) {
        Intrinsics.h(r8, "landingType");
        if (r7 == null) goto L13;
        Saver r3 = f76354b;     // Catch: Throwable -> L9
        if (r3 == null) goto L12;
        Context r4 = r7.getApplicationContext();     // Catch: Throwable -> L9
        Intrinsics.g(r4, "getApplicationContext(...)");     // Catch: Throwable -> L9
        r3.a(r4, r8, r9, r10, r11);     // Catch: Throwable -> L9
        return;
    L12:
        return;
    L14:
        return;
    }

    public static final void b(Saver r3) {
        f76354b = r3;
    }
}
