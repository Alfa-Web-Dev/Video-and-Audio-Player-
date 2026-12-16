package androidx.multidex;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.util.Log;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes2.dex */
public final class MultiDex {
    private static final String CODE_CACHE_NAME = "code_cache";
    private static final String CODE_CACHE_SECONDARY_FOLDER_NAME = "secondary-dexes";
    private static final boolean IS_VM_MULTIDEX_CAPABLE = false;
    private static final int MAX_SUPPORTED_SDK_VERSION = 20;
    private static final int MIN_SDK_VERSION = 4;
    private static final String NO_KEY_PREFIX = "";
    private static final String OLD_SECONDARY_FOLDER_NAME = "secondary-dexes";
    static final String TAG = "MultiDex";
    private static final int VM_WITH_MULTIDEX_VERSION_MAJOR = 2;
    private static final int VM_WITH_MULTIDEX_VERSION_MINOR = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f21925a = 0;
    private static final Set<File> installedApk = null;

    private static final class V14 {
        private static final int EXTRACTED_SUFFIX_LENGTH = 4;
        private final ElementConstructor elementConstructor;

        private interface ElementConstructor {
            Object newInstance(File r3, DexFile r4) throws IllegalArgumentException, InstantiationException, IllegalAccessException, InvocationTargetException, IOException;
        }

        private static class ICSElementConstructor implements ElementConstructor {
            private final Constructor<?> elementConstructor;

            ICSElementConstructor(Class<?> r4) throws SecurityException, NoSuchMethodException {
                Constructor<?> r5 = r4.getConstructor(new Class[]{File.class, ZipFile.class, DexFile.class});
                this.elementConstructor = r5;
                r5.setAccessible(true);
            }

            @Override // androidx.multidex.MultiDex.V14.ElementConstructor
            public Object newInstance(File r3, DexFile r4) throws IllegalArgumentException, InstantiationException, IllegalAccessException, InvocationTargetException, IOException {
                return this.elementConstructor.newInstance(new Object[]{r3, new ZipFile(r3), r4});
            }
        }

        private static class JBMR11ElementConstructor implements ElementConstructor {
            private final Constructor<?> elementConstructor;

            JBMR11ElementConstructor(Class<?> r3) throws SecurityException, NoSuchMethodException {
                Constructor<?> r4 = r3.getConstructor(new Class[]{File.class, File.class, DexFile.class});
                this.elementConstructor = r4;
                r4.setAccessible(true);
            }

            @Override // androidx.multidex.MultiDex.V14.ElementConstructor
            public Object newInstance(File r3, DexFile r4) throws IllegalArgumentException, InstantiationException, IllegalAccessException, InvocationTargetException {
                return this.elementConstructor.newInstance(new Object[]{r3, r3, r4});
            }
        }

        private static class JBMR2ElementConstructor implements ElementConstructor {
            private final Constructor<?> elementConstructor;

            JBMR2ElementConstructor(Class<?> r4) throws SecurityException, NoSuchMethodException {
                Constructor<?> r5 = r4.getConstructor(new Class[]{File.class, Boolean.TYPE, File.class, DexFile.class});
                this.elementConstructor = r5;
                r5.setAccessible(true);
            }

            @Override // androidx.multidex.MultiDex.V14.ElementConstructor
            public Object newInstance(File r3, DexFile r4) throws IllegalArgumentException, InstantiationException, IllegalAccessException, InvocationTargetException {
                return this.elementConstructor.newInstance(new Object[]{r3, Boolean.FALSE, r3, r4});
            }
        }

        static {
        }

        private V14() throws ClassNotFoundException, SecurityException, NoSuchMethodException {
            Class<?> r3 = Class.forName("dalvik.system.DexPathList$Element");
            ElementConstructor r4 = new ICSElementConstructor(r3);     // Catch: NoSuchMethodException -> L5
        L8:
            this.elementConstructor = r4;
            return;
        L5:
            r4 = new JBMR11ElementConstructor(r3);     // Catch: NoSuchMethodException -> L7
        L7:
            r4 = new JBMR2ElementConstructor(r3);
            goto L8
        }

