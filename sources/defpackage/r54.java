package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r54 implements ku1, Serializable {
    public o81 a;
    public Object b;

    @Override // defpackage.ku1
    public final boolean a() {
        return this.b != tx.F;
    }

    @Override // defpackage.ku1
    public final Object getValue() {
        if (this.b == tx.F) {
            o81 o81Var = this.a;
            o81Var.getClass();
            this.b = o81Var.invoke();
            this.a = null;
        }
        return this.b;
    }

    public final String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
