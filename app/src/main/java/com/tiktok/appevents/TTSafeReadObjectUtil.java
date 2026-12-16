package com.tiktok.appevents;

import com.tiktok.util.IOUtils;
import java.io.Closeable;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class TTSafeReadObjectUtil {
    public TTSafeReadObjectUtil() {
    }

    public static <T> T safeReadObjects(final List<Class<?>> r3, final long r4, final long r5, final InputStream r6) throws IOException, ClassNotFoundException {
        final FilterInputStream r7 = new AnonymousClass1(r6, r5);
        ObjectInputStream r8 = new AnonymousClass2(r7, r4, r3);
        T r9 = (T) r8.readObject();
        IOUtils.close(new Closeable[]{r6, r7, r8});
        return r9;
    }

    public static TTAppEventPersist safeReadTTAppEventPersist(InputStream r6) throws IOException, ClassNotFoundException {
        ArrayList r3 = new ArrayList();
        r3.add(TTAppEventPersist.class);
        r3.add(ArrayList.class);
        r3.add(TTAppEvent.class);
        r3.add(Enum.class);
        r3.add(String.class);
        r3.add(Date.class);
        r3.add(Long.class);
        r3.add(TTUserInfo.class);
        r3.add(TTAppEvent.TTAppEventType.class);
        return (TTAppEventPersist) safeReadObjects(r3, Long.MAX_VALUE, Long.MAX_VALUE, r6);
    }

    public static TTCrashHandler.TTCrashReport safeReadTTCrashHandler(InputStream r6) throws IOException, ClassNotFoundException {
        ArrayList r3 = new ArrayList();
        r3.add(TTCrashHandler.TTCrashReport.class);
        r3.add(TTCrashHandler.TTCrashReport.Monitor.class);
        r3.add(String.class);
        r3.add(Long.class);
        r3.add(Integer.class);
        r3.add(ArrayList.class);
        r3.add(CopyOnWriteArrayList.class);
        r3.add(List.class);
        return (TTCrashHandler.TTCrashReport) safeReadObjects(r3, Long.MAX_VALUE, Long.MAX_VALUE, r6);
    }
}
