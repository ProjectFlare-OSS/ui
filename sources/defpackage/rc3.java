package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rc3 implements wa4 {
    public final Application a;
    public final va4 b;
    public final Bundle c;
    public final tv1 d;
    public final oc3 e;

    public rc3(Application application, qc3 qc3Var, Bundle bundle) {
        va4 va4Var;
        this.e = qc3Var.getSavedStateRegistry();
        this.d = qc3Var.getLifecycle();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            if (va4.c == null) {
                va4.c = new va4(application);
            }
            va4Var = va4.c;
            va4Var.getClass();
        } else {
            va4Var = new va4(null);
        }
        this.b = va4Var;
    }

    @Override // defpackage.wa4
    public final ta4 a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return d(cls, canonicalName);
        }
        xw.l("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // defpackage.wa4
    public final ta4 b(Class cls, pb2 pb2Var) {
        k14 k14Var = dk0.d;
        LinkedHashMap linkedHashMap = pb2Var.a;
        String str = (String) linkedHashMap.get(k14Var);
        if (str == null) {
            xw.p("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        if (linkedHashMap.get(k85.d) == null || linkedHashMap.get(k85.e) == null) {
            if (this.d != null) {
                return d(cls, str);
            }
            xw.p("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        Application application = (Application) linkedHashMap.get(va4.d);
        boolean zIsAssignableFrom = zf.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? sc3.a(cls, sc3.b) : sc3.a(cls, sc3.a);
        return constructorA == null ? this.b.b(cls, pb2Var) : (!zIsAssignableFrom || application == null) ? sc3.b(cls, constructorA, k85.f(pb2Var)) : sc3.b(cls, constructorA, application, k85.f(pb2Var));
    }

    @Override // defpackage.wa4
    public final ta4 c(u30 u30Var, pb2 pb2Var) {
        Class cls = u30Var.a;
        cls.getClass();
        return b(cls, pb2Var);
    }

    public final ta4 d(Class cls, String str) {
        AutoCloseable autoCloseable;
        Application application;
        tv1 tv1Var = this.d;
        if (tv1Var == null) {
            ki4.t("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean zIsAssignableFrom = zf.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || this.a == null) ? sc3.a(cls, sc3.b) : sc3.a(cls, sc3.a);
        if (constructorA == null) {
            if (this.a != null) {
                return this.b.a(cls);
            }
            if (xa4.a == null) {
                xa4.a = new xa4();
            }
            xa4.a.getClass();
            return rd.k(cls);
        }
        oc3 oc3Var = this.e;
        oc3Var.getClass();
        hc3 hc3VarL = jw.l(oc3Var.a(str), this.c);
        ic3 ic3Var = new ic3(str, hc3VarL);
        ic3Var.h(oc3Var, tv1Var);
        sv1 sv1Var = ((dw1) tv1Var).d;
        if (sv1Var == sv1.b || sv1Var.compareTo(sv1.d) >= 0) {
            oc3Var.d();
        } else {
            tv1Var.a(new km0(3, tv1Var, oc3Var));
        }
        ta4 ta4VarB = (!zIsAssignableFrom || (application = this.a) == null) ? sc3.b(cls, constructorA, hc3VarL) : sc3.b(cls, constructorA, application, hc3VarL);
        ta4VarB.getClass();
        ua4 ua4Var = ta4VarB.a;
        if (ua4Var == null) {
            return ta4VarB;
        }
        if (ua4Var.d) {
            ua4.a(ic3Var);
            return ta4VarB;
        }
        synchronized (ua4Var.a) {
            autoCloseable = (AutoCloseable) ua4Var.b.put("androidx.lifecycle.savedstate.vm.tag", ic3Var);
        }
        ua4.a(autoCloseable);
        return ta4VarB;
    }
}
