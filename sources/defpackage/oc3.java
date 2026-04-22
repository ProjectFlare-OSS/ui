package defpackage;

import android.os.Bundle;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oc3 {
    public final pc3 a;
    public th b;

    public oc3(pc3 pc3Var) {
        this.a = pc3Var;
    }

    public final Bundle a(String str) {
        pc3 pc3Var = this.a;
        if (!pc3Var.g) {
            xw.p("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
            return null;
        }
        Bundle bundle = pc3Var.f;
        if (bundle == null) {
            return null;
        }
        Bundle bundleX = bundle.containsKey(str) ? ow.x(str, bundle) : null;
        bundle.remove(str);
        if (bundle.isEmpty()) {
            pc3Var.f = null;
        }
        return bundleX;
    }

    public final nc3 b() {
        nc3 nc3Var;
        pc3 pc3Var = this.a;
        synchronized (pc3Var.c) {
            Iterator it = pc3Var.d.entrySet().iterator();
            do {
                nc3Var = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                nc3 nc3Var2 = (nc3) entry.getValue();
                if (um1.d(str, "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                    nc3Var = nc3Var2;
                }
            } while (nc3Var == null);
        }
        return nc3Var;
    }

    public final void c(String str, nc3 nc3Var) {
        nc3Var.getClass();
        pc3 pc3Var = this.a;
        synchronized (pc3Var.c) {
            if (pc3Var.d.containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            pc3Var.d.put(str, nc3Var);
        }
    }

    public final void d() {
        if (!this.a.h) {
            xw.p("Can not perform this action after onSaveInstanceState");
            return;
        }
        th thVar = this.b;
        if (thVar == null) {
            thVar = new th(this);
        }
        this.b = thVar;
        try {
            hv1.class.getDeclaredConstructor(null);
            th thVar2 = this.b;
            if (thVar2 != null) {
                ((LinkedHashSet) thVar2.b).add(hv1.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + hv1.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }
}
