package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tu5 implements dl5 {
    public final l95 a;
    public final /* synthetic */ AppMeasurementDynamiteService b;

    public tu5(AppMeasurementDynamiteService appMeasurementDynamiteService, l95 l95Var) {
        this.b = appMeasurementDynamiteService;
        this.a = l95Var;
    }

    @Override // defpackage.dl5
    public final void a(String str, String str2, Bundle bundle, long j) {
        try {
            this.a.c(str, str2, bundle, j);
        } catch (RemoteException e) {
            ji5 ji5Var = this.b.a;
            if (ji5Var != null) {
                if5 if5Var = ji5Var.f;
                ji5.l(if5Var);
                if5Var.j.c(e, "Event listener threw exception");
            }
        }
    }
}
