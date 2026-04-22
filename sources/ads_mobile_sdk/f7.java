package ads_mobile_sdk;

import defpackage.lt4;
import defpackage.y44;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f7 implements lt4 {
    public final c7 a;
    public final defpackage.rr b;

    public f7(c7 c7Var, defpackage.rr rrVar) {
        c7Var.getClass();
        rrVar.getClass();
        this.a = c7Var;
        this.b = rrVar;
    }

    @Override // defpackage.lt4
    public final Object n(defpackage.ee0 ee0Var) {
        c7 c7Var = this.a;
        String strE = this.b.e();
        if (strE != null) {
            synchronized (c7Var.a) {
                try {
                    Integer num = (Integer) c7Var.b.get(strE);
                    if (num == null) {
                        num = 0;
                    }
                    c7Var.b.put(strE, Integer.valueOf(num.intValue() + 1));
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            c7Var.getClass();
        }
        return y44.a;
    }
}
