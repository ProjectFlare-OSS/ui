package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dk3 {
    public final s83 a;
    public final AtomicBoolean b;
    public final aw3 c;

    public dk3(s83 s83Var) {
        s83Var.getClass();
        this.a = s83Var;
        this.b = new AtomicBoolean(false);
        this.c = new aw3(new b7(13, this));
    }

    public final l81 a() {
        s83 s83Var = this.a;
        s83Var.a();
        if (this.b.compareAndSet(false, true)) {
            return (l81) this.c.getValue();
        }
        String strB = b();
        s83Var.getClass();
        s83Var.a();
        s83Var.b();
        return s83Var.j().y().d(strB);
    }

    public abstract String b();

    public final void c(l81 l81Var) {
        l81Var.getClass();
        if (l81Var == ((l81) this.c.getValue())) {
            this.b.set(false);
        }
    }
}
