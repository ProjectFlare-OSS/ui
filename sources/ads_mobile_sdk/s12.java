package ads_mobile_sdk;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class s12 extends defpackage.nt1 implements defpackage.o81 {
    public final /* synthetic */ t12 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s12(t12 t12Var) {
        super(0);
        this.a = t12Var;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        y12 y12Var;
        Context context = this.a.b;
        y12 y12Var2 = y12.h;
        synchronized (y12.class) {
            try {
                if (y12.h == null) {
                    y12.h = new y12(context);
                }
                y12Var = y12.h;
            } catch (Throwable th) {
                throw th;
            }
        }
        return y12Var;
    }
}
