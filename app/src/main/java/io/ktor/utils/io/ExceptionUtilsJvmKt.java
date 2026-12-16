package io.ktor.utils.io;

import androidx.exifinterface.media.ExifInterface;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CopyableThrowable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a)\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a1\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\bj\u0004\u0018\u0001`\t2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u000f\u001a\u00020\r*\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\"\u0010\u0012\u001a\u00020\r*\u0006\u0012\u0002\b\u00030\f2\b\b\u0002\u0010\u0011\u001a\u00020\rH\u0082\u0010¢\u0006\u0004\b\u0012\u0010\u0010\"\u0014\u0010\u0014\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0013\"\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016\":\u0010\u001b\u001a(\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00000\f\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00000\bj\u0002`\t0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a*(\b\u0002\u0010\u001c\"\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00000\b2\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00000\b¨\u0006\u001d"}, d2 = {"", ExifInterface.LONGITUDE_EAST, "exception", "cause", "e", "(Ljava/lang/Throwable;Ljava/lang/Throwable;)Ljava/lang/Throwable;", "Ljava/lang/reflect/Constructor;", "constructor", "Lkotlin/Function1;", "Lio/ktor/utils/io/Ctor;", "a", "(Ljava/lang/reflect/Constructor;)Lkotlin/jvm/functions/Function1;", "Ljava/lang/Class;", "", "defaultValue", "d", "(Ljava/lang/Class;I)I", "accumulator", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "throwableFields", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "cacheLock", "Ljava/util/WeakHashMap;", "c", "Ljava/util/WeakHashMap;", "exceptionCtors", "Ctor", "ktor-io"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class ExceptionUtilsJvmKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f84733a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ReentrantReadWriteLock f84734b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final WeakHashMap f84735c = null;

    static {
        f84733a = d(Throwable.class, -1);
        f84734b = new ReentrantReadWriteLock();
        f84735c = new WeakHashMap();
    }

    private static final Function1 a(final Constructor r8) {
        Class<?>[] r3 = r8.getParameterTypes();
        int r4 = r3.length;
        if (r4 == 0) goto L26;
        if (r4 != 1) goto L7;
        Class<?> r5 = r3[0];
        if (Intrinsics.c(r5, Throwable.class) == false) goto L21;
        return new ExceptionUtilsJvmKt$createConstructor$$inlined$safeCtor$2(r8);
    L21:
        if (Intrinsics.c(r5, String.class) == true) goto L23;
        return null;
    L23:
        return new ExceptionUtilsJvmKt$createConstructor$$inlined$safeCtor$3(r8);
    L7:
        if (r4 == 2) goto L10;
        return null;
    L10:
        if (Intrinsics.c(r3[0], String.class) == true) goto L12;
    L15:
        return null;
    L12:
        if (Intrinsics.c(r3[1], Throwable.class) == false) goto L15;
        return new ExceptionUtilsJvmKt$createConstructor$$inlined$safeCtor$1(r8);
    L26:
        return new ExceptionUtilsJvmKt$createConstructor$$inlined$safeCtor$4(r8);
    }

    private static final int b(Class r5, int r6) {
    L2:
        Field[] r3 = r5.getDeclaredFields();
        Intrinsics.g(r3, "declaredFields");
        int r4 = r3.length;
        int r7 = 0;
        int r8 = 0;
    L3:
        if (r7 >= r4) goto L8;
        if (Modifier.isStatic(r3[r7].getModifiers()) == true) goto L7;
        r8 = r8 + 1;
    L7:
        r7 = r7 + 1;
        goto L3
    L8:
        r6 = r6 + r8;
        r5 = r5.getSuperclass();
        if (r5 != null) goto L2;
        return r6;
    }

    static /* synthetic */ int c(Class r3, int r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r4 = 0;
    L6:
        return b(r3, r4);
    }

    private static final int d(Class r3, int r4) {
        JvmClassMappingKt.e(r3);
        Result.Companion r5 = Result.f86128b;     // Catch: Throwable -> L5
        Object r6 = Result.b(Integer.valueOf(c(r3, 0, 1, null)));     // Catch: Throwable -> L5
    L7:
        Integer r7 = Integer.valueOf(r4);
        if (Result.h(r6) == false) goto L11;
        r6 = r7;
    L11:
        return ((Number) r6).intValue();
    L5:
        th = move-exception;
        Result.Companion r8 = Result.f86128b;
        r6 = Result.b(ResultKt.a(th));
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Throwable e(Throwable r8, Throwable r9) {
        Intrinsics.h(r8, "exception");
        Intrinsics.h(r9, "cause");
        Object r3 = null;
        if ((r8 instanceof CopyableThrowable) == true) goto L78;
        ReentrantReadWriteLock r4 = f84734b;
        ReentrantReadWriteLock.ReadLock r5 = r4.readLock();
        r5.lock();
        Function1 r6 = (Function1) f84735c.get(r8.getClass());     // Catch: Throwable -> L71
        r5.unlock();
        if (r6 != null) goto L19;
        int r7 = 0;
        if (f84733a == d(r8.getClass(), 0)) goto L40;
        ReentrantReadWriteLock.ReadLock r10 = r4.readLock();
        if (r4.getWriteHoldCount() != 0) goto L25;
        int r11 = r4.getReadHoldCount();
    L26:
        int r12 = 0;
    L27:
        if (r12 >= r11) goto L29;
        r10.unlock();
        r12 = r12 + 1;
        goto L27
    L29:
        ReentrantReadWriteLock.WriteLock r13 = r4.writeLock();
        r13.lock();
        f84735c.put(r8.getClass(), ExceptionUtilsJvmKt$tryCopyException$4$1.f84741i);     // Catch: Throwable -> L35
        Unit r14 = Unit.f86163a;     // Catch: Throwable -> L35
    L31:
        if (r7 >= r11) goto L33;
        r10.lock();
        r7 = r7 + 1;
        goto L31
    L33:
        r13.unlock();
        return null;
    L35:
        th = move-exception;
    L36:
        if (r7 >= r11) goto L38;
        r10.lock();
        r7 = r7 + 1;
        goto L36
    L38:
        r13.unlock();
        throw th;
    L25:
        r11 = 0;
        goto L26
    L40:
        Constructor<?>[] r15 = r8.getClass().getConstructors();
        Intrinsics.g(r15, "exception.javaClass.constructors");
        Iterator r16 = ArraysKt.g1(r15, new ExceptionUtilsJvmKt$tryCopyException$$inlined$sortedByDescending$1()).iterator();
        Function1 r17 = null;
    L42:
        if (r16.hasNext() == false) goto L45;
        Constructor r18 = (Constructor) r16.next();
        Intrinsics.g(r18, "constructor");
        r17 = a(r18);
        if (r17 == null) goto L42;
    L45:
        ReentrantReadWriteLock r19 = f84734b;
        ReentrantReadWriteLock.ReadLock r20 = r19.readLock();
        if (r19.getWriteHoldCount() != 0) goto L48;
        int r21 = r19.getReadHoldCount();
    L49:
        int r22 = 0;
    L50:
        if (r22 >= r21) goto L52;
        r20.unlock();
        r22 = r22 + 1;
        goto L50
    L52:
        ReentrantReadWriteLock.WriteLock r23 = r19.writeLock();
        r23.lock();
        WeakHashMap r24 = f84735c;     // Catch: Throwable -> L56
        Class<?> r25 = r8.getClass();     // Catch: Throwable -> L56
        if (r17 != null) goto L58;
        Function1 r26 = ExceptionUtilsJvmKt$tryCopyException$5$1.f84742i;     // Catch: Throwable -> L56
    L59:
        r24.put(r25, r26);     // Catch: Throwable -> L56
        Unit r27 = Unit.f86163a;     // Catch: Throwable -> L56
    L60:
        if (r7 >= r21) goto L62;
        r20.lock();
        r7 = r7 + 1;
        goto L60
    L62:
        r23.unlock();
        if (r17 != null) goto L65;
        return null;
    L65:
        return (Throwable) r17.invoke(r9);
    L58:
        r26 = r17;
    L56:
        th = move-exception;
    L67:
        if (r7 >= r21) goto L69;
        r20.lock();
        r7 = r7 + 1;
        goto L67
    L69:
        r23.unlock();
        throw th;
    L48:
        r21 = 0;
        goto L49
    L19:
        return (Throwable) r6.invoke(r8);
    L71:
        th = move-exception;
        r5.unlock();
        throw th;
    L78:
        Result.Companion r28 = Result.f86128b;     // Catch: Throwable -> L6
        Object r29 = Result.b(((CopyableThrowable) r8).d());     // Catch: Throwable -> L6
    L9:
        if (Result.h(r29) == true) goto L13;
        r3 = r29;
    L13:
        return (Throwable) r3;
    L6:
        th = move-exception;
        Result.Companion r30 = Result.f86128b;
        r29 = Result.b(ResultKt.a(th));
        goto L9
    }
}
