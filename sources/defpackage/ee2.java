package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ee2 {
    public final zq3 a = rd.b(fe2.k);
    public final zq3 b;
    public final k13 c;
    public final ql d;
    public final ql e;
    public di2 f;
    public int g;
    public de2 h;
    public final LinkedHashSet i;
    public final LinkedHashSet j;
    public final LinkedHashSet k;
    public boolean l;
    public boolean m;
    public boolean n;

    public ee2() {
        zq3 zq3VarB = rd.b(new be2());
        this.b = zq3VarB;
        this.c = new k13(zq3VarB);
        this.d = new ql();
        this.e = new ql();
        this.i = new LinkedHashSet();
        this.j = new LinkedHashSet();
        this.k = new LinkedHashSet();
    }

    public final void a(o14 o14Var, de2 de2Var, int i) {
        o14Var.getClass();
        if (de2Var.a == null) {
            (i != 0 ? i != 1 ? this.i : this.j : this.k).add(de2Var);
            de2Var.a = o14Var;
            ((be2) this.c.a.getValue()).getClass();
            de2Var.b(i != 0 ? i != 1 ? this.n : this.l : this.m);
            return;
        }
        StringBuilder sb = new StringBuilder("Input '");
        sb.append(de2Var);
        o14 o14Var2 = de2Var.a;
        sb.append("' is already added to dispatcher ");
        sb.append(o14Var2);
        sb.append('.');
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public final void b() {
        boolean z;
        boolean z2;
        be2 be2Var;
        ql<di2> qlVar = this.d;
        if (qlVar == null || !qlVar.isEmpty()) {
            Iterator it = qlVar.iterator();
            while (it.hasNext()) {
                if (((di2) it.next()).d) {
                    z = true;
                    break;
                }
            }
            z = false;
        } else {
            z = false;
        }
        ql<di2> qlVar2 = this.e;
        if (qlVar2 == null || !qlVar2.isEmpty()) {
            Iterator it2 = qlVar2.iterator();
            while (it2.hasNext()) {
                if (((di2) it2.next()).d) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
        } else {
            z2 = false;
        }
        boolean z3 = z || z2;
        boolean z4 = this.m != z;
        boolean z5 = this.l != z2;
        boolean z6 = this.n != z3;
        LinkedHashSet linkedHashSet = this.k;
        if (z4) {
            Iterator it3 = linkedHashSet.iterator();
            while (it3.hasNext()) {
                ((de2) it3.next()).b(z);
            }
        }
        LinkedHashSet linkedHashSet2 = this.j;
        if (z5) {
            Iterator it4 = linkedHashSet2.iterator();
            while (it4.hasNext()) {
                ((de2) it4.next()).b(z2);
            }
        }
        LinkedHashSet linkedHashSet3 = this.i;
        if (z6) {
            Iterator it5 = linkedHashSet3.iterator();
            while (it5.hasNext()) {
                ((de2) it5.next()).b(z3);
            }
        }
        this.m = z;
        this.l = z2;
        this.n = z3;
        di2 di2VarC = this.f;
        if (di2VarC == null) {
            di2VarC = c(0);
        }
        di2 di2VarC2 = this.f;
        if (di2VarC2 == null) {
            di2VarC2 = c(0);
        }
        if (um1.d(di2VarC2, di2VarC)) {
            if (di2VarC2 == null) {
                be2Var = new be2();
            } else {
                ArrayList arrayList = new ArrayList();
                for (di2 di2Var : qlVar) {
                    if (di2Var.d) {
                        di2Var.b.getClass();
                    }
                }
                for (di2 di2Var2 : qlVar2) {
                    if (di2Var2.d) {
                        di2Var2.b.getClass();
                    }
                }
                ce2 ce2Var = di2VarC2.a;
                cw0 cw0Var = di2VarC2.c;
                ce2Var.getClass();
                cw0Var.getClass();
                mx1 mx1VarI = ei4.i();
                q50.G(arrayList, mx1VarI);
                mx1VarI.add(ce2Var);
                q50.G(cw0Var, mx1VarI);
                be2Var = new be2(arrayList.size(), ei4.f(mx1VarI));
            }
            zq3 zq3Var = this.b;
            if (um1.d((be2) zq3Var.getValue(), be2Var)) {
                return;
            }
            zq3Var.j(null, be2Var);
            Iterator it6 = linkedHashSet.iterator();
            while (it6.hasNext()) {
                ((de2) it6.next()).getClass();
            }
            Iterator it7 = linkedHashSet2.iterator();
            while (it7.hasNext()) {
                ((de2) it7.next()).getClass();
            }
            Iterator it8 = linkedHashSet3.iterator();
            while (it8.hasNext()) {
                ((de2) it8.next()).getClass();
            }
        }
    }

    public final di2 c(int i) {
        Object next;
        Object next2;
        ql qlVar = this.e;
        ql qlVar2 = this.d;
        Object obj = null;
        if (i == -1) {
            Iterator it = qlVar2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((di2) next).d) {
                    break;
                }
            }
            di2 di2Var = (di2) next;
            if (di2Var != null) {
                return di2Var;
            }
            Iterator it2 = qlVar.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next3 = it2.next();
                if (((di2) next3).d) {
                    obj = next3;
                    break;
                }
            }
            return (di2) obj;
        }
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException(("Unsupported direction: '" + i + "'.").toString());
            }
            Iterator it3 = qlVar2.iterator();
            while (it3.hasNext()) {
                ((di2) it3.next()).getClass();
            }
            Iterator it4 = qlVar.iterator();
            while (it4.hasNext()) {
                ((di2) it4.next()).getClass();
            }
            return null;
        }
        Iterator it5 = qlVar2.iterator();
        while (true) {
            if (!it5.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it5.next();
            if (((di2) next2).d) {
                break;
            }
        }
        di2 di2Var2 = (di2) next2;
        if (di2Var2 != null) {
            return di2Var2;
        }
        Iterator it6 = qlVar.iterator();
        while (true) {
            if (!it6.hasNext()) {
                break;
            }
            Object next4 = it6.next();
            if (((di2) next4).d) {
                obj = next4;
                break;
            }
        }
        return (di2) obj;
    }
}
