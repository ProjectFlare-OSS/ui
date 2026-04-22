package defpackage;

import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dw1 extends tv1 {
    public final boolean b;
    public cz0 c;
    public sv1 d;
    public final WeakReference e;
    public int f;
    public boolean g;
    public boolean h;
    public final ArrayList i;
    public final zq3 j;

    public dw1(bw1 bw1Var) {
        this.a = new rm();
        this.b = true;
        this.c = new cz0();
        sv1 sv1Var = sv1.b;
        this.d = sv1Var;
        this.i = new ArrayList();
        this.e = new WeakReference(bw1Var);
        this.j = rd.b(sv1Var);
    }

    @Override // defpackage.tv1
    public final void a(aw1 aw1Var) {
        yv1 km0Var;
        Object obj;
        bw1 bw1Var;
        aw1Var.getClass();
        d("addObserver");
        sv1 sv1Var = this.d;
        sv1 sv1Var2 = sv1.a;
        if (sv1Var != sv1Var2) {
            sv1Var2 = sv1.b;
        }
        cw1 cw1Var = new cw1();
        HashMap map = iw1.a;
        boolean z = aw1Var instanceof yv1;
        boolean z2 = aw1Var instanceof im0;
        int i = 2;
        if (z && z2) {
            km0Var = new km0((im0) aw1Var, (yv1) aw1Var);
        } else if (z2) {
            km0Var = new km0((im0) aw1Var, (yv1) null);
        } else if (z) {
            km0Var = (yv1) aw1Var;
        } else {
            Class<?> cls = aw1Var.getClass();
            if (iw1.b(cls) == 2) {
                Object obj2 = iw1.b.get(cls);
                obj2.getClass();
                List list = (List) obj2;
                if (list.size() == 1) {
                    iw1.a((Constructor) list.get(0), aw1Var);
                    throw null;
                }
                int size = list.size();
                z91[] z91VarArr = new z91[size];
                if (size > 0) {
                    iw1.a((Constructor) list.get(0), aw1Var);
                    throw null;
                }
                km0Var = new e23(i, z91VarArr);
            } else {
                km0Var = new km0(aw1Var);
            }
        }
        cw1Var.b = km0Var;
        cw1Var.a = sv1Var2;
        cz0 cz0Var = this.c;
        wb3 wb3VarA = cz0Var.a(aw1Var);
        if (wb3VarA != null) {
            obj = wb3VarA.b;
        } else {
            HashMap map2 = cz0Var.e;
            wb3 wb3Var = new wb3(aw1Var, cw1Var);
            cz0Var.d++;
            wb3 wb3Var2 = cz0Var.b;
            if (wb3Var2 == null) {
                cz0Var.a = wb3Var;
                cz0Var.b = wb3Var;
            } else {
                wb3Var2.c = wb3Var;
                wb3Var.d = wb3Var2;
                cz0Var.b = wb3Var;
            }
            map2.put(aw1Var, wb3Var);
            obj = null;
        }
        if (((cw1) obj) == null && (bw1Var = (bw1) this.e.get()) != null) {
            boolean z3 = this.f != 0 || this.g;
            sv1 sv1VarC = c(aw1Var);
            this.f++;
            while (cw1Var.a.compareTo(sv1VarC) < 0 && this.c.e.containsKey(aw1Var)) {
                sv1 sv1Var3 = cw1Var.a;
                ArrayList arrayList = this.i;
                arrayList.add(sv1Var3);
                pv1 pv1Var = rv1.Companion;
                sv1 sv1Var4 = cw1Var.a;
                pv1Var.getClass();
                sv1Var4.getClass();
                int iOrdinal = sv1Var4.ordinal();
                rv1 rv1Var = iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? null : rv1.ON_RESUME : rv1.ON_START : rv1.ON_CREATE;
                if (rv1Var == null) {
                    m23.q(cw1Var.a, "no event up from ");
                    return;
                } else {
                    cw1Var.a(bw1Var, rv1Var);
                    arrayList.remove(arrayList.size() - 1);
                    sv1VarC = c(aw1Var);
                }
            }
            if (!z3) {
                g();
            }
            this.f--;
        }
    }

    @Override // defpackage.tv1
    public final void b(aw1 aw1Var) {
        aw1Var.getClass();
        d("removeObserver");
        this.c.b(aw1Var);
    }

    public final sv1 c(aw1 aw1Var) {
        HashMap map = this.c.e;
        wb3 wb3Var = map.containsKey(aw1Var) ? ((wb3) map.get(aw1Var)).d : null;
        sv1 sv1Var = wb3Var != null ? ((cw1) wb3Var.b).a : null;
        ArrayList arrayList = this.i;
        sv1 sv1Var2 = arrayList.isEmpty() ? null : (sv1) arrayList.get(arrayList.size() - 1);
        sv1 sv1Var3 = this.d;
        sv1Var3.getClass();
        if (sv1Var == null || sv1Var.compareTo(sv1Var3) >= 0) {
            sv1Var = sv1Var3;
        }
        return (sv1Var2 == null || sv1Var2.compareTo(sv1Var) >= 0) ? sv1Var : sv1Var2;
    }

    public final void d(String str) {
        if (this.b && !nl.E().F()) {
            throw new IllegalStateException(s82.q("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(rv1 rv1Var) {
        rv1Var.getClass();
        d("handleLifecycleEvent");
        f(rv1Var.a());
    }

    public final void f(sv1 sv1Var) {
        if (this.d == sv1Var) {
            return;
        }
        bw1 bw1Var = (bw1) this.e.get();
        sv1 sv1Var2 = this.d;
        sv1Var2.getClass();
        sv1 sv1Var3 = sv1.b;
        sv1 sv1Var4 = sv1.a;
        if (sv1Var2 == sv1Var3 && sv1Var == sv1Var4) {
            throw new IllegalStateException(("State must be at least '" + sv1.c + "' to be moved to '" + sv1Var + "' in component " + bw1Var).toString());
        }
        if (sv1Var2 == sv1Var4 && sv1Var2 != sv1Var) {
            throw new IllegalStateException(("State is '" + sv1Var4 + "' and cannot be moved to `" + sv1Var + "` in component " + bw1Var).toString());
        }
        this.d = sv1Var;
        if (this.g || this.f != 0) {
            this.h = true;
            return;
        }
        this.g = true;
        g();
        this.g = false;
        if (this.d == sv1Var4) {
            this.c = new cz0();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        r11.h = false;
        r11.j.i(r11.d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0039, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g() {
        /*
            Method dump skipped, instruction units count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dw1.g():void");
    }
}
