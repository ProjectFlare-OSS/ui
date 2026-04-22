package defpackage;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import com.google.android.material.tabs.TabLayout;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.app.ui.preferences.CustomSwitchPreference;
import com.tombayley.volumepanel.service.ui.panels.PanelFire;
import com.tombayley.volumepanel.service.ui.panels.PanelIOS;
import com.tombayley.volumepanel.service.ui.panels.PanelIosOverlay;
import com.tombayley.volumepanel.service.ui.panels.PanelWave;
import java.lang.reflect.Method;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class m51 implements pi1, ei1, zu2, qf0, so2, xe0, ht2, rw2, zx2, rp3, rv {
    public static m51 b;
    public final /* synthetic */ int a;

    public m51(byte[] bArr, Provider provider) throws GeneralSecurityException {
        this.a = 18;
        if (s82.f(1)) {
            new SecretKeySpec(bArr, "AES");
        } else {
            ki4.s("Cannot use AES-CMAC in FIPS-mode, as BoringCrypto module is not available");
            throw null;
        }
    }

    public static final void b(View view, boolean z) {
        int i = PanelIOS.n0;
        float f = 1.14f;
        float f2 = 1.0f;
        if (z) {
            f2 = 1.14f;
            f = 1.0f;
        } else if (z) {
            ki4.a();
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.setInterpolator(new bz0(1));
        valueAnimatorOfFloat.addUpdateListener(new wm2(view, 1));
        valueAnimatorOfFloat.start();
    }

    public static final void g(z51 z51Var) {
        zq3 zq3Var;
        js2 js2Var;
        js2 js2Var2;
        zq3 zq3Var2 = d23.y;
        do {
            zq3Var = d23.y;
            js2Var = (js2) zq3Var.getValue();
            as2 as2VarA = js2Var.c;
            kx1 kx1Var = (kx1) as2VarA.get(z51Var);
            if (kx1Var == null) {
                js2Var2 = js2Var;
            } else {
                Object obj = kx1Var.a;
                Object obj2 = kx1Var.b;
                c34 c34Var = as2VarA.a;
                c34 c34VarV = c34Var.v(z51Var != null ? z51Var.hashCode() : 0, 0, z51Var);
                if (c34Var != c34VarV) {
                    as2VarA = c34VarV == null ? as2.c : new as2(c34VarV, as2VarA.b - 1);
                }
                tx txVar = tx.s;
                if (obj != txVar) {
                    Object obj3 = as2VarA.get(obj);
                    obj3.getClass();
                    as2VarA = as2VarA.a(obj, new kx1(((kx1) obj3).a, obj2));
                }
                if (obj2 != txVar) {
                    Object obj4 = as2VarA.get(obj2);
                    obj4.getClass();
                    as2VarA = as2VarA.a(obj2, new kx1(obj, ((kx1) obj4).b));
                }
                Object obj5 = obj != txVar ? js2Var.a : obj2;
                if (obj2 != txVar) {
                    obj = js2Var.b;
                }
                js2Var2 = new js2(obj5, obj, as2VarA);
            }
            if (js2Var == js2Var2) {
                return;
            }
        } while (!zq3Var.j(js2Var, js2Var2));
    }

    public static ArrayList m(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((wy2) obj) != wy2.b) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(m50.E(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((wy2) obj2).a);
        }
        return arrayList2;
    }

    public static RectF p(TabLayout tabLayout, View view) {
        if (view == null) {
            return new RectF();
        }
        if (tabLayout.F || !(view instanceof vw3)) {
            return new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
        vw3 vw3Var = (vw3) view;
        int contentWidth = vw3Var.getContentWidth();
        int contentHeight = vw3Var.getContentHeight();
        int iQ = (int) z34.q(vw3Var.getContext(), 24);
        if (contentWidth < iQ) {
            contentWidth = iQ;
        }
        int right = (vw3Var.getRight() + vw3Var.getLeft()) / 2;
        int bottom = (vw3Var.getBottom() + vw3Var.getTop()) / 2;
        int i = contentWidth / 2;
        return new RectF(right - i, bottom - (contentHeight / 2), i + right, (right / 2) + bottom);
    }

    public static byte[] t(List list) {
        list.getClass();
        ex exVar = new ex();
        ArrayList arrayListM = m(list);
        int size = arrayListM.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListM.get(i);
            i++;
            String str = (String) obj;
            exVar.X(str.length());
            exVar.d0(str);
        }
        return exVar.E(exVar.b);
    }

    public static boolean w() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    @Override // defpackage.rv
    public void a(sv svVar) {
        svVar.h0();
    }

    @Override // defpackage.ht2
    public Typeface c(d61 d61Var, int i) {
        if (i == 0 && um1.d(d61Var, d61.c)) {
            return Typeface.DEFAULT;
        }
        int iG = um1.g(d61Var.a, d61.b.a);
        int i2 = 0;
        boolean z = iG >= 0;
        boolean z2 = i == 1;
        if (z2 && z) {
            i2 = 3;
        } else if (z) {
            i2 = 1;
        } else if (z2) {
            i2 = 2;
        }
        return Typeface.defaultFromStyle(i2);
    }

    @Override // defpackage.zu2
    public CharSequence d(Preference preference) {
        ListPreference listPreference = (ListPreference) preference;
        CharSequence[] charSequenceArr = listPreference.S;
        int iL = listPreference.L(listPreference.U);
        if (TextUtils.isEmpty((iL < 0 || charSequenceArr == null) ? null : charSequenceArr[iL])) {
            return listPreference.a.getString(R.string.not_set);
        }
        int iL2 = listPreference.L(listPreference.U);
        if (iL2 < 0 || charSequenceArr == null) {
            return null;
        }
        return charSequenceArr[iL2];
    }

    @Override // defpackage.pi1
    public int[] e(sh1 sh1Var) {
        switch (this.a) {
            case 2:
                return new int[]{sh1Var.k(100)};
            case 3:
                return new int[]{sh1Var.v(100), sh1Var.j(100)};
            case 4:
                return new int[]{sh1Var.e()};
            default:
                return new int[]{sh1Var.p(100)};
        }
    }

    @Override // defpackage.so2
    public void f(View view) {
        int i = this.a;
        view.getClass();
        switch (i) {
            case 12:
                int i2 = PanelFire.c0;
                z51.r(view, true);
                break;
            default:
                int i3 = PanelWave.c0;
                z51.t(view, true);
                break;
        }
    }

    @Override // defpackage.ei1
    public void j(gv2 gv2Var) {
        Preference preferenceC0 = gv2Var.c0(gv2Var.v(R.string.key_ios_overlay_allow_swiping_sliders));
        preferenceC0.getClass();
        ((CustomSwitchPreference) preferenceC0).L(gv2Var.u().getBoolean(R.bool.default_ios_overlay_allow_swiping_sliders));
    }

    @Override // defpackage.zx2
    public void k() {
    }

    @Override // defpackage.zx2
    public void l(int i, Object obj) {
    }

    @Override // defpackage.qf0
    public Object n(pf0 pf0Var) throws pf0 {
        throw pf0Var;
    }

    @Override // defpackage.ei1
    public void o(ot3 ot3Var) {
        MainActivity mainActivity = ot3Var.a;
        PanelIosOverlay panelIosOverlay = (PanelIosOverlay) ot3Var.d;
        bi1 bi1Var = ot3Var.e;
        b93 b93Var = ot3Var.f;
        if (ot3Var.c.equals(mainActivity.getString(R.string.key_ios_overlay_allow_swiping_sliders))) {
            SharedPreferences sharedPreferences = mainActivity.getSharedPreferences(lv2.b(mainActivity), 0);
            sharedPreferences.getClass();
            boolean z = sharedPreferences.getBoolean(mainActivity.getString(R.string.key_ios_overlay_allow_swiping_sliders), mainActivity.getResources().getBoolean(R.bool.default_ios_overlay_allow_swiping_sliders));
            panelIosOverlay.setSwipeToChangeSlider(z);
            if (bi1Var != null) {
                bi1Var.e(new b60(6, z));
            }
            MainActivity mainActivity2 = (MainActivity) b93Var.b;
            int i = MainActivity.S;
            mainActivity2.E();
            eo2 eo2Var = eo2.O;
            if (eo2Var != null) {
                eo2Var.q();
            }
        }
    }

    @Override // defpackage.ei1
    public void onDestroy() {
    }

    @Override // defpackage.so2
    public void q(View view) {
        int i = this.a;
        view.getClass();
        switch (i) {
            case 12:
                int i2 = PanelFire.c0;
                z51.r(view, false);
                break;
            default:
                int i3 = PanelWave.c0;
                z51.t(view, false);
                break;
        }
    }

    @Override // defpackage.rp3
    public Iterator r(sp3 sp3Var, CharSequence charSequence) {
        return new pp3(sp3Var, charSequence);
    }

    @Override // defpackage.ei1
    public int s() {
        return R.xml.pref_style_settings_ios_overlay;
    }

    public String u(Method method, int i) {
        return "parameter #" + (i + 1);
    }

    public Object v(Method method, Object obj, Object[] objArr) {
        throw new AssertionError();
    }

    public boolean x(Method method) {
        return false;
    }

    public void y(TabLayout tabLayout, View view, View view2, float f, Drawable drawable) {
        RectF rectFP = p(tabLayout, view);
        RectF rectFP2 = p(tabLayout, view2);
        drawable.setBounds(yg.c((int) rectFP.left, f, (int) rectFP2.left), drawable.getBounds().top, yg.c((int) rectFP.right, f, (int) rectFP2.right), drawable.getBounds().bottom);
    }

    public /* synthetic */ m51(int i) {
        this.a = i;
    }
}
