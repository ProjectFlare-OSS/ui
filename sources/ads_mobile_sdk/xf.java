package ads_mobile_sdk;

import android.os.SystemClock;
import defpackage.as4;
import defpackage.ey5;
import defpackage.gx3;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xf implements defpackage.ki2 {
    public final /* synthetic */ yf a;
    public final /* synthetic */ defpackage.pz b;

    public xf(yf yfVar, defpackage.rz rzVar) {
        this.a = yfVar;
        this.b = rzVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ki2
    public final void onComplete(gx3 gx3Var) {
        gx3Var.getClass();
        if (gx3Var.i()) {
            defpackage.yk ykVar = (defpackage.yk) gx3Var.g();
            int i = defpackage.es0.d;
            this.a.c.getClass();
            this.b.resumeWith(new op0(new ho(ykVar, as4.H(SystemClock.elapsedRealtime(), defpackage.gs0.MILLISECONDS))));
            return;
        }
        if (((ey5) gx3Var).d) {
            ((w23) this.a.b).a("AppSet Id task was cancelled", new CancellationException("AppSet Id task was cancelled"));
            this.b.resumeWith(new mp0("Gms Task for getting AppSetId was cancelled", h61.INTERNAL_ERROR));
            return;
        }
        Exception excF = gx3Var.f();
        if (excF == null) {
            excF = new Exception("AppSet Id task wasn't successful or cancelled, but had no exception.");
        }
        ((w23) this.a.b).a("Task failed while getting AppSet Id", excF);
        this.b.resumeWith(new jp0(excF, null, 0 == true ? 1 : 0, 6));
    }
}
