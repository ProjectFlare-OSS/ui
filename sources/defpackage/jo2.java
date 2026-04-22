package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.work.impl.WorkDatabase_Impl;
import com.airbnb.lottie.LottieAnimationView;
import com.github.ybq.android.spinkit.SpinKitView;
import com.google.android.gms.common.SignInButton;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.snackbar.SnackbarContentLayout;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.hanks.htextview.evaporate.EvaporateTextView;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import com.tombayley.volumepanel.service.ui.panels.PanelOneUi3Expanded;
import com.tombayley.volumepanel.service.ui.panels.PanelOxygenOs;
import com.tombayley.volumepanel.service.ui.panels.PanelParanoid;
import com.tombayley.volumepanel.service.ui.panels.PanelRealme;
import com.tombayley.volumepanel.service.ui.panels.PanelVivo;
import com.tombayley.volumepanel.service.ui.panels.PanelWave;
import com.tombayley.volumepanel.service.ui.panels.PanelWindows10;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperOneUi3;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperOxygenOs;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperParanoid;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperRealme;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperVivo;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperWave;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperWindows10;
import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.security.GeneralSecurityException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jo2 implements om3, xy0, wy0, bz, zb1 {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;

    public jo2(int i) {
        this.a = i;
        switch (i) {
            case 18:
                this.c = new AtomicReference(w22.g);
                this.b = new Object();
                break;
            default:
                c11 c11Var = c11.a;
                Boolean bool = Boolean.TRUE;
                this.c = rd.b(bool);
                this.b = new q70();
                gm2 gm2Var = new gm2("validate_order_id", bool);
                gm2 gm2Var2 = new gm2("ads_init_delay_seconds", 5L);
                gm2 gm2Var3 = new gm2("show_style_picker_ads", bool);
                gm2 gm2Var4 = new gm2("show_style_settings_ads", bool);
                gm2 gm2Var5 = new gm2("show_style_feed_ads", bool);
                gm2 gm2Var6 = new gm2("show_style_creator_slider_ads", bool);
                gm2 gm2Var7 = new gm2("show_style_creator_wrapper_ads", bool);
                gm2 gm2Var8 = new gm2("show_style_creator_panel_ads", bool);
                gm2 gm2Var9 = new gm2("show_interstitials", bool);
                gm2 gm2Var10 = new gm2("min_seconds_between_interstitial_ads", 30);
                Boolean bool2 = Boolean.FALSE;
                Map mapM = y32.M(gm2Var, gm2Var2, gm2Var3, gm2Var4, gm2Var5, gm2Var6, gm2Var7, gm2Var8, gm2Var9, gm2Var10, new gm2("show_in_app_review_style_change", bool2), new gm2("show_in_app_review_custom_style_apply", bool2), new gm2("show_in_app_review_after_purchase", bool2), new gm2("show_rate_dialog", bool), new gm2("show_price_in_buy_button", bool), new gm2("show_price_in_buy_button_bottom_sheet", bool));
                a11 a11VarB = a11.b();
                a11VarB.a();
                k11 k11VarA = ((d53) a11VarB.d.a(d53.class)).a();
                k11VarA.getClass();
                sx sxVar = new sx();
                sxVar.a = 3600L;
                sx sxVar2 = new sx();
                sxVar2.a = sxVar.a;
                Executor executor = k11VarA.b;
                wx4.q(new pa0(1, k11VarA, sxVar2), executor);
                HashMap map = new HashMap();
                for (Map.Entry entry : mapM.entrySet()) {
                    Object value = entry.getValue();
                    if (value instanceof byte[]) {
                        map.put((String) entry.getKey(), new String((byte[]) value));
                    } else {
                        map.put((String) entry.getKey(), value.toString());
                    }
                }
                try {
                    sa0 sa0VarC = ta0.c();
                    sa0VarC.b = new JSONObject(map);
                    k11VarA.e.d(sa0VarC.a()).j(c11Var, new zz0(7));
                } catch (JSONException e) {
                    Log.e("FirebaseRemoteConfig", "The provided defaults map could not be processed.", e);
                    wx4.A(null);
                }
                this.d = k11VarA;
                xa0 xa0Var = k11VarA.f;
                long j = ((eb0) xa0Var.g).a.getLong("minimum_fetch_interval_in_seconds", 43200L);
                HashMap map2 = new HashMap((Map) xa0Var.h);
                map2.put("X-Firebase-RC-Fetch-Type", "BASE/1");
                ((ra0) xa0Var.e).b().e((Executor) xa0Var.c, new ua0(xa0Var, j, map2)).j(c11Var, new zz0(8)).j(executor, new j11(k11VarA)).k(new g7(22, this));
                break;
        }
    }

    public static jo2 c(View view) {
        int i = R.id.btn_area;
        if (((LinearLayout) jg0.l(view, R.id.btn_area)) != null) {
            i = R.id.close_btn;
            MaterialButton materialButton = (MaterialButton) jg0.l(view, R.id.close_btn);
            if (materialButton != null) {
                i = R.id.purchase_premium_btn;
                MaterialButton materialButton2 = (MaterialButton) jg0.l(view, R.id.purchase_premium_btn);
                if (materialButton2 != null) {
                    return new jo2((LinearLayout) view, materialButton, materialButton2, 21);
                }
            }
        }
        ki4.q("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        return null;
    }

    public static jo2 i(View view) {
        int i = R.id.google_sign_in_reason;
        if (((AppCompatTextView) jg0.l(view, R.id.google_sign_in_reason)) != null) {
            i = R.id.sign_in_button;
            SignInButton signInButton = (SignInButton) jg0.l(view, R.id.sign_in_button);
            if (signInButton != null) {
                i = R.id.sign_in_reason_text;
                AppCompatTextView appCompatTextView = (AppCompatTextView) jg0.l(view, R.id.sign_in_reason_text);
                if (appCompatTextView != null) {
                    return new jo2((LinearLayout) view, signInButton, appCompatTextView, 22);
                }
            }
        }
        ki4.q("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        return null;
    }

    public static jo2 j(View view) {
        int i = R.id.close_btn;
        MaterialButton materialButton = (MaterialButton) jg0.l(view, R.id.close_btn);
        if (materialButton != null) {
            i = R.id.message;
            AppCompatTextView appCompatTextView = (AppCompatTextView) jg0.l(view, R.id.message);
            if (appCompatTextView != null) {
                return new jo2((LinearLayout) view, materialButton, appCompatTextView, 23);
            }
        }
        ki4.q("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        return null;
    }

    public static jo2 v(int i, int i2, Context context, AttributeSet attributeSet, int[] iArr) {
        return new jo2(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    public void A() {
        ((TypedArray) this.b).recycle();
    }

    public void B(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.c;
        workDatabase_Impl.b();
        jw3 jw3Var = (jw3) this.d;
        l81 l81VarA = jw3Var.a();
        if (str == null) {
            l81VarA.G(1);
        } else {
            l81VarA.g(1, str);
        }
        workDatabase_Impl.c();
        try {
            l81VarA.b();
            workDatabase_Impl.q();
        } finally {
            workDatabase_Impl.h();
            jw3Var.c(l81VarA);
        }
    }

    public void C(Object obj) {
        long jR = cf1.r();
        if (jR == oz3.a) {
            this.d = obj;
            return;
        }
        synchronized (this.b) {
            lz3 lz3Var = (lz3) ((AtomicReference) this.c).get();
            int iA = lz3Var.a(jR);
            if (iA < 0) {
                ((AtomicReference) this.c).set(lz3Var.b(obj, jR));
            } else {
                lz3Var.c[iA] = obj;
            }
        }
    }

    @Override // defpackage.om3
    public void a() {
        switch (this.a) {
            case 0:
                b44 sliderListener = ((PanelOneUi3Expanded) this.c).getSliderListener();
                if (sliderListener != null) {
                    ((bo2) sliderListener).b((o44) this.b);
                }
                break;
            case 1:
                b44 sliderListener2 = ((PanelOxygenOs) this.c).getSliderListener();
                if (sliderListener2 != null) {
                    ((bo2) sliderListener2).b((o44) this.b);
                }
                break;
            case 2:
                b44 sliderListener3 = ((PanelParanoid) this.c).getSliderListener();
                if (sliderListener3 != null) {
                    ((bo2) sliderListener3).b((o44) this.b);
                }
                break;
            case 3:
                b44 sliderListener4 = ((PanelRealme) this.c).getSliderListener();
                if (sliderListener4 != null) {
                    ((bo2) sliderListener4).b((o44) this.b);
                }
                break;
            case 4:
                b44 sliderListener5 = ((bp2) this.c).getSliderListener();
                if (sliderListener5 != null) {
                    ((bo2) sliderListener5).b((o44) this.b);
                }
                break;
            case 5:
                b44 sliderListener6 = ((PanelVivo) this.c).getSliderListener();
                if (sliderListener6 != null) {
                    ((bo2) sliderListener6).b((o44) this.b);
                }
                break;
            case 6:
                b44 sliderListener7 = ((PanelWave) this.c).getSliderListener();
                if (sliderListener7 != null) {
                    ((bo2) sliderListener7).b((o44) this.b);
                }
                break;
            default:
                b44 sliderListener8 = ((PanelWindows10) this.c).getSliderListener();
                if (sliderListener8 != null) {
                    ((bo2) sliderListener8).b((o44) this.b);
                }
                break;
        }
    }

    @Override // defpackage.om3
    public void b(int i, boolean z) {
        switch (this.a) {
            case 0:
                o44 o44Var = (o44) this.b;
                PanelOneUi3Expanded panelOneUi3Expanded = (PanelOneUi3Expanded) this.c;
                b44 sliderListener = panelOneUi3Expanded.getSliderListener();
                if (sliderListener != null) {
                    ((bo2) sliderListener).a(i, o44Var);
                }
                panelOneUi3Expanded.O((WrapperOneUi3) this.d, i, o44Var);
                break;
            case 1:
                o44 o44Var2 = (o44) this.b;
                PanelOxygenOs panelOxygenOs = (PanelOxygenOs) this.c;
                b44 sliderListener2 = panelOxygenOs.getSliderListener();
                if (sliderListener2 != null) {
                    ((bo2) sliderListener2).a(i, o44Var2);
                }
                panelOxygenOs.O((WrapperOxygenOs) this.d, i, o44Var2);
                break;
            case 2:
                WrapperParanoid wrapperParanoid = (WrapperParanoid) this.d;
                o44 o44Var3 = (o44) this.b;
                PanelParanoid panelParanoid = (PanelParanoid) this.c;
                b44 sliderListener3 = panelParanoid.getSliderListener();
                if (sliderListener3 != null) {
                    ((bo2) sliderListener3).a(i, o44Var3);
                }
                panelParanoid.O(wrapperParanoid, i, o44Var3);
                if (!panelParanoid.n) {
                    wrapperParanoid.m((int) Math.ceil((i / 100.0f) * 10.0f), 10);
                }
                break;
            case 3:
                o44 o44Var4 = (o44) this.b;
                PanelRealme panelRealme = (PanelRealme) this.c;
                b44 sliderListener4 = panelRealme.getSliderListener();
                if (sliderListener4 != null) {
                    ((bo2) sliderListener4).a(i, o44Var4);
                }
                panelRealme.O((WrapperRealme) this.d, i, o44Var4);
                break;
            case 4:
                o44 o44Var5 = (o44) this.b;
                bp2 bp2Var = (bp2) this.c;
                b44 sliderListener5 = bp2Var.getSliderListener();
                if (sliderListener5 != null) {
                    ((bo2) sliderListener5).a(i, o44Var5);
                }
                bp2Var.O((gh4) this.d, i, o44Var5);
                break;
            case 5:
                o44 o44Var6 = (o44) this.b;
                PanelVivo panelVivo = (PanelVivo) this.c;
                b44 sliderListener6 = panelVivo.getSliderListener();
                if (sliderListener6 != null) {
                    ((bo2) sliderListener6).a(i, o44Var6);
                }
                panelVivo.O((WrapperVivo) this.d, i, o44Var6);
                break;
            case 6:
                o44 o44Var7 = (o44) this.b;
                PanelWave panelWave = (PanelWave) this.c;
                b44 sliderListener7 = panelWave.getSliderListener();
                if (sliderListener7 != null) {
                    ((bo2) sliderListener7).a(i, o44Var7);
                }
                panelWave.O((WrapperWave) this.d, i, o44Var7);
                break;
            default:
                o44 o44Var8 = (o44) this.b;
                PanelWindows10 panelWindows10 = (PanelWindows10) this.c;
                b44 sliderListener8 = panelWindows10.getSliderListener();
                if (sliderListener8 != null) {
                    ((bo2) sliderListener8).a(i, o44Var8);
                }
                panelWindows10.O((WrapperWindows10) this.d, i, o44Var8);
                break;
        }
    }

    @Override // defpackage.zb1
    public long d() {
        ut3 ut3Var = xt3.a;
        return xt3.r((ut3) this.d, (MainActivity) this.b);
    }

    @Override // defpackage.om3
    public void e() {
        switch (this.a) {
            case 0:
                b44 sliderListener = ((PanelOneUi3Expanded) this.c).getSliderListener();
                if (sliderListener != null) {
                    ((bo2) sliderListener).c((o44) this.b);
                }
                break;
            case 1:
                b44 sliderListener2 = ((PanelOxygenOs) this.c).getSliderListener();
                if (sliderListener2 != null) {
                    ((bo2) sliderListener2).c((o44) this.b);
                }
                break;
            case 2:
                b44 sliderListener3 = ((PanelParanoid) this.c).getSliderListener();
                if (sliderListener3 != null) {
                    ((bo2) sliderListener3).c((o44) this.b);
                }
                break;
            case 3:
                b44 sliderListener4 = ((PanelRealme) this.c).getSliderListener();
                if (sliderListener4 != null) {
                    ((bo2) sliderListener4).c((o44) this.b);
                }
                break;
            case 4:
                b44 sliderListener5 = ((bp2) this.c).getSliderListener();
                if (sliderListener5 != null) {
                    ((bo2) sliderListener5).c((o44) this.b);
                }
                break;
            case 5:
                b44 sliderListener6 = ((PanelVivo) this.c).getSliderListener();
                if (sliderListener6 != null) {
                    ((bo2) sliderListener6).c((o44) this.b);
                }
                break;
            case 6:
                b44 sliderListener7 = ((PanelWave) this.c).getSliderListener();
                if (sliderListener7 != null) {
                    ((bo2) sliderListener7).c((o44) this.b);
                }
                break;
            default:
                b44 sliderListener8 = ((PanelWindows10) this.c).getSliderListener();
                if (sliderListener8 != null) {
                    ((bo2) sliderListener8).c((o44) this.b);
                }
                break;
        }
    }

    @Override // defpackage.zb1
    public void f(String str) {
        ((SharedPreferences) this.c).edit().putString("accent_gradient_type", str).apply();
    }

    @Override // defpackage.zb1
    public ArrayList g() {
        ut3 ut3Var = xt3.a;
        return xt3.s((ut3) this.d, (MainActivity) this.b);
    }

    @Override // defpackage.zy2
    public Object get() {
        switch (this.a) {
            case 14:
                return new bk1((Context) ((zy2) this.c).get(), (qb3) ((zy2) this.b).get(), (yo) ((z51) this.d).get(), 2);
            case 17:
                return new hi3((ye0) ((zy2) this.c).get(), (e04) ((zy2) this.b).get(), (kk0) ((yy2) this.d).get());
            default:
                long jR = cf1.r();
                if (jR == oz3.a) {
                    return this.d;
                }
                lz3 lz3Var = (lz3) ((AtomicReference) this.c).get();
                int iA = lz3Var.a(jR);
                if (iA >= 0) {
                    return lz3Var.c[iA];
                }
                return null;
        }
    }

    @Override // defpackage.zb1
    public void h(long j) {
        ut3 ut3Var = xt3.a;
        xt3.H((MainActivity) this.b, (ut3) this.d, (int) j);
    }

    public ca3 k() {
        my myVarA;
        if (((u93) this.c) == null) {
            ki4.s("Cannot build without parameters");
            return null;
        }
        BigInteger bigInteger = (BigInteger) this.b;
        if (bigInteger == null) {
            ki4.s("Cannot build without modulus");
            return null;
        }
        int iBitLength = bigInteger.bitLength();
        u93 u93Var = (u93) this.c;
        int i = u93Var.a;
        if (iBitLength != i) {
            throw new GeneralSecurityException(pk4.j(iBitLength, i, "Got modulus size ", ", but parameters requires modulus size "));
        }
        if (u93Var.a() && ((Integer) this.d) == null) {
            ki4.s("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((u93) this.c).a() && ((Integer) this.d) != null) {
            ki4.s("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        t93 t93Var = ((u93) this.c).c;
        if (t93Var == t93.e) {
            myVarA = pl2.a;
        } else if (t93Var == t93.d || t93Var == t93.c) {
            myVarA = pl2.a(((Integer) this.d).intValue());
        } else {
            if (t93Var != t93.b) {
                m23.q(((u93) this.c).c, "Unknown RsaSsaPkcs1Parameters.Variant: ");
                return null;
            }
            myVarA = pl2.b(((Integer) this.d).intValue());
        }
        return new ca3((u93) this.c, (BigInteger) this.b, myVarA, (Integer) this.d);
    }

    public va3 l() {
        my myVarA;
        if (((na3) this.c) == null) {
            ki4.s("Cannot build without parameters");
            return null;
        }
        BigInteger bigInteger = (BigInteger) this.b;
        if (bigInteger == null) {
            ki4.s("Cannot build without modulus");
            return null;
        }
        int iBitLength = bigInteger.bitLength();
        na3 na3Var = (na3) this.c;
        int i = na3Var.a;
        if (iBitLength != i) {
            throw new GeneralSecurityException(pk4.j(iBitLength, i, "Got modulus size ", ", but parameters requires modulus size "));
        }
        if (na3Var.a() && ((Integer) this.d) == null) {
            ki4.s("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((na3) this.c).a() && ((Integer) this.d) != null) {
            ki4.s("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        ma3 ma3Var = ((na3) this.c).c;
        if (ma3Var == ma3.e) {
            myVarA = pl2.a;
        } else if (ma3Var == ma3.d || ma3Var == ma3.c) {
            myVarA = pl2.a(((Integer) this.d).intValue());
        } else {
            if (ma3Var != ma3.b) {
                m23.q(((na3) this.c).c, "Unknown RsaSsaPssParameters.Variant: ");
                return null;
            }
            myVarA = pl2.b(((Integer) this.d).intValue());
        }
        return new va3((na3) this.c, (BigInteger) this.b, myVarA, (Integer) this.d);
    }

    @Override // defpackage.bz
    public void m(vy vyVar, z63 z63Var) {
        switch (this.a) {
            case 24:
                ly2 ly2Var = (ly2) this.c;
                ys3 ys3Var = (ys3) z63Var.b;
                if (!z63Var.a.c() || ys3Var == null || ys3Var.b() == null) {
                    ly2Var.p();
                    return;
                } else {
                    ys3Var.b().d((Context) this.b, ((ws3) this.d).d());
                    ((cw) ly2Var.b).j0(ys3Var);
                    return;
                }
            default:
                jo2 jo2Var = (jo2) this.c;
                if (!z63Var.a.c()) {
                    FirebaseCrashlytics.getInstance().recordException(nm4.h("Submitting style received response but was unsuccessful", "VolumeStyles", ""));
                    jo2Var.w();
                    return;
                }
                ((SharedPreferences) this.b).edit().putLong("last_submission_time", System.currentTimeMillis()).apply();
                s42 s42Var = ((ws3) this.d).k;
                if (s42Var == null) {
                    um1.w("submissionsPerDayHelper");
                    throw null;
                }
                SharedPreferences sharedPreferences = (SharedPreferences) s42Var.b;
                String str = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
                str.getClass();
                String string = sharedPreferences.getString("style_feed_last_submission_date", "");
                string.getClass();
                boolean z = false;
                if (str.equals(string)) {
                    sharedPreferences.edit().putInt("style_feed_submissions_today", sharedPreferences.getInt("style_feed_submissions_today", 0) + 1).apply();
                } else {
                    sharedPreferences.edit().putString("style_feed_last_submission_date", str).apply();
                    sharedPreferences.edit().putInt("style_feed_submissions_today", 1).apply();
                }
                au3 au3Var = (au3) z63Var.b;
                String strA = au3Var != null ? au3Var.a() : null;
                if (strA == null || bs3.U(strA)) {
                    FirebaseCrashlytics.getInstance().recordException(nm4.h("Returned styleId from submit was empty", "VolumeStyles", ""));
                    jo2Var.w();
                    return;
                }
                fw fwVar = (fw) jo2Var.c;
                v5 v5Var = fwVar.l0;
                if (v5Var == null) {
                    um1.w("binding");
                    throw null;
                }
                EvaporateTextView evaporateTextView = (EvaporateTextView) v5Var.k;
                String strV = fwVar.v(R.string.style_creator_style_submit_success);
                hx0 hx0Var = evaporateTextView.a;
                hx0Var.e.post(new q85(7, hx0Var, strV, z));
                v5 v5Var2 = fwVar.l0;
                if (v5Var2 == null) {
                    um1.w("binding");
                    throw null;
                }
                LottieAnimationView lottieAnimationView = (LottieAnimationView) v5Var2.f;
                ViewGroup.LayoutParams layoutParams = lottieAnimationView.getLayoutParams();
                Context context = lottieAnimationView.getContext();
                context.getClass();
                layoutParams.width = d55.o(context, 140);
                ViewGroup.LayoutParams layoutParams2 = lottieAnimationView.getLayoutParams();
                Context context2 = lottieAnimationView.getContext();
                context2.getClass();
                layoutParams2.height = d55.o(context2, 140);
                lottieAnimationView.setVisibility(0);
                lottieAnimationView.setAnimation(R.raw.lottie_success_pop);
                lottieAnimationView.e();
                v5 v5Var3 = fwVar.l0;
                if (v5Var3 == null) {
                    um1.w("binding");
                    throw null;
                }
                ((SpinKitView) v5Var3.j).setVisibility(8);
                v5 v5Var4 = fwVar.l0;
                if (v5Var4 == null) {
                    um1.w("binding");
                    throw null;
                }
                v5Var4.b.setVisibility(8);
                new Handler().postDelayed(new mm0(fwVar, (StyleCreatorActivity) jo2Var.b, strA, (String) jo2Var.d, 7), 2700L);
                return;
        }
    }

    public void n(f40 f40Var, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap map = (HashMap) this.c;
        uy2 uy2Var = new uy2(byteArrayOutputStream, map, (HashMap) this.b, (ug2) this.d);
        ug2 ug2Var = (ug2) map.get(f40.class);
        if (ug2Var != null) {
            ug2Var.encode(f40Var, uy2Var);
        } else {
            throw new lw0("No encoder for " + f40.class);
        }
    }

    public ColorStateList o(int i) {
        int resourceId;
        ColorStateList colorStateListO;
        TypedArray typedArray = (TypedArray) this.b;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListO = yi1.o((Context) this.c, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateListO;
    }

    @Override // defpackage.bz
    public void p(vy vyVar, Throwable th) {
        switch (this.a) {
            case 24:
                if ((th instanceof UnknownHostException) || (th instanceof SocketTimeoutException)) {
                    Log.e("VolumeStyles", String.valueOf(th));
                } else {
                    Exception exc = new Exception(String.valueOf(th));
                    nm4.n("VolumeStyles", "", exc, exc);
                }
                ((ly2) this.c).p();
                break;
            default:
                if ((th instanceof UnknownHostException) || (th instanceof SocketTimeoutException)) {
                    Log.e("VolumeStyles", String.valueOf(th));
                } else {
                    Exception exc2 = new Exception(String.valueOf(th));
                    nm4.n("VolumeStyles", "", exc2, exc2);
                }
                ((jo2) this.c).w();
                break;
        }
    }

    public Drawable q(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.b;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : rx.y((Context) this.c, resourceId);
    }

    public Drawable r(int i) {
        int resourceId;
        Drawable drawableE;
        if (!((TypedArray) this.b).hasValue(i) || (resourceId = ((TypedArray) this.b).getResourceId(i, 0)) == 0) {
            return null;
        }
        ui uiVarA = ui.a();
        Context context = (Context) this.c;
        synchronized (uiVarA) {
            drawableE = uiVarA.a.e(context, resourceId, true);
        }
        return drawableE;
    }

    public Typeface s(int i, int i2, qj qjVar) {
        int resourceId = ((TypedArray) this.b).getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.d) == null) {
            this.d = new TypedValue();
        }
        Context context = (Context) this.c;
        TypedValue typedValue = (TypedValue) this.d;
        ThreadLocal threadLocal = w63.a;
        if (context.isRestricted()) {
            return null;
        }
        return w63.a(context, resourceId, typedValue, i2, qjVar, true, false);
    }

    public iw3 t(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.c;
        x83 x83VarB = x83.b(1, "SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?");
        if (str == null) {
            x83VarB.G(1);
        } else {
            x83VarB.g(1, str);
        }
        workDatabase_Impl.b();
        Cursor cursorT = w22.t(workDatabase_Impl, x83VarB);
        try {
            return cursorT.moveToFirst() ? new iw3(cursorT.getString(n95.s(cursorT, "work_spec_id")), cursorT.getInt(n95.s(cursorT, "system_id"))) : null;
        } finally {
            cursorT.close();
            x83VarB.c();
        }
    }

    public void u(iw3 iw3Var) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.c;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            ((bo0) this.b).e(iw3Var);
            workDatabase_Impl.q();
        } finally {
            workDatabase_Impl.h();
        }
    }

    public void w() {
        boolean z = false;
        switch (this.a) {
            case 19:
                StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) this.c;
                styleCreatorActivity.A().n(styleCreatorActivity, null);
                ((pv) this.b).h0();
                v5 v5Var = styleCreatorActivity.E;
                if (v5Var == null) {
                    um1.w("binding");
                    throw null;
                }
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) v5Var.l;
                int[] iArr = wn3.C;
                wn3 wn3VarF = wn3.f(coordinatorLayout, coordinatorLayout.getResources().getText(R.string.sign_in_failed_message), 0);
                View.OnClickListener onClickListener = (View.OnClickListener) this.d;
                if (onClickListener != null) {
                    CharSequence text = wn3VarF.h.getText(R.string.retry);
                    Button actionView = ((SnackbarContentLayout) wn3VarF.i.getChildAt(0)).getActionView();
                    if (TextUtils.isEmpty(text)) {
                        actionView.setVisibility(8);
                        actionView.setOnClickListener(null);
                        wn3VarF.B = false;
                    } else {
                        wn3VarF.B = true;
                        actionView.setVisibility(0);
                        actionView.setText(text);
                        actionView.setOnClickListener(new o4(17, wn3VarF, onClickListener));
                    }
                }
                wn3VarF.g();
                return;
            default:
                fw fwVar = (fw) this.c;
                v5 v5Var2 = fwVar.l0;
                if (v5Var2 == null) {
                    um1.w("binding");
                    throw null;
                }
                EvaporateTextView evaporateTextView = (EvaporateTextView) v5Var2.k;
                String strV = fwVar.v(R.string.style_creator_style_submit_failed);
                hx0 hx0Var = evaporateTextView.a;
                hx0Var.e.post(new q85(7, hx0Var, strV, z));
                v5 v5Var3 = fwVar.l0;
                if (v5Var3 == null) {
                    um1.w("binding");
                    throw null;
                }
                LottieAnimationView lottieAnimationView = (LottieAnimationView) v5Var3.f;
                ViewGroup.LayoutParams layoutParams = lottieAnimationView.getLayoutParams();
                Context context = lottieAnimationView.getContext();
                context.getClass();
                layoutParams.width = d55.o(context, 50);
                ViewGroup.LayoutParams layoutParams2 = lottieAnimationView.getLayoutParams();
                Context context2 = lottieAnimationView.getContext();
                context2.getClass();
                layoutParams2.height = d55.o(context2, 50);
                lottieAnimationView.setVisibility(0);
                lottieAnimationView.setAnimation(R.raw.lottie_failed);
                lottieAnimationView.e();
                v5 v5Var4 = fwVar.l0;
                if (v5Var4 == null) {
                    um1.w("binding");
                    throw null;
                }
                ((SpinKitView) v5Var4.j).setVisibility(8);
                v5 v5Var5 = fwVar.l0;
                if (v5Var5 != null) {
                    v5Var5.b.setVisibility(0);
                    return;
                } else {
                    um1.w("binding");
                    throw null;
                }
        }
    }

    public void x(Throwable th) {
        ft3 ft3Var = (ft3) this.c;
        jt3 jt3Var = ft3Var.a0;
        Iterator it = jt3Var.d.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            int i = ((ay1) next).a;
            if (i == 5 || i == 2 || i == 3) {
                it.remove();
            }
        }
        jt3Var.d();
        s42 s42Var = ft3Var.d0;
        jt3Var.getClass();
        s42Var.getClass();
        jt3Var.d.add(new ay1(5, null, null, new yx1(s42Var), null, 22));
        jt3Var.f(jt3Var.d.size() - 1);
        ft3Var.Z = false;
        ft3Var.Y = false;
        s15 s15Var = ft3Var.W;
        if (s15Var != null) {
            ((SwipeRefreshLayout) s15Var.d).setRefreshing(false);
        } else {
            um1.w("binding");
            throw null;
        }
    }

    public void y(List list) {
        r33 r33Var = (r33) this.b;
        ft3 ft3Var = (ft3) this.c;
        jt3 jt3Var = ft3Var.a0;
        LinkedList linkedList = new LinkedList();
        if (list != null) {
            StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) this.d;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ys3 ys3Var = (ys3) it.next();
                kh0 kh0Var = styleCreatorActivity.L;
                Map map = ft3Var.c0().u;
                if (map == null) {
                    um1.w("defaultStyleMap");
                    throw null;
                }
                linkedList.add(new ay1(1, new xx1(ys3Var, kh0Var, ys3Var.d(map, styleCreatorActivity, ft3Var.c0().g())), null, null, null, 28));
            }
        }
        if (ft3Var.Y || r33Var.a) {
            r33Var.a = false;
            ArrayList arrayListA = ft3Var.c0().o.a();
            jt3Var.getClass();
            arrayListA.getClass();
            jt3Var.d = linkedList;
            jt3Var.d();
            jt3Var.s(arrayListA);
            LinkedList<bt3> linkedList2 = ft3Var.b0;
            for (bt3 bt3Var : linkedList2) {
                LinkedList linkedList3 = jt3Var.d;
                ay1 ay1Var = bt3Var.b;
                linkedList3.getClass();
                int iIndexOf = linkedList3.indexOf(ay1Var);
                ay1 ay1Var2 = bt3Var.b;
                bt3Var.b = null;
                if (iIndexOf != -1) {
                    LinkedList linkedList4 = jt3Var.d;
                    z34.e(linkedList4);
                    linkedList4.remove(ay1Var2);
                    jt3Var.h(iIndexOf);
                }
            }
            ft3Var.c0.addAll(linkedList2);
            linkedList2.clear();
        } else {
            jt3Var.r(linkedList);
        }
        ft3Var.Z = true;
        LinkedList linkedList5 = jt3Var.d;
        Object obj = linkedList5.get(linkedList5.size() - 1);
        obj.getClass();
        ay1 ay1Var3 = (ay1) obj;
        if (ay1Var3.a == 3) {
            jt3Var.d.remove(ay1Var3);
            jt3Var.h(jt3Var.d.size());
        }
        ft3Var.Y = false;
        s15 s15Var = ft3Var.W;
        if (s15Var == null) {
            um1.w("binding");
            throw null;
        }
        ((SwipeRefreshLayout) s15Var.d).setRefreshing(false);
    }

    public void z(rv1 rv1Var) {
        zg3 zg3Var = (zg3) this.d;
        if (zg3Var != null) {
            zg3Var.run();
        }
        zg3 zg3Var2 = new zg3((dw1) this.c, rv1Var);
        this.d = zg3Var2;
        ((Handler) this.b).postAtFrontOfQueue(zg3Var2);
    }

    public /* synthetic */ jo2(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public jo2(Context context) {
        this.a = 15;
        this.c = context;
        ni niVar = new ni(8, this);
        this.d = niVar;
        IntentFilter intentFilter = new IntentFilter("screenshot_service_ready");
        if (Build.VERSION.SDK_INT >= 33) {
            context.registerReceiver(niVar, intentFilter, 4);
        } else {
            context.registerReceiver(niVar, intentFilter);
        }
    }

    public /* synthetic */ jo2(int i, boolean z) {
        this.a = i;
    }

    public jo2(WorkDatabase_Impl workDatabase_Impl) {
        this.a = 28;
        this.c = workDatabase_Impl;
        this.b = new bo0(workDatabase_Impl, 2);
        this.d = new jw3(workDatabase_Impl, 0);
    }

    public jo2(hw1 hw1Var) {
        this.a = 16;
        this.c = new dw1(hw1Var);
        this.b = new Handler(Looper.getMainLooper());
    }

    public jo2(Context context, TypedArray typedArray) {
        this.a = 29;
        this.c = context;
        this.b = typedArray;
    }

    public jo2(i63 i63Var, s53 s53Var, mh2 mh2Var) {
        this.a = 11;
        this.c = s53Var;
        this.b = mh2Var;
        Objects.requireNonNull(i63Var);
        this.d = i63Var;
    }
}
