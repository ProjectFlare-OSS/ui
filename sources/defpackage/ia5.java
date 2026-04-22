package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ia5 extends gd5 {
    private static final ia5 zzb;
    private pd5 zzd = xg5.e;

    static {
        ia5 ia5Var = new ia5();
        zzb = ia5Var;
        gd5.f(ia5.class, ia5Var);
    }

    public static ga5 o() {
        return (ga5) zzb.k();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void p(ia5 ia5Var, ArrayList arrayList) {
        pd5 pd5Var = ia5Var.zzd;
        if (!((db5) pd5Var).a) {
            int size = pd5Var.size();
            ia5Var.zzd = pd5Var.i(size + size);
        }
        List list = ia5Var.zzd;
        Charset charset = wd5.a;
        int size2 = arrayList.size();
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(list.size() + size2);
        } else if (list instanceof xg5) {
            xg5 xg5Var = (xg5) list;
            int i = xg5Var.c + size2;
            int length = xg5Var.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = pk4.g(length, 3, 2, 1, 10);
                    }
                    xg5Var.b = Arrays.copyOf(xg5Var.b, length);
                } else {
                    xg5Var.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size3 = list.size();
        int size4 = arrayList.size();
        for (int i2 = 0; i2 < size4; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String strL = pk4.l(list.size() - size3, "Element at index ", " is null.");
                int size5 = list.size();
                while (true) {
                    size5--;
                    if (size5 < size3) {
                        ki4.q(strL);
                        return;
                    }
                    list.remove(size5);
                }
            } else {
                list.add(obj);
            }
        }
    }

    @Override // defpackage.gd5
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new ah5(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", da5.class});
        }
        if (i2 == 3) {
            return new ia5();
        }
        if (i2 == 4) {
            return new ga5(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
