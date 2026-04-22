package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r45 {
    public final ArrayList a = new ArrayList();
    public final /* synthetic */ int b;

    public r45(int i) {
        this.b = i;
    }

    public static a45 c(k24 k24Var, List list) {
        r55 r55Var = r55.ADD;
        q74.i0("FN", 2, list);
        c45 c45VarU = ((ps3) k24Var.c).u(k24Var, (c45) list.get(0));
        c45 c45VarU2 = ((ps3) k24Var.c).u(k24Var, (c45) list.get(1));
        if (!(c45VarU2 instanceof a35)) {
            xw.l(s82.p("FN requires an ArrayValue of parameter names found ", c45VarU2.getClass().getCanonicalName()));
            return null;
        }
        List listR = ((a35) c45VarU2).r();
        List arrayList = new ArrayList();
        if (list.size() > 2) {
            arrayList = list.subList(2, list.size());
        }
        return new a45(c45VarU.h(), (ArrayList) listR, arrayList, k24Var);
    }

    public static boolean d(c45 c45Var, c45 c45Var2) {
        if (c45Var instanceof s35) {
            c45Var = new m45(c45Var.h());
        }
        if (c45Var2 instanceof s35) {
            c45Var2 = new m45(c45Var2.h());
        }
        if ((c45Var instanceof m45) && (c45Var2 instanceof m45)) {
            return ((m45) c45Var).a.compareTo(((m45) c45Var2).a) < 0;
        }
        double dDoubleValue = c45Var.p().doubleValue();
        double dDoubleValue2 = c45Var2.p().doubleValue();
        return (Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2) || (dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || ((dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || Double.compare(dDoubleValue, dDoubleValue2) >= 0)) ? false : true;
    }

    public static c45 e(j55 j55Var, c45 c45Var, c45 c45Var2) {
        if (c45Var instanceof Iterable) {
            return g(j55Var, ((Iterable) c45Var).iterator(), c45Var2);
        }
        xw.l("Non-iterable type in for...of loop.");
        return null;
    }

    public static boolean f(c45 c45Var, c45 c45Var2) {
        if (c45Var.getClass().equals(c45Var2.getClass())) {
            if ((c45Var instanceof o45) || (c45Var instanceof w35)) {
                return true;
            }
            return c45Var instanceof m35 ? (Double.isNaN(c45Var.p().doubleValue()) || Double.isNaN(c45Var2.p().doubleValue()) || c45Var.p().doubleValue() != c45Var2.p().doubleValue()) ? false : true : c45Var instanceof m45 ? c45Var.h().equals(c45Var2.h()) : c45Var instanceof e35 ? c45Var.a().equals(c45Var2.a()) : c45Var == c45Var2;
        }
        if (((c45Var instanceof o45) || (c45Var instanceof w35)) && ((c45Var2 instanceof o45) || (c45Var2 instanceof w35))) {
            return true;
        }
        boolean z = c45Var instanceof m35;
        if (z && (c45Var2 instanceof m45)) {
            return f(c45Var, new m35(c45Var2.p()));
        }
        boolean z2 = c45Var instanceof m45;
        if (z2 && (c45Var2 instanceof m35)) {
            return f(new m35(c45Var.p()), c45Var2);
        }
        if (c45Var instanceof e35) {
            return f(new m35(c45Var.p()), c45Var2);
        }
        if (c45Var2 instanceof e35) {
            return f(c45Var, new m35(c45Var2.p()));
        }
        if ((z2 || z) && (c45Var2 instanceof s35)) {
            return f(c45Var, new m45(c45Var2.h()));
        }
        if ((c45Var instanceof s35) && ((c45Var2 instanceof m45) || (c45Var2 instanceof m35))) {
            return f(new m45(c45Var.h()), c45Var2);
        }
        return false;
    }

    public static c45 g(j55 j55Var, Iterator it, c45 c45Var) {
        k24 k24VarM;
        if (it != null) {
            while (it.hasNext()) {
                c45 c45Var2 = (c45) it.next();
                switch (j55Var.a) {
                    case 0:
                        k24VarM = j55Var.b.m();
                        String str = j55Var.c;
                        k24VarM.p(str, c45Var2);
                        ((HashMap) k24VarM.e).put(str, Boolean.TRUE);
                        break;
                    case 1:
                        k24VarM = j55Var.b.m();
                        k24VarM.p(j55Var.c, c45Var2);
                        break;
                    default:
                        k24VarM = j55Var.b;
                        k24VarM.p(j55Var.c, c45Var2);
                        break;
                }
                c45 c45VarK = k24VarM.k((a35) c45Var);
                if (c45VarK instanceof i35) {
                    i35 i35Var = (i35) c45VarK;
                    String str2 = i35Var.b;
                    if ("break".equals(str2)) {
                        return c45.po;
                    }
                    if ("return".equals(str2)) {
                        return i35Var;
                    }
                }
            }
        }
        return c45.po;
    }

    public static boolean h(c45 c45Var, c45 c45Var2) {
        if (c45Var instanceof s35) {
            c45Var = new m45(c45Var.h());
        }
        if (c45Var2 instanceof s35) {
            c45Var2 = new m45(c45Var2.h());
        }
        return (((c45Var instanceof m45) && (c45Var2 instanceof m45)) || !(Double.isNaN(c45Var.p().doubleValue()) || Double.isNaN(c45Var2.p().doubleValue()))) && !d(c45Var2, c45Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0bb4  */
    /* JADX WARN: Removed duplicated region for block: B:562:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v315 */
    /* JADX WARN: Type inference failed for: r10v320 */
    /* JADX WARN: Type inference failed for: r10v339, types: [a35] */
    /* JADX WARN: Type inference failed for: r10v346, types: [v35] */
    /* JADX WARN: Type inference failed for: r10v382 */
    /* JADX WARN: Type inference failed for: r10v383 */
    /* JADX WARN: Type inference failed for: r12v0, types: [k24] */
    /* JADX WARN: Type inference failed for: r7v54, types: [c45] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.c45 a(java.lang.String r11, defpackage.k24 r12, java.util.ArrayList r13) {
        /*
            Method dump skipped, instruction units count: 3814
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r45.a(java.lang.String, k24, java.util.ArrayList):c45");
    }

    public final void b(String str) {
        if (!this.a.contains(q74.l0(str))) {
            throw new IllegalArgumentException("Command not supported");
        }
        throw new UnsupportedOperationException("Command not implemented: ".concat(String.valueOf(str)));
    }
}
