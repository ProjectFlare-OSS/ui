package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hf3 implements iz, kc4 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(hf3.class, Object.class, "state$volatile");
    public final ye0 a;
    public Object c;
    private volatile /* synthetic */ Object state$volatile = n95.c;
    public ArrayList b = new ArrayList(2);
    public int d = -1;
    public Object e = n95.f;

    public hf3(ye0 ye0Var) {
        this.a = ye0Var;
    }

    @Override // defpackage.kc4
    public final void a(cf3 cf3Var, int i) {
        this.c = cf3Var;
        this.d = i;
    }

    @Override // defpackage.iz
    public final void b(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == n95.d) {
                return;
            }
            n9 n9Var = n95.e;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, n9Var)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            ArrayList arrayList = this.b;
            if (arrayList == null) {
                return;
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                ((ff3) obj2).a();
            }
            this.e = n95.f;
            this.b = null;
            return;
        }
    }

    public final Object c(ge0 ge0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
        Object obj = atomicReferenceFieldUpdater.get(this);
        obj.getClass();
        ff3 ff3Var = (ff3) obj;
        Object obj2 = ff3Var.d;
        Object obj3 = this.e;
        ArrayList arrayList = this.b;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj4 = arrayList.get(i);
                i++;
                ff3 ff3Var2 = (ff3) obj4;
                if (ff3Var2 != ff3Var) {
                    ff3Var2.a();
                }
            }
            atomicReferenceFieldUpdater.set(this, n95.d);
            this.e = n95.f;
            this.b = null;
        }
        Object objInvoke = ff3Var.c.invoke(ff3Var.a, obj2, obj3);
        ee0 ee0Var = ff3Var.e;
        return obj2 == n95.g ? ((q81) ee0Var).invoke(ge0Var) : ((e91) ee0Var).invoke(objInvoke, ge0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.ge0 r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hf3.d(ge0):java.lang.Object");
    }

    public final ff3 e(Object obj) {
        ArrayList arrayList = this.b;
        Object obj2 = null;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            Object obj3 = arrayList.get(i);
            i++;
            if (((ff3) obj3).a == obj) {
                obj2 = obj3;
                break;
            }
        }
        ff3 ff3Var = (ff3) obj2;
        if (ff3Var != null) {
            return ff3Var;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    public final void f(ff3 ff3Var, boolean z) {
        Object obj = ff3Var.a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
        if (atomicReferenceFieldUpdater.get(this) instanceof ff3) {
            return;
        }
        if (!z) {
            ArrayList arrayList = this.b;
            arrayList.getClass();
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    if (((ff3) obj2).a == obj) {
                        ms1.o(obj, "Cannot use select clauses on the same object: ");
                        return;
                    }
                }
            }
        }
        ff3Var.b.invoke(obj, this, ff3Var.d);
        if (this.e != n95.f) {
            atomicReferenceFieldUpdater.set(this, ff3Var);
            return;
        }
        if (!z) {
            ArrayList arrayList2 = this.b;
            arrayList2.getClass();
            arrayList2.add(ff3Var);
        }
        ff3Var.g = this.c;
        ff3Var.h = this.d;
        this.c = null;
        this.d = -1;
    }

    public final int g(Object obj, Object obj2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof pz)) {
                if (um1.d(obj3, n95.d) || (obj3 instanceof ff3)) {
                    return 3;
                }
                if (um1.d(obj3, n95.e)) {
                    return 2;
                }
                if (um1.d(obj3, n95.c)) {
                    List listR = ei4.r(obj);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, listR)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj3) {
                            break;
                        }
                    }
                    return 1;
                }
                if (!(obj3 instanceof List)) {
                    zz0.r(obj3, "Unexpected state: ");
                    return 0;
                }
                ArrayList arrayListY = l50.Y((Collection) obj3, obj);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, arrayListY)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj3) {
                        break;
                    }
                }
                return 1;
            }
            ff3 ff3VarE = e(obj);
            if (ff3VarE != null) {
                f91 f91Var = ff3VarE.f;
                f91 f91Var2 = f91Var != null ? (f91) f91Var.invoke(this, ff3VarE.d, obj2) : null;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, ff3VarE)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj3) {
                        break;
                    }
                }
                pz pzVar = (pz) obj3;
                this.e = obj2;
                n9 n9VarG = pzVar.g(y44.a, f91Var2);
                if (n9VarG == null) {
                    this.e = n95.f;
                    return 2;
                }
                pzVar.m(n9VarG);
                return 0;
            }
            continue;
        }
    }
}
