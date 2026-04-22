package defpackage;

import android.adservices.measurement.MeasurementManager;
import android.net.Uri;
import android.view.InputEvent;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y52 {
    public final MeasurementManager a;

    public y52(MeasurementManager measurementManager) {
        measurementManager.getClass();
        this.a = measurementManager;
    }

    public static Object b(y52 y52Var, qn0 qn0Var, ee0<? super y44> ee0Var) {
        new rz(1, y25.t(ee0Var)).t();
        MeasurementManager measurementManager = y52Var.a;
        throw null;
    }

    public static Object d(y52 y52Var, ee0<? super Integer> ee0Var) {
        rz rzVar = new rz(1, y25.t(ee0Var));
        rzVar.t();
        y52Var.a.getMeasurementApiStatus(new ml(1), new he0(rzVar));
        return rzVar.s();
    }

    public static Object g(y52 y52Var, dp3 dp3Var, ee0<? super y44> ee0Var) {
        Object objU = wx4.u(new fl(y52Var, null, 9), ee0Var);
        return objU == lf0.a ? objU : y44.a;
    }

    public static Object h(y52 y52Var, Uri uri, InputEvent inputEvent, ee0<? super y44> ee0Var) {
        rz rzVar = new rz(1, y25.t(ee0Var));
        rzVar.t();
        y52Var.a.registerSource(uri, inputEvent, new ml(1), new he0(rzVar));
        Object objS = rzVar.s();
        return objS == lf0.a ? objS : y44.a;
    }

    public static Object j(y52 y52Var, Uri uri, ee0<? super y44> ee0Var) {
        rz rzVar = new rz(1, y25.t(ee0Var));
        rzVar.t();
        y52Var.a.registerTrigger(uri, new ml(1), new he0(rzVar));
        Object objS = rzVar.s();
        return objS == lf0.a ? objS : y44.a;
    }

    public static Object l(y52 y52Var, wc4 wc4Var, ee0<? super y44> ee0Var) {
        new rz(1, y25.t(ee0Var)).t();
        MeasurementManager measurementManager = y52Var.a;
        throw null;
    }

    public static Object n(y52 y52Var, xc4 xc4Var, ee0<? super y44> ee0Var) {
        new rz(1, y25.t(ee0Var)).t();
        MeasurementManager measurementManager = y52Var.a;
        throw null;
    }

    public Object a(qn0 qn0Var, ee0<? super y44> ee0Var) {
        return b(this, qn0Var, ee0Var);
    }

    public Object c(ee0<? super Integer> ee0Var) {
        return d(this, ee0Var);
    }

    public Object e(dp3 dp3Var, ee0<? super y44> ee0Var) {
        return g(this, dp3Var, ee0Var);
    }

    public Object f(Uri uri, InputEvent inputEvent, ee0<? super y44> ee0Var) {
        return h(this, uri, inputEvent, ee0Var);
    }

    public Object i(Uri uri, ee0<? super y44> ee0Var) {
        return j(this, uri, ee0Var);
    }

    public Object k(wc4 wc4Var, ee0<? super y44> ee0Var) {
        return l(this, wc4Var, ee0Var);
    }

    public Object m(xc4 xc4Var, ee0<? super y44> ee0Var) {
        return n(this, xc4Var, ee0Var);
    }
}
