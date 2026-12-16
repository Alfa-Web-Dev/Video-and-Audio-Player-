package kotlin.jvm.internal;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kotlin.SinceKotlin;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.reflect.KCallable;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KParameter;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KVisibility;

/* JADX INFO: loaded from: classes7.dex */
public abstract class CallableReference implements KCallable, Serializable {

    @SinceKotlin
    public static final Object NO_RECEIVER = null;

    @SinceKotlin
    private final boolean isTopLevel;

    @SinceKotlin
    private final String name;

    @SinceKotlin
    private final Class owner;

    @SinceKotlin
    protected final Object receiver;
    private transient KCallable reflected;

    @SinceKotlin
    private final String signature;

    @SinceKotlin
    private static class NoReceiver implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final NoReceiver f86609a = null;

        static {
            f86609a = new NoReceiver();
        }

        private NoReceiver() {
        }

        static /* synthetic */ NoReceiver d() {
            return f86609a;
        }

        private Object readResolve() throws ObjectStreamException {
            return f86609a;
        }
    }

    static {
        NO_RECEIVER = NoReceiver.d();
    }

    public CallableReference() {
        this(NO_RECEIVER);
    }

    @Override // kotlin.reflect.KCallable
    public Object call(Object... r3) {
        return getReflected().call(r3);
    }

    @Override // kotlin.reflect.KCallable
    public Object callBy(Map r3) {
        return getReflected().callBy(r3);
    }

    @SinceKotlin
    public KCallable compute() {
        KCallable r3 = this.reflected;
        if (r3 != null) goto L6;
        KCallable r4 = computeReflected();
        this.reflected = r4;
        return r4;
    L6:
        return r3;
    }

    protected abstract KCallable computeReflected();

    @Override // kotlin.reflect.KAnnotatedElement
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    @SinceKotlin
    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // kotlin.reflect.KCallable
    public String getName() {
        return this.name;
    }

    public KDeclarationContainer getOwner() {
        Class r3 = this.owner;
        if (r3 != null) goto L7;
        return null;
    L7:
        if (this.isTopLevel == false) goto L11;
        return Reflection.c(r3);
    L11:
        return Reflection.b(r3);
    }

    @Override // kotlin.reflect.KCallable
    public List<KParameter> getParameters() {
        return getReflected().getParameters();
    }

    protected KCallable getReflected() {
        KCallable r3 = compute();
        if (r3 == this) goto L6;
        return r3;
    L6:
        throw new KotlinReflectionNotSupportedError();
    }

    @Override // kotlin.reflect.KCallable
    public KType getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // kotlin.reflect.KCallable
    @SinceKotlin
    public List<KTypeParameter> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // kotlin.reflect.KCallable
    @SinceKotlin
    public KVisibility getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // kotlin.reflect.KCallable
    @SinceKotlin
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // kotlin.reflect.KCallable
    @SinceKotlin
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // kotlin.reflect.KCallable
    @SinceKotlin
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // kotlin.reflect.KCallable
    @SinceKotlin
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    protected CallableReference(Object r7) {
        this(r7, null, null, null, false);
    }

    protected CallableReference(Object r3, Class r4, String r5, String r6, boolean r7) {
        this.receiver = r3;
        this.owner = r4;
        this.name = r5;
        this.signature = r6;
        this.isTopLevel = r7;
    }
}
