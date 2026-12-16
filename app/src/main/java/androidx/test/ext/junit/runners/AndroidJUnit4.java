package androidx.test.ext.junit.runners;

import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.util.List;
import org.junit.runner.Description;
import org.junit.runner.Runner;
import org.junit.runner.manipulation.Filter;
import org.junit.runner.manipulation.Filterable;
import org.junit.runner.manipulation.NoTestsRemainException;
import org.junit.runner.manipulation.Sortable;
import org.junit.runner.manipulation.Sorter;
import org.junit.runner.notification.RunNotifier;
import org.junit.runners.model.InitializationError;

/* JADX INFO: loaded from: classes2.dex */
public final class AndroidJUnit4 extends Runner implements Filterable, Sortable {
    private static final String TAG = "AndroidJUnit4";
    private final Runner delegate;

    public AndroidJUnit4(Class<?> r3) throws InitializationError {
        this.delegate = loadRunner(r3);
    }

    private static String getInitializationErrorDetails(Throwable r3, Class<?> r4) {
        StringBuilder r5 = new StringBuilder();
        Throwable r6 = r3.getCause();
        if (r6 != null) goto L7;
        return "";
    L7:
        if (r6.getClass() != InitializationError.class) goto L13;
        List r7 = ((InitializationError) r6).d();
        r5.append(String.format("Test class %s is malformed. (%s problems):\n", new Object[]{r4, Integer.valueOf(r7.size())}));
        Iterator r8 = r7.iterator();
    L10:
        if (r8.hasNext() == false) goto L13;
        r5.append((Throwable) r8.next());
        r5.append("\n");
    L13:
        return r5.toString();
    }

    private static String getRunnerClassName() {
        String r3 = System.getProperty("android.junit.runner", null);
        if (r3 == null) goto L5;
        return r3;
    L5:
        if (System.getProperty("java.runtime.name").toLowerCase().contains("android") == false) goto L7;
    L9:
        return "androidx.test.internal.runner.junit4.AndroidJUnit4ClassRunner";
    L7:
        if (hasClass("org.robolectric.RobolectricTestRunner") == false) goto L9;
        return "org.robolectric.RobolectricTestRunner";
    }

    private static boolean hasClass(String r3) {
        Class.forName(r3);     // Catch: ClassNotFoundException -> L5
        return true;
    L5:
        return false;
    }

    private static Runner loadRunner(Class<?> r3) throws InitializationError {
        return loadRunner(r3, getRunnerClassName());
    }

    private static void throwInitializationError(String r3, Throwable r4) throws InitializationError {
        throw new InitializationError(new RuntimeException(r3, r4));
    }

    @Override // org.junit.runner.manipulation.Filterable
    public void filter(Filter r3) throws NoTestsRemainException {
        ((Filterable) this.delegate).filter(r3);
    }

    @Override // org.junit.runner.Runner, org.junit.runner.Describable
    public Description getDescription() {
        return this.delegate.getDescription();
    }

    @Override // org.junit.runner.Runner
    public void run(RunNotifier r3) {
        this.delegate.run(r3);
    }

    @Override // org.junit.runner.manipulation.Sortable
    public void sort(Sorter r3) {
        ((Sortable) this.delegate).sort(r3);
    }

    private static Runner loadRunner(Class<?> r5, String r6) throws InitializationError {
        Constructor<?> r3 = null;
        Class<?> r4 = Class.forName(r6);     // Catch: ClassNotFoundException -> L5
    L26:
        r3 = r4.getConstructor(new Class[]{Class.class});     // Catch: NoSuchMethodException -> L9
    L28:
        return (Runner) r3.newInstance(new Object[]{r5});
    L17:
        e = move-exception;
        throwInitializationError(String.format("Illegal constructor access for test runner %s\n", new Object[]{r6}), e);
    L23:
        throw new IllegalStateException("Should never reach here");
    L15:
        e = move-exception;
        throwInitializationError(String.format("Failed to instantiate test runner %s\n", new Object[]{r6}), e);
    L13:
        e = move-exception;
        throwInitializationError(String.format("Failed to instantiate test runner %s\n%s\n", new Object[]{r4, getInitializationErrorDetails(e, r5)}), e);
    L9:
        e = move-exception;
        throwInitializationError(String.format("Delegate runner %s for AndroidJUnit4 requires a public constructor that takes a Class<?>.\n", new Object[]{r6}), e);
    L5:
        e = move-exception;
        throwInitializationError(String.format("Delegate runner %s for AndroidJUnit4 could not be found.\n", new Object[]{r6}), e);
        r4 = null;
        goto L26
    }
}
