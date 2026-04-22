package ads_mobile_sdk;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r12 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ t12 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r12(t12 t12Var) {
        super(0);
        this.a = t12Var;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        w12 w12Var;
        Context context = this.a.b;
        w12 w12Var2 = w12.h;
        synchronized (w12.class) {
            try {
                if (w12.h == null) {
                    w12.h = new w12(context);
                }
                w12Var = w12.h;
            } catch (Throwable th) {
                throw th;
            }
        }
        return w12Var;
    }
}
