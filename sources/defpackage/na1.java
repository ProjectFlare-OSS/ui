package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class na1 implements Iterator, zq1 {
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public final Object d;

    public na1(pc2 pc2Var) {
        this.a = 1;
        this.d = pc2Var;
        this.b = -1;
        this.c = um1.r(new oc2(pc2Var, this, null));
    }

    public void b() {
        Object objInvoke;
        int i = this.b;
        i01 i01Var = (i01) this.d;
        if (i == -2) {
            objInvoke = ((o81) i01Var.c).invoke();
        } else {
            q81 q81Var = i01Var.b;
            Object obj = this.c;
            obj.getClass();
            objInvoke = q81Var.invoke(obj);
        }
        this.c = objInvoke;
        this.b = objInvoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
            case 0:
                if (this.b < 0) {
                    b();
                }
                return this.b == 1;
            case 1:
                return ((ig3) this.c).hasNext();
            default:
                return this.b < ((Map) this.d).size();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = null;
        switch (this.a) {
            case 0:
                if (this.b < 0) {
                    b();
                }
                if (this.b == 0) {
                    tk3.h();
                    return null;
                }
                Object obj2 = this.c;
                obj2.getClass();
                this.b = -1;
                return obj2;
            case 1:
                return ((ig3) this.c).next();
            default:
                if (hasNext()) {
                    obj = this.c;
                    this.b++;
                    Object obj3 = ((Map) this.d).get(obj);
                    if (obj3 == null) {
                        throw new ConcurrentModificationException("Hash code of an element (" + obj + ") has changed after it was added to the persistent set.");
                    }
                    this.c = ((kx1) obj3).b;
                } else {
                    tk3.h();
                }
                return obj;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                int i = this.b;
                if (i != -1) {
                    ((pc2) this.d).b.l(i);
                    this.b = -1;
                    return;
                }
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public na1(i01 i01Var) {
        this.a = 0;
        this.d = i01Var;
        this.b = -2;
    }

    public na1(Object obj, Map map) {
        this.a = 2;
        this.c = obj;
        this.d = map;
    }
}
