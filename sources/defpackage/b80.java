package defpackage;

import java.util.Collections;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b80 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public int d;
    public int e;
    public t80 f;
    public final HashSet g;

    public b80(Class cls, Class[] clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = 0;
        this.e = 0;
        this.g = new HashSet();
        hashSet.add(kz2.a(cls));
        for (Class cls2 : clsArr) {
            vk5.e(cls2, "Null interface");
            this.b.add(kz2.a(cls2));
        }
    }

    public final void a(yn0 yn0Var) {
        if (this.b.contains(yn0Var.a)) {
            xw.l("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(yn0Var);
        }
    }

    public final c80 b() {
        if (this.f != null) {
            return new c80(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e, this.f, this.g);
        }
        xw.p("Missing required property: factory.");
        return null;
    }

    public final void c() {
        if (this.d == 0) {
            this.d = 2;
        } else {
            xw.p("Instantiation type has already been set.");
        }
    }

    public b80(kz2 kz2Var, kz2[] kz2VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = 0;
        this.e = 0;
        this.g = new HashSet();
        hashSet.add(kz2Var);
        for (kz2 kz2Var2 : kz2VarArr) {
            vk5.e(kz2Var2, "Null interface");
        }
        Collections.addAll(this.b, kz2VarArr);
    }
}