        static void install(ClassLoader r3, List<? extends File> r4) throws IOException, SecurityException, IllegalArgumentException, ClassNotFoundException, NoSuchMethodException, InstantiationException, IllegalAccessException, InvocationTargetException, NoSuchFieldException {
            Object r5 = MultiDex.access$000(r3, "pathList").get(r3);
            Object[] r6 = new V14().makeDexElements(r4);
            MultiDex.access$100(r5, "dexElements", r6);     // Catch: NoSuchFieldException -> L5
            return;
        L5:
            e = move-exception;
            Log.w(MultiDex.TAG, "Failed find field 'dexElements' attempting 'pathElements'", e);
            MultiDex.access$100(r5, "pathElements", r6);
        }

        private Object[] makeDexElements(List<? extends File> r9) throws IOException, SecurityException, IllegalArgumentException, InstantiationException, IllegalAccessException, InvocationTargetException {
            int r3 = r9.size();
            Object[] r4 = new Object[r3];
            int r5 = 0;
        L3:
            if (r5 >= r3) goto L5;
            File r6 = r9.get(r5);
            r4[r5] = this.elementConstructor.newInstance(r6, DexFile.loadDex(r6.getPath(), optimizedPathFor(r6), 0));
            r5 = r5 + 1;
            goto L3
        L5:
            return r4;
        }

        private static String optimizedPathFor(File r4) {
            File r3 = r4.getParentFile();
            String r5 = r4.getName();
            return new File(r3, r5.substring(0, r5.length() - EXTRACTED_SUFFIX_LENGTH) + ".dex").getPath();
        }
    }

    private static final class V19 {
        private V19() {
        }

        static void install(ClassLoader r5, List<? extends File> r6, File r7) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, InvocationTargetException, NoSuchMethodException, IOException {
            Object r8 = MultiDex.access$000(r5, "pathList").get(r5);
            ArrayList r3 = new ArrayList();
            MultiDex.access$100(r8, "dexElements", makeDexElements(r8, new ArrayList(r6), r7, r3));
            if (r3.size() <= 0) goto L14;
            Iterator r9 = r3.iterator();
        L6:
            if (r9.hasNext() == false) goto L8;
            Log.w(MultiDex.TAG, "Exception in makeDexElement", (IOException) r9.next());
            goto L6
        L8:
            Field r10 = MultiDex.access$000(r8, "dexElementsSuppressedExceptions");
            IOException[] r11 = (IOException[]) r10.get(r8);
            if (r11 != null) goto L11;
            IOException[] r12 = (IOException[]) r3.toArray(new IOException[r3.size()]);
        L12:
            r10.set(r8, r12);
            IOException r13 = new IOException("I/O exception during makeDexElement");
            r13.initCause((Throwable) r3.get(0));
            throw r13;
        L11:
            IOException[] r4 = new IOException[r3.size() + r11.length];
            r3.toArray(r4);
            System.arraycopy(r11, 0, r4, r3.size(), r11.length);
            r12 = r4;
            goto L12
        }

        private static Object[] makeDexElements(Object r3, ArrayList<File> r4, File r5, ArrayList<IOException> r6) throws IllegalAccessException, InvocationTargetException, NoSuchMethodException {
            return (Object[]) MultiDex.access$200(r3, "makeDexElements", new Class[]{ArrayList.class, File.class, ArrayList.class}).invoke(r3, new Object[]{r4, r5, r6});
        }
    }

    private static final class V4 {
        private V4() {
        }

        static void install(ClassLoader r10, List<? extends File> r11) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, IOException {
            int r3 = r11.size();
            Field r4 = MultiDex.access$000(r10, "path");
            StringBuilder r5 = new StringBuilder((String) r4.get(r10));
            String[] r6 = new String[r3];
            File[] r7 = new File[r3];
            ZipFile[] r8 = new ZipFile[r3];
            DexFile[] r9 = new DexFile[r3];
            ListIterator<? extends File> r12 = r11.listIterator();
        L4:
            if (r12.hasNext() == false) goto L6;
            File r13 = r12.next();
            String r14 = r13.getAbsolutePath();
            r5.append(':');
            r5.append(r14);
            int r15 = r12.previousIndex();
            r6[r15] = r14;
            r7[r15] = r13;
            r8[r15] = new ZipFile(r13);
            r9[r15] = DexFile.loadDex(r14, r14 + ".dex", 0);
            goto L4
        L6:
            r4.set(r10, r5.toString());
            MultiDex.access$100(r10, "mPaths", r6);
            MultiDex.access$100(r10, "mFiles", r7);
            MultiDex.access$100(r10, "mZips", r8);
            MultiDex.access$100(r10, "mDexs", r9);
        }
    }

