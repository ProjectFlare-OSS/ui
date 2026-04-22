package defpackage;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.tombayley.volumepanel.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ts3 extends w61 implements p60 {
    public s15 W;
    public final jg V = as4.l(this, x33.a(ws3.class), new ss3(this, 0), new ss3(this, 1));
    public final s42 X = new s42(23, this);

    @Override // defpackage.w61
    public final View G(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        ConstraintLayout constraintLayout = (ConstraintLayout) s15.b(layoutInflater.inflate(R.layout.fragment_style_creator, viewGroup, false)).b;
        constraintLayout.getClass();
        return constraintLayout;
    }

    @Override // defpackage.w61
    public final void S(View view, Bundle bundle) throws Exception {
        view.getClass();
        this.W = s15.b(view);
        m71 m71VarP = p();
        m71VarP.getClass();
        rs3 rs3Var = new rs3(m71VarP, this.N);
        s15 s15Var = this.W;
        if (s15Var == null) {
            um1.w("binding");
            throw null;
        }
        ((ViewPager2) s15Var.d).setAdapter(rs3Var);
        s15 s15Var2 = this.W;
        if (s15Var2 == null) {
            um1.w("binding");
            throw null;
        }
        ((ViewPager2) s15Var2.d).setOffscreenPageLimit(2);
        s15 s15Var3 = this.W;
        if (s15Var3 == null) {
            um1.w("binding");
            throw null;
        }
        TabLayout tabLayout = (TabLayout) s15Var3.c;
        ViewPager2 viewPager2 = (ViewPager2) s15Var3.d;
        qs3 qs3Var = new qs3(0, this);
        oe oeVar = new oe();
        oeVar.b = tabLayout;
        oeVar.c = viewPager2;
        oeVar.d = qs3Var;
        if (oeVar.a) {
            xw.p("TabLayoutMediator is already attached");
            return;
        }
        p23 adapter = viewPager2.getAdapter();
        oeVar.e = adapter;
        if (adapter == null) {
            xw.p("TabLayoutMediator attached before ViewPager2 has an adapter");
            return;
        }
        oeVar.a = true;
        ((ArrayList) viewPager2.c.b).add(new ww3(tabLayout));
        xw3 xw3Var = new xw3(viewPager2);
        ArrayList arrayList = tabLayout.M;
        if (!arrayList.contains(xw3Var)) {
            arrayList.add(xw3Var);
        }
        ((p23) oeVar.e).p(new u71(3, oeVar));
        oeVar.h();
        tabLayout.h(viewPager2.getCurrentItem(), 0.0f, true, true, true);
    }

    @Override // defpackage.p60
    public final void g(int i) {
    }

    @Override // defpackage.p60
    public final void h(int i, int i2) {
        List<qc3> listZ = p().c.z();
        listZ.getClass();
        for (qc3 qc3Var : listZ) {
            if (qc3Var instanceof p60) {
                ((p60) qc3Var).h(i, i2);
            }
        }
    }
}
