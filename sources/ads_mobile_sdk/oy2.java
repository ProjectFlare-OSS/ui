package ads_mobile_sdk;

import defpackage.q81;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oy2 {
    public final q81 a;
    public Object b;

    public oy2(q81 q81Var, Object obj) {
        this.a = q81Var;
        this.b = obj;
    }

    public final Object getValue(Object obj, defpackage.dr1 dr1Var) {
        Object obj2;
        obj.getClass();
        dr1Var.getClass();
        synchronized (this) {
            obj2 = this.b;
        }
        return obj2;
    }

    public final void setValue(Object obj, defpackage.dr1 dr1Var, Object obj2) {
        obj.getClass();
        dr1Var.getClass();
        synchronized (this) {
            this.b = obj2;
            q81 q81Var = this.a;
            if (q81Var != null) {
                q81Var.invoke(obj2);
            }
        }
    }

    public /* synthetic */ oy2(Object obj) {
        this(null, obj);
    }
}
