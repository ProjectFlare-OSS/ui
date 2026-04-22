package ads_mobile_sdk;

import android.content.Context;
import android.os.Looper;
import defpackage.xw;
import defpackage.y25;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rz0 {
    public final defpackage.t6 a;

    public rz0(defpackage.t6 t6Var) {
        t6Var.getClass();
        this.a = t6Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.ArrayList a(ads_mobile_sdk.rz0 r5, ads_mobile_sdk.k8 r6) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.rz0.a(ads_mobile_sdk.rz0, ads_mobile_sdk.k8):java.util.ArrayList");
    }

    public final Object b(Context context, k8 k8Var, defpackage.ee0 ee0Var) {
        if (!defpackage.um1.d(Looper.getMainLooper(), Looper.myLooper())) {
            xw.p("Check failed.");
            return null;
        }
        defpackage.rz rzVar = new defpackage.rz(1, y25.t(ee0Var));
        rzVar.t();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        try {
            this.a.initialize(context, new qz0(atomicBoolean, rzVar), a(this, k8Var));
        } catch (Throwable th) {
            if (!atomicBoolean.getAndSet(true)) {
                rzVar.resumeWith(new jp0(th, h61.ADAPTER_INITIALIZATION_ERROR, "Exception caught initializing adapter: ".concat(th.getClass().getName())));
            }
        }
        return rzVar.s();
    }

    public Object a(Context context, k8 k8Var, defpackage.ee0 ee0Var) {
        return b(context, k8Var, ee0Var);
    }
}
