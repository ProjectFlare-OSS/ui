package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rd3 {
    public static final Class a;
    public static final d54 b;
    public static final d54 c;
    public static final d54 d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        b = b(false);
        c = b(true);
        d = new d54();
    }

    public static Object a(Object obj, int i, List list, Object obj2, d54 d54Var) {
        return obj2;
    }

    public static d54 b(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (d54) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void c(d54 d54Var, Object obj, Object obj2) {
        d54Var.getClass();
        ka1 ka1Var = (ka1) obj;
        a54 a54Var = ka1Var.c;
        a54 a54Var2 = ((ka1) obj2).c;
        a54 a54Var3 = a54.e;
        if (!a54Var3.equals(a54Var2)) {
            if (a54Var3.equals(a54Var)) {
                int i = a54Var.a + a54Var2.a;
                int[] iArrCopyOf = Arrays.copyOf(a54Var.b, i);
                System.arraycopy(a54Var2.b, 0, iArrCopyOf, a54Var.a, a54Var2.a);
                Object[] objArrCopyOf = Arrays.copyOf(a54Var.c, i);
                System.arraycopy(a54Var2.c, 0, objArrCopyOf, a54Var.a, a54Var2.a);
                a54Var = new a54(i, iArrCopyOf, objArrCopyOf, true);
            } else {
                a54Var.getClass();
                if (!a54Var2.equals(a54Var3)) {
                    if (!a54Var.d) {
                        ki4.r();
                        return;
                    }
                    int i2 = a54Var.a + a54Var2.a;
                    a54Var.a(i2);
                    System.arraycopy(a54Var2.b, 0, a54Var.b, a54Var.a, a54Var2.a);
                    System.arraycopy(a54Var2.c, 0, a54Var.c, a54Var.a, a54Var2.a);
                    a54Var.a = i2;
                }
            }
        }
        ka1Var.c = a54Var;
    }

    public static boolean d(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
