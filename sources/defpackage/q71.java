package defpackage;

import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q71 extends ta4 {
    public static final p71 h = new p71(0);
    public final boolean e;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public boolean f = false;
    public boolean g = false;

    public q71(boolean z) {
        this.e = z;
    }

    @Override // defpackage.ta4
    public final void b() {
        if (m71.H(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f = true;
    }

    public final void c(w61 w61Var) {
        if (m71.H(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + w61Var);
        }
        d(w61Var.e);
    }

    public final void d(String str) {
        HashMap map = this.c;
        q71 q71Var = (q71) map.get(str);
        if (q71Var != null) {
            q71Var.b();
            map.remove(str);
        }
        HashMap map2 = this.d;
        ya4 ya4Var = (ya4) map2.get(str);
        if (ya4Var != null) {
            ya4Var.a();
            map2.remove(str);
        }
    }

    public final void e(w61 w61Var) {
        if (this.g) {
            if (m71.H(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.b.remove(w61Var.e) == null || !m71.H(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + w61Var);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && q71.class == obj.getClass()) {
            q71 q71Var = (q71) obj;
            if (this.b.equals(q71Var.b) && this.c.equals(q71Var.c) && this.d.equals(q71Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
