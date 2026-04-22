package defpackage;

import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sa0 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public static ViewPager2 b(RecyclerView recyclerView) {
        ViewParent parent = recyclerView.getParent();
        if (parent instanceof ViewPager2) {
            return (ViewPager2) parent;
        }
        zz0.s(parent, "Expected ViewPager2 instance. Got: ");
        return null;
    }

    public ta0 a() {
        return new ta0((JSONObject) this.b, (Date) this.d, (JSONArray) this.e, (JSONObject) this.c, this.a, (JSONArray) this.f);
    }

    public void c(boolean z) {
        int currentItem;
        w61 w61Var;
        v71 v71Var = (v71) this.f;
        ye2 ye2Var = v71Var.j;
        p02 p02Var = v71Var.f;
        m71 m71Var = v71Var.e;
        if (m71Var.M() || ((ViewPager2) this.e).getScrollState() != 0 || p02Var.f() || v71Var.a() == 0 || (currentItem = ((ViewPager2) this.e).getCurrentItem()) >= v71Var.a()) {
            return;
        }
        long j = currentItem;
        if ((j != this.a || z) && (w61Var = (w61) p02Var.c(j)) != null && w61Var.z()) {
            this.a = j;
            m71Var.getClass();
            rp rpVar = new rp(m71Var);
            ArrayList arrayList = new ArrayList();
            int i = 0;
            w61 w61Var2 = null;
            for (int i2 = 0; i2 < p02Var.j(); i2++) {
                long jG = p02Var.g(i2);
                w61 w61Var3 = (w61) p02Var.k(i2);
                if (w61Var3.z()) {
                    if (jG != this.a) {
                        rpVar.j(w61Var3, sv1.d);
                        ye2Var.getClass();
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = ((CopyOnWriteArrayList) ye2Var.b).iterator();
                        if (it.hasNext()) {
                            throw pk4.i(it);
                        }
                        arrayList.add(arrayList2);
                    } else {
                        w61Var2 = w61Var3;
                    }
                    boolean z2 = jG == this.a;
                    if (w61Var3.B != z2) {
                        w61Var3.B = z2;
                    }
                }
            }
            if (w61Var2 != null) {
                rpVar.j(w61Var2, sv1.e);
                ye2Var.getClass();
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = ((CopyOnWriteArrayList) ye2Var.b).iterator();
                if (it2.hasNext()) {
                    throw pk4.i(it2);
                }
                arrayList.add(arrayList3);
            }
            if (rpVar.a.isEmpty()) {
                return;
            }
            rpVar.e();
            rpVar.q.z(rpVar, false);
            Collections.reverse(arrayList);
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ye2Var.getClass();
                ye2.k((List) obj);
            }
        }
    }
}
