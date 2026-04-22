package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.tombayley.bottomnav.BottomNav;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.app.ui.preferences.CustomSwitchPreference;
import com.tombayley.volumepanel.app.ui.premium.PremiumActivity;
import com.tombayley.volumepanel.service.ui.panels.PanelFire;
import com.tombayley.volumepanel.service.ui.panels.PanelIOS;
import com.tombayley.volumepanel.service.ui.panels.PanelMIUI;
import com.tombayley.volumepanel.service.ui.panels.PanelOneUi3;
import com.tombayley.volumepanel.service.ui.panels.PanelWave;
import java.lang.ref.WeakReference;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z51 implements vu3, pi1, ei1, uf2, so2, ft2, zx2, xy0, mk3, bz {
    public final /* synthetic */ int a;

    public z51(JSONObject jSONObject) {
        this.a = 18;
        jSONObject.optString("billingPeriod");
        jSONObject.optString("priceCurrencyCode");
        jSONObject.optString("formattedPrice");
        jSONObject.optLong("priceAmountMicros");
        jSONObject.optInt("recurrenceMode");
        jSONObject.optInt("billingCycleCount");
    }

    public static void A(vh vhVar) {
        int iV = v(vhVar);
        if (iV == R.style.AppTheme_LIGHT) {
            vhVar.setTheme(R.style.AppTheme_LIGHT_NoActionBar);
        } else if (iV == R.style.AppTheme_DARK) {
            vhVar.setTheme(R.style.AppTheme_DARK_NoActionBar);
        } else {
            vhVar.setTheme(R.style.AppTheme_LIGHT_NoActionBar);
        }
    }

    public static void B(int i) {
        di diVar = ei.a;
        if (i != -1 && i != 0 && i != 1 && i != 2 && i != 3) {
            Log.d("AppCompatDelegate", "setDefaultNightMode() called with an unknown mode");
            return;
        }
        if (ei.b != i) {
            ei.b = i;
            synchronized (ei.h) {
                try {
                    am amVar = ei.g;
                    amVar.getClass();
                    tl tlVar = new tl(amVar);
                    while (tlVar.hasNext()) {
                        ei eiVar = (ei) ((WeakReference) tlVar.next()).get();
                        if (eiVar != null) {
                            ((qi) eiVar).l(true, true);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void C(Preference preference) {
        Drawable drawable;
        int i;
        preference.getClass();
        Context context = preference.a;
        context.getClass();
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorTextSecondary, typedValue, true);
        int i2 = typedValue.data;
        if (preference instanceof PreferenceGroup) {
            PreferenceGroup preferenceGroup = (PreferenceGroup) preference;
            int size = preferenceGroup.O.size();
            for (int i3 = 0; i3 < size; i3++) {
                Preference preferenceM = preferenceGroup.M(i3);
                preferenceM.getClass();
                C(preferenceM);
            }
            return;
        }
        try {
            if (preference.j == null && (i = preference.i) != 0) {
                preference.j = rx.y(context, i);
            }
            drawable = preference.j;
        } catch (Resources.NotFoundException unused) {
            drawable = null;
        }
        if (drawable != null) {
            drawable.setTint(i2);
        }
    }

    public static void D(tq tqVar, final View view, final List list, final List list2, final gj2 gj2Var, int i) {
        if ((i & 4) != 0) {
            list = null;
        }
        if ((i & 8) != 0) {
            list2 = null;
        }
        if ((i & 64) != 0) {
            gj2Var = null;
        }
        view.getClass();
        ai2 ai2Var = new ai2() { // from class: az3
            @Override // defpackage.ai2
            public final ue4 j(View view2, ue4 ue4Var) {
                view2.getClass();
                re4 re4Var = ue4Var.a;
                fl1 fl1VarF = re4Var.f(519);
                fl1VarF.getClass();
                int i2 = fl1VarF.d;
                int i3 = fl1VarF.a;
                View view3 = view;
                rj2.d(view3, i3, false, 60);
                rj2.d(view3, fl1VarF.c, false, 54);
                List<View> list3 = list;
                if (list3 != null) {
                    for (View view4 : list3) {
                        boolean z = view4 instanceof RecyclerView;
                        int i4 = fl1VarF.b;
                        if (z) {
                            rj2.e(view4, i4, 58);
                        } else {
                            rj2.d(view4, i4, false, 58);
                        }
                    }
                }
                List<View> list4 = list2;
                if (list4 != null) {
                    for (View view5 : list4) {
                        if ((view5 instanceof RecyclerView) || (view5 instanceof BottomNav)) {
                            rj2.e(view5, i2, 46);
                        } else {
                            rj2.d(view5, i2, !(view5 instanceof FloatingActionButton), 14);
                        }
                    }
                }
                gj2 gj2Var2 = gj2Var;
                if (gj2Var2 != null) {
                    PremiumActivity premiumActivity = (PremiumActivity) gj2Var2.a;
                    ly2 ly2Var = premiumActivity.D;
                    if (ly2Var == null) {
                        um1.w("binding");
                        throw null;
                    }
                    CoordinatorLayout coordinatorLayout = (CoordinatorLayout) ly2Var.c;
                    int paddingLeft = coordinatorLayout.getPaddingLeft();
                    ly2 ly2Var2 = premiumActivity.D;
                    if (ly2Var2 == null) {
                        um1.w("binding");
                        throw null;
                    }
                    int paddingTop = ((CoordinatorLayout) ly2Var2.c).getPaddingTop();
                    ly2 ly2Var3 = premiumActivity.D;
                    if (ly2Var3 == null) {
                        um1.w("binding");
                        throw null;
                    }
                    coordinatorLayout.setPadding(paddingLeft, paddingTop, ((CoordinatorLayout) ly2Var3.c).getPaddingRight(), re4Var.f(519).d);
                }
                return ue4.b;
            }
        };
        WeakHashMap weakHashMap = s94.a;
        j94.l(view, ai2Var);
    }

    public static final void r(View view, boolean z) {
        int i = PanelFire.c0;
        float f = 1.1f;
        float f2 = 1.0f;
        if (z) {
            f2 = 1.1f;
            f = 1.0f;
        } else if (z) {
            ki4.a();
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(350L);
        valueAnimatorOfFloat.setInterpolator(new bz0(1));
        valueAnimatorOfFloat.addUpdateListener(new wm2(view, 0));
        valueAnimatorOfFloat.start();
    }

    public static final void t(View view, boolean z) {
        int i = PanelWave.c0;
        float f = 1.1f;
        float f2 = 1.0f;
        if (z) {
            f2 = 1.1f;
            f = 1.0f;
        } else if (z) {
            ki4.a();
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(350L);
        valueAnimatorOfFloat.setInterpolator(new bz0(1));
        valueAnimatorOfFloat.addUpdateListener(new wm2(view, 3));
        valueAnimatorOfFloat.start();
    }

    public static void u(rb3 rb3Var, Object obj) {
        zk3 zk3Var = (zk3) obj;
        rb3Var.getClass();
        rb3Var.r(1, zk3Var.e());
        rb3Var.a(2, zk3Var.d());
        rb3Var.a(3, zk3Var.f());
        rb3Var.r(4, zk3Var.b());
        rb3Var.r(5, zk3Var.c());
    }

    public static int v(Context context) {
        if (ly2.g == null) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ly2.g = new ly2(applicationContext);
        }
        ly2 ly2Var = ly2.g;
        ly2Var.getClass();
        cz3 cz3Var = new cz3(R.style.AppTheme_LIGHT);
        cz3 cz3Var2 = new cz3(R.style.AppTheme_DARK);
        int iOrdinal = ((bz3) ly2Var.c).ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                cz3Var = cz3Var2;
            } else {
                if (iOrdinal != 2) {
                    ki4.a();
                    return 0;
                }
                boolean z = (((Context) ly2Var.b).getResources().getConfiguration().uiMode & 48) == 32;
                if (z) {
                    if (!z) {
                        ki4.a();
                        return 0;
                    }
                    cz3Var = cz3Var2;
                }
            }
        }
        return cz3Var.a;
    }

    public static bz3 w(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
        sharedPreferences.getClass();
        String string = sharedPreferences.getString(context.getString(R.string.key_theme), context.getString(R.string.default_theme));
        string.getClass();
        if (string.equals(context.getString(R.string.key_theme_light))) {
            return bz3.a;
        }
        if (string.equals(context.getString(R.string.key_theme_dark))) {
            return bz3.b;
        }
        string.equals(context.getString(R.string.key_theme_system));
        return bz3.c;
    }

    private final void x() {
    }

    private final void y() {
    }

    public static void z(tq tqVar) {
        tqVar.setTheme(v(tqVar));
    }

    @Override // defpackage.mk3
    public i31 a(cu3 cu3Var) {
        return new kt(3, kk3.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [wc2] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [wc2] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [w92] */
    /* JADX WARN: Type inference failed for: r7v1, types: [w92] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [w92] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // defpackage.uf2
    public boolean b(w92 w92Var) {
        ?? wc2Var = 0;
        while (true) {
            int i = 0;
            if (w92Var == 0) {
                return false;
            }
            if (w92Var instanceof rt2) {
                if (((rt2) w92Var).p()) {
                    return true;
                }
            } else if ((w92Var.d & 16) != 0 && (w92Var instanceof hn0)) {
                w92 w92Var2 = null;
                wc2Var = wc2Var;
                w92Var = w92Var;
                while (w92Var2 != null) {
                    if ((w92Var2.d & 16) != 0) {
                        i++;
                        wc2Var = wc2Var;
                        if (i == 1) {
                            w92Var = w92Var2;
                        } else {
                            if (wc2Var == 0) {
                                wc2Var = new wc2(new w92[16]);
                            }
                            if (w92Var != 0) {
                                wc2Var.b(w92Var);
                                w92Var = 0;
                            }
                            wc2Var.b(w92Var2);
                        }
                    }
                    w92Var2 = w92Var2.g;
                    wc2Var = wc2Var;
                    w92Var = w92Var;
                }
                if (i == 1) {
                }
            }
            w92Var = jg0.g(wc2Var);
        }
    }

    @Override // defpackage.vu3
    public wu3 c(xt xtVar) {
        return new j81((Context) xtVar.c, (String) xtVar.d, (qn1) xtVar.a, xtVar.b);
    }

    @Override // defpackage.uf2
    public int d() {
        return 16;
    }

    @Override // defpackage.pi1
    public int[] e(sh1 sh1Var) {
        switch (this.a) {
            case 2:
                return new int[]{sh1Var.h(100), sh1Var.v(100), sh1Var.j(100), sh1Var.m(), sh1Var.g(), sh1Var.f(100), sh1Var.t(100), sh1Var.e()};
            case 3:
                return new int[]{sh1Var.f(100), sh1Var.g(), sh1Var.m()};
            default:
                return new int[]{sh1Var.w()};
        }
    }

    @Override // defpackage.so2
    public void f(View view) {
        int i = PanelOneUi3.c0;
        u11.h(view, true);
    }

    @Override // defpackage.uf2
    public void g(du1 du1Var, long j, hf1 hf1Var, int i, boolean z) {
        du1Var.v(j, hf1Var, i, z);
    }

    @Override // defpackage.zy2
    public Object get() {
        p14 p14Var = new p14(3);
        HashMap map = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            ki4.q("Null flags");
            return null;
        }
        map.put(dx2.a, new zo(30000L, 86400000L, set));
        if (set == null) {
            ki4.q("Null flags");
            return null;
        }
        map.put(dx2.c, new zo(1000L, 86400000L, set));
        if (set == null) {
            ki4.q("Null flags");
            return null;
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(jd3.b)));
        if (setUnmodifiableSet == null) {
            ki4.q("Null flags");
            return null;
        }
        map.put(dx2.b, new zo(86400000L, 86400000L, setUnmodifiableSet));
        if (map.keySet().size() >= dx2.values().length) {
            new HashMap();
            return new yo(p14Var, map);
        }
        xw.p("Not all priorities have been configured");
        return null;
    }

    @Override // defpackage.ei1
    public void j(gv2 gv2Var) {
        switch (this.a) {
            case 6:
                CustomSwitchPreference customSwitchPreference = (CustomSwitchPreference) gv2Var.c0(gv2Var.v(R.string.key_ios_dim_background_while_sliding));
                if (customSwitchPreference != null) {
                    customSwitchPreference.L(gv2Var.u().getBoolean(R.bool.default_ios_dim_background_while_sliding));
                }
                break;
            default:
                CustomSwitchPreference customSwitchPreference2 = (CustomSwitchPreference) gv2Var.c0(gv2Var.v(R.string.key_miui_use_original_style));
                if (customSwitchPreference2 != null) {
                    customSwitchPreference2.L(gv2Var.u().getBoolean(R.bool.default_miui_use_original_style));
                }
                break;
        }
    }

    @Override // defpackage.zx2
    public void k() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // defpackage.zx2
    public void l(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }

    @Override // defpackage.bz
    public void m(vy vyVar, z63 z63Var) {
    }

    @Override // defpackage.uf2
    public boolean n(du1 du1Var) {
        return true;
    }

    @Override // defpackage.ei1
    public void o(ot3 ot3Var) {
        switch (this.a) {
            case 6:
                MainActivity mainActivity = ot3Var.a;
                PanelIOS panelIOS = (PanelIOS) ot3Var.d;
                bi1 bi1Var = ot3Var.e;
                if (ot3Var.c.equals(mainActivity.getString(R.string.key_ios_dim_background_while_sliding))) {
                    SharedPreferences sharedPreferences = mainActivity.getSharedPreferences(lv2.b(mainActivity), 0);
                    sharedPreferences.getClass();
                    boolean z = sharedPreferences.getBoolean(mainActivity.getString(R.string.key_ios_dim_background_while_sliding), mainActivity.getResources().getBoolean(R.bool.default_ios_dim_background_while_sliding));
                    panelIOS.setDimBackgroundWhileSliding(z);
                    if (bi1Var != null) {
                        bi1Var.e(new b60(7, z));
                    }
                }
                break;
            default:
                MainActivity mainActivity2 = ot3Var.a;
                PanelMIUI panelMIUI = (PanelMIUI) ot3Var.d;
                bi1 bi1Var2 = ot3Var.e;
                b93 b93Var = ot3Var.f;
                if (ot3Var.c.equals(mainActivity2.getString(R.string.key_miui_use_original_style))) {
                    SharedPreferences sharedPreferences2 = mainActivity2.getSharedPreferences(lv2.b(mainActivity2), 0);
                    sharedPreferences2.getClass();
                    boolean z2 = sharedPreferences2.getBoolean(mainActivity2.getString(R.string.key_miui_use_original_style), mainActivity2.getResources().getBoolean(R.bool.default_miui_use_original_style));
                    panelMIUI.setUseOriginalStyle(z2);
                    if (bi1Var2 != null) {
                        bi1Var2.e(new b60(8, z2));
                    }
                    b93Var.w(ut3.d);
                }
                break;
        }
    }

    @Override // defpackage.ei1
    public void onDestroy() {
        int i = this.a;
    }

    @Override // defpackage.bz
    public void p(vy vyVar, Throwable th) {
        if ((th instanceof UnknownHostException) || (th instanceof SocketTimeoutException)) {
            Log.e("VolumeStyles", String.valueOf(th));
        } else {
            Exception exc = new Exception(String.valueOf(th));
            nm4.n("VolumeStyles", "", exc, exc);
        }
    }

    @Override // defpackage.so2
    public void q(View view) {
        int i = PanelOneUi3.c0;
        u11.h(view, false);
    }

    @Override // defpackage.ei1
    public int s() {
        switch (this.a) {
            case 6:
                return R.xml.pref_style_settings_ios;
            default:
                return R.xml.pref_style_settings_miui;
        }
    }

    public String toString() {
        switch (this.a) {
            case 26:
                return "SharingStarted.Eagerly";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ z51(int i) {
        this.a = i;
    }

    public z51(bz2 bz2Var, int i) {
        this.a = 20;
    }
}
