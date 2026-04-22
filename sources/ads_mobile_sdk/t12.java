package ads_mobile_sdk;

import android.content.Context;
import defpackage.aw3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class t12 {
    public final cm0 a;
    public final Context b;
    public final defpackage.ku1 c;
    public final defpackage.ku1 d;
    public final defpackage.ku1 e;

    public t12(Context context, cm0 cm0Var) {
        cm0Var.getClass();
        context.getClass();
        this.a = cm0Var;
        this.b = context;
        this.c = new aw3(new r12(this));
        this.d = new aw3(new s12(this));
        this.e = new aw3(new q12(this));
    }

    public final void a() {
        try {
            Object value = this.c.getValue();
            value.getClass();
            w12 w12Var = (w12) value;
            synchronized (w12.class) {
                w12Var.f.a(w12Var.c);
                w12Var.f.a(w12Var.a);
            }
        } catch (Exception e) {
            r33.a("Exception while clearing PAIDV1", e, 4);
        }
    }

    public final void b() {
        try {
            Object value = this.d.getValue();
            value.getClass();
            y12 y12Var = (y12) value;
            synchronized (y12.class) {
                try {
                    gt0 gt0Var = y12Var.f;
                    if (gt0Var.b.contains(y12Var.a)) {
                        y12Var.f.a(y12Var.c);
                        y12Var.f.a(y12Var.a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e) {
            r33.a("Exception while clearing PAIDV2", e, 4);
        }
    }
}
