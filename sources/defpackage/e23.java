package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e23 implements yv1 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ e23(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.yv1
    public final void d(bw1 bw1Var, rv1 rv1Var) {
        View view;
        TextView textView;
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                qc3 qc3Var = (qc3) obj;
                if (rv1Var != rv1.ON_CREATE) {
                    xw.i("Next event must be ON_CREATE");
                    return;
                }
                bw1Var.getLifecycle().b(this);
                Bundle bundleA = qc3Var.getSavedStateRegistry().a("androidx.savedstate.Restarter");
                if (bundleA == null) {
                    return;
                }
                ArrayList<String> stringArrayList = bundleA.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    xw.p("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                    return;
                }
                int size = stringArrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    String str = stringArrayList.get(i2);
                    i2++;
                    String str2 = str;
                    try {
                        Class<? extends U> clsAsSubclass = Class.forName(str2, false, e23.class.getClassLoader()).asSubclass(mc3.class);
                        clsAsSubclass.getClass();
                        try {
                            Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object objNewInstance = declaredConstructor.newInstance(null);
                                objNewInstance.getClass();
                                if (!(qc3Var instanceof za4)) {
                                    ms1.o(qc3Var, "Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: ");
                                    return;
                                }
                                ya4 viewModelStore = ((za4) qc3Var).getViewModelStore();
                                oc3 savedStateRegistry = qc3Var.getSavedStateRegistry();
                                viewModelStore.getClass();
                                LinkedHashMap linkedHashMap = viewModelStore.a;
                                for (String str3 : new HashSet(linkedHashMap.keySet())) {
                                    str3.getClass();
                                    ta4 ta4Var = (ta4) linkedHashMap.get(str3);
                                    if (ta4Var != null) {
                                        rj2.f(ta4Var, savedStateRegistry, qc3Var.getLifecycle());
                                    }
                                }
                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                    savedStateRegistry.d();
                                }
                            } catch (Exception e) {
                                ki4.m(s82.p("Failed to instantiate ", str2), e);
                                return;
                            }
                        } catch (NoSuchMethodException e2) {
                            throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                        }
                    } catch (ClassNotFoundException e3) {
                        ki4.m(s82.q("Class ", str2, " wasn't found"), e3);
                        return;
                    }
                }
                return;
            case 1:
                n80 n80Var = (n80) obj;
                if (n80Var.e == null) {
                    j80 j80Var = (j80) n80Var.getLastNonConfigurationInstance();
                    if (j80Var != null) {
                        n80Var.e = j80Var.a;
                    }
                    if (n80Var.e == null) {
                        n80Var.e = new ya4();
                    }
                }
                n80Var.a.b(this);
                return;
            case 2:
                new HashMap();
                z91[] z91VarArr = (z91[]) obj;
                if (z91VarArr.length > 0) {
                    z91 z91Var = z91VarArr[0];
                    throw null;
                }
                if (z91VarArr.length <= 0) {
                    return;
                }
                z91 z91Var2 = z91VarArr[0];
                throw null;
            case 3:
                if (rv1Var != rv1.ON_STOP || (view = ((w61) obj).E) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
                return;
            case 4:
                ((sa0) obj).c(false);
                return;
            case 5:
                if (rv1Var != rv1.ON_DESTROY || (textView = (TextView) ((WeakReference) obj).get()) == null) {
                    return;
                }
                sg0.j(textView);
                ey2.a(textView);
                textView.removeOnAttachStateChangeListener(ey2.d);
                textView.removeOnAttachStateChangeListener(ey2.e);
                return;
            default:
                if (rv1Var != rv1.ON_CREATE) {
                    ms1.o(rv1Var, "Next event must be ON_CREATE, it was ");
                    return;
                } else {
                    bw1Var.getLifecycle().b(this);
                    ((kc3) obj).b();
                    return;
                }
        }
    }
}