    static {
        installedApk = new HashSet();
        IS_VM_MULTIDEX_CAPABLE = isVMMultidexCapable(System.getProperty("java.vm.version"));
    }

    private MultiDex() {
    }

    static /* synthetic */ Field access$000(Object r3, String r4) throws NoSuchFieldException {
        return findField(r3, r4);
    }

    static /* synthetic */ void access$100(Object r3, String r4, Object[] r5) throws NoSuchFieldException, IllegalArgumentException, IllegalAccessException {
        expandFieldArray(r3, r4, r5);
    }

    static /* synthetic */ Method access$200(Object r3, String r4, Class[] r5) throws NoSuchMethodException {
        return findMethod(r3, r4, r5);
    }

    private static void clearOldDexDir(Context r8) throws Exception {
        File r3 = new File(r8.getFilesDir(), "secondary-dexes");
        if (r3.isDirectory() == false) goto L24;
        Log.i(TAG, "Clearing old secondary dex dir (" + r3.getPath() + ").");
        File[] r9 = r3.listFiles();
        if (r9 != null) goto L8;
        Log.w(TAG, "Failed to list secondary dex dir content (" + r3.getPath() + ").");
        return;
    L8:
        int r4 = r9.length;
        int r5 = 0;
    L9:
        if (r5 >= r4) goto L16;
        File r6 = r9[r5];
        Log.i(TAG, "Trying to delete old file " + r6.getPath() + " of size " + r6.length());
        if (r6.delete() == true) goto L13;
        Log.w(TAG, "Failed to delete old file " + r6.getPath());
    L14:
        r5 = r5 + 1;
        goto L9
    L13:
        Log.i(TAG, "Deleted old file " + r6.getPath());
        goto L14
    L16:
        if (r3.delete() == true) goto L19;
        Log.w(TAG, "Failed to delete secondary dex dir " + r3.getPath());
        return;
    L19:
        Log.i(TAG, "Deleted old secondary dex dir " + r3.getPath());
        return;
    }

    private static void doInstallation(Context r5, File r6, File r7, String r8, String r9, boolean r10) throws IOException, IllegalArgumentException, IllegalAccessException, NoSuchFieldException, InvocationTargetException, NoSuchMethodException, SecurityException, ClassNotFoundException, InstantiationException {
        Set<File> r3 = installedApk;
        monitor-enter(r3);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (r3.contains(r6) == false) goto L10;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L10:
        r3.add(r6);     // Catch: Throwable -> L8
        Log.w(TAG, "MultiDex is not guaranteed to work in SDK version " + Build.VERSION.SDK_INT + ": SDK version higher than 20 should be backed by runtime with built-in multidex capabilty but it's not the case here: java.vm.version=\"" + System.getProperty("java.vm.version") + "\"");     // Catch: Throwable -> L8
        ClassLoader r4 = getDexClassloader(r5);     // Catch: Throwable -> L8
        if (r4 != null) goto L49;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L49:
        clearOldDexDir(r5);     // Catch: Throwable -> L16
    L18:
        File r11 = getDexDir(r5, r7, r8);     // Catch: Throwable -> L8
        MultiDexExtractor r12 = new MultiDexExtractor(r6, r11);     // Catch: Throwable -> L8
    L23:
        th = move-exception;
        r12.close();     // Catch: Throwable -> L8 IOException -> L40
    L37:
        throw th;     // Catch: Throwable -> L8
    L43:
        installSecondaryDexes(r4, r11, r12.load(r5, r9, false));     // Catch: Throwable -> L23 IOException -> L25
    L46:
        r12.close();     // Catch: Throwable -> L8 IOException -> L30
        e = null;
    L31:
        if (e != null) goto L34;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L34:
        throw e;     // Catch: Throwable -> L8
    L30:
        e = e;
    L25:
        e = move-exception;
        if (r10 == false) goto L35;
        Log.w(TAG, "Failed to install extracted secondary dex files, retrying with forced extraction", e);     // Catch: Throwable -> L23
        installSecondaryDexes(r4, r11, r12.load(r5, r9, true));     // Catch: Throwable -> L23
        goto L46
    L35:
        throw e;     // Catch: Throwable -> L23
    L16:
        th = move-exception;
        Log.w(TAG, "Something went wrong when trying to clear old MultiDex extraction, continuing without cleaning.", th);     // Catch: Throwable -> L8
        goto L18
    }

