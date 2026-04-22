package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class d23 extends v90 {
    public static final zq3 y = rd.b(js2.d);
    public static final AtomicReference z = new AtomicReference(Boolean.FALSE);
    public final pf a;
    public final bk1 b;
    public final Object c;
    public ep1 d;
    public Throwable e;
    public final ArrayList f;
    public List g;
    public mc2 h;
    public final wc2 i;
    public final ArrayList j;
    public final ArrayList k;
    public final lc2 l;
    public final l92 m;
    public final lc2 n;
    public final lc2 o;
    public ArrayList p;
    public LinkedHashSet q;
    public rz r;
    public vm2 s;
    public boolean t;
    public final zq3 u;
    public final gp1 v;
    public final ye0 w;
    public final z51 x;

    public d23(ye0 ye0Var) {
        pf pfVar = new pf(new y13(this, 0));
        this.a = pfVar;
        this.b = new bk1(new y13(this, 1));
        this.c = new Object();
        this.f = new ArrayList();
        this.h = new mc2();
        this.i = new wc2(new ca0[16]);
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new lc2();
        this.m = new l92(3);
        this.n = new lc2();
        this.o = new lc2();
        this.u = rd.b(z13.c);
        new jo2(18);
        gp1 gp1Var = new gp1((ep1) ye0Var.get(tx.y));
        gp1Var.M(new h(20, this));
        this.v = gp1Var;
        this.w = ye0Var.plus(pfVar).plus(gp1Var);
        this.x = new z51(21);
    }

    public static final void B(ArrayList arrayList, d23 d23Var, ca0 ca0Var) {
        arrayList.clear();
        synchronized (d23Var.c) {
            Iterator it = d23Var.k.iterator();
            if (it.hasNext()) {
                ((pa2) it.next()).getClass();
                throw null;
            }
        }
    }

    public static void s(rc2 rc2Var) {
        try {
            if (rc2Var.w() instanceof ao3) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
        } finally {
            rc2Var.c();
        }
    }

    public final void A() {
        pz pzVarU;
        synchronized (this.c) {
            pzVarU = u();
            if (((z13) this.u.getValue()).compareTo(z13.b) <= 0) {
                Throwable th = this.e;
                CancellationException cancellationException = new CancellationException("Recomposer shutdown; frame clock awaiter will never resume");
                cancellationException.initCause(th);
                throw cancellationException;
            }
        }
        if (pzVarU != null) {
            ((rz) pzVarU).resumeWith(y44.a);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x013f, code lost:
    
        r3 = r11.size();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0144, code lost:
    
        if (r4 >= r3) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x014e, code lost:
    
        if (((defpackage.gm2) r11.get(r4)).b == null) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0150, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0153, code lost:
    
        r3 = new java.util.ArrayList(r11.size());
        r4 = r11.size();
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0161, code lost:
    
        if (r9 >= r4) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0163, code lost:
    
        r12 = (defpackage.gm2) r11.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x016b, code lost:
    
        if (r12.b != null) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x016d, code lost:
    
        r12 = (defpackage.pa2) r12.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0174, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0177, code lost:
    
        r4 = r18.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0179, code lost:
    
        monitor-enter(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x017a, code lost:
    
        defpackage.q50.G(r3, r18.k);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x017f, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0180, code lost:
    
        r3 = new java.util.ArrayList(r11.size());
        r4 = r11.size();
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x018e, code lost:
    
        if (r9 >= r4) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0190, code lost:
    
        r12 = r11.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0199, code lost:
    
        if (((defpackage.gm2) r12).b == null) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x019b, code lost:
    
        r3.add(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x019e, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01a1, code lost:
    
        r11 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List C(java.util.List r19, defpackage.mc2 r20) {
        /*
            Method dump skipped, instruction units count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d23.C(java.util.List, mc2):java.util.List");
    }

    public final ca0 D(ca0 ca0Var, mc2 mc2Var) {
        rc2 rc2VarC;
        if (!ca0Var.t.F) {
            int i = 3;
            if (ca0Var.u == 3) {
                return null;
            }
            LinkedHashSet linkedHashSet = this.q;
            if (linkedHashSet == null || !linkedHashSet.contains(ca0Var)) {
                h hVar = new h(19, ca0Var);
                i iVar = new i(4, ca0Var, mc2Var);
                zn3 zn3VarJ = fo3.j();
                rc2 rc2Var = zn3VarJ instanceof rc2 ? (rc2) zn3VarJ : null;
                if (rc2Var == null || (rc2VarC = rc2Var.C(hVar, iVar)) == null) {
                    xw.p("Cannot create a mutable snapshot of an read-only snapshot");
                } else {
                    try {
                        zn3 zn3VarJ2 = rc2VarC.j();
                        if (mc2Var != null) {
                            try {
                                if (mc2Var.h()) {
                                    z90 z90Var = new z90(i, mc2Var, ca0Var);
                                    q90 q90Var = ca0Var.t;
                                    if (q90Var.F) {
                                        s90.a("Preparing a composition while composing is not supported");
                                    }
                                    q90Var.F = true;
                                    try {
                                        z90Var.invoke();
                                        q90Var.F = false;
                                    } catch (Throwable th) {
                                        q90Var.F = false;
                                        throw th;
                                    }
                                }
                            } catch (Throwable th2) {
                                zn3.q(zn3VarJ2);
                                throw th2;
                            }
                        }
                        boolean zS = ca0Var.s();
                        zn3.q(zn3VarJ2);
                        if (zS) {
                            return ca0Var;
                        }
                    } finally {
                        s(rc2VarC);
                    }
                }
            }
        }
        return null;
    }

    public final void E(Throwable th, ca0 ca0Var) throws Throwable {
        int i = 7;
        if (!((Boolean) z.get()).booleanValue() || (th instanceof e90)) {
            synchronized (this.c) {
                Log.e("ComposeInternal", "Error was captured in composition.", th);
                vm2 vm2Var = this.s;
                if (vm2Var != null) {
                    throw ((Throwable) vm2Var.b);
                }
                this.s = new vm2(i, th);
            }
            throw th;
        }
        synchronized (this.c) {
            try {
                Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", th);
                this.j.clear();
                this.i.g();
                this.h = new mc2();
                this.k.clear();
                this.l.a();
                this.n.a();
                this.s = new vm2(i, th);
                if (ca0Var != null) {
                    G(ca0Var);
                }
                u();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean F() {
        boolean zW;
        synchronized (this.c) {
            if (this.h.g()) {
                return w();
            }
            List listZ = z();
            hd3 hd3Var = new hd3(this.h);
            this.h = new mc2();
            try {
                int size = listZ.size();
                for (int i = 0; i < size; i++) {
                    ((ca0) listZ.get(i)).t(hd3Var);
                    if (((z13) this.u.getValue()).compareTo(z13.b) <= 0) {
                        break;
                    }
                }
                synchronized (this.c) {
                    if (u() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    zW = w();
                }
                return zW;
            } catch (Throwable th) {
                synchronized (this.c) {
                    mc2 mc2Var = this.h;
                    mc2Var.getClass();
                    Iterator<E> it = hd3Var.iterator();
                    while (it.hasNext()) {
                        mc2Var.j(it.next());
                    }
                    throw th;
                }
            }
        }
    }

    public final void G(ca0 ca0Var) {
        ArrayList arrayList = this.p;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.p = arrayList;
        }
        if (!arrayList.contains(ca0Var)) {
            arrayList.add(ca0Var);
        }
        if (this.f.remove(ca0Var)) {
            this.g = null;
        }
    }

    public final Object H(dv3 dv3Var) throws Throwable {
        Object objP0 = mk5.p0(this.a, new a23(this, new c23(this, null), dk0.A(dv3Var.getContext()), null), dv3Var);
        y44 y44Var = y44.a;
        lf0 lf0Var = lf0.a;
        if (objP0 != lf0Var) {
            objP0 = y44Var;
        }
        return objP0 == lf0Var ? objP0 : y44Var;
    }

    @Override // defpackage.v90
    public final void a(ca0 ca0Var, e91 e91Var) throws Throwable {
        z13 z13Var;
        boolean zContains;
        rc2 rc2VarC;
        boolean z2 = ca0Var.t.F;
        synchronized (this.c) {
            z13 z13Var2 = (z13) this.u.getValue();
            z13Var = z13.b;
            zContains = z13Var2.compareTo(z13Var) > 0 ? true ^ z().contains(ca0Var) : true;
        }
        try {
            h hVar = new h(19, ca0Var);
            i iVar = new i(4, ca0Var, null);
            zn3 zn3VarJ = fo3.j();
            rc2 rc2Var = zn3VarJ instanceof rc2 ? (rc2) zn3VarJ : null;
            if (rc2Var == null || (rc2VarC = rc2Var.C(hVar, iVar)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                zn3 zn3VarJ2 = rc2VarC.j();
                try {
                    ca0Var.i(e91Var);
                    synchronized (this.c) {
                        if (((z13) this.u.getValue()).compareTo(z13Var) > 0 && !z().contains(ca0Var)) {
                            this.f.add(ca0Var);
                            this.g = null;
                        }
                    }
                    if (!z2) {
                        fo3.j().m();
                    }
                    try {
                        synchronized (this.c) {
                            ArrayList arrayList = this.k;
                            if (arrayList.size() > 0) {
                                ((pa2) arrayList.get(0)).getClass();
                                throw null;
                            }
                        }
                        try {
                            ca0Var.d();
                            ca0Var.f();
                            if (z2) {
                                return;
                            }
                            fo3.j().m();
                        } catch (Throwable th) {
                            E(th, null);
                        }
                    } catch (Throwable th2) {
                        E(th2, ca0Var);
                    }
                } finally {
                    zn3.q(zn3VarJ2);
                }
            } finally {
                s(rc2VarC);
            }
        } catch (Throwable th3) {
            if (zContains) {
                synchronized (this.c) {
                }
            }
            E(th3, ca0Var);
        }
    }

    @Override // defpackage.v90
    public final boolean c() {
        return ((Boolean) z.get()).booleanValue();
    }

    @Override // defpackage.v90
    public final boolean d() {
        return false;
    }

    @Override // defpackage.v90
    public final boolean e() {
        return false;
    }

    @Override // defpackage.v90
    public final long f() {
        return 1000L;
    }

    @Override // defpackage.v90
    public final u90 g() {
        return null;
    }

    @Override // defpackage.v90
    public final ye0 h() {
        return this.w;
    }

    @Override // defpackage.v90
    public final boolean i() {
        return false;
    }

    @Override // defpackage.v90
    public final void j(ca0 ca0Var) {
        pz pzVarU;
        synchronized (this.c) {
            if (this.i.h(ca0Var)) {
                pzVarU = null;
            } else {
                this.i.b(ca0Var);
                pzVarU = u();
            }
        }
        if (pzVarU != null) {
            ((rz) pzVarU).resumeWith(y44.a);
        }
    }

    @Override // defpackage.v90
    public final oa2 k(pa2 pa2Var) {
        oa2 oa2Var;
        synchronized (this.c) {
            oa2Var = (oa2) this.n.j(pa2Var);
        }
        return oa2Var;
    }

    @Override // defpackage.v90
    public final void l(Set set) {
    }

    @Override // defpackage.v90
    public final void n(ca0 ca0Var) {
        synchronized (this.c) {
            try {
                LinkedHashSet linkedHashSet = this.q;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.q = linkedHashSet;
                }
                linkedHashSet.add(ca0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.v90
    public final sz o(q qVar) {
        bk1 bk1Var = this.b;
        jg jgVar = (jg) bk1Var.c;
        of2 of2Var = new of2();
        of2Var.a = qVar;
        return jgVar.b(of2Var, (z90) bk1Var.d);
    }

    @Override // defpackage.v90
    public final void r(ca0 ca0Var) {
        synchronized (this.c) {
            if (this.f.remove(ca0Var)) {
                this.g = null;
            }
            this.i.k(ca0Var);
            this.j.remove(ca0Var);
        }
    }

    public final void t() {
        synchronized (this.c) {
            if (((z13) this.u.getValue()).compareTo(z13.e) >= 0) {
                zq3 zq3Var = this.u;
                z13 z13Var = z13.b;
                zq3Var.getClass();
                zq3Var.j(null, z13Var);
            }
        }
        this.v.c(null);
    }

    public final pz u() {
        zq3 zq3Var = this.u;
        int iCompareTo = ((z13) zq3Var.getValue()).compareTo(z13.b);
        ArrayList arrayList = this.k;
        ArrayList arrayList2 = this.j;
        wc2 wc2Var = this.i;
        if (iCompareTo > 0) {
            vm2 vm2Var = this.s;
            z13 z13Var = z13.f;
            z13 z13Var2 = z13.c;
            if (vm2Var == null) {
                if (this.d == null) {
                    this.h = new mc2();
                    wc2Var.g();
                    if (v() || x()) {
                        z13Var2 = z13.d;
                    }
                } else {
                    z13Var2 = (wc2Var.c == 0 && !this.h.h() && arrayList2.isEmpty() && arrayList.isEmpty() && !v() && !x() && this.l.e == 0) ? z13.e : z13Var;
                }
            }
            zq3Var.j(null, z13Var2);
            if (z13Var2 != z13Var) {
                return null;
            }
            rz rzVar = this.r;
            this.r = null;
            return rzVar;
        }
        List listZ = z();
        int size = listZ.size();
        for (int i = 0; i < size; i++) {
        }
        this.f.clear();
        this.g = cw0.a;
        this.h = new mc2();
        wc2Var.g();
        arrayList2.clear();
        arrayList.clear();
        this.p = null;
        rz rzVar2 = this.r;
        if (rzVar2 != null) {
            rzVar2.o(null);
        }
        this.r = null;
        this.s = null;
        return null;
    }

    public final boolean v() {
        return !this.t && (((qm) ((jg) this.a.c).d).get() & 134217727) > 0;
    }

    public final boolean w() {
        return this.i.c != 0 || v() || x() || this.l.e != 0;
    }

    public final boolean x() {
        return !this.t && (((qm) ((jg) this.b.c).d).get() & 134217727) > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean y() {
        /*
            r2 = this;
            java.lang.Object r0 = r2.c
            monitor-enter(r0)
            mc2 r1 = r2.h     // Catch: java.lang.Throwable -> L21
            boolean r1 = r1.h()     // Catch: java.lang.Throwable -> L21
            if (r1 != 0) goto L23
            wc2 r1 = r2.i     // Catch: java.lang.Throwable -> L21
            int r1 = r1.c     // Catch: java.lang.Throwable -> L21
            if (r1 == 0) goto L12
            goto L23
        L12:
            boolean r1 = r2.v()     // Catch: java.lang.Throwable -> L21
            if (r1 != 0) goto L23
            boolean r2 = r2.x()     // Catch: java.lang.Throwable -> L21
            if (r2 == 0) goto L1f
            goto L23
        L1f:
            r2 = 0
            goto L24
        L21:
            r2 = move-exception
            goto L26
        L23:
            r2 = 1
        L24:
            monitor-exit(r0)
            return r2
        L26:
            monitor-exit(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d23.y():boolean");
    }

    public final List z() {
        List list = this.g;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = this.f;
        List arrayList2 = arrayList.isEmpty() ? cw0.a : new ArrayList(arrayList);
        this.g = arrayList2;
        return arrayList2;
    }
}
