package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v71 extends p23 {
    public final tv1 d;
    public final m71 e;
    public final p02 f;
    public final p02 g;
    public final p02 h;
    public sa0 i;
    public final ye2 j;
    public boolean k;
    public boolean l;

    public v71(m71 m71Var, tv1 tv1Var) {
        Object obj = null;
        this.f = new p02(obj);
        this.g = new p02(obj);
        this.h = new p02(obj);
        ye2 ye2Var = new ye2(23, false);
        ye2Var.b = new CopyOnWriteArrayList();
        this.j = ye2Var;
        this.k = false;
        this.l = false;
        this.e = m71Var;
        this.d = tv1Var;
        q(true);
    }

    public static void r(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            xw.p("Design assumption violated.");
            return;
        }
        if (view.getParent() == frameLayout) {
            return;
        }
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        frameLayout.addView(view);
    }

    @Override // defpackage.p23
    public final long b(int i) {
        return i;
    }

    @Override // defpackage.p23
    public final void i(RecyclerView recyclerView) {
        if (this.i != null) {
            m23.h();
            return;
        }
        sa0 sa0Var = new sa0();
        sa0Var.f = this;
        sa0Var.a = -1L;
        this.i = sa0Var;
        ViewPager2 viewPager2B = sa0.b(recyclerView);
        sa0Var.e = viewPager2B;
        t90 t90Var = new t90(1, sa0Var);
        sa0Var.b = t90Var;
        ((ArrayList) viewPager2B.c.b).add(t90Var);
        u71 u71Var = new u71(0, sa0Var);
        sa0Var.c = u71Var;
        p(u71Var);
        e23 e23Var = new e23(4, sa0Var);
        sa0Var.d = e23Var;
        this.d.a(e23Var);
    }

    @Override // defpackage.p23
    public final void j(o33 o33Var, int i) {
        Bundle bundle;
        a81 a81Var = (a81) o33Var;
        long j = a81Var.e;
        FrameLayout frameLayout = (FrameLayout) a81Var.a;
        int id = frameLayout.getId();
        Long lV = v(id);
        p02 p02Var = this.h;
        if (lV != null && lV.longValue() != j) {
            x(lV.longValue());
            p02Var.i(lV.longValue());
        }
        p02Var.h(Integer.valueOf(id), j);
        long j2 = i;
        p02 p02Var2 = this.f;
        if (p02Var2.e(j2) < 0) {
            w61 w61VarT = t(i);
            v61 v61Var = (v61) this.g.c(j2);
            if (w61VarT.r != null) {
                xw.p("Fragment already added");
                return;
            }
            if (v61Var == null || (bundle = v61Var.a) == null) {
                bundle = null;
            }
            w61VarT.b = bundle;
            p02Var2.h(w61VarT, j2);
        }
        if (frameLayout.isAttachedToWindow()) {
            w(a81Var);
        }
        u();
    }

    @Override // defpackage.p23
    public final o33 k(ViewGroup viewGroup, int i) {
        int i2 = a81.u;
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setId(View.generateViewId());
        frameLayout.setSaveEnabled(false);
        return new a81(frameLayout);
    }

    @Override // defpackage.p23
    public final void l(RecyclerView recyclerView) {
        sa0 sa0Var = this.i;
        sa0Var.getClass();
        ViewPager2 viewPager2B = sa0.b(recyclerView);
        ((ArrayList) viewPager2B.c.b).remove((t90) sa0Var.b);
        v71 v71Var = (v71) sa0Var.f;
        v71Var.a.unregisterObserver((u71) sa0Var.c);
        v71Var.d.b((e23) sa0Var.d);
        sa0Var.e = null;
        this.i = null;
    }

    @Override // defpackage.p23
    public final /* bridge */ /* synthetic */ boolean m(o33 o33Var) {
        return true;
    }

    @Override // defpackage.p23
    public final void n(o33 o33Var) {
        w((a81) o33Var);
        u();
    }

    @Override // defpackage.p23
    public final void o(o33 o33Var) {
        Long lV = v(((FrameLayout) ((a81) o33Var).a).getId());
        if (lV != null) {
            x(lV.longValue());
            this.h.i(lV.longValue());
        }
    }

    public final boolean s(long j) {
        return j >= 0 && j < ((long) a());
    }

    public abstract w61 t(int i);

    public final void u() {
        p02 p02Var;
        p02 p02Var2;
        w61 w61Var;
        View view;
        if (!this.l || this.e.M()) {
            return;
        }
        am amVar = new am(0);
        int i = 0;
        while (true) {
            p02Var = this.f;
            int iJ = p02Var.j();
            p02Var2 = this.h;
            if (i >= iJ) {
                break;
            }
            long jG = p02Var.g(i);
            if (!s(jG)) {
                amVar.add(Long.valueOf(jG));
                p02Var2.i(jG);
            }
            i++;
        }
        if (!this.k) {
            this.l = false;
            for (int i2 = 0; i2 < p02Var.j(); i2++) {
                long jG2 = p02Var.g(i2);
                if (p02Var2.e(jG2) < 0 && ((w61Var = (w61) p02Var.c(jG2)) == null || (view = w61Var.E) == null || view.getParent() == null)) {
                    amVar.add(Long.valueOf(jG2));
                }
            }
        }
        tl tlVar = new tl(amVar);
        while (tlVar.hasNext()) {
            x(((Long) tlVar.next()).longValue());
        }
    }

    public final Long v(int i) {
        int i2 = 0;
        Long lValueOf = null;
        while (true) {
            p02 p02Var = this.h;
            if (i2 >= p02Var.j()) {
                return lValueOf;
            }
            if (((Integer) p02Var.k(i2)).intValue() == i) {
                if (lValueOf != null) {
                    xw.p("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                    return null;
                }
                lValueOf = Long.valueOf(p02Var.g(i2));
            }
            i2++;
        }
    }

    public final void w(a81 a81Var) {
        w61 w61Var = (w61) this.f.c(a81Var.e);
        if (w61Var == null) {
            xw.p("Design assumption violated.");
            return;
        }
        FrameLayout frameLayout = (FrameLayout) a81Var.a;
        View view = w61Var.E;
        if (!w61Var.z() && view != null) {
            xw.p("Design assumption violated.");
            return;
        }
        boolean z = w61Var.z();
        int i = 19;
        m71 m71Var = this.e;
        if (z && view == null) {
            ((CopyOnWriteArrayList) m71Var.l.b).add(new d71(new xg0(this, w61Var, frameLayout, i)));
            return;
        }
        if (w61Var.z() && view.getParent() != null) {
            if (view.getParent() != frameLayout) {
                r(view, frameLayout);
                return;
            }
            return;
        }
        if (w61Var.z()) {
            r(view, frameLayout);
            return;
        }
        if (m71Var.M()) {
            if (m71Var.G) {
                return;
            }
            this.d.a(new km0(this, a81Var));
            return;
        }
        ((CopyOnWriteArrayList) m71Var.l.b).add(new d71(new xg0(this, w61Var, frameLayout, i)));
        ye2 ye2Var = this.j;
        ye2Var.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = ((CopyOnWriteArrayList) ye2Var.b).iterator();
        if (it.hasNext()) {
            throw pk4.i(it);
        }
        try {
            if (w61Var.B) {
                w61Var.B = false;
            }
            rp rpVar = new rp(m71Var);
            rpVar.f(0, w61Var, "f" + a81Var.e, 1);
            rpVar.j(w61Var, sv1.d);
            if (rpVar.g) {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
            rpVar.h = false;
            rpVar.q.z(rpVar, false);
            this.i.c(false);
        } finally {
            ye2.k(arrayList);
        }
    }

    public final void x(long j) {
        Bundle bundleO;
        ViewParent parent;
        p02 p02Var = this.f;
        w61 w61Var = (w61) p02Var.c(j);
        if (w61Var == null) {
            return;
        }
        View view = w61Var.E;
        if (view != null && (parent = view.getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        boolean zS = s(j);
        p02 p02Var2 = this.g;
        if (!zS) {
            p02Var2.i(j);
        }
        if (!w61Var.z()) {
            p02Var.i(j);
            return;
        }
        m71 m71Var = this.e;
        if (m71Var.M()) {
            this.l = true;
            return;
        }
        boolean z = w61Var.z();
        ye2 ye2Var = this.j;
        if (z && s(j)) {
            ye2Var.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator it = ((CopyOnWriteArrayList) ye2Var.b).iterator();
            if (it.hasNext()) {
                throw pk4.i(it);
            }
            w71 w71Var = (w71) ((HashMap) m71Var.c.c).get(w61Var.e);
            v61 v61Var = null;
            if (w71Var != null) {
                w61 w61Var2 = w71Var.c;
                w61Var2.getClass();
                if (w61Var2 == w61Var) {
                    if (w61Var2.a > -1 && (bundleO = w71Var.o()) != null) {
                        v61Var = new v61(bundleO);
                    }
                    ye2.k(arrayList);
                    p02Var2.h(v61Var, j);
                }
            }
            m71Var.d0(new IllegalStateException(nm4.i("Fragment ", w61Var, " is not currently in the FragmentManager")));
            throw null;
        }
        ye2Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = ((CopyOnWriteArrayList) ye2Var.b).iterator();
        if (it2.hasNext()) {
            throw pk4.i(it2);
        }
        try {
            rp rpVar = new rp(m71Var);
            rpVar.i(w61Var);
            rpVar.e();
            rpVar.q.z(rpVar, false);
            p02Var.i(j);
        } finally {
            ye2.k(arrayList2);
        }
    }
}
