package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.xk4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jf0 implements cw4, xk4 {
    public static final Object c = new Object();
    public static final /* synthetic */ boolean d = true;
    public volatile cw4 a;
    public volatile Object b = c;

    public jf0(cw4 cw4Var) {
        if (!d && cw4Var == null) {
            throw new AssertionError();
        }
        this.a = cw4Var;
    }

    public static xk4 a(cw4 cw4Var) {
        if (cw4Var instanceof xk4) {
            return (xk4) cw4Var;
        }
        cw4Var.getClass();
        return new jf0(cw4Var);
    }

    @Override // defpackage.nv4
    public final Object get() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.b;
                if (obj == obj3) {
                    obj = this.a.get();
                    Object obj4 = this.b;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.b = obj;
                    this.a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
