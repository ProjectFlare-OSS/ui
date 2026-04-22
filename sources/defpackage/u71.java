package defpackage;

import android.os.Handler;
import androidx.recyclerview.widget.RecyclerView;
import com.rd.PageIndicatorView2;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u71 extends r23 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u71(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.r23
    public final void a() throws Exception {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((sa0) obj).c(true);
                break;
            case 1:
                Handler handler = PageIndicatorView2.g;
                ((PageIndicatorView2) obj).g();
                break;
            case 2:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.j(null);
                recyclerView.i0.f = true;
                recyclerView.a0(true);
                if (!recyclerView.e.x()) {
                    recyclerView.requestLayout();
                }
                break;
            default:
                ((oe) obj).h();
                break;
        }
    }

    @Override // defpackage.r23
    public void b() throws Exception {
        switch (this.a) {
            case 0:
                a();
                break;
            case 3:
                ((oe) this.b).h();
                break;
        }
    }

    @Override // defpackage.r23
    public void c(int i, int i2, Object obj) throws Exception {
        int i3 = this.a;
        Object obj2 = this.b;
        switch (i3) {
            case 0:
                a();
                break;
            case 1:
            default:
                super.c(i, i2, obj);
                break;
            case 2:
                RecyclerView recyclerView = (RecyclerView) obj2;
                recyclerView.j(null);
                v6 v6Var = recyclerView.e;
                ArrayList arrayList = (ArrayList) v6Var.c;
                if (i2 >= 1) {
                    arrayList.add(v6Var.z(obj, 4, i, i2));
                    v6Var.a |= 4;
                    if (arrayList.size() == 1) {
                        g();
                    }
                    break;
                }
                break;
            case 3:
                ((oe) obj2).h();
                break;
        }
    }

    @Override // defpackage.r23
    public void d(int i, int i2) throws Exception {
        int i3 = this.a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                a();
                break;
            case 2:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.j(null);
                v6 v6Var = recyclerView.e;
                ArrayList arrayList = (ArrayList) v6Var.c;
                if (i2 >= 1) {
                    arrayList.add(v6Var.z(null, 1, i, i2));
                    v6Var.a |= 1;
                    if (arrayList.size() == 1) {
                        g();
                    }
                    break;
                }
                break;
            case 3:
                ((oe) obj).h();
                break;
        }
    }

    @Override // defpackage.r23
    public void e(int i, int i2) throws Exception {
        int i3 = this.a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                a();
                break;
            case 2:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.j(null);
                v6 v6Var = recyclerView.e;
                ArrayList arrayList = (ArrayList) v6Var.c;
                if (i != i2) {
                    arrayList.add(v6Var.z(null, 8, i, i2));
                    v6Var.a |= 8;
                    if (arrayList.size() == 1) {
                        g();
                    }
                    break;
                }
                break;
            case 3:
                ((oe) obj).h();
                break;
        }
    }

    @Override // defpackage.r23
    public void f(int i, int i2) throws Exception {
        int i3 = this.a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                a();
                break;
            case 2:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.j(null);
                v6 v6Var = recyclerView.e;
                ArrayList arrayList = (ArrayList) v6Var.c;
                if (i2 >= 1) {
                    arrayList.add(v6Var.z(null, 2, i, i2));
                    v6Var.a |= 2;
                    if (arrayList.size() == 1) {
                        g();
                    }
                    break;
                }
                break;
            case 3:
                ((oe) obj).h();
                break;
        }
    }

    public void g() {
        RecyclerView recyclerView = (RecyclerView) this.b;
        if (!recyclerView.u || !recyclerView.t) {
            recyclerView.B = true;
            recyclerView.requestLayout();
        } else {
            n23 n23Var = recyclerView.i;
            WeakHashMap weakHashMap = s94.a;
            recyclerView.postOnAnimation(n23Var);
        }
    }
}
