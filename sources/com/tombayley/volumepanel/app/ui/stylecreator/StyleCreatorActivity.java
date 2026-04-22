package com.tombayley.volumepanel.app.ui.stylecreator;

import android.accounts.Account;
import android.animation.LayoutTransition;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentContainerView;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.gson.a;
import com.tombayley.bottomnav.BottomNav;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.VolumeApp;
import com.tombayley.volumepanel.app.model.stylecreator.gson.deserializer.LenientTypeAdapterFactory;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import com.tombayley.volumepanel.app.ui.stylecreator.views.PremiumTypeBadge;
import com.tombayley.volumepanel.app.ui.views.FrameLayoutRounded;
import com.tombayley.volumepanel.service.MyAccessibilityService;
import com.tombayley.volumepanel.service.ui.panels.PanelCustom;
import defpackage.a44;
import defpackage.bd1;
import defpackage.bl;
import defpackage.co0;
import defpackage.cw;
import defpackage.di0;
import defpackage.dk0;
import defpackage.e20;
import defpackage.e5;
import defpackage.ei4;
import defpackage.el;
import defpackage.eo2;
import defpackage.ft3;
import defpackage.fw;
import defpackage.gj2;
import defpackage.gw3;
import defpackage.hw;
import defpackage.i13;
import defpackage.jb1;
import defpackage.jc4;
import defpackage.jg0;
import defpackage.ji0;
import defpackage.jo2;
import defpackage.k11;
import defpackage.k24;
import defpackage.kh0;
import defpackage.ki4;
import defpackage.lh0;
import defpackage.lv2;
import defpackage.ly2;
import defpackage.m22;
import defpackage.m51;
import defpackage.m71;
import defpackage.mh1;
import defpackage.n71;
import defpackage.n95;
import defpackage.nl1;
import defpackage.nm4;
import defpackage.ns3;
import defpackage.o4;
import defpackage.o44;
import defpackage.os3;
import defpackage.p60;
import defpackage.ps3;
import defpackage.pv;
import defpackage.q70;
import defpackage.q81;
import defpackage.qc3;
import defpackage.rl5;
import defpackage.rp;
import defpackage.s15;
import defpackage.s42;
import defpackage.sm;
import defpackage.st;
import defpackage.sv;
import defpackage.t22;
import defpackage.t83;
import defpackage.tm1;
import defpackage.tq;
import defpackage.ts3;
import defpackage.u30;
import defpackage.ub1;
import defpackage.uc3;
import defpackage.ul5;
import defpackage.um1;
import defpackage.ut3;
import defpackage.uv;
import defpackage.v5;
import defpackage.vh0;
import defpackage.vk5;
import defpackage.vl5;
import defpackage.vm2;
import defpackage.vo2;
import defpackage.vv;
import defpackage.w61;
import defpackage.wb2;
import defpackage.wn3;
import defpackage.ws3;
import defpackage.x33;
import defpackage.xt3;
import defpackage.xv;
import defpackage.xw;
import defpackage.y2;
import defpackage.ya0;
import defpackage.z51;
import defpackage.z71;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class StyleCreatorActivity extends tq implements View.OnClickListener, p60 {
    public static final /* synthetic */ int P = 0;
    public ws3 C;
    public PanelCustom D;
    public v5 E;
    public sv G;
    public hw H;
    public cw I;
    public MediaPlayer J;
    public co0 N;
    public final el F = new el();
    public final m22 K = new m22(this, 1);
    public final kh0 L = new kh0(this);
    public final rl5 M = new rl5(this);
    public final os3 O = new os3(this);

    public static final void u(StyleCreatorActivity styleCreatorActivity, Class cls, String str) throws IllegalAccessException, InstantiationException {
        w61 w61Var = styleCreatorActivity.m().w;
        if (um1.d(w61Var != null ? w61Var.getClass() : null, cls)) {
            return;
        }
        w61 w61VarY = styleCreatorActivity.y(cls, str);
        n71 n71VarM = styleCreatorActivity.m();
        n71VarM.getClass();
        rp rpVar = new rp(n71VarM);
        if (w61Var != null) {
            rpVar.h(w61Var);
        }
        if (styleCreatorActivity.m().C(str) == null) {
            rpVar.f(R.id.fragment_holder, w61VarY, str, 1);
        }
        m71 m71Var = w61VarY.r;
        if (m71Var != null && m71Var != rpVar.q) {
            y2.e(w61VarY, "Cannot show Fragment attached to a different FragmentManager. Fragment ");
            return;
        }
        rpVar.b(new z71(5, w61VarY));
        rpVar.k(w61VarY);
        rpVar.p = true;
        rpVar.d(false);
    }

    public final ws3 A() {
        ws3 ws3Var = this.C;
        if (ws3Var != null) {
            return ws3Var;
        }
        um1.w("viewModel");
        throw null;
    }

    public final void B(Intent intent) {
        String action;
        String lastPathSegment;
        if (intent == null || (action = intent.getAction()) == null) {
            return;
        }
        Uri data = intent.getData();
        if (action.equals("android.intent.action.VIEW")) {
            if (!um1.d(data != null ? data.getHost() : null, "share-vs.tombayley.dev") || (lastPathSegment = data.getLastPathSegment()) == null) {
                return;
            }
            cw cwVar = new cw(null, this.L, null, lastPathSegment, 5);
            this.I = cwVar;
            n71 n71VarM = m();
            cw cwVar2 = this.I;
            cwVar2.getClass();
            cwVar.g0(n71VarM, cwVar2.x);
        }
    }

    public final void C() {
        SharedPreferences sharedPreferences = getSharedPreferences(lv2.b(this), 0);
        sharedPreferences.getClass();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        ut3 ut3Var = xt3.a;
        ut3 ut3Var2 = ut3.x;
        editorEdit.putString("slider_style", xt3.y(ut3Var2, "slider_style")).apply();
        eo2 eo2Var = eo2.O;
        if (eo2Var != null) {
            eo2Var.j(ut3Var2);
        }
        I();
    }

    public final void D(boolean z) throws IOException {
        v5 v5Var = this.E;
        if (v5Var == null) {
            um1.w("binding");
            throw null;
        }
        this.D = (PanelCustom) ((gj2) v5Var.i).a;
        ji0 ji0VarD = A().d();
        int i = 0;
        try {
            ji0VarD = vl5.C(this);
        } catch (FileNotFoundException unused) {
            bd1 bd1Var = new bd1();
            bd1Var.e.add(new LenientTypeAdapterFactory());
            String strI = bd1Var.a().i(ji0VarD);
            FileOutputStream fileOutputStreamOpenFileOutput = openFileOutput("current_custom_style", 0);
            try {
                byte[] bytes = strI.getBytes(e20.a);
                bytes.getClass();
                fileOutputStreamOpenFileOutput.write(bytes);
                fileOutputStreamOpenFileOutput.close();
            } finally {
            }
        }
        PanelCustom panelCustomZ = z();
        panelCustomZ.W(ji0VarD, z);
        panelCustomZ.g();
        el elVar = this.F;
        elVar.getClass();
        panelCustomZ.setInterceptTouchListener(new bl(i, elVar));
        panelCustomZ.getLayoutParams().height = -2;
        panelCustomZ.b();
        o44 o44Var = o44.a;
        o44 o44Var2 = o44.b;
        o44 o44Var3 = o44.d;
        panelCustomZ.setTypes(ei4.e(o44Var, o44Var2, o44Var3));
        if (z) {
            panelCustomZ.C();
        }
        panelCustomZ.a(true);
        panelCustomZ.s(true, false);
        J();
        z().setAnimateSliderProgressSets(false);
        z().n(6, 10, o44Var);
        z().n(6, 10, o44Var2);
        z().n(6, 10, o44Var3);
        z().setAnimateSliderProgressSets(true);
        v5 v5Var2 = this.E;
        if (v5Var2 != null) {
            ((AppBarLayout) v5Var2.f).setExpanded(true);
        } else {
            um1.w("binding");
            throw null;
        }
    }

    public final void E(GoogleSignInAccount googleSignInAccount, o4 o4Var) {
        pv pvVar = new pv(getString(R.string.title_signing_in_uncancellable_wait));
        pvVar.b0 = false;
        Dialog dialog = pvVar.g0;
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        pvVar.g0(m(), pvVar.x);
        ws3 ws3VarA = A();
        String str = googleSignInAccount.h;
        jo2 jo2Var = new jo2(this, pvVar, o4Var, 19);
        if (str != null) {
            ws3VarA.l.c(str).b(new vm2(15, jo2Var));
            return;
        }
        FirebaseCrashlytics.getInstance().recordException(nm4.h("User sign in token was null.", "VolumeStyles", ""));
        jo2Var.w();
    }

    public final void F() {
        q70 q70Var = VolumeApp.b;
        Application application = getApplication();
        application.getClass();
        jc4 jc4VarN = ei4.n(application);
        boolean zA = ((k11) jc4VarN.d.d).a("show_price_in_buy_button_bottom_sheet");
        String string = jc4VarN.c.getString("sku_cache_price_premium", "");
        sv svVar = new sv(string != null ? string : "", zA, new vh0(this), new m51(27));
        this.G = svVar;
        n71 n71VarM = m();
        sv svVar2 = this.G;
        svVar2.getClass();
        svVar.g0(n71VarM, svVar2.x);
    }

    public final void G(String str, Runnable runnable, co0 co0Var) {
        hw hwVar = new hw(str, new ya0(this, runnable, co0Var, 12), new ns3(this, 3));
        this.H = hwVar;
        n71 n71VarM = m();
        hw hwVar2 = this.H;
        hwVar2.getClass();
        hwVar.g0(n71VarM, hwVar2.x);
    }

    public final void H(String str) {
        xv xvVar = new xv(new ps3(0, this, str), str);
        xvVar.g0(m(), xvVar.x);
    }

    public final void I() {
        boolean z = nl1.y(this) == ut3.x;
        v5 v5Var = this.E;
        if (v5Var != null) {
            ((MaterialButton) v5Var.k).setVisibility(z ? 8 : 0);
        } else {
            um1.w("binding");
            throw null;
        }
    }

    public final void J() {
        if (z().i()) {
            z().getLayoutParams().width = -2;
        } else {
            z().getLayoutParams().width = -1;
        }
        z().requestLayout();
    }

    public final void K() {
        int i;
        boolean z = MyAccessibilityService.A;
        v5 v5Var = this.E;
        if (z) {
            if (v5Var == null) {
                um1.w("binding");
                throw null;
            }
            v5Var.b.setText(getString(R.string.button_service_disable));
            i = R.drawable.ic_stop;
        } else {
            if (v5Var == null) {
                um1.w("binding");
                throw null;
            }
            v5Var.b.setText(getString(R.string.button_service_enable));
            i = R.drawable.ic_play;
        }
        v5 v5Var2 = this.E;
        if (v5Var2 != null) {
            v5Var2.b.setIconResource(i);
        } else {
            um1.w("binding");
            throw null;
        }
    }

    @Override // defpackage.p60
    public final void g(int i) {
    }

    @Override // defpackage.p60
    public final void h(int i, int i2) {
        List<qc3> listZ = m().c.z();
        listZ.getClass();
        for (qc3 qc3Var : listZ) {
            if (qc3Var instanceof p60) {
                ((p60) qc3Var).h(i, i2);
            }
        }
    }

    @Override // defpackage.tq, defpackage.z61, defpackage.n80, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            if (i2 == -1) {
                MyAccessibilityService myAccessibilityService = MyAccessibilityService.z;
                t83.J(this);
            }
            K();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getClass();
        int id = view.getId();
        if (id == R.id.service_start_btn) {
            if (MyAccessibilityService.A) {
                t83.L(this);
            } else {
                t83.K(this);
            }
            K();
            return;
        }
        if (id == R.id.style_apply_btn) {
            C();
            q70 q70Var = VolumeApp.b;
            Application application = getApplication();
            application.getClass();
            if (((k11) ei4.n(application).d.d).a("show_in_app_review_custom_style_apply")) {
                jg0.p(this);
            }
            v5 v5Var = this.E;
            if (v5Var == null) {
                um1.w("binding");
                throw null;
            }
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) v5Var.l;
            int[] iArr = wn3.C;
            wn3.f(coordinatorLayout, coordinatorLayout.getResources().getText(R.string.style_applied), -1).g();
            return;
        }
        int i = 1;
        if (id != R.id.share_btn) {
            if (id == R.id.sign_out_btn) {
                A().n(this, new ns3(this, i));
                return;
            } else {
                if (id == R.id.reset_to_default_btn) {
                    uv uvVar = new uv(getString(R.string.reset_dialog_title), getString(R.string.style_creator_reset_to_default_desc), new ns3(this, 2));
                    uvVar.g0(m(), uvVar.x);
                    return;
                }
                return;
            }
        }
        if (A().f().d() != null) {
            fw fwVar = new fw();
            fwVar.m0 = new ps3(i, fwVar, this, false);
            fwVar.g0(m(), fwVar.x);
        } else {
            String string = getString(R.string.style_creator_sign_in_reason_submit);
            string.getClass();
            H(string);
        }
    }

    @Override // defpackage.tq, defpackage.z61, defpackage.n80, defpackage.m80, android.app.Activity
    public final void onCreate(Bundle bundle) throws IllegalAccessException, InstantiationException, IOException {
        Object obj;
        w61 w61Var;
        int i;
        z51.A(this);
        q70 q70Var = VolumeApp.b;
        Application application = getApplication();
        application.getClass();
        k24 k24Var = new k24(getViewModelStore(), new e5(ei4.n(application), 3), c());
        u30 u30VarA = x33.a(ws3.class);
        String strB = u30VarA.b();
        if (strB == null) {
            xw.l("Local and anonymous classes can not be ViewModels");
            return;
        }
        this.C = (ws3) k24Var.b(u30VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB));
        super.onCreate(bundle);
        final int i2 = 0;
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_style_creator, (ViewGroup) null, false);
        int i3 = R.id.app_bar;
        AppBarLayout appBarLayout = (AppBarLayout) jg0.l(viewInflate, R.id.app_bar);
        if (appBarLayout != null) {
            i3 = R.id.back_btn;
            AppCompatImageView appCompatImageView = (AppCompatImageView) jg0.l(viewInflate, R.id.back_btn);
            if (appCompatImageView != null) {
                i3 = R.id.background_area;
                ConstraintLayout constraintLayout = (ConstraintLayout) jg0.l(viewInflate, R.id.background_area);
                if (constraintLayout != null) {
                    i3 = R.id.bottom_nav;
                    BottomNav bottomNav = (BottomNav) jg0.l(viewInflate, R.id.bottom_nav);
                    if (bottomNav != null) {
                        i3 = R.id.btn_area;
                        if (((LinearLayout) jg0.l(viewInflate, R.id.btn_area)) != null) {
                            i3 = R.id.fragment_holder;
                            if (((FragmentContainerView) jg0.l(viewInflate, R.id.fragment_holder)) != null) {
                                int i4 = R.id.panel_preview_area;
                                if (((LinearLayout) jg0.l(viewInflate, R.id.panel_preview_area)) != null) {
                                    i4 = R.id.panel_style_custom;
                                    View viewL = jg0.l(viewInflate, R.id.panel_style_custom);
                                    if (viewL != null) {
                                        gj2 gj2VarP = gj2.p(viewL);
                                        i4 = R.id.reset_to_default_btn;
                                        MaterialButton materialButton = (MaterialButton) jg0.l(viewInflate, R.id.reset_to_default_btn);
                                        if (materialButton != null) {
                                            ConstraintLayout constraintLayout2 = (ConstraintLayout) viewInflate;
                                            i4 = R.id.root_coord;
                                            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) jg0.l(viewInflate, R.id.root_coord);
                                            if (coordinatorLayout != null) {
                                                i4 = R.id.scroll_card;
                                                FrameLayoutRounded frameLayoutRounded = (FrameLayoutRounded) jg0.l(viewInflate, R.id.scroll_card);
                                                if (frameLayoutRounded != null) {
                                                    i4 = R.id.service_start_btn;
                                                    MaterialButton materialButton2 = (MaterialButton) jg0.l(viewInflate, R.id.service_start_btn);
                                                    if (materialButton2 != null) {
                                                        i4 = R.id.share_btn;
                                                        MaterialButton materialButton3 = (MaterialButton) jg0.l(viewInflate, R.id.share_btn);
                                                        if (materialButton3 != null) {
                                                            i4 = R.id.sign_out_btn;
                                                            MaterialButton materialButton4 = (MaterialButton) jg0.l(viewInflate, R.id.sign_out_btn);
                                                            if (materialButton4 != null) {
                                                                i4 = R.id.style_apply_btn;
                                                                MaterialButton materialButton5 = (MaterialButton) jg0.l(viewInflate, R.id.style_apply_btn);
                                                                if (materialButton5 != null) {
                                                                    i4 = R.id.title;
                                                                    if (((AppCompatTextView) jg0.l(viewInflate, R.id.title)) != null) {
                                                                        i4 = R.id.toolbar_layout;
                                                                        if (((CollapsingToolbarLayout) jg0.l(viewInflate, R.id.toolbar_layout)) != null) {
                                                                            this.E = new v5(constraintLayout2, appBarLayout, appCompatImageView, constraintLayout, bottomNav, gj2VarP, materialButton, coordinatorLayout, frameLayoutRounded, materialButton2, materialButton3, materialButton4, materialButton5);
                                                                            setContentView(constraintLayout2);
                                                                            v5 v5Var = this.E;
                                                                            if (v5Var == null) {
                                                                                um1.w("binding");
                                                                                throw null;
                                                                            }
                                                                            ConstraintLayout constraintLayout3 = (ConstraintLayout) v5Var.d;
                                                                            constraintLayout3.getClass();
                                                                            v5 v5Var2 = this.E;
                                                                            if (v5Var2 == null) {
                                                                                um1.w("binding");
                                                                                throw null;
                                                                            }
                                                                            List listR = ei4.r((ConstraintLayout) v5Var2.e);
                                                                            v5 v5Var3 = this.E;
                                                                            if (v5Var3 == null) {
                                                                                um1.w("binding");
                                                                                throw null;
                                                                            }
                                                                            z51.D(this, constraintLayout3, listR, ei4.r((BottomNav) v5Var3.h), null, 112);
                                                                            v5 v5Var4 = this.E;
                                                                            if (v5Var4 == null) {
                                                                                um1.w("binding");
                                                                                throw null;
                                                                            }
                                                                            LayoutTransition layoutTransition = ((CoordinatorLayout) v5Var4.l).getLayoutTransition();
                                                                            layoutTransition.getClass();
                                                                            t83.C(layoutTransition);
                                                                            final int i5 = 2;
                                                                            A().i().e(this, new t22(new q81(this) { // from class: ms3
                                                                                public final /* synthetic */ StyleCreatorActivity b;

                                                                                {
                                                                                    this.b = this;
                                                                                }

                                                                                @Override // defpackage.q81
                                                                                public final Object invoke(Object obj2) {
                                                                                    int i6 = i2;
                                                                                    y44 y44Var = y44.a;
                                                                                    StyleCreatorActivity styleCreatorActivity = this.b;
                                                                                    switch (i6) {
                                                                                        case 0:
                                                                                            int i7 = StyleCreatorActivity.P;
                                                                                            if (((Boolean) obj2).booleanValue()) {
                                                                                                try {
                                                                                                    sv svVar = styleCreatorActivity.G;
                                                                                                    if (svVar != null) {
                                                                                                        svVar.h0();
                                                                                                    }
                                                                                                } catch (IllegalStateException e) {
                                                                                                    Log.e("VolumeStyles", "", e);
                                                                                                    FirebaseCrashlytics.getInstance().recordException(e);
                                                                                                }
                                                                                                try {
                                                                                                    hw hwVar = styleCreatorActivity.H;
                                                                                                    if (hwVar != null) {
                                                                                                        hwVar.h0();
                                                                                                    }
                                                                                                } catch (IllegalStateException e2) {
                                                                                                    Log.e("VolumeStyles", "", e2);
                                                                                                    FirebaseCrashlytics.getInstance().recordException(e2);
                                                                                                }
                                                                                                styleCreatorActivity.A().e.f();
                                                                                                styleCreatorActivity.A().f.f();
                                                                                                styleCreatorActivity.A().g.f();
                                                                                                styleCreatorActivity.A().h.f();
                                                                                                styleCreatorActivity.A().c();
                                                                                                cw cwVar = styleCreatorActivity.I;
                                                                                                if (cwVar != null) {
                                                                                                    x43 x43Var = cwVar.q0;
                                                                                                    if (x43Var == null) {
                                                                                                        um1.w("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    ((PremiumTypeBadge) x43Var.g).setVisibility(8);
                                                                                                }
                                                                                                break;
                                                                                            }
                                                                                            return y44Var;
                                                                                        case 1:
                                                                                            int i8 = StyleCreatorActivity.P;
                                                                                            if (((List) obj2).contains("premium")) {
                                                                                                qg0.L(styleCreatorActivity, !jg0.q(styleCreatorActivity));
                                                                                            }
                                                                                            return y44Var;
                                                                                        default:
                                                                                            int i9 = StyleCreatorActivity.P;
                                                                                            d42 d42Var = new d42(styleCreatorActivity);
                                                                                            d42Var.y(R.string.purchase_invalid);
                                                                                            d42Var.r(R.string.app_not_licensed_mistake);
                                                                                            ((wa) d42Var.c).m = false;
                                                                                            d42Var.v(android.R.string.ok, null);
                                                                                            d42Var.u(R.string.send_us_email, new n(6, styleCreatorActivity));
                                                                                            d42Var.o();
                                                                                            return y44Var;
                                                                                    }
                                                                                }
                                                                            }, 2));
                                                                            final int i6 = 1;
                                                                            dk0.g(new i13(((st) A().b.a.b).l)).e(this, new t22(new q81(this) { // from class: ms3
                                                                                public final /* synthetic */ StyleCreatorActivity b;

                                                                                {
                                                                                    this.b = this;
                                                                                }

                                                                                @Override // defpackage.q81
                                                                                public final Object invoke(Object obj2) {
                                                                                    int i62 = i6;
                                                                                    y44 y44Var = y44.a;
                                                                                    StyleCreatorActivity styleCreatorActivity = this.b;
                                                                                    switch (i62) {
                                                                                        case 0:
                                                                                            int i7 = StyleCreatorActivity.P;
                                                                                            if (((Boolean) obj2).booleanValue()) {
                                                                                                try {
                                                                                                    sv svVar = styleCreatorActivity.G;
                                                                                                    if (svVar != null) {
                                                                                                        svVar.h0();
                                                                                                    }
                                                                                                } catch (IllegalStateException e) {
                                                                                                    Log.e("VolumeStyles", "", e);
                                                                                                    FirebaseCrashlytics.getInstance().recordException(e);
                                                                                                }
                                                                                                try {
                                                                                                    hw hwVar = styleCreatorActivity.H;
                                                                                                    if (hwVar != null) {
                                                                                                        hwVar.h0();
                                                                                                    }
                                                                                                } catch (IllegalStateException e2) {
                                                                                                    Log.e("VolumeStyles", "", e2);
                                                                                                    FirebaseCrashlytics.getInstance().recordException(e2);
                                                                                                }
                                                                                                styleCreatorActivity.A().e.f();
                                                                                                styleCreatorActivity.A().f.f();
                                                                                                styleCreatorActivity.A().g.f();
                                                                                                styleCreatorActivity.A().h.f();
                                                                                                styleCreatorActivity.A().c();
                                                                                                cw cwVar = styleCreatorActivity.I;
                                                                                                if (cwVar != null) {
                                                                                                    x43 x43Var = cwVar.q0;
                                                                                                    if (x43Var == null) {
                                                                                                        um1.w("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    ((PremiumTypeBadge) x43Var.g).setVisibility(8);
                                                                                                }
                                                                                                break;
                                                                                            }
                                                                                            return y44Var;
                                                                                        case 1:
                                                                                            int i8 = StyleCreatorActivity.P;
                                                                                            if (((List) obj2).contains("premium")) {
                                                                                                qg0.L(styleCreatorActivity, !jg0.q(styleCreatorActivity));
                                                                                            }
                                                                                            return y44Var;
                                                                                        default:
                                                                                            int i9 = StyleCreatorActivity.P;
                                                                                            d42 d42Var = new d42(styleCreatorActivity);
                                                                                            d42Var.y(R.string.purchase_invalid);
                                                                                            d42Var.r(R.string.app_not_licensed_mistake);
                                                                                            ((wa) d42Var.c).m = false;
                                                                                            d42Var.v(android.R.string.ok, null);
                                                                                            d42Var.u(R.string.send_us_email, new n(6, styleCreatorActivity));
                                                                                            d42Var.o();
                                                                                            return y44Var;
                                                                                    }
                                                                                }
                                                                            }, 2));
                                                                            dk0.g(new i13(((st) A().b.a.b).m)).e(this, new t22(new q81(this) { // from class: ms3
                                                                                public final /* synthetic */ StyleCreatorActivity b;

                                                                                {
                                                                                    this.b = this;
                                                                                }

                                                                                @Override // defpackage.q81
                                                                                public final Object invoke(Object obj2) {
                                                                                    int i62 = i5;
                                                                                    y44 y44Var = y44.a;
                                                                                    StyleCreatorActivity styleCreatorActivity = this.b;
                                                                                    switch (i62) {
                                                                                        case 0:
                                                                                            int i7 = StyleCreatorActivity.P;
                                                                                            if (((Boolean) obj2).booleanValue()) {
                                                                                                try {
                                                                                                    sv svVar = styleCreatorActivity.G;
                                                                                                    if (svVar != null) {
                                                                                                        svVar.h0();
                                                                                                    }
                                                                                                } catch (IllegalStateException e) {
                                                                                                    Log.e("VolumeStyles", "", e);
                                                                                                    FirebaseCrashlytics.getInstance().recordException(e);
                                                                                                }
                                                                                                try {
                                                                                                    hw hwVar = styleCreatorActivity.H;
                                                                                                    if (hwVar != null) {
                                                                                                        hwVar.h0();
                                                                                                    }
                                                                                                } catch (IllegalStateException e2) {
                                                                                                    Log.e("VolumeStyles", "", e2);
                                                                                                    FirebaseCrashlytics.getInstance().recordException(e2);
                                                                                                }
                                                                                                styleCreatorActivity.A().e.f();
                                                                                                styleCreatorActivity.A().f.f();
                                                                                                styleCreatorActivity.A().g.f();
                                                                                                styleCreatorActivity.A().h.f();
                                                                                                styleCreatorActivity.A().c();
                                                                                                cw cwVar = styleCreatorActivity.I;
                                                                                                if (cwVar != null) {
                                                                                                    x43 x43Var = cwVar.q0;
                                                                                                    if (x43Var == null) {
                                                                                                        um1.w("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    ((PremiumTypeBadge) x43Var.g).setVisibility(8);
                                                                                                }
                                                                                                break;
                                                                                            }
                                                                                            return y44Var;
                                                                                        case 1:
                                                                                            int i8 = StyleCreatorActivity.P;
                                                                                            if (((List) obj2).contains("premium")) {
                                                                                                qg0.L(styleCreatorActivity, !jg0.q(styleCreatorActivity));
                                                                                            }
                                                                                            return y44Var;
                                                                                        default:
                                                                                            int i9 = StyleCreatorActivity.P;
                                                                                            d42 d42Var = new d42(styleCreatorActivity);
                                                                                            d42Var.y(R.string.purchase_invalid);
                                                                                            d42Var.r(R.string.app_not_licensed_mistake);
                                                                                            ((wa) d42Var.c).m = false;
                                                                                            d42Var.v(android.R.string.ok, null);
                                                                                            d42Var.u(R.string.send_us_email, new n(6, styleCreatorActivity));
                                                                                            d42Var.o();
                                                                                            return y44Var;
                                                                                    }
                                                                                }
                                                                            }, 2));
                                                                            A().f().e(this, this.K);
                                                                            ws3 ws3VarA = A();
                                                                            os3 os3Var = this.O;
                                                                            os3Var.getClass();
                                                                            Context applicationContext = getApplicationContext();
                                                                            applicationContext.getClass();
                                                                            ws3VarA.t = vk5.j(applicationContext);
                                                                            ji0 ji0VarD = ws3VarA.d();
                                                                            bd1 bd1Var = new bd1();
                                                                            bd1Var.e.add(new LenientTypeAdapterFactory());
                                                                            a aVarA = bd1Var.a();
                                                                            ws3VarA.u = (Map) aVarA.d(aVarA.i(ji0VarD), new a44(new di0().b));
                                                                            GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.p;
                                                                            new HashSet();
                                                                            new HashMap();
                                                                            n95.j(googleSignInOptions);
                                                                            HashSet hashSet = new HashSet(googleSignInOptions.g);
                                                                            boolean z = googleSignInOptions.j;
                                                                            boolean z2 = googleSignInOptions.k;
                                                                            String str = googleSignInOptions.l;
                                                                            Account account = googleSignInOptions.h;
                                                                            String str2 = googleSignInOptions.m;
                                                                            HashMap mapB = GoogleSignInOptions.b(googleSignInOptions.n);
                                                                            String str3 = googleSignInOptions.o;
                                                                            n95.g("925834417062-sqmncc6t3lh1sckogt0cra9j1tpm8l21.apps.googleusercontent.com");
                                                                            n95.d("two different server client ids provided", str == null || str.equals("925834417062-sqmncc6t3lh1sckogt0cra9j1tpm8l21.apps.googleusercontent.com"));
                                                                            hashSet.add(GoogleSignInOptions.q);
                                                                            if (hashSet.contains(GoogleSignInOptions.t)) {
                                                                                Scope scope = GoogleSignInOptions.s;
                                                                                if (hashSet.contains(scope)) {
                                                                                    hashSet.remove(scope);
                                                                                }
                                                                            }
                                                                            if (account == null || !hashSet.isEmpty()) {
                                                                                hashSet.add(GoogleSignInOptions.r);
                                                                            }
                                                                            GoogleSignInOptions googleSignInOptions2 = new GoogleSignInOptions(3, new ArrayList(hashSet), account, true, z, z2, "925834417062-sqmncc6t3lh1sckogt0cra9j1tpm8l21.apps.googleusercontent.com", str2, mapB, str3);
                                                                            ly2 ly2Var = sm.a;
                                                                            ul5 ul5Var = new ul5(13);
                                                                            Looper mainLooper = getMainLooper();
                                                                            n95.k(mainLooper, "Looper must not be null.");
                                                                            ws3VarA.m = new ub1(this, this, ly2Var, googleSignInOptions2, new jb1(ul5Var, mainLooper));
                                                                            wb2 wb2VarF = ws3VarA.f();
                                                                            s15 s15VarI = s15.I(applicationContext);
                                                                            synchronized (s15VarI) {
                                                                                obj = (GoogleSignInAccount) s15VarI.c;
                                                                            }
                                                                            wb2VarF.j(obj);
                                                                            ws3VarA.i = new co0("ca-app-pub-3982333830511491/8972091677", this, os3Var);
                                                                            ws3VarA.j = new co0("ca-app-pub-3982333830511491/9312918741", this, os3Var);
                                                                            SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
                                                                            sharedPreferences.getClass();
                                                                            int i7 = 26;
                                                                            ws3VarA.k = new s42(i7, sharedPreferences);
                                                                            D(false);
                                                                            w61 w61VarY = y(ft3.class, "style_feed");
                                                                            w61 w61VarY2 = y(ts3.class, "style_creator");
                                                                            String stringExtra = getIntent().getStringExtra("extra_frag_tag");
                                                                            if (stringExtra == null) {
                                                                                stringExtra = "style_feed";
                                                                            }
                                                                            boolean zEquals = stringExtra.equals("style_creator");
                                                                            v5 v5Var5 = this.E;
                                                                            if (zEquals) {
                                                                                if (v5Var5 == null) {
                                                                                    um1.w("binding");
                                                                                    throw null;
                                                                                }
                                                                                ((BottomNav) v5Var5.h).c(1);
                                                                                w61Var = w61VarY2;
                                                                            } else {
                                                                                if (v5Var5 == null) {
                                                                                    um1.w("binding");
                                                                                    throw null;
                                                                                }
                                                                                ((BottomNav) v5Var5.h).c(0);
                                                                                w61Var = w61VarY;
                                                                            }
                                                                            w61 w61Var2 = stringExtra.equals("style_creator") ? w61VarY : w61VarY2;
                                                                            n71 n71VarM = m();
                                                                            n71VarM.getClass();
                                                                            rp rpVar = new rp(n71VarM);
                                                                            if (m().C(w61VarY2.x) == null) {
                                                                                i = R.id.fragment_holder;
                                                                                rpVar.f(R.id.fragment_holder, w61VarY2, "style_creator", 1);
                                                                            } else {
                                                                                i = R.id.fragment_holder;
                                                                            }
                                                                            if (m().C(w61VarY.x) == null) {
                                                                                rpVar.f(i, w61VarY, "style_feed", 1);
                                                                            }
                                                                            rpVar.h(w61Var2);
                                                                            rpVar.k(w61Var);
                                                                            rpVar.d(false);
                                                                            v5 v5Var6 = this.E;
                                                                            if (v5Var6 == null) {
                                                                                um1.w("binding");
                                                                                throw null;
                                                                            }
                                                                            ((BottomNav) v5Var6.h).setOnNavItemSelectedListener(new lh0(this));
                                                                            el elVar = this.F;
                                                                            v5 v5Var7 = this.E;
                                                                            if (v5Var7 == null) {
                                                                                um1.w("binding");
                                                                                throw null;
                                                                            }
                                                                            AppBarLayout appBarLayout2 = (AppBarLayout) v5Var7.f;
                                                                            if (v5Var7 == null) {
                                                                                um1.w("binding");
                                                                                throw null;
                                                                            }
                                                                            elVar.b(appBarLayout2, (FrameLayoutRounded) v5Var7.m);
                                                                            K();
                                                                            I();
                                                                            MediaPlayer mediaPlayerCreate = MediaPlayer.create(this, R.raw.pop);
                                                                            mediaPlayerCreate.getClass();
                                                                            this.J = mediaPlayerCreate;
                                                                            GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) A().f().d();
                                                                            if (A().f().d() != null) {
                                                                                A();
                                                                                SharedPreferences sharedPreferences2 = getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
                                                                                sharedPreferences2.getClass();
                                                                                if (!sharedPreferences2.getBoolean("has_created_user_on_server", false) && googleSignInAccount != null) {
                                                                                    E(googleSignInAccount, null);
                                                                                }
                                                                            }
                                                                            if (bundle == null) {
                                                                                B(getIntent());
                                                                            }
                                                                            SharedPreferences sharedPreferences3 = getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
                                                                            sharedPreferences3.getClass();
                                                                            sharedPreferences3.edit().putBoolean("show_custom_style_item", true).apply();
                                                                            SharedPreferences sharedPreferences4 = getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
                                                                            sharedPreferences4.getClass();
                                                                            sharedPreferences4.edit().putBoolean("allow_style_creator", true).apply();
                                                                            v5 v5Var8 = this.E;
                                                                            if (v5Var8 == null) {
                                                                                um1.w("binding");
                                                                                throw null;
                                                                            }
                                                                            ((AppCompatImageView) v5Var8.g).setOnClickListener(new vv(i7, this));
                                                                            v5 v5Var9 = this.E;
                                                                            if (v5Var9 == null) {
                                                                                um1.w("binding");
                                                                                throw null;
                                                                            }
                                                                            v5Var9.b.setOnClickListener(this);
                                                                            v5 v5Var10 = this.E;
                                                                            if (v5Var10 == null) {
                                                                                um1.w("binding");
                                                                                throw null;
                                                                            }
                                                                            ((MaterialButton) v5Var10.k).setOnClickListener(this);
                                                                            v5 v5Var11 = this.E;
                                                                            if (v5Var11 == null) {
                                                                                um1.w("binding");
                                                                                throw null;
                                                                            }
                                                                            v5Var11.c.setOnClickListener(this);
                                                                            v5 v5Var12 = this.E;
                                                                            if (v5Var12 == null) {
                                                                                um1.w("binding");
                                                                                throw null;
                                                                            }
                                                                            ((MaterialButton) v5Var12.j).setOnClickListener(this);
                                                                            v5 v5Var13 = this.E;
                                                                            if (v5Var13 == null) {
                                                                                um1.w("binding");
                                                                                throw null;
                                                                            }
                                                                            v5Var13.a.setOnClickListener(this);
                                                                            if (getResources().getConfiguration().getLayoutDirection() == 1) {
                                                                                v5 v5Var14 = this.E;
                                                                                if (v5Var14 == null) {
                                                                                    um1.w("binding");
                                                                                    throw null;
                                                                                }
                                                                                ((AppCompatImageView) v5Var14.g).setRotation(180.0f);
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
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                i3 = i4;
                            }
                        }
                    }
                }
            }
        }
        ki4.q("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // defpackage.vh, defpackage.z61, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        z().d();
    }

    @Override // defpackage.n80, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        B(intent);
    }

    @Override // defpackage.z61, android.app.Activity
    public final void onPause() {
        super.onPause();
        z().w(false);
    }

    @Override // defpackage.z61, android.app.Activity
    public final void onResume() {
        super.onResume();
        z().w(true);
        A().l();
    }

    @Override // defpackage.tq
    public final gw3 r() {
        TypedValue typedValue = new TypedValue();
        getTheme().resolveAttribute(R.attr.colorBackgroundHighlight, typedValue, true);
        int i = typedValue.data;
        return new gw3(i, i, new uc3(25));
    }

    @Override // defpackage.tq
    public final void t() {
        if (A().h()) {
            return;
        }
        A().e.a(this);
        A().f.a(this);
        A().g.a(this);
        A().h.a(this);
        A().e.j(this);
        A().f.j(this);
        A().g.j(this);
        A().h.j(this);
        co0 co0Var = A().i;
        if (co0Var == null) {
            um1.w("styleFeedApplyRewardedAdController");
            throw null;
        }
        co0Var.h();
        co0 co0Var2 = A().j;
        if (co0Var2 != null) {
            co0Var2.h();
        } else {
            um1.w("styleCreatorRewardedAdController");
            throw null;
        }
    }

    public final void v(ji0 ji0Var) {
        bd1 bd1Var = new bd1();
        bd1Var.e.add(new LenientTypeAdapterFactory());
        String strI = bd1Var.a().i(ji0Var);
        FileOutputStream fileOutputStreamOpenFileOutput = openFileOutput("current_custom_style", 0);
        try {
            byte[] bytes = strI.getBytes(e20.a);
            bytes.getClass();
            fileOutputStreamOpenFileOutput.write(bytes);
            fileOutputStreamOpenFileOutput.close();
            ts3 ts3Var = (ts3) um1.l(this, ts3.class);
            if (ts3Var != null) {
                List<qc3> listZ = ts3Var.p().c.z();
                listZ.getClass();
                for (qc3 qc3Var : listZ) {
                    qc3Var.getClass();
                    ((mh1) qc3Var).d(ji0Var);
                }
            }
            D(true);
            eo2 eo2Var = eo2.O;
            vo2 vo2VarC = eo2Var != null ? eo2Var.g().c() : null;
            PanelCustom panelCustom = vo2VarC instanceof PanelCustom ? (PanelCustom) vo2VarC : null;
            if (panelCustom != null) {
                panelCustom.W(ji0Var, true);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                t83.g(fileOutputStreamOpenFileOutput, th);
                throw th2;
            }
        }
    }

    public final void w(q81 q81Var, boolean z) {
        q81Var.invoke(z());
        eo2 eo2Var = eo2.O;
        vo2 vo2VarC = eo2Var != null ? eo2Var.g().c() : null;
        PanelCustom panelCustom = vo2VarC instanceof PanelCustom ? (PanelCustom) vo2VarC : null;
        if (panelCustom != null) {
            q81Var.invoke(panelCustom);
        }
        if (!z) {
            return;
        }
        ji0 customStyleData = z().getCustomStyleData();
        customStyleData.getClass();
        bd1 bd1Var = new bd1();
        bd1Var.e.add(new LenientTypeAdapterFactory());
        String strI = bd1Var.a().i(customStyleData);
        FileOutputStream fileOutputStreamOpenFileOutput = openFileOutput("current_custom_style", 0);
        try {
            byte[] bytes = strI.getBytes(e20.a);
            bytes.getClass();
            fileOutputStreamOpenFileOutput.write(bytes);
            fileOutputStreamOpenFileOutput.close();
        } finally {
        }
    }

    public final ji0 x() {
        return this.D != null ? z().getCustomStyleData() : vl5.C(this);
    }

    public final w61 y(Class cls, String str) throws IllegalAccessException, InstantiationException {
        w61 w61VarC = m().C(str);
        if (w61VarC != null) {
            return w61VarC;
        }
        Object objNewInstance = cls.newInstance();
        objNewInstance.getClass();
        return (w61) objNewInstance;
    }

    public final PanelCustom z() {
        PanelCustom panelCustom = this.D;
        if (panelCustom != null) {
            return panelCustom;
        }
        um1.w("panelStyleCustom");
        throw null;
    }
}
