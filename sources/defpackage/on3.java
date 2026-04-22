package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class on3 implements x90, Iterable, zq1 {
    public int b;
    public int d;
    public int e;
    public boolean g;
    public int h;
    public HashMap j;
    public sb2 k;
    public int[] a = new int[0];
    public Object[] c = new Object[0];
    public final Object f = new Object();
    public ArrayList i = new ArrayList();

    public final int a(pb pbVar) {
        if (this.g) {
            s90.a("Use active SlotWriter to determine anchor location instead");
        }
        if (!pbVar.a()) {
            su2.a("Anchor refers to a group that was removed");
        }
        return pbVar.a;
    }

    public final void b() {
        this.j = new HashMap();
    }

    public final nn3 c() {
        if (this.g) {
            xw.p("Cannot read while a writer is pending");
            return null;
        }
        this.e++;
        return new nn3(this);
    }

    public final rn3 d() {
        if (this.g) {
            s90.a("Cannot start a writer when another writer is pending");
        }
        if (this.e > 0) {
            s90.a("Cannot start a writer when a reader is pending");
        }
        this.g = true;
        this.h++;
        return new rn3(this);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new zc1(this, 0, this.b);
    }

    public final boolean k(pb pbVar) {
        int iD;
        return pbVar.a() && (iD = qn3.d(this.i, pbVar.a, this.b)) >= 0 && um1.d(this.i.get(iD), pbVar);
    }

    public final ad1 o(int i) {
        int i2;
        ArrayList arrayList;
        int iD;
        HashMap map = this.j;
        if (map != null) {
            if (this.g) {
                s90.a("use active SlotWriter to crate an anchor for location instead");
            }
            pb pbVar = (i < 0 || i >= (i2 = this.b) || (iD = qn3.d((arrayList = this.i), i, i2)) < 0) ? null : (pb) arrayList.get(iD);
            if (pbVar != null) {
                return (ad1) map.get(pbVar);
            }
        }
        return null;
    }
}
