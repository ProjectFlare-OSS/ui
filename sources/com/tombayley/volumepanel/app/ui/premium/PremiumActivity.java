package com.tombayley.volumepanel.app.ui.premium;

import android.app.Application;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.button.MaterialButton;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.VolumeApp;
import com.tombayley.volumepanel.app.ui.premium.PremiumActivity;
import defpackage.bs3;
import defpackage.dk0;
import defpackage.e5;
import defpackage.ei4;
import defpackage.gj2;
import defpackage.i13;
import defpackage.i31;
import defpackage.jc4;
import defpackage.jg0;
import defpackage.jw2;
import defpackage.k11;
import defpackage.k24;
import defpackage.ki4;
import defpackage.kt;
import defpackage.ly2;
import defpackage.q70;
import defpackage.q81;
import defpackage.st;
import defpackage.t22;
import defpackage.tq;
import defpackage.u30;
import defpackage.ud4;
import defpackage.um1;
import defpackage.ve4;
import defpackage.we4;
import defpackage.x33;
import defpackage.xw;
import defpackage.ye4;
import defpackage.z04;
import defpackage.z51;
import defpackage.ze4;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PremiumActivity extends tq implements View.OnClickListener {
    public static final /* synthetic */ int E = 0;
    public jw2 C;
    public ly2 D;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getClass();
        if (view.getId() == R.id.buy_btn) {
            jw2 jw2Var = this.C;
            if (jw2Var != null) {
                jw2Var.b.a(this, "premium");
            } else {
                um1.w("viewModel");
                throw null;
            }
        }
    }

    @Override // defpackage.tq, defpackage.z61, defpackage.n80, defpackage.m80, android.app.Activity
    public final void onCreate(Bundle bundle) {
        z51.z(this);
        q70 q70Var = VolumeApp.b;
        Application application = getApplication();
        application.getClass();
        final int i = 2;
        k24 k24Var = new k24(getViewModelStore(), new e5(ei4.n(application), 2), c());
        u30 u30VarA = x33.a(jw2.class);
        String strB = u30VarA.b();
        if (strB == null) {
            xw.l("Local and anonymous classes can not be ViewModels");
            return;
        }
        this.C = (jw2) k24Var.b(u30VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB));
        super.onCreate(bundle);
        final int i2 = 0;
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_premium, (ViewGroup) null, false);
        int i3 = R.id.background_dots;
        if (((AppCompatImageView) jg0.l(viewInflate, R.id.background_dots)) != null) {
            i3 = R.id.buy_btn;
            MaterialButton materialButton = (MaterialButton) jg0.l(viewInflate, R.id.buy_btn);
            if (materialButton != null) {
                i3 = R.id.frameLayout;
                if (((FrameLayout) jg0.l(viewInflate, R.id.frameLayout)) != null) {
                    i3 = R.id.premium_features_icon;
                    if (((AppCompatImageView) jg0.l(viewInflate, R.id.premium_features_icon)) != null) {
                        i3 = R.id.premium_features_title;
                        if (((TextView) jg0.l(viewInflate, R.id.premium_features_title)) != null) {
                            i3 = R.id.premium_item_list;
                            if (((LinearLayout) jg0.l(viewInflate, R.id.premium_item_list)) != null) {
                                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) viewInflate;
                                this.D = new ly2(coordinatorLayout, materialButton, coordinatorLayout);
                                setContentView(coordinatorLayout);
                                ly2 ly2Var = this.D;
                                if (ly2Var == null) {
                                    um1.w("binding");
                                    throw null;
                                }
                                CoordinatorLayout coordinatorLayout2 = (CoordinatorLayout) ly2Var.c;
                                coordinatorLayout2.getClass();
                                z51.D(this, coordinatorLayout2, null, null, new gj2(this), 60);
                                Drawable drawable = getDrawable(R.drawable.ic_close);
                                int color = getColor(R.color.theme_dark_text);
                                if (drawable != null) {
                                    drawable.setColorFilter(color, PorterDuff.Mode.SRC_ATOP);
                                }
                                ud4 ud4VarP = p();
                                ud4VarP.getClass();
                                z04 z04Var = (z04) ud4VarP.e;
                                z04Var.f = drawable;
                                int i4 = z04Var.b & 4;
                                Toolbar toolbar = z04Var.a;
                                if (i4 != 0) {
                                    if (drawable == null) {
                                        drawable = z04Var.o;
                                    }
                                    toolbar.setNavigationIcon(drawable);
                                } else {
                                    toolbar.setNavigationIcon((Drawable) null);
                                }
                                Window window = getWindow();
                                window.getClass();
                                gj2 gj2Var = new gj2(window.getDecorView());
                                int i5 = Build.VERSION.SDK_INT;
                                (i5 >= 35 ? new ze4(window, gj2Var) : i5 >= 30 ? new ye4(window, gj2Var) : i5 >= 26 ? new we4(window, gj2Var) : new ve4(window, gj2Var)).g0(false);
                                Application application2 = getApplication();
                                application2.getClass();
                                boolean zA = ((k11) ei4.n(application2).d.d).a("show_price_in_buy_button");
                                ly2 ly2Var2 = this.D;
                                if (ly2Var2 == null) {
                                    um1.w("binding");
                                    throw null;
                                }
                                ((MaterialButton) ly2Var2.b).setOnClickListener(this);
                                ly2 ly2Var3 = this.D;
                                final int i6 = 1;
                                if (zA) {
                                    if (ly2Var3 == null) {
                                        um1.w("binding");
                                        throw null;
                                    }
                                    MaterialButton materialButton2 = (MaterialButton) ly2Var3.b;
                                    jw2 jw2Var = this.C;
                                    if (jw2Var == null) {
                                        um1.w("viewModel");
                                        throw null;
                                    }
                                    jc4 jc4Var = jw2Var.b;
                                    jc4Var.getClass();
                                    String string = jc4Var.c.getString("sku_cache_price_premium", "");
                                    String str = string != null ? string : "";
                                    if (bs3.U(str)) {
                                        str = "...";
                                    }
                                    materialButton2.setText(str);
                                    jw2 jw2Var2 = this.C;
                                    if (jw2Var2 == null) {
                                        um1.w("viewModel");
                                        throw null;
                                    }
                                    jc4 jc4Var2 = jw2Var2.b;
                                    jc4Var2.getClass();
                                    Object obj = ((st) jc4Var2.a.b).h.get("premium");
                                    obj.getClass();
                                    dk0.g(new kt(i6, (i31) obj)).e(this, new t22(new q81(this) { // from class: gw2
                                        public final /* synthetic */ PremiumActivity b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // defpackage.q81
                                        public final Object invoke(Object obj2) {
                                            int i7 = i2;
                                            y44 y44Var = y44.a;
                                            PremiumActivity premiumActivity = this.b;
                                            switch (i7) {
                                                case 0:
                                                    String str2 = (String) obj2;
                                                    ly2 ly2Var4 = premiumActivity.D;
                                                    if (ly2Var4 != null) {
                                                        ((MaterialButton) ly2Var4.b).setText(str2);
                                                        return y44Var;
                                                    }
                                                    um1.w("binding");
                                                    throw null;
                                                case 1:
                                                    int i8 = PremiumActivity.E;
                                                    if (((List) obj2).contains("premium")) {
                                                        premiumActivity.setResult(-1);
                                                        premiumActivity.finish();
                                                    }
                                                    return y44Var;
                                                default:
                                                    int i9 = PremiumActivity.E;
                                                    d42 d42Var = new d42(premiumActivity);
                                                    d42Var.y(R.string.purchase_invalid);
                                                    d42Var.r(R.string.app_not_licensed_mistake);
                                                    ((wa) d42Var.c).m = false;
                                                    d42Var.v(android.R.string.ok, null);
                                                    d42Var.u(R.string.send_us_email, new n(6, premiumActivity));
                                                    d42Var.o();
                                                    return y44Var;
                                            }
                                        }
                                    }, 1));
                                } else {
                                    if (ly2Var3 == null) {
                                        um1.w("binding");
                                        throw null;
                                    }
                                    ((MaterialButton) ly2Var3.b).setText(R.string.premium_upgrade);
                                }
                                jw2 jw2Var3 = this.C;
                                if (jw2Var3 == null) {
                                    um1.w("viewModel");
                                    throw null;
                                }
                                dk0.g(new i13(((st) jw2Var3.b.a.b).l)).e(this, new t22(new q81(this) { // from class: gw2
                                    public final /* synthetic */ PremiumActivity b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // defpackage.q81
                                    public final Object invoke(Object obj2) {
                                        int i7 = i6;
                                        y44 y44Var = y44.a;
                                        PremiumActivity premiumActivity = this.b;
                                        switch (i7) {
                                            case 0:
                                                String str2 = (String) obj2;
                                                ly2 ly2Var4 = premiumActivity.D;
                                                if (ly2Var4 != null) {
                                                    ((MaterialButton) ly2Var4.b).setText(str2);
                                                    return y44Var;
                                                }
                                                um1.w("binding");
                                                throw null;
                                            case 1:
                                                int i8 = PremiumActivity.E;
                                                if (((List) obj2).contains("premium")) {
                                                    premiumActivity.setResult(-1);
                                                    premiumActivity.finish();
                                                }
                                                return y44Var;
                                            default:
                                                int i9 = PremiumActivity.E;
                                                d42 d42Var = new d42(premiumActivity);
                                                d42Var.y(R.string.purchase_invalid);
                                                d42Var.r(R.string.app_not_licensed_mistake);
                                                ((wa) d42Var.c).m = false;
                                                d42Var.v(android.R.string.ok, null);
                                                d42Var.u(R.string.send_us_email, new n(6, premiumActivity));
                                                d42Var.o();
                                                return y44Var;
                                        }
                                    }
                                }, 1));
                                jw2 jw2Var4 = this.C;
                                if (jw2Var4 != null) {
                                    dk0.g(new i13(((st) jw2Var4.b.a.b).m)).e(this, new t22(new q81(this) { // from class: gw2
                                        public final /* synthetic */ PremiumActivity b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // defpackage.q81
                                        public final Object invoke(Object obj2) {
                                            int i7 = i;
                                            y44 y44Var = y44.a;
                                            PremiumActivity premiumActivity = this.b;
                                            switch (i7) {
                                                case 0:
                                                    String str2 = (String) obj2;
                                                    ly2 ly2Var4 = premiumActivity.D;
                                                    if (ly2Var4 != null) {
                                                        ((MaterialButton) ly2Var4.b).setText(str2);
                                                        return y44Var;
                                                    }
                                                    um1.w("binding");
                                                    throw null;
                                                case 1:
                                                    int i8 = PremiumActivity.E;
                                                    if (((List) obj2).contains("premium")) {
                                                        premiumActivity.setResult(-1);
                                                        premiumActivity.finish();
                                                    }
                                                    return y44Var;
                                                default:
                                                    int i9 = PremiumActivity.E;
                                                    d42 d42Var = new d42(premiumActivity);
                                                    d42Var.y(R.string.purchase_invalid);
                                                    d42Var.r(R.string.app_not_licensed_mistake);
                                                    ((wa) d42Var.c).m = false;
                                                    d42Var.v(android.R.string.ok, null);
                                                    d42Var.u(R.string.send_us_email, new n(6, premiumActivity));
                                                    d42Var.o();
                                                    return y44Var;
                                            }
                                        }
                                    }, 1));
                                    return;
                                } else {
                                    um1.w("viewModel");
                                    throw null;
                                }
                            }
                        }
                    }
                }
            }
        }
        ki4.q("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // defpackage.vh
    public final boolean q() {
        j().c();
        return true;
    }

    @Override // defpackage.tq
    public final boolean s() {
        return false;
    }
}
