package com.tombayley.volumepanel.app.ui.shortcutpicker;

import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.SearchView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tombayley.dropdowntipslist.DropDownList;
import com.tombayley.volumepanel.R;
import defpackage.b93;
import defpackage.bs3;
import defpackage.cb1;
import defpackage.ee0;
import defpackage.ei4;
import defpackage.fq2;
import defpackage.i5;
import defpackage.jg0;
import defpackage.ki4;
import defpackage.mk5;
import defpackage.nm0;
import defpackage.nr0;
import defpackage.o14;
import defpackage.o20;
import defpackage.pk;
import defpackage.pp0;
import defpackage.te3;
import defpackage.tm1;
import defpackage.tq;
import defpackage.um1;
import defpackage.v22;
import defpackage.z51;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ActivityListActivity extends tq implements te3 {
    public static final /* synthetic */ int E = 0;
    public o14 C;
    public pk D;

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
        long j;
        z51.z(this);
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_activity_list, (ViewGroup) null, false);
        int i = R.id.content;
        LinearLayout linearLayout = (LinearLayout) jg0.l(viewInflate, R.id.content);
        if (linearLayout != null) {
            i = R.id.drop_down_list;
            DropDownList dropDownList = (DropDownList) jg0.l(viewInflate, R.id.drop_down_list);
            if (dropDownList != null) {
                i = R.id.progressBar;
                ProgressBar progressBar = (ProgressBar) jg0.l(viewInflate, R.id.progressBar);
                if (progressBar != null) {
                    i = R.id.recyclerview;
                    RecyclerView recyclerView = (RecyclerView) jg0.l(viewInflate, R.id.recyclerview);
                    if (recyclerView != null) {
                        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) viewInflate;
                        this.C = new o14(coordinatorLayout, linearLayout, dropDownList, progressBar, recyclerView);
                        setContentView(coordinatorLayout);
                        View viewFindViewById = findViewById(R.id.root_coord);
                        viewFindViewById.getClass();
                        o14 o14Var = this.C;
                        if (o14Var == null) {
                            um1.w("binding");
                            throw null;
                        }
                        List listR = ei4.r((LinearLayout) o14Var.b);
                        o14 o14Var2 = this.C;
                        if (o14Var2 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        z51.D(this, viewFindViewById, listR, ei4.r((RecyclerView) o14Var2.e), null, 112);
                        b93 b93Var = new b93(5, this);
                        o14 o14Var3 = this.C;
                        if (o14Var3 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        ((RecyclerView) o14Var3.e).setLayoutManager(new LinearLayoutManager(false));
                        nm0 nm0Var = pp0.a;
                        mk5.T(cb1.a, v22.a, new i5(this, b93Var, (ee0) null, 0), 2);
                        try {
                            j = getPackageManager().getPackageInfo("com.tombayley.volumepanel", 0).firstInstallTime;
                        } catch (PackageManager.NameNotFoundException e) {
                            Log.e("VolumeStyles", "", e);
                            FirebaseCrashlytics.getInstance().recordException(e);
                            j = 0;
                        } catch (DeadObjectException e2) {
                            Log.e("VolumeStyles", "", e2);
                            FirebaseCrashlytics.getInstance().recordException(e2);
                            j = 0;
                        }
                        LinkedList linkedList = new LinkedList();
                        nr0 nr0Var = new nr0(getString(R.string.long_press_open), getString(R.string.long_press_open_item_desc), null, null);
                        nr0Var.a(0, j, "activity_list_long_press_open");
                        linkedList.add(nr0Var);
                        o14 o14Var4 = this.C;
                        if (o14Var4 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        DropDownList dropDownList2 = (DropDownList) o14Var4.c;
                        SharedPreferences sharedPreferences = getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
                        sharedPreferences.getClass();
                        dropDownList2.setPreferences(sharedPreferences);
                        dropDownList2.a(linkedList);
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

    @Override // defpackage.vh
    public final boolean q() {
        j().c();
        return true;
    }

    public final void u(String str) {
        pk pkVar = this.D;
        if (pkVar == null) {
            return;
        }
        LinkedList linkedList = pkVar.f;
        str.getClass();
        LinkedList linkedList2 = pkVar.e;
        linkedList2.clear();
        if (str.length() == 0) {
            linkedList2.addAll(pk.r(linkedList));
        } else {
            Locale locale = Locale.getDefault();
            locale.getClass();
            String lowerCase = str.toLowerCase(locale);
            lowerCase.getClass();
            for (fq2 fq2Var : pk.r(linkedList)) {
                fq2Var.e = false;
                LinkedList linkedList3 = new LinkedList();
                for (o20 o20Var : fq2Var.d) {
                    String lowerCase2 = o20Var.b.toLowerCase(locale);
                    lowerCase2.getClass();
                    if (bs3.N(lowerCase2, lowerCase, false)) {
                        linkedList3.add(o20Var);
                    }
                }
                fq2Var.d = linkedList3;
                if (!linkedList3.isEmpty()) {
                    fq2Var.e = true;
                    linkedList2.add(fq2Var);
                }
            }
        }
        pkVar.d();
    }
}