    private static void expandFieldArray(Object r4, String r5, Object[] r6) throws NoSuchFieldException, IllegalArgumentException, IllegalAccessException {
        Field r7 = findField(r4, r5);
        Object[] r3 = (Object[]) r7.get(r4);
        Object[] r8 = (Object[]) Array.newInstance(r3.getClass().getComponentType(), r3.length + r6.length);
        System.arraycopy(r3, 0, r8, 0, r3.length);
        System.arraycopy(r6, 0, r8, r3.length, r6.length);
        r7.set(r4, r8);
    }

    private static Field findField(Object r3, String r4) throws NoSuchFieldException {
        Class<?> r5 = r3.getClass();
    L3:
        if (r5 == null) goto L10;
        Field r6 = r5.getDeclaredField(r4);     // Catch: NoSuchFieldException -> L8
        if (r6.isAccessible() == true) goto L7;
        r6.setAccessible(true);     // Catch: NoSuchFieldException -> L8
    L7:
        return r6;
    L8:
        r5 = r5.getSuperclass();
        goto L3
    L10:
        throw new NoSuchFieldException("Field " + r4 + " not found in " + r3.getClass());
    }

    private static Method findMethod(Object r3, String r4, Class<?>... r5) throws NoSuchMethodException {
        Class<?> r6 = r3.getClass();
    L3:
        if (r6 == null) goto L10;
        Method r7 = r6.getDeclaredMethod(r4, r5);     // Catch: NoSuchMethodException -> L8
        if (r7.isAccessible() == true) goto L7;
        r7.setAccessible(true);     // Catch: NoSuchMethodException -> L8
    L7:
        return r7;
    L8:
        r6 = r6.getSuperclass();
        goto L3
    L10:
        throw new NoSuchMethodException("Method " + r4 + " with parameters " + Arrays.asList(r5) + " not found in " + r3.getClass());
    }

    private static ApplicationInfo getApplicationInfo(Context r3) {
        return r3.getApplicationInfo();
    L4:
        e = move-exception;
        Log.w(TAG, "Failure while trying to obtain ApplicationInfo from Context. Must be running in test mode. Skip patching.", e);
        return null;
    }

    private static ClassLoader getDexClassloader(Context r3) {
        ClassLoader r4 = r3.getClassLoader();     // Catch: RuntimeException -> L9
        if ((r4 instanceof BaseDexClassLoader) == false) goto L7;
        return r4;
    L7:
        Log.e(TAG, "Context class loader is null or not dex-capable. Must be running in test mode. Skip patching.");
        return null;
    L9:
        e = move-exception;
        Log.w(TAG, "Failure while trying to obtain Context class loader. Must be running in test mode. Skip patching.", e);
        return null;
    }

    private static File getDexDir(Context r3, File r4, String r5) throws IOException {
        File r6 = new File(r4, CODE_CACHE_NAME);
        mkdirChecked(r6);     // Catch: IOException -> L5
    L6:
        File r7 = new File(r6, r5);
        mkdirChecked(r7);
        return r7;
    L5:
        r6 = new File(r3.getFilesDir(), CODE_CACHE_NAME);
        mkdirChecked(r6);
        goto L6
    }

    public static void install(Context r8) {
        Log.i(TAG, "Installing application");
        if (IS_VM_MULTIDEX_CAPABLE == false) goto L17;
        Log.i(TAG, "VM has multidex support, MultiDex support library is disabled.");
        return;
    L17:
        ApplicationInfo r3 = getApplicationInfo(r8);     // Catch: Exception -> L10
        if (r3 != null) goto L12;
        Log.i(TAG, "No ApplicationInfo available, i.e. running on a test Context: MultiDex support library is disabled.");     // Catch: Exception -> L10
        return;
    L12:
        doInstallation(r8, new File(r3.sourceDir), new File(r3.dataDir), "secondary-dexes", "", true);     // Catch: Exception -> L10
        Log.i(TAG, "install done");
        return;
    L10:
        e = move-exception;
        Log.e(TAG, "MultiDex installation failure", e);
        throw new RuntimeException("MultiDex installation failed (" + e.getMessage() + ").");
    }

