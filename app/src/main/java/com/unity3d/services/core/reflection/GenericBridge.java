package com.unity3d.services.core.reflection;

import com.unity3d.services.core.log.DeviceLog;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class GenericBridge {
    private final String _className;
    private final Map<String, Class<?>[]> _functionAndParameters;
    private final Map<String, Method> _methodMap;
    private boolean _methodMapBuilt;
    private final boolean enableLogging;

    public GenericBridge(Map<String, Class<?>[]> r3) {
        this(r3, true);
    }

    private void buildMethodMap() {
        Iterator<Map.Entry<String, Class<?>[]>> r3 = getFunctionMap().entrySet().iterator();
        boolean r4 = true;
    L4:
        if (r3.hasNext() == false) goto L14;
        Map.Entry<String, Class<?>[]> r5 = r3.next();
        Class<?>[] r6 = r5.getValue();
        Method r7 = getReflectiveMethod(classForName(), r5.getKey(), r6);     // Catch: Exception -> L10
        if (r7 == null) goto L4;
        this._methodMap.put(r5.getKey(), r7);     // Catch: Exception -> L10
    L11:
        if (this.enableLogging == false) goto L13;
        DeviceLog.debug("ERROR: Could not find %s class with method %s and parameters : %s", new Object[]{this._className, r5.getKey(), r6});
    L13:
        r4 = false;
        goto L4
    L14:
        this._methodMapBuilt = r4;
    }

    private Method getMethod(String r3) {
        return this._methodMap.get(r3);
    }

    private Method getReflectiveMethod(Class<?> r3, String r4, Class<?>... r5) {
        return r3.getDeclaredMethod(r4, r5);
    L4:
        e = move-exception;
        if (this.enableLogging == false) goto L8;
        DeviceLog.debug("ERROR: Could not find method %s in %s", new Object[]{r4, r3.getName() + " " + e.getLocalizedMessage()});
    L8:
        DeviceLog.debug("ERROR: Method not found in %s", new Object[]{this._className});
        return null;
    }

    public <T> T callNonVoidMethod(String r3, Object r4, Object... r5) {
        Method r6 = getMethod(r3);
        if (r6 == null) goto L5;
        return (T) r6.invoke(r4, r5);
    L10:
        e = move-exception;
        if (this.enableLogging == false) goto L14;
        DeviceLog.debug("ERROR: Could not invoke method %s : %s", new Object[]{r3, e.getLocalizedMessage()});
    L14:
        return null;
    L5:
        if (this.enableLogging == false) goto L7;
        DeviceLog.debug("ERROR: Could not find method %s", new Object[]{r3});
    L7:
        return null;
    }

    public void callVoidMethod(String r3, Object r4, Object... r5) {
        Method r6 = getMethod(r3);
        if (r6 != null) goto L11;
        DeviceLog.debug("ERROR: Could not find method %s", new Object[]{r3});
        return;
    L11:
        r6.invoke(r4, r5);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        DeviceLog.debug("ERROR: Could not invoke method %s : %s", new Object[]{r3, e.getLocalizedMessage()});
    }

    public Class<?> classForName() {
        return Class.forName(this._className);
    L4:
        e = move-exception;
        if (this.enableLogging == false) goto L12;
        DeviceLog.debug("ERROR: Could not find Class %s %s", new Object[]{this._className, e.getLocalizedMessage()});
        return null;
    L12:
        return null;
    }

    public boolean exists() {
        if (classForName() != null) goto L9;
        if (this.enableLogging == false) goto L7;
        DeviceLog.debug("ERROR: Could not find class %s", new Object[]{this._className});
    L7:
        return false;
    L9:
        if (this._methodMapBuilt == true) goto L12;
        buildMethodMap();
    L12:
        if (this._methodMap.size() != getFunctionMap().size()) goto L15;
        return true;
    L15:
        return false;
    }

    protected abstract String getClassName();

    public Map<String, Class<?>[]> getFunctionMap() {
        return this._functionAndParameters;
    }

    protected GenericBridge(Map<String, Class<?>[]> r3, boolean r4) {
        this._methodMapBuilt = false;
        this.enableLogging = r4;
        this._className = getClassName();
        this._functionAndParameters = r3;
        this._methodMap = new HashMap();
        buildMethodMap();
    }
}
