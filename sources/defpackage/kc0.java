package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kc0 {
    public final ArrayList a = new ArrayList();
    public Object b;
    public final zc0 c;
    public yf4 d;

    public kc0(zc0 zc0Var) {
        this.c = zc0Var;
    }

    public abstract boolean a(og4 og4Var);

    public abstract boolean b(Object obj);

    public final void c(Iterable iterable) {
        this.a.clear();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            og4 og4Var = (og4) it.next();
            if (a(og4Var)) {
                this.a.add(og4Var.a);
            }
        }
        boolean zIsEmpty = this.a.isEmpty();
        zc0 zc0Var = this.c;
        if (zIsEmpty) {
            zc0Var.b(this);
        } else {
            synchronized (zc0Var.c) {
                try {
                    if (zc0Var.d.add(this)) {
                        if (zc0Var.d.size() == 1) {
                            zc0Var.e = zc0Var.a();
                            g02.e().b(zc0.f, String.format("%s: initial state = %s", zc0Var.getClass().getSimpleName(), zc0Var.e), new Throwable[0]);
                            zc0Var.d();
                        }
                        Object obj = zc0Var.e;
                        this.b = obj;
                        d(this.d, obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        d(this.d, this.b);
    }

    public final void d(yf4 yf4Var, Object obj) {
        if (this.a.isEmpty() || yf4Var == null) {
            return;
        }
        if (obj == null || b(obj)) {
            ArrayList arrayList = this.a;
            synchronized (yf4Var.c) {
                try {
                    xf4 xf4Var = yf4Var.a;
                    if (xf4Var != null) {
                        xf4Var.d(arrayList);
                    }
                } finally {
                }
            }
            return;
        }
        ArrayList arrayList2 = this.a;
        synchronized (yf4Var.c) {
            try {
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    String str = (String) obj2;
                    if (yf4Var.a(str)) {
                        g02.e().b(yf4.d, "Constraints met for " + str, new Throwable[0]);
                        arrayList3.add(str);
                    }
                }
                xf4 xf4Var2 = yf4Var.a;
                if (xf4Var2 != null) {
                    xf4Var2.f(arrayList3);
                }
            } finally {
            }
        }
    }
}
