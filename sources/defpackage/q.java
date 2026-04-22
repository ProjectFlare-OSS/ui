package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import java.io.File;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q extends nt1 implements o81 {
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(me3 me3Var, kd kdVar) {
        super(0);
        this.i = 1;
        this.j = me3Var;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        Application application = null;
        switch (this.i) {
            case 0:
                ya4 viewModelStore = ((p) this.j).j.getViewModelStore();
                viewModelStore.getClass();
                return viewModelStore;
            case 1:
                ((me3) this.j).getClass();
                return y44.a;
            case 2:
                Object obj = rz0.e;
                File file = (File) this.j;
                synchronized (obj) {
                    rz0.d.remove(file.getAbsolutePath());
                }
                return y44.a;
            case 3:
                ((v41) this.j).b0();
                return y44.a;
            case 4:
                w61 w61Var = (w61) this.j;
                if (w61Var.r == null) {
                    xw.p("Can't access ViewModels from detached fragment");
                    return null;
                }
                if (w61Var.Q == null) {
                    Context applicationContext = w61Var.W().getApplicationContext();
                    while (true) {
                        if (applicationContext instanceof ContextWrapper) {
                            if (applicationContext instanceof Application) {
                                application = (Application) applicationContext;
                            } else {
                                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
                            }
                        }
                    }
                    if (application == null && m71.H(3)) {
                        Log.d("FragmentManager", "Could not find Application instance from Context " + w61Var.W().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
                    }
                    w61Var.Q = new rc3(application, w61Var, w61Var.f);
                }
                return w61Var.Q;
            case 5:
                return (List) this.j;
            case 6:
                try {
                    return (List) ((o81) this.j).invoke();
                } catch (SSLPeerUnverifiedException unused) {
                    return cw0.a;
                }
            case 7:
                Object systemService = ((View) ((wa1) this.j).b).getContext().getSystemService("input_method");
                systemService.getClass();
                return (InputMethodManager) systemService;
            case 8:
                gu1 gu1Var = ((du1) this.j).G;
                gu1Var.p.y = true;
                z02 z02Var = gu1Var.q;
                if (z02Var != null) {
                    z02Var.t = true;
                }
                return y44.a;
            case 9:
                y22 y22Var = (y22) ((fw1) this.j).a.b;
                if (!y22Var.b) {
                    if (y22Var.c) {
                        ru2.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    y22Var.a();
                    y22Var.c = true;
                }
                return y44.a;
            case 10:
                ((vp0) this.j).a();
                return y44.a;
            case 11:
                File file2 = (File) ((wc) this.j).invoke();
                String name = file2.getName();
                name.getClass();
                int iX = bs3.X(name, '.', 0, 6);
                if (!(iX != -1 ? name.substring(iX + 1, name.length()) : "").equals("preferences_pb")) {
                    ms1.k(file2, " does not match required extension for Preferences file: preferences_pb", "File extension for file: ");
                    return null;
                }
                File absoluteFile = file2.getAbsoluteFile();
                absoluteFile.getClass();
                return absoluteFile;
            case 12:
                h23 h23Var = (h23) this.j;
                h23Var.g = null;
                Trace.beginSection("OnPositionedDispatch");
                try {
                    h23Var.a();
                    Trace.endSection();
                    return y44.a;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            case 13:
                return new BaseInputConnection((View) ((gj2) this.j).a, false);
            default:
                ((o81) ((v33) this.j).a).invoke();
                return y44.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(int i, Object obj) {
        super(0);
        this.i = i;
        this.j = obj;
    }
}
