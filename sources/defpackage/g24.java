package defpackage;

import android.view.ViewGroup;
import com.tombayley.volumepanel.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g24 {
    public static final vn a = new vn();
    public static final ThreadLocal b = new ThreadLocal();
    public static final ArrayList c = new ArrayList();

    public static void a(ViewGroup viewGroup, d24 d24Var) {
        ArrayList arrayList = c;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        arrayList.add(viewGroup);
        if (d24Var == null) {
            d24Var = a;
        }
        d24 d24VarClone = d24Var.clone();
        ArrayList arrayList2 = (ArrayList) b().get(viewGroup);
        if (arrayList2 != null && arrayList2.size() > 0) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ((d24) obj).y(viewGroup);
            }
        }
        d24VarClone.i(viewGroup, true);
        if (viewGroup.getTag(R.id.transition_current_scene) != null) {
            ki4.p();
            return;
        }
        viewGroup.setTag(R.id.transition_current_scene, null);
        f24 f24Var = new f24();
        f24Var.a = d24VarClone;
        f24Var.b = viewGroup;
        viewGroup.addOnAttachStateChangeListener(f24Var);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(f24Var);
    }

    public static xl b() {
        xl xlVar;
        ThreadLocal threadLocal = b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (xlVar = (xl) weakReference.get()) != null) {
            return xlVar;
        }
        xl xlVar2 = new xl(0);
        threadLocal.set(new WeakReference(xlVar2));
        return xlVar2;
    }
}
