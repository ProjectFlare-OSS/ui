package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pp1 extends xp1 implements Iterable {
    public final ArrayList a;

    public pp1() {
        this.a = new ArrayList();
    }

    @Override // defpackage.xp1
    public final xp1 a() {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return new pp1();
        }
        pp1 pp1Var = new pp1(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pp1Var.t(((xp1) obj).a());
        }
        return pp1Var;
    }

    @Override // defpackage.xp1
    public final boolean b() {
        return v().b();
    }

    @Override // defpackage.xp1
    public final double c() {
        return v().c();
    }

    @Override // defpackage.xp1
    public final float d() {
        return v().d();
    }

    @Override // defpackage.xp1
    public final int e() {
        return v().e();
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof pp1) && ((pp1) obj).a.equals(this.a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.a.iterator();
    }

    @Override // defpackage.xp1
    public final long q() {
        return v().q();
    }

    @Override // defpackage.xp1
    public final Number r() {
        return v().r();
    }

    @Override // defpackage.xp1
    public final String s() {
        return v().s();
    }

    public final int size() {
        return this.a.size();
    }

    public final void t(xp1 xp1Var) {
        if (xp1Var == null) {
            xp1Var = eq1.a;
        }
        this.a.add(xp1Var);
    }

    public final void u(String str) {
        this.a.add(str == null ? eq1.a : new iq1(str));
    }

    public final xp1 v() {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        if (size == 1) {
            return (xp1) arrayList.get(0);
        }
        xw.p(pk4.k(size, "Array must have size 1, but has size "));
        return null;
    }

    public pp1(int i) {
        this.a = new ArrayList(i);
    }
}
