package com.tombayley.volumepanel.app.ui.blacklist;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.tombayley.volumepanel.R;
import defpackage.bs3;
import defpackage.bu;
import defpackage.c0;
import defpackage.cb1;
import defpackage.ee0;
import defpackage.ei4;
import defpackage.jg0;
import defpackage.ki4;
import defpackage.ly2;
import defpackage.mk5;
import defpackage.nk;
import defpackage.nm0;
import defpackage.pp0;
import defpackage.rx;
import defpackage.te3;
import defpackage.tm1;
import defpackage.tq;
import defpackage.ud4;
import defpackage.v22;
import defpackage.z04;
import defpackage.z51;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class BlacklistActivity extends tq implements View.OnClickListener, te3 {
    public static final /* synthetic */ int D = 0;
    public nk C;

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

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getClass();
        if (view.getId() != R.id.fab || this.C == null) {
            return;
        }
        Intent intent = new Intent("picker_result");
        nk nkVar = this.C;
        nkVar.getClass();
        LinkedList<bu> linkedList = (LinkedList) nkVar.e;
        ArrayList arrayList = new ArrayList();
        for (bu buVar : linkedList) {
            if (buVar.d) {
                arrayList.add(buVar.a);
            }
        }
        setResult(-1, intent.putExtra("extra_list_data_item", (String[]) arrayList.toArray(new String[0])));
        finish();
    }

    @Override // defpackage.tq, defpackage.z61, defpackage.n80, defpackage.m80, android.app.Activity
    public final void onCreate(Bundle bundle) {
        z51.z(this);
        super.onCreate(bundle);
        ee0 ee0Var = null;
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_app_blacklist, (ViewGroup) null, false);
        int i = R.id.fab;
        FloatingActionButton floatingActionButton = (FloatingActionButton) jg0.l(viewInflate, R.id.fab);
        if (floatingActionButton != null) {
            i = R.id.progressBar;
            ProgressBar progressBar = (ProgressBar) jg0.l(viewInflate, R.id.progressBar);
            if (progressBar != null) {
                i = R.id.recyclerview;
                RecyclerView recyclerView = (RecyclerView) jg0.l(viewInflate, R.id.recyclerview);
                if (recyclerView != null) {
                    CoordinatorLayout coordinatorLayout = (CoordinatorLayout) viewInflate;
                    ly2 ly2Var = new ly2(coordinatorLayout, floatingActionButton, progressBar, recyclerView);
                    setContentView(coordinatorLayout);
                    coordinatorLayout.getClass();
                    z51.D(this, coordinatorLayout, ei4.s(recyclerView, progressBar), ei4.s(floatingActionButton, recyclerView), null, 112);
                    ud4 ud4VarP = p();
                    if (ud4VarP != null) {
                        z04 z04Var = (z04) ud4VarP.e;
                        Drawable drawableY = rx.y(z04Var.a.getContext(), R.drawable.ic_close);
                        z04Var.f = drawableY;
                        int i2 = z04Var.b & 4;
                        Toolbar toolbar = z04Var.a;
                        if (i2 != 0) {
                            if (drawableY == null) {
                                drawableY = z04Var.o;
                            }
                            toolbar.setNavigationIcon(drawableY);
                        } else {
                            toolbar.setNavigationIcon((Drawable) null);
                        }
                    }
                    recyclerView.setLayoutManager(new LinearLayoutManager(false));
                    floatingActionButton.setOnClickListener(this);
                    String[] stringArrayExtra = getIntent().getStringArrayExtra("extra_blacklist_array");
                    stringArrayExtra.getClass();
                    nm0 nm0Var = pp0.a;
                    mk5.T(cb1.a, v22.a, new c0(this, ly2Var, stringArrayExtra, ee0Var, 4), 2);
                    if (tm1.g == null) {
                        tm1.g = new tm1(this);
                    }
                    tm1 tm1Var = tm1.g;
                    tm1Var.getClass();
                    tm1Var.f(this);
                    return;
                }
            }
        }
        ki4.q("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        menu.getClass();
        getMenuInflater().inflate(R.menu.checklist, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.action_search);
        menuItemFindItem.getClass();
        View actionView = menuItemFindItem.getActionView();
        actionView.getClass();
        ((SearchView) actionView).setOnQueryTextListener(this);
        return true;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
        int itemId = menuItem.getItemId();
        if (itemId == R.id.action_reset) {
            nk nkVar = this.C;
            if (nkVar != null) {
                Iterator it = ((LinkedList) nkVar.e).iterator();
                while (it.hasNext()) {
                    ((bu) it.next()).d = false;
                }
                nk nkVar2 = this.C;
                nkVar2.getClass();
                nkVar2.d();
                return true;
            }
        } else {
            if (itemId != R.id.action_select_all) {
                return super.onOptionsItemSelected(menuItem);
            }
            nk nkVar3 = this.C;
            if (nkVar3 != null) {
                Iterator it2 = ((LinkedList) nkVar3.e).iterator();
                while (it2.hasNext()) {
                    ((bu) it2.next()).d = true;
                }
                nk nkVar4 = this.C;
                nkVar4.getClass();
                nkVar4.d();
                return true;
            }
        }
        return true;
    }

    @Override // defpackage.vh
    public final boolean q() {
        j().c();
        return true;
    }

    public final void u(String str) {
        nk nkVar = this.C;
        if (nkVar != null) {
            LinkedList linkedList = (LinkedList) nkVar.f;
            str.getClass();
            LinkedList linkedList2 = (LinkedList) nkVar.e;
            linkedList2.clear();
            if (str.length() == 0) {
                linkedList2.addAll(new LinkedList(linkedList));
            } else {
                LinkedList linkedList3 = new LinkedList(linkedList);
                ArrayList arrayList = new ArrayList();
                for (Object obj : linkedList3) {
                    if (bs3.N(((bu) obj).b, str, true)) {
                        arrayList.add(obj);
                    }
                }
                linkedList2.addAll(arrayList);
            }
            nkVar.d();
        }
    }
}
