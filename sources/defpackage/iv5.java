package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class iv5 implements Cloneable {
    public final lv5 a;
    public lv5 b;

    public iv5(lv5 lv5Var) {
        this.a = lv5Var;
        if (lv5Var.e()) {
            xw.l("Default instance must be immutable.");
            throw null;
        }
        this.b = (lv5) lv5Var.f(4);
    }

    public final lv5 a() {
        boolean zE = this.b.e();
        lv5 lv5Var = this.b;
        if (zE) {
            lv5Var.getClass();
            ax5.c.a(lv5Var.getClass()).a(lv5Var);
            lv5Var.j();
            lv5Var = this.b;
        }
        lv5Var.getClass();
        boolean zD = true;
        byte bByteValue = ((Byte) lv5Var.f(1)).byteValue();
        if (bByteValue != 1) {
            if (bByteValue == 0) {
                zD = false;
            } else {
                zD = ax5.c.a(lv5Var.getClass()).d(lv5Var);
                lv5Var.f(2);
            }
        }
        if (zD) {
            return lv5Var;
        }
        throw new x70("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final void c() {
        if (this.b.e()) {
            return;
        }
        lv5 lv5Var = (lv5) this.a.f(4);
        ax5.c.a(lv5Var.getClass()).b(lv5Var, this.b);
        this.b = lv5Var;
    }

    public final Object clone() {
        iv5 iv5Var = (iv5) this.a.f(5);
        boolean zE = this.b.e();
        lv5 lv5Var = this.b;
        if (zE) {
            lv5Var.getClass();
            ax5.c.a(lv5Var.getClass()).a(lv5Var);
            lv5Var.j();
            lv5Var = this.b;
        }
        iv5Var.b = lv5Var;
        return iv5Var;
    }
}
