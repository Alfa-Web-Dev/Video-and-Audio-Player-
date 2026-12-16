package kotlin.reflect.jvm.internal.impl.load.java.structure;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
public interface JavaClass extends JavaClassifier, JavaModifierListOwner, JavaTypeParameterListOwner {
    LightClassOriginKind A();

    Collection D();

    boolean E();

    boolean F();

    boolean I();

    boolean J();

    boolean M();

    FqName d();

    Collection getFields();

    Collection h();

    Collection l();

    JavaClass m();

    boolean o();

    Collection t();

    Collection u();

    Collection v();
}
