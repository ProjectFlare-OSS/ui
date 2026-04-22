package com.tombayley.volumepanel.app.ui.shortcutpicker;

import android.content.Context;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.appcompat.widget.SearchView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tombayley.volumepanel.R;
import defpackage.a0;
import defpackage.bs3;
import defpackage.ei4;
import defpackage.jg0;
import defpackage.ki4;
import defpackage.pk;
import defpackage.s15;
import defpackage.te3;
import defpackage.tk;
import defpackage.tm1;
import defpackage.tq;
import defpackage.um1;
import defpackage.wa1;
import defpackage.xm5;
import defpackage.y;
import defpackage.z51;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class AppPickerActivity extends tq implements te3 {
    public static final /* synthetic */ int G = 0;
    public s15 C;
    public tk D;
    public tk E;
    public pk F;

    @Override // defpackage.te3
    public final void a(String str) {
        str.getClass();
        u(str);
    }

    @Override // defpackage.te3
    public final void b(String str) {
        str.getClass();
        u(str);
    }

    @Override // defpackage.tq, defpackage.z61, defpackage.n80, defpackage.m80, android.app.Activity
    public final void onCreate(Bundle bundle) {
        z51.z(this);
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_app_picker, (ViewGroup) null, false);
        int i = R.id.progressBar;
        ProgressBar progressBar = (ProgressBar) jg0.l(viewInflate, R.id.progressBar);
        if (progressBar != null) {
            i = R.id.recyclerview;
            RecyclerView recyclerView = (RecyclerView) jg0.l(viewInflate, R.id.recyclerview);
            if (recyclerView != null) {
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) viewInflate;
                this.C = new s15(coordinatorLayout, progressBar, recyclerView, 4);
                setContentView(coordinatorLayout);
                s15 s15Var = this.C;
                if (s15Var == null) {
                    um1.w("binding");
                    throw null;
                }
                CoordinatorLayout coordinatorLayout2 = (CoordinatorLayout) s15Var.b;
                coordinatorLayout2.getClass();
                s15 s15Var2 = this.C;
                if (s15Var2 == null) {
                    um1.w("binding");
                    throw null;
                }
                List listR = ei4.r((RecyclerView) s15Var2.d);
                s15 s15Var3 = this.C;
                if (s15Var3 == null) {
                    um1.w("binding");
                    throw null;
                }
                z51.D(this, coordinatorLayout2, listR, ei4.r((RecyclerView) s15Var3.d), null, 112);
                s15 s15Var4 = this.C;
                if (s15Var4 == null) {
                    um1.w("binding");
                    throw null;
                }
                ((RecyclerView) s15Var4.d).setLayoutManager(new LinearLayoutManager(false));
                int intExtra = getIntent().getIntExtra("extra_type", 1);
                if (intExtra == 1) {
                    if (tk.f == null) {
                        Context applicationContext = getApplicationContext();
                        applicationContext.getClass();
                        tk.f = new tk(applicationContext, a0.a, 0);
                    }
                    tk tkVar = tk.f;
                    tkVar.getClass();
                    this.D = tkVar;
                    tkVar.b(new wa1(7, this));
                } else if (intExtra == 2) {
                    if (tk.g == null) {
                        Context applicationContext2 = getApplicationContext();
                        applicationContext2.getClass();
                        tk.g = new tk(applicationContext2, a0.b, 1);
                    }
                    tk tkVar2 = tk.g;
                    tkVar2.getClass();
                    this.E = tkVar2;
                    tkVar2.b(new xm5(13));
                }
                if (tm1.g == null) {
                    tm1.g = new tm1(this);
                }
                tm1 tm1Var = tm1.g;
                tm1Var.getClass();
                tm1Var.f(this);
                return;
            }
        }
        ki4.q("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        menu.getClass();
        getMenuInflater().inflate(R.menu.search, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.action_search);
        menuItemFindItem.getClass();
        View actionView = menuItemFindItem.getActionView();
        actionView.getClass();
        ((SearchView) actionView).setOnQueryTextListener(this);
        return true;
    }

    @Override // defpackage.vh, defpackage.z61, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (this.D != null) {
            tk.f = null;
        }
        if (this.E != null) {
            tk.g = null;
        }
    }

    @Override // defpackage.vh
    public final boolean q() {
        j().c();
        return true;
    }

    public final void u(String str) {
        pk pkVar = this.F;
        if (pkVar != null) {
            LinkedList linkedList = pkVar.f;
            str.getClass();
            LinkedList linkedList2 = pkVar.e;
            linkedList2.clear();
            if (str.length() == 0) {
                linkedList2.addAll(new LinkedList(linkedList));
            } else {
                LinkedList linkedList3 = new LinkedList(linkedList);
                ArrayList arrayList = new ArrayList();
                for (Object obj : linkedList3) {
                    if (bs3.N(((y) obj).b, str, true)) {
                        arrayList.add(obj);
                    }
                }
                linkedList2.addAll(arrayList);
            }
            pkVar.d();
        }
    }
}
