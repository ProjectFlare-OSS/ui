package ads_mobile_sdk;

import android.content.Context;
import defpackage.io4;
import defpackage.jn4;
import defpackage.jw4;
import defpackage.mk5;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f03 implements jw4 {
    public final defpackage.kf0 a;
    public final e2 b;
    public final io4 c;
    public final jn4 d;
    public final AtomicBoolean e;

    public f03(defpackage.kf0 kf0Var, e2 e2Var, io4 io4Var, jn4 jn4Var) {
        kf0Var.getClass();
        e2Var.getClass();
        io4Var.getClass();
        jn4Var.getClass();
        this.a = kf0Var;
        this.b = e2Var;
        this.c = io4Var;
        this.d = jn4Var;
        this.e = new AtomicBoolean(false);
    }

    @Override // defpackage.jw4
    public final void a(Context context, boolean z, boolean z2) {
        context.getClass();
        if (this.e.getAndSet(true)) {
            fp0.a("This ad has already been shown.", (Throwable) null);
            r33.a(this.a, new c03(this, null));
            r33.a("The ad has already been shown", null, 6);
            return;
        }
        try {
            this.d.a();
            defpackage.kf0 kf0Var = this.a;
            e03 e03Var = new e03(this, null);
            kf0Var.getClass();
            mk5.T(kf0Var, defpackage.zv0.a, new q33(e03Var, null), 2);
        } catch (Exception e) {
            r33.a("Mediation Fullscreen Ad failed to show.", e, 4);
            r33.a(this.a, new d03(this, null));
        }
    }
}
