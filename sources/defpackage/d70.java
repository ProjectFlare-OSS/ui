package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d70 extends nt1 implements e91 {
    public static final d70 A;
    public static final d70 B;
    public static final d70 C;
    public static final d70 D;
    public static final d70 E;
    public static final d70 F;
    public static final d70 G;
    public static final d70 H;
    public static final d70 j;
    public static final d70 k;
    public static final d70 l;
    public static final d70 m;
    public static final d70 n;
    public static final d70 o;
    public static final d70 p;
    public static final d70 q;
    public static final d70 r;
    public static final d70 s;
    public static final d70 t;
    public static final d70 u;
    public static final d70 v;
    public static final d70 w;
    public static final d70 x;
    public static final d70 y;
    public static final d70 z;
    public final /* synthetic */ int i;

    static {
        int i = 2;
        j = new d70(i, 0);
        k = new d70(i, 1);
        l = new d70(i, 2);
        m = new d70(i, 3);
        n = new d70(i, 4);
        o = new d70(i, 5);
        p = new d70(i, 6);
        q = new d70(i, 7);
        r = new d70(i, 8);
        s = new d70(i, 9);
        t = new d70(i, 10);
        u = new d70(i, 11);
        v = new d70(i, 12);
        w = new d70(i, 13);
        x = new d70(i, 14);
        y = new d70(i, 15);
        z = new d70(i, 16);
        A = new d70(i, 17);
        B = new d70(i, 18);
        C = new d70(i, 19);
        D = new d70(i, 20);
        E = new d70(i, 21);
        F = new d70(i, 22);
        G = new d70(i, 23);
        H = new d70(i, 24);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d70(int i, int i2) {
        super(i);
        this.i = i2;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        String str;
        a91 a91Var;
        int i = this.i;
        y44 y44Var = y44.a;
        switch (i) {
            case 0:
                String str2 = (String) obj;
                v92 v92Var = (v92) obj2;
                if (str2.length() == 0) {
                    return v92Var.toString();
                }
                return str2 + ", " + v92Var;
            case 1:
                q90 q90Var = (q90) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (!q90Var.G(iIntValue & 1, (iIntValue & 3) != 2)) {
                    q90Var.J();
                }
                return y44Var;
            case 2:
                ((Number) obj2).intValue();
                ((i90) obj).getClass();
                return y44Var;
            case 3:
                u52 u52Var = (u52) obj2;
                du1 du1Var = (du1) ((i90) obj);
                if (!um1.d(du1Var.x, u52Var)) {
                    du1Var.x = u52Var;
                    du1Var.z();
                }
                return y44Var;
            case 4:
                ((du1) ((i90) obj)).U((x92) obj2);
                return y44Var;
            case 5:
                fa0 fa0Var = (fa0) obj2;
                du1 du1Var2 = (du1) ((i90) obj);
                du1Var2.B = fa0Var;
                eo eoVar = du1Var2.F;
                mr3 mr3Var = ga0.h;
                zr2 zr2Var = (zr2) fa0Var;
                zr2Var.getClass();
                du1Var2.R((un0) jg0.s(zr2Var, mr3Var));
                zr2 zr2Var2 = (zr2) fa0Var;
                ut1 ut1Var = (ut1) jg0.s(zr2Var2, ga0.n);
                if (du1Var2.z != ut1Var) {
                    du1Var2.z = ut1Var;
                    du1Var2.z();
                    du1 du1VarQ = du1Var2.q();
                    if (du1VarQ != null) {
                        du1VarQ.x();
                    }
                    du1Var2.y();
                    for (w92 w92Var = (w92) eoVar.g; w92Var != null; w92Var = w92Var.g) {
                    }
                }
                du1Var2.V((v94) jg0.s(zr2Var2, ga0.s));
                w92 w92Var2 = (w92) eoVar.g;
                if ((w92Var2.e & 32768) != 0) {
                    while (w92Var2 != null) {
                        if ((w92Var2.d & 32768) != 0) {
                            w92 w92VarG = w92Var2;
                            wc2 wc2Var = null;
                            while (w92VarG != null) {
                                if (w92VarG instanceof v41) {
                                    w92 w92Var3 = ((v41) w92VarG).b;
                                    if (w92Var3.o) {
                                        zf2.c(w92Var3);
                                    } else {
                                        w92Var3.k = true;
                                    }
                                } else if ((w92VarG.d & 32768) != 0 && (w92VarG instanceof hn0)) {
                                    int i2 = 0;
                                    for (w92 w92Var4 = null; w92Var4 != null; w92Var4 = w92Var4.g) {
                                        if ((w92Var4.d & 32768) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                w92VarG = w92Var4;
                                            } else {
                                                if (wc2Var == null) {
                                                    wc2Var = new wc2(new w92[16]);
                                                }
                                                if (w92VarG != null) {
                                                    wc2Var.b(w92VarG);
                                                    w92VarG = null;
                                                }
                                                wc2Var.b(w92Var4);
                                            }
                                        }
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                w92VarG = jg0.g(wc2Var);
                            }
                        }
                        if ((w92Var2.e & 32768) != 0) {
                            w92Var2 = w92Var2.g;
                        }
                    }
                }
                return y44Var;
            case 6:
                Collection collection = (List) obj;
                List list = (List) obj2;
                if (collection == null) {
                    collection = cw0.a;
                }
                return l50.X(collection, list);
            case 7:
                return (ee) obj;
            case 8:
                List list2 = (List) obj;
                List list3 = (List) obj2;
                if (list2 == null) {
                    return list3;
                }
                ArrayList arrayList = new ArrayList(list2);
                arrayList.addAll(list3);
                return arrayList;
            case 9:
                return (yd0) obj;
            case 10:
                return (ke) obj;
            case 11:
                return (y44) obj;
            case 12:
                return (y44) obj;
            case 13:
                return (y44) obj;
            case 14:
                throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
            case 15:
                i83 i83Var = (i83) obj;
                ((i83) obj2).getClass();
                return i83Var;
            case 16:
                return (k23) obj;
            case 17:
                return (String) obj;
            case 18:
                List list4 = (List) obj;
                List list5 = (List) obj2;
                if (list4 == null) {
                    return list5;
                }
                ArrayList arrayList2 = new ArrayList(list4);
                arrayList2.addAll(list5);
                return arrayList2;
            case 19:
                Float f = (Float) obj;
                ((Number) obj2).floatValue();
                return f;
            case 20:
                return (String) obj;
            case 21:
                Boolean bool = (Boolean) obj;
                ((Boolean) obj2).booleanValue();
                return bool;
            case 22:
                a3 a3Var = (a3) obj;
                a3 a3Var2 = (a3) obj2;
                if (a3Var == null || (str = a3Var.a) == null) {
                    str = a3Var2.a;
                }
                if (a3Var == null || (a91Var = a3Var.b) == null) {
                    a91Var = a3Var2.b;
                }
                return new a3(str, a91Var);
            case 23:
                return obj == null ? obj2 : obj;
            default:
                of3 of3Var = (of3) obj2;
                Object objValueOf = Float.valueOf(0.0f);
                kf3 kf3Var = ((of3) obj).d;
                vf3 vf3Var = sf3.s;
                Object objG = kf3Var.a.g(vf3Var);
                if (objG == null) {
                    objG = objValueOf;
                }
                float fFloatValue = ((Number) objG).floatValue();
                Object objG2 = of3Var.d.a.g(vf3Var);
                if (objG2 != null) {
                    objValueOf = objG2;
                }
                return Integer.valueOf(Float.compare(fFloatValue, ((Number) objValueOf).floatValue()));
        }
    }
}
