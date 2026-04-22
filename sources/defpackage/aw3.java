package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class aw3 implements ku1, Serializable {
    public o81 a;
    public volatile Object b;
    public final Object c;

    public aw3(o81 o81Var) {
        o81Var.getClass();
        this.a = o81Var;
        this.b = tx.F;
        this.c = this;
    }

    @Override // defpackage.ku1
    public final boolean a() {
        return this.b != tx.F;
    }

    @Override // defpackage.ku1
    public final Object getValue() {
        Object objInvoke;
        Object obj = this.b;
        tx txVar = tx.F;
        if (obj != txVar) {
            return obj;
        }
        synchronized (this.c) {
            objInvoke = this.b;
            if (objInvoke == txVar) {
                o81 o81Var = this.a;
                o81Var.getClass();
                objInvoke = o81Var.invoke();
                this.b = objInvoke;
                this.a = null;
            }
        }
        return objInvoke;
    }

    public final String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
