package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.gson.a;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import com.tombayley.volumepanel.service.ui.panels.PanelCustom;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ft3 extends w61 {
    public s15 W;
    public LinearLayoutManager X;
    public boolean Y;
    public boolean Z;
    public final jg V = as4.l(this, x33.a(ws3.class), new et3(this, 0), new et3(this, 1));
    public final jt3 a0 = new jt3(new LinkedList());
    public final LinkedList b0 = new LinkedList();
    public final LinkedList c0 = new LinkedList();
    public final s42 d0 = new s42(24, this);
    public final gj2 e0 = new gj2(this);
    public final dt3 f0 = new dt3(this);
    public final io2 g0 = new io2(14, this);

    @Override // defpackage.w61
    public final void F(Bundle bundle) {
        ArrayList arrayList;
        super.F(bundle);
        int i = 0;
        c0().i().e(this, new o(new zs3(i, this), 7));
        yl3 yl3Var = c0().e;
        yl3Var.getClass();
        yl3Var.m = this;
        synchronized (yl3Var.a) {
            arrayList = new ArrayList(yl3Var.a);
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            int i3 = i + 1;
            if (i < 0) {
                ei4.A();
                throw null;
            }
            pd2 pd2Var = (pd2) obj;
            pd2Var.getClass();
            LinkedList linkedList = this.c0;
            bt3 bt3Var = new bt3();
            bt3Var.a = pd2Var;
            bt3Var.b = null;
            linkedList.add(bt3Var);
            i = i3;
        }
    }

    @Override // defpackage.w61
    public final View G(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) s15.c(layoutInflater.inflate(R.layout.fragment_style_feed, viewGroup, false)).b;
        swipeRefreshLayout.getClass();
        return swipeRefreshLayout;
    }

    @Override // defpackage.w61
    public final void H() {
        this.C = true;
        e0(false);
    }

    @Override // defpackage.w61
    public final void L(boolean z) {
        e0(!z);
    }

    @Override // defpackage.w61
    public final void M() {
        this.C = true;
        e0(false);
    }

    @Override // defpackage.w61
    public final void O() {
        this.C = true;
        e0(true);
    }

    @Override // defpackage.w61
    public final void S(View view, Bundle bundle) {
        view.getClass();
        StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) V();
        this.W = s15.c(view);
        jt3 jt3Var = this.a0;
        jt3Var.getClass();
        io2 io2Var = this.g0;
        io2Var.getClass();
        jt3Var.e = io2Var;
        jt3Var.q(true);
        cq0 cq0Var = new cq0(styleCreatorActivity);
        Drawable drawable = styleCreatorActivity.getDrawable(R.drawable.style_creator_list_divider_inset);
        drawable.getClass();
        cq0Var.a = drawable;
        view.getContext();
        this.X = new LinearLayoutManager(false);
        s15 s15Var = this.W;
        if (s15Var == null) {
            um1.w("binding");
            throw null;
        }
        RecyclerView recyclerView = (RecyclerView) s15Var.c;
        recyclerView.setAdapter(jt3Var);
        LinearLayoutManager linearLayoutManager = this.X;
        if (linearLayoutManager == null) {
            um1.w("layoutManager");
            throw null;
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.h(cq0Var);
        recyclerView.setItemViewCacheSize(10);
        recyclerView.i(this.f0);
        recyclerView.setRecyclerListener(new at3());
        ws3 ws3VarC0 = c0();
        SharedPreferences sharedPreferences = styleCreatorActivity.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
        sharedPreferences.getClass();
        String string = sharedPreferences.getString("style_feed_sort_filter_settings", "");
        if (string != null && !bs3.U(string)) {
            try {
                Object objD = new a().d(string, new a44(q73.class));
                objD.getClass();
                ws3VarC0.o = (q73) objD;
            } catch (mq1 e) {
                Exception exc = new Exception("Invalid JSON: " + string + " " + e);
                nm4.n("VolumeStyles", "", exc, exc);
            }
        }
        jt3Var.s(c0().o.a());
        LinkedList linkedList = new LinkedList();
        for (int i = 0; i < 10; i++) {
            linkedList.add(new ay1(2, null, null, null, null, 30));
        }
        jt3Var.r(linkedList);
        this.Z = false;
        r33 r33Var = new r33();
        r33Var.a = true;
        s15 s15Var2 = this.W;
        if (s15Var2 == null) {
            um1.w("binding");
            throw null;
        }
        ((SwipeRefreshLayout) s15Var2.d).setOnRefreshListener(new qs3(3, this));
        c0().p = new jo2(this, r33Var, styleCreatorActivity, 26);
        if (bundle == null) {
            ws3 ws3VarC02 = c0();
            ws3VarC02.s = 1;
            ws3VarC02.j(styleCreatorActivity);
        } else {
            jo2 jo2Var = c0().p;
            if (jo2Var == null) {
                um1.w("feedStylesListListener");
                throw null;
            }
            jo2Var.y((List) c0().e().d());
        }
    }

    public final ws3 c0() {
        return (ws3) this.V.getValue();
    }

    public final void d0() {
        s15 s15Var = this.W;
        if (s15Var == null) {
            um1.w("binding");
            throw null;
        }
        ((SwipeRefreshLayout) s15Var.d).setRefreshing(true);
        this.Y = true;
        ws3 ws3VarC0 = c0();
        Context contextW = W();
        ws3VarC0.s = 1;
        ws3VarC0.j(contextW);
    }

    public final void e0(boolean z) {
        PanelCustom panelCustom;
        jt3 jt3Var = this.a0;
        jt3Var.h = z;
        int i = 0;
        for (Object obj : jt3Var.d) {
            int i2 = i + 1;
            if (i < 0) {
                ei4.A();
                throw null;
            }
            if (((ay1) obj).a == 1) {
                s15 s15Var = this.W;
                if (s15Var == null) {
                    um1.w("binding");
                    throw null;
                }
                la4 la4Var = (la4) ((RecyclerView) s15Var.c).I(i);
                if (la4Var != null && (panelCustom = la4Var.w) != null) {
                    panelCustom.w(z);
                }
            }
            i = i2;
        }
    }
}
