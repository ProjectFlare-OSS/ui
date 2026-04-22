package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hv3 extends qn1 {
    public final fl3 d;
    public int e;
    public int f;
    public boolean g;

    public hv3(fl3 fl3Var) {
        fl3Var.getClass();
        this.d = fl3Var;
        this.e = -1;
        this.f = -1;
    }

    @Override // defpackage.qn1
    public final boolean a(RecyclerView recyclerView, o33 o33Var, o33 o33Var2) {
        recyclerView.getClass();
        o33Var.getClass();
        o33Var2.getClass();
        return o33Var2.f != -1;
    }

    @Override // defpackage.qn1
    public final void b(RecyclerView recyclerView, o33 o33Var) {
        int i;
        recyclerView.getClass();
        o33Var.getClass();
        super.b(recyclerView, o33Var);
        fl3 fl3Var = this.d;
        fl3Var.getClass();
        int i2 = 0;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(o33Var.a.getScaleX(), 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new bl3(o33Var, 0));
        valueAnimatorOfFloat.start();
        int i3 = this.e;
        if (i3 != -1 && (i = this.f) != -1 && i3 != i) {
            cl3 cl3Var = fl3Var.d;
            Iterator it = cl3Var.a.iterator();
            while (true) {
                ee0 ee0Var = null;
                if (it.hasNext()) {
                    Object next = it.next();
                    int i4 = i2 + 1;
                    if (i2 < 0) {
                        ei4.A();
                        throw null;
                    }
                    ((zk3) next).g(i2);
                    i2 = i4;
                } else {
                    dl3 dl3Var = fl3Var.f;
                    if (dl3Var != null) {
                        LinkedList linkedList = cl3Var.a;
                        uf1 uf1Var = ((r22) dl3Var).a.C;
                        if (uf1Var == null) {
                            um1.w("viewModel");
                            throw null;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : linkedList) {
                            if (((zk3) obj).f() != -1) {
                                arrayList.add(obj);
                            }
                        }
                        nm0 nm0Var = pp0.a;
                        mk5.T(cb1.a, v22.a, new i5(uf1Var, arrayList, ee0Var, 16), 2);
                    }
                }
            }
        }
        this.e = -1;
        this.f = -1;
    }

    @Override // defpackage.qn1
    public final int f(RecyclerView recyclerView, o33 o33Var) {
        recyclerView.getClass();
        o33Var.getClass();
        if (o33Var.f == -1) {
            return 0;
        }
        return (this.g ? 51 : 0) << 16;
    }

    @Override // defpackage.qn1
    public final boolean m() {
        return this.g;
    }

    @Override // defpackage.qn1
    public final void r(RecyclerView recyclerView, o33 o33Var, o33 o33Var2) {
        recyclerView.getClass();
        o33Var.getClass();
        int iC = o33Var.c();
        int iC2 = o33Var2.c();
        fl3 fl3Var = this.d;
        cl3 cl3Var = fl3Var.d;
        Object obj = cl3Var.a.get(iC);
        obj.getClass();
        LinkedList linkedList = cl3Var.a;
        linkedList.remove(iC);
        linkedList.add(iC2, (zk3) obj);
        fl3Var.g(iC, iC2);
        if (this.e == -1) {
            this.e = iC;
        }
        this.f = iC2;
    }

    @Override // defpackage.qn1
    public final void t(o33 o33Var) {
        View view;
        this.d.getClass();
        if (o33Var == null || (view = o33Var.a) == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(view.getScaleX(), 1.1f);
        valueAnimatorOfFloat.addUpdateListener(new bl3(o33Var, 1));
        valueAnimatorOfFloat.start();
    }

    @Override // defpackage.qn1
    public final void u(o33 o33Var) {
        o33Var.getClass();
        o33Var.c();
        this.d.getClass();
    }
}
