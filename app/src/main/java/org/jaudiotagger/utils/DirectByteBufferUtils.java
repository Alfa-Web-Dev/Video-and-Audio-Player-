package org.jaudiotagger.utils;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public class DirectByteBufferUtils {
    public static final Logger LOGGER = null;
    private static ReleaseStrategy releaseStrategy;

    private static final class AndroidReleaseStrategy implements ReleaseStrategy {
        private static final ReleaseStrategy INSTANCE = null;
        private static final Method freeMethod = null;

        static {
            INSTANCE = new AndroidReleaseStrategy();
            freeMethod = DirectByteBufferUtils.access$000("java.nio.DirectByteBuffer", "free");
        }

        private AndroidReleaseStrategy() {
        }

        static /* synthetic */ ReleaseStrategy access$200() {
            return INSTANCE;
        }

        @Override // org.jaudiotagger.utils.DirectByteBufferUtils.ReleaseStrategy
        public void release(Buffer r6) {
            Method r3 = freeMethod;
            if (r3 != null) goto L14;
            DirectByteBufferUtils.LOGGER.log(Level.WARNING, "Can't release direct buffer as free method weren't available on: " + r6);
            return;
        L14:
            r3.invoke(r6, null);     // Catch: InvocationTargetException -> L7 IllegalAccessException -> L9
            return;
        L9:
            e = move-exception;
            DirectByteBufferUtils.LOGGER.log(Level.WARNING, "Authorisation failed to invoke release on: " + r6, e);
            return;
        L7:
            e = move-exception;
            DirectByteBufferUtils.LOGGER.log(Level.WARNING, "Failed to release: " + r6, e);
        }
    }

    private static final class OpenJdkReleaseStrategy implements ReleaseStrategy {
        private static final ReleaseStrategy INSTANCE = null;
        private static final Method cleanMethod = null;
        private static final Method cleanerMethod = null;
        private static final Method viewedBufferMethod = null;

        static {
            INSTANCE = new OpenJdkReleaseStrategy();
            cleanerMethod = DirectByteBufferUtils.access$000("sun.nio.ch.DirectBuffer", "cleaner");
            cleanMethod = DirectByteBufferUtils.access$000("sun.misc.Cleaner", "clean");
            Method r3 = DirectByteBufferUtils.access$000("sun.nio.ch.DirectBuffer", "viewedBuffer");
            if (r3 != null) goto L5;
            r3 = DirectByteBufferUtils.access$000("sun.nio.ch.DirectBuffer", "attachment");
        L5:
            viewedBufferMethod = r3;
        }

        private OpenJdkReleaseStrategy() {
        }

        static /* synthetic */ ReleaseStrategy access$100() {
            return INSTANCE;
        }

        @Override // org.jaudiotagger.utils.DirectByteBufferUtils.ReleaseStrategy
        public void release(Buffer r6) {
            Object r3 = cleanerMethod.invoke(r6, null);     // Catch: InvocationTargetException -> L6 IllegalAccessException -> L8
            if (r3 == null) goto L10;
            cleanMethod.invoke(r3, null);     // Catch: InvocationTargetException -> L6 IllegalAccessException -> L8
            return;
        L10:
            Object r4 = viewedBufferMethod.invoke(r6, null);     // Catch: InvocationTargetException -> L6 IllegalAccessException -> L8
            if (r4 == null) goto L14;
            release((Buffer) r4);     // Catch: InvocationTargetException -> L6 IllegalAccessException -> L8
            return;
        L14:
            DirectByteBufferUtils.LOGGER.log(Level.WARNING, "Can't release direct buffer as neither cleaner nor viewedBuffer were available on:" + r6.getClass());     // Catch: InvocationTargetException -> L6 IllegalAccessException -> L8
            return;
        L8:
            e = move-exception;
            DirectByteBufferUtils.LOGGER.log(Level.WARNING, "Authorisation failed to invoke release on: " + r6, e);
            return;
        L6:
            e = move-exception;
            DirectByteBufferUtils.LOGGER.log(Level.WARNING, "Failed to release: " + r6, e);
        }
    }

    private interface ReleaseStrategy {
        void release(Buffer r3);
    }

    private static final class UnsupportedJvmReleaseStrategy implements ReleaseStrategy {
        private static final ReleaseStrategy INSTANCE = null;

        static {
            INSTANCE = new UnsupportedJvmReleaseStrategy();
        }

        private UnsupportedJvmReleaseStrategy() {
        }

        static /* synthetic */ ReleaseStrategy access$300() {
            return INSTANCE;
        }

        @Override // org.jaudiotagger.utils.DirectByteBufferUtils.ReleaseStrategy
        public void release(Buffer r3) {
            DirectByteBufferUtils.LOGGER.log(Level.WARNING, "Can't release direct buffer as this JVM is unsupported.");
        }
    }

    static {
        LOGGER = Logger.getLogger(DirectByteBufferUtils.class.getName());
        releaseStrategy = decideReleaseStrategy();
    }

    public DirectByteBufferUtils() {
    }

    static /* synthetic */ Method access$000(String r3, String r4) {
        return loadMethod(r3, r4);
    }

    private static ReleaseStrategy decideReleaseStrategy() {
        String r3 = System.getProperty("java.vendor");
        if (r3.equals("Sun Microsystems Inc.") == true) goto L14;
        if (r3.equals("Oracle Corporation") == true) goto L14;
        if (r3.equals("The Android Project") == true) goto L10;
        LOGGER.log(Level.WARNING, "Won't be able to release direct buffers as this JVM is unsupported: " + r3);
        return UnsupportedJvmReleaseStrategy.access$300();
    L10:
        return AndroidReleaseStrategy.access$200();
    L14:
        return OpenJdkReleaseStrategy.access$100();
    }

    private static Method loadMethod(String r3, String r4) {
        Method r5 = Class.forName(r3).getMethod(r4, null);     // Catch: Throwable -> L5
        r5.setAccessible(true);     // Catch: Throwable -> L5
        return r5;
    L5:
        return null;
    }

    public static void release(Buffer r3) {
        if (r3 == null) goto L10;
        if (r3.isDirect() == false) goto L8;
        releaseStrategy.release(r3);
        return;
    L8:
        throw new IllegalArgumentException(r3.getClass().getName() + " is not direct.");
    L10:
        throw new NullPointerException(ByteBuffer.class.getSimpleName() + " should not be null");
    }
}