    public static void installInstrumentation(Context r11, Context r12) {
        Log.i(TAG, "Installing instrumentation");
        if (IS_VM_MULTIDEX_CAPABLE == false) goto L21;
        Log.i(TAG, "VM has multidex support, MultiDex support library is disabled.");
        return;
    L21:
        ApplicationInfo r3 = getApplicationInfo(r11);     // Catch: Exception -> L10
        if (r3 != null) goto L12;
        Log.i(TAG, "No ApplicationInfo available for instrumentation, i.e. running on a test Context: MultiDex support library is disabled.");     // Catch: Exception -> L10
        return;
    L12:
        ApplicationInfo r4 = getApplicationInfo(r12);     // Catch: Exception -> L10
        if (r4 != null) goto L16;
        Log.i(TAG, "No ApplicationInfo available, i.e. running on a test Context: MultiDex support library is disabled.");     // Catch: Exception -> L10
        return;
    L16:
        String r9 = r11.getPackageName() + ".";     // Catch: Exception -> L10
        File r5 = new File(r4.dataDir);     // Catch: Exception -> L10
        doInstallation(r12, new File(r3.sourceDir), r5, r9 + "secondary-dexes", r9, false);     // Catch: Exception -> L10
        doInstallation(r12, new File(r4.sourceDir), r5, "secondary-dexes", "", false);     // Catch: Exception -> L10
        Log.i(TAG, "Installation done");
        return;
    L10:
        e = move-exception;
        Log.e(TAG, "MultiDex installation failure", e);
        throw new RuntimeException("MultiDex installation failed (" + e.getMessage() + ").");
    }

    private static void installSecondaryDexes(ClassLoader r3, File r4, List<? extends File> r5) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, InvocationTargetException, NoSuchMethodException, IOException, SecurityException, ClassNotFoundException, InstantiationException {
        if (r5.isEmpty() == true) goto L6;
        V19.install(r3, r5, r4);
        return;
    }

    static boolean isVMMultidexCapable(String r5) {
        boolean r3 = false;
        if (r5 == null) goto L19;
        StringTokenizer r4 = new StringTokenizer(r5, ".");
        String r6 = null;
        if (r4.hasMoreTokens() == false) goto L7;
        String r7 = r4.nextToken();
    L9:
        if (r4.hasMoreTokens() == false) goto L11;
        r6 = r4.nextToken();
    L11:
        if (r7 == null) goto L19;
        if (r6 == null) goto L19;
        int r8 = Integer.parseInt(r7);     // Catch: NumberFormatException -> L25
        int r9 = Integer.parseInt(r6);     // Catch: NumberFormatException -> L25
        if (r8 > 2) goto L18;
        if (r8 != 2) goto L19;
        if (r9 < 1) goto L19;
    L18:
        r3 = true;
        goto L19
    L7:
        r7 = null;
    L19:
        StringBuilder r10 = new StringBuilder();
        r10.append("VM with version ");
        r10.append(r5);
        if (r3 == false) goto L22;
        String r11 = " has multidex support";
    L23:
        r10.append(r11);
        Log.i(TAG, r10.toString());
        return r3;
    L22:
        r11 = " does not have multidex support";
        goto L23
    }

    private static void mkdirChecked(File r4) throws IOException {
        r4.mkdir();
        if (r4.isDirectory() == true) goto L10;
        File r3 = r4.getParentFile();
        if (r3 != null) goto L7;
        Log.e(TAG, "Failed to create dir " + r4.getPath() + ". Parent file is null.");
    L9:
        throw new IOException("Failed to create directory " + r4.getPath());
    L7:
        Log.e(TAG, "Failed to create dir " + r4.getPath() + ". parent file is a dir " + r3.isDirectory() + ", a file " + r3.isFile() + ", exists " + r3.exists() + ", readable " + r3.canRead() + ", writable " + r3.canWrite());
        goto L9
    }
}
