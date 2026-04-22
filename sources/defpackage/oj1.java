package defpackage;

import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oj1 extends qj1 {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ qj1 e;

    public oj1(qj1 qj1Var, int i, int i2) {
        this.e = qj1Var;
        this.c = i;
        this.d = i2;
    }

    @Override // defpackage.lj1
    public final Object[] c() {
        return this.e.c();
    }

    @Override // defpackage.lj1
    public final int d() {
        return this.e.e() + this.c + this.d;
    }

    @Override // defpackage.lj1
    public final int e() {
        return this.e.e() + this.c;
    }

    @Override // java.util.List
    public final Object get(int i) {
        mk5.p(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override // defpackage.qj1, defpackage.lj1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // defpackage.lj1
    public final boolean k() {
        return true;
    }

    @Override // defpackage.qj1, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // defpackage.qj1, java.util.List
    /* JADX INFO: renamed from: t */
    public final qj1 subList(int i, int i2) {
        mk5.s(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override // defpackage.qj1, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
