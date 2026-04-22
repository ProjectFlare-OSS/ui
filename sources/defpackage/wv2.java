package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wv2 extends la1 {
    private static final wv2 DEFAULT_INSTANCE;
    private static volatile iq2 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private km1 strings_ = ty2.d;

    static {
        wv2 wv2Var = new wv2();
        DEFAULT_INSTANCE = wv2Var;
        la1.j(wv2.class, wv2Var);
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
    public static void l(wv2 wv2Var, Iterable iterable) {
        km1 km1Var = wv2Var.strings_;
        if (!((g2) km1Var).a) {
            int size = km1Var.size();
            wv2Var.strings_ = ((ty2) km1Var).c(size == 0 ? 10 : size * 2);
        }
        List list = wv2Var.strings_;
        Charset charset = nm1.a;
        if (iterable instanceof ru1) {
            List listL = ((ru1) iterable).l();
            if (list != null) {
                ki4.p();
                return;
            }
            list.size();
            Iterator it = listL.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                if (next instanceof jy) {
                    throw null;
                }
                if (!(next instanceof byte[])) {
                    throw null;
                }
                byte[] bArr = (byte[]) next;
                jy.d(bArr, 0, bArr.length);
                throw null;
            }
            return;
        }
        if (iterable instanceof zw2) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
        }
        int size2 = list.size();
        for (Object obj : iterable) {
            if (obj == null) {
                String str = "Element at index " + (list.size() - size2) + " is null.";
                for (int size3 = list.size() - 1; size3 >= size2; size3--) {
                    list.remove(size3);
                }
                ki4.q(str);
                return;
            }
            list.add(obj);
        }
    }

    public static wv2 m() {
        return DEFAULT_INSTANCE;
    }

    public static vv2 o() {
        return (vv2) ((fa1) DEFAULT_INSTANCE.c(5));
    }

    @Override // defpackage.la1
    public final Object c(int i) {
        iq2 ia1Var;
        switch (nm4.q(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new f13(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new wv2();
            case 4:
                return new vv2(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                iq2 iq2Var = PARSER;
                if (iq2Var != null) {
                    return iq2Var;
                }
                synchronized (wv2.class) {
                    try {
                        ia1Var = PARSER;
                        if (ia1Var == null) {
                            ia1Var = new ia1();
                            PARSER = ia1Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return ia1Var;
            default:
                ki4.r();
                return null;
        }
    }

    public final km1 n() {
        return this.strings_;
    }
}
