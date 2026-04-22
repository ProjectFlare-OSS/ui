package com.tombayley.volumepanel.app.ui.shortcutpicker;

import android.app.Application;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tombayley.dropdowntipslist.DropDownList;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.VolumeApp;
import defpackage.as4;
import defpackage.dk0;
import defpackage.e5;
import defpackage.ei4;
import defpackage.f5;
import defpackage.h;
import defpackage.jg0;
import defpackage.k24;
import defpackage.ki4;
import defpackage.nm4;
import defpackage.nr0;
import defpackage.o;
import defpackage.p4;
import defpackage.q70;
import defpackage.ra;
import defpackage.tm1;
import defpackage.tq;
import defpackage.u30;
import defpackage.um1;
import defpackage.ut3;
import defpackage.x33;
import defpackage.xt3;
import defpackage.xw;
import defpackage.ye2;
import defpackage.z51;
import java.util.ArrayList;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ActionPickerActivity extends tq {
    public static final /* synthetic */ int G = 0;
    public f5 C;
    public p4 D;
    public String E = "";
    public final ye2 F = new ye2(3, this);

    @Override // defpackage.tq, defpackage.z61, defpackage.n80, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            if (i2 != -1) {
                return;
            }
            setResult(-1, intent != null ? intent.putExtra("extra_payload", this.E) : null);
            finish();
            return;
        }
        if (i == 2) {
            if (i2 != -1) {
                return;
            }
            setResult(-1, new Intent().putExtra("extra_list_data_item", 5).putExtra("extra_payload", this.E));
            finish();
            return;
        }
        if (i == 3) {
            if (i2 != -1) {
                return;
            }
            setResult(-1, intent != null ? intent.putExtra("extra_payload", this.E) : null);
            finish();
            return;
        }
        if (i == 4 && i2 == -1) {
            setResult(-1, new Intent("result_action").putExtra("extra_list_data_item", 22).putExtra("extra_payload", this.E));
            finish();
        }
    }

    @Override // defpackage.tq, defpackage.z61, defpackage.n80, defpackage.m80, android.app.Activity
    public final void onCreate(Bundle bundle) {
        long j;
        z51.z(this);
        q70 q70Var = VolumeApp.b;
        Application application = getApplication();
        application.getClass();
        k24 k24Var = new k24(getViewModelStore(), new e5(ei4.n(application), 0), c());
        u30 u30VarA = x33.a(f5.class);
        String strB = u30VarA.b();
        if (strB == null) {
            xw.l("Local and anonymous classes can not be ViewModels");
            return;
        }
        this.C = (f5) k24Var.b(u30VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB));
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_action_picker, (ViewGroup) null, false);
        int i = R.id.content;
        LinearLayout linearLayout = (LinearLayout) jg0.l(viewInflate, R.id.content);
        if (linearLayout != null) {
            i = R.id.drop_down_list;
            DropDownList dropDownList = (DropDownList) jg0.l(viewInflate, R.id.drop_down_list);
            if (dropDownList != null) {
                i = R.id.recyclerview;
                RecyclerView recyclerView = (RecyclerView) jg0.l(viewInflate, R.id.recyclerview);
                if (recyclerView != null) {
                    CoordinatorLayout coordinatorLayout = (CoordinatorLayout) viewInflate;
                    setContentView(coordinatorLayout);
                    coordinatorLayout.getClass();
                    z51.D(this, coordinatorLayout, ei4.r(linearLayout), ei4.r(recyclerView), null, 112);
                    recyclerView.setLayoutManager(new LinearLayoutManager(false));
                    int i2 = 1;
                    boolean booleanExtra = getIntent().getBooleanExtra("extra_allow_apps_and_shortcuts", true);
                    String stringExtra = getIntent().getStringExtra("extra_payload");
                    if (stringExtra == null) {
                        stringExtra = "";
                    }
                    this.E = stringExtra;
                    ut3 ut3Var = (ut3) getIntent().getSerializableExtra("extra_style");
                    if (ut3Var == null) {
                        ut3Var = xt3.a;
                    }
                    ArrayList arrayListK = as4.k(ut3Var, booleanExtra);
                    ye2 ye2Var = this.F;
                    TypedValue typedValue = new TypedValue();
                    getTheme().resolveAttribute(R.attr.colorTextSecondary, typedValue, true);
                    p4 p4Var = new p4(arrayListK, ye2Var, typedValue.data);
                    this.D = p4Var;
                    recyclerView.setAdapter(p4Var);
                    SharedPreferences sharedPreferences = getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
                    sharedPreferences.getClass();
                    dropDownList.setPreferences(sharedPreferences);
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
                    int i3 = 3;
                    try {
                        Class<?> cls = Class.forName("android.os.SystemProperties");
                        String str = (String) cls.getMethod("get", String.class).invoke(cls, "ro.miui.ui.version.code");
                        if (str != null && str.length() != 0 && Build.VERSION.SDK_INT >= 28) {
                            nr0 nr0Var = new nr0(getString(R.string.miui_11_app_background_permission_title), getString(R.string.miui_11_app_background_permission_desc), getString(android.R.string.ok), new ra(i3));
                            nr0Var.a(0, j, "tip_action_list_miui_open_apps_background");
                            linkedList.add(nr0Var);
                        }
                    } catch (Exception e3) {
                        nm4.n("VolumeStyles", "", e3, e3);
                    }
                    dropDownList.a(linkedList);
                    f5 f5Var = this.C;
                    if (f5Var == null) {
                        um1.w("viewModel");
                        throw null;
                    }
                    dk0.g(f5Var.b.b()).e(this, new o(new h(i3, this), i2));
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

    @Override // defpackage.vh
    public final boolean q() {
        j().c();
        return true;
    }
}
