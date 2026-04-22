package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import com.jaredrummler.android.colorpicker.ColorPreferenceCompat;
import com.tombayley.preferences.AdvancedSeekBarPreference;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.app.ui.modules.preferences.ColorOptionsPreference;
import com.tombayley.volumepanel.app.ui.modules.preferences.ColorsPreferenceGroup;
import com.tombayley.volumepanel.app.ui.modules.preferences.MultiColorListPreference;
import com.tombayley.volumepanel.app.ui.modules.preferences.SingleAdPreference;
import com.tombayley.volumepanel.app.ui.modules.preferences.ToggleButtonDirectionPreference;
import com.tombayley.volumepanel.app.ui.preferences.CustomSwitchPreference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qt3 extends gv2 implements SharedPreferences.OnSharedPreferenceChangeListener, fw2, p22, p60, o22 {
    public final jg d0 = as4.l(this, x33.a(uf1.class), new pt3(this, 0), new pt3(this, 1));
    public boolean e0;
    public b93 f0;
    public r22 g0;
    public ei1 h0;
    public boolean i0;
    public ColorsPreferenceGroup j0;
    public MultiColorListPreference k0;

    @Override // defpackage.gv2, defpackage.w61
    public final void F(Bundle bundle) throws Exception {
        super.F(bundle);
        MainActivity mainActivity = (MainActivity) V();
        i(mainActivity.R);
        r22 r22Var = mainActivity.Q;
        r22Var.getClass();
        this.g0 = r22Var;
        ut3 ut3VarY = nl1.y(mainActivity);
        SharedPreferences sharedPreferencesD = this.W.d();
        sharedPreferencesD.getClass();
        j0().e().e(this, new o(new zs3(4, this), 9));
        Preference preferenceC0 = c0("accent_gradient_type");
        if (preferenceC0 != null) {
            preferenceC0.e = new j(mainActivity, sharedPreferencesD, ut3VarY, 17);
        }
        k0(ut3VarY, mainActivity);
        ps3 ps3Var = new ps3(5, this, mainActivity);
        AdvancedSeekBarPreference advancedSeekBarPreference = (AdvancedSeekBarPreference) c0("slider_length");
        if (advancedSeekBarPreference != null) {
            advancedSeekBarPreference.N = ps3Var;
        }
        AdvancedSeekBarPreference advancedSeekBarPreference2 = (AdvancedSeekBarPreference) c0("slider_thickness");
        if (advancedSeekBarPreference2 != null) {
            advancedSeekBarPreference2.N = ps3Var;
        }
        l0(ut3VarY, um1.n(mainActivity));
        SingleAdPreference singleAdPreference = (SingleAdPreference) c0("ad");
        if (singleAdPreference != null) {
            j0().d.l(singleAdPreference);
        }
    }

    @Override // defpackage.w61
    public final void H() {
        this.C = true;
        j();
    }

    @Override // defpackage.w61
    public final void M() {
        this.C = true;
        j();
    }

    @Override // defpackage.w61
    public final void O() {
        this.C = true;
        b();
    }

    @Override // defpackage.fw2
    public final void b() {
        this.e0 = true;
        SharedPreferences sharedPreferencesD = this.W.d();
        sharedPreferencesD.getClass();
        sharedPreferencesD.registerOnSharedPreferenceChangeListener(this);
    }

    @Override // defpackage.gv2
    public final void d0(String str) throws Exception {
        i(((MainActivity) V()).R);
        f0(R.xml.pref_style_settings_common, str);
        Preference preferenceC0 = c0("colors_group");
        preferenceC0.getClass();
        ColorsPreferenceGroup colorsPreferenceGroup = (ColorsPreferenceGroup) preferenceC0;
        this.j0 = colorsPreferenceGroup;
        colorsPreferenceGroup.d0 = new vm2(17, this);
        k(nl1.y(W()));
    }

    @Override // defpackage.p60
    public final void g(int i) {
    }

    public final MultiColorListPreference g0() {
        if (this.k0 == null) {
            Preference preferenceC0 = c0("accent_gradient_colors");
            preferenceC0.getClass();
            this.k0 = (MultiColorListPreference) preferenceC0;
        }
        return this.k0;
    }

    @Override // defpackage.p60
    public final void h(int i, int i2) {
        MultiColorListPreference multiColorListPreferenceG0 = g0();
        multiColorListPreferenceG0.getClass();
        multiColorListPreferenceG0.h(i2, i);
        vo2 vo2VarL = h0().l();
        vo2VarL.getClass();
        if (vo2VarL.getStyle() == ut3.o) {
            ei1 ei1Var = this.h0;
            ei1Var.getClass();
            Preference preferenceC0 = c0(v(R.string.key_rgb_colors));
            preferenceC0.getClass();
            ((MultiColorListPreference) preferenceC0).h(i2, i);
        }
        vo2 vo2VarL2 = h0().l();
        vo2VarL2.getClass();
        if (vo2VarL2.getStyle() == ut3.A) {
            ei1 ei1Var2 = this.h0;
            ei1Var2.getClass();
            Preference preferenceC02 = c0(v(R.string.key_android_16_rgb_colors));
            preferenceC02.getClass();
            ((MultiColorListPreference) preferenceC02).h(i2, i);
        }
    }

    public final b93 h0() {
        b93 b93Var = this.f0;
        if (b93Var != null) {
            return b93Var;
        }
        um1.w("panelPreview");
        throw null;
    }

    @Override // defpackage.p22
    public final void i(b93 b93Var) {
        b93Var.getClass();
        this.f0 = b93Var;
    }

    public final v50 i0(ut3 ut3Var, Context context) {
        ut3 ut3Var2 = xt3.a;
        v50 v50VarQ = xt3.q(context, ut3Var, true);
        if (!j0().d()) {
            int iIntValue = 0;
            SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
            sharedPreferences.getClass();
            String string = sharedPreferences.getString("panel_color_type", "solid");
            string.getClass();
            boolean zEquals = string.equals("gradient");
            tt3 tt3Var = tt3.b;
            int iOrdinal = (zEquals ? tt3Var : tt3.a).ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    ki4.a();
                    return null;
                }
                ArrayList arrayList = v50VarQ.c.a;
                if (arrayList.size() > 0) {
                    Object obj = arrayList.get(0);
                    obj.getClass();
                    iIntValue = ((Number) obj).intValue();
                }
                v50VarQ.b = iIntValue;
                v50VarQ.a = tt3Var;
                return v50VarQ;
            }
        }
        return v50VarQ;
    }

    @Override // defpackage.fw2
    public final void j() {
        this.e0 = false;
        SharedPreferences sharedPreferencesD = this.W.d();
        sharedPreferencesD.getClass();
        sharedPreferencesD.unregisterOnSharedPreferenceChangeListener(this);
    }

    public final uf1 j0() {
        return (uf1) this.d0.getValue();
    }

    @Override // defpackage.o22
    public final void k(ut3 ut3Var) throws Exception {
        ei1 z51Var;
        ut3Var.getClass();
        Context contextW = W();
        final int i = 0;
        this.i0 = false;
        final int i2 = 1;
        boolean z = ut3Var == ut3.x;
        int i3 = 2;
        int size = ((PreferenceScreen) this.W.g).O.size();
        String strV = v(R.string.key_style_settings_category);
        strV.getClass();
        LinkedList linkedList = new LinkedList();
        for (int i4 = 0; i4 < size; i4++) {
            Preference preferenceM = ((PreferenceScreen) this.W.g).M(i4);
            preferenceM.getClass();
            if (!um1.d(preferenceM.k, strV) && !um1.d(preferenceM.k, "custom_style_pref")) {
                linkedList.add(preferenceM);
            }
        }
        Iterator it = new w73(linkedList).iterator();
        while (true) {
            v73 v73Var = (v73) it;
            z51Var = null;
            if (!((ListIterator) v73Var.b).hasPrevious()) {
                break;
            }
            Preference preference = (Preference) ((ListIterator) v73Var.b).previous();
            PreferenceScreen preferenceScreen = (PreferenceScreen) this.W.g;
            synchronized (preferenceScreen) {
                try {
                    preference.K();
                    if (preference.H == preferenceScreen) {
                        preference.H = null;
                    }
                    if (preferenceScreen.O.remove(preference)) {
                        String str = preference.k;
                        if (str != null) {
                            preferenceScreen.M.put(str, Long.valueOf(preference.j()));
                            preferenceScreen.N.removeCallbacks(preferenceScreen.T);
                            preferenceScreen.N.post(preferenceScreen.T);
                        }
                        if (preferenceScreen.R) {
                            preference.w();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            jv2 jv2Var = preferenceScreen.F;
            if (jv2Var != null) {
                Handler handler = jv2Var.h;
                cd cdVar = jv2Var.i;
                handler.removeCallbacks(cdVar);
                handler.post(cdVar);
            }
        }
        ei1 ei1Var = this.h0;
        if (ei1Var != null) {
            ei1Var.onDestroy();
        }
        int iOrdinal = ut3Var.ordinal();
        if (iOrdinal != 2) {
            int i5 = 3;
            if (iOrdinal == 3) {
                z51Var = new z51(8);
            } else if (iOrdinal == 11) {
                z51Var = new c60(i5);
            } else if (iOrdinal == 19) {
                z51Var = new m51(6);
            } else if (iOrdinal == 26) {
                xb xbVar = new xb();
                bc1 bc1Var = new bc1();
                bc1Var.d(8.0f);
                xbVar.a = bc1Var;
                AppCompatImageView appCompatImageView = new AppCompatImageView(contextW);
                int iO = d55.o(contextW, 2);
                appCompatImageView.setPadding(iO, iO, iO, iO);
                appCompatImageView.setImageDrawable(xbVar.a);
                appCompatImageView.post(new ma(1, xbVar, appCompatImageView));
                xbVar.b = appCompatImageView;
                z51Var = xbVar;
            } else if (iOrdinal == 29) {
                z51Var = new bj2();
            } else if (iOrdinal == 14) {
                g83 g83Var = new g83();
                bc1 bc1Var2 = new bc1();
                bc1Var2.d(8.0f);
                g83Var.a = bc1Var2;
                AppCompatImageView appCompatImageView2 = new AppCompatImageView(contextW);
                int iO2 = d55.o(contextW, 2);
                appCompatImageView2.setPadding(iO2, iO2, iO2, iO2);
                appCompatImageView2.setImageDrawable(g83Var.a);
                appCompatImageView2.post(new z73(1, g83Var, appCompatImageView2));
                g83Var.b = appCompatImageView2;
                z51Var = g83Var;
            } else if (iOrdinal != 15) {
                switch (iOrdinal) {
                    case 5:
                        z51Var = new wl2();
                        break;
                    case 6:
                        z51Var = new c60(i3);
                        break;
                    case 7:
                        z51Var = new c60(i2);
                        break;
                    case 8:
                        z51Var = new z14(3);
                        break;
                    case 9:
                        z51Var = new ul5(29);
                        break;
                }
            } else {
                z51Var = new c60(i);
            }
        } else {
            z51Var = new z51(6);
        }
        this.h0 = z51Var;
        if (z51Var != null) {
            int iS = z51Var.s();
            lv2 lv2Var = this.W;
            if (lv2Var == null) {
                ki4.g("This should be called after super.onCreate.");
                return;
            }
            e0(lv2Var.e(W(), iS, (PreferenceScreen) this.W.g));
            ei1 ei1Var2 = this.h0;
            ei1Var2.getClass();
            ei1Var2.i(this);
        }
        lv2 lv2Var2 = this.W;
        if (lv2Var2 == null) {
            ki4.g("This should be called after super.onCreate.");
            return;
        }
        e0(lv2Var2.e(W(), R.xml.pref_style_settings_end, (PreferenceScreen) this.W.g));
        PreferenceScreen preferenceScreen2 = (PreferenceScreen) this.W.g;
        preferenceScreen2.getClass();
        z51.C(preferenceScreen2);
        if (!z) {
            Preference preferenceC0 = c0("colors_group");
            preferenceC0.getClass();
            boolean z2 = this.e0;
            j();
            ((ColorsPreferenceGroup) preferenceC0).Q();
            Preference preferenceC02 = c0("panel_color_type");
            preferenceC02.getClass();
            ut3 ut3Var2 = xt3.a;
            ((ColorOptionsPreference) preferenceC02).N(xt3.z(ut3Var, contextW), false);
            Preference preferenceC03 = c0("accent_color");
            preferenceC03.getClass();
            ((ColorPreferenceCompat) preferenceC03).M(xt3.p(ut3Var, contextW));
            MultiColorListPreference multiColorListPreferenceG0 = g0();
            multiColorListPreferenceG0.getClass();
            multiColorListPreferenceG0.N(xt3.s(ut3Var, contextW), false);
            Preference preferenceC04 = c0("background_color");
            preferenceC04.getClass();
            ((ColorPreferenceCompat) preferenceC04).M(xt3.v(ut3Var, contextW));
            Preference preferenceC05 = c0("panel_corner_radius");
            preferenceC05.getClass();
            ((AdvancedSeekBarPreference) preferenceC05).N(xt3.w(ut3Var, contextW), true);
            Integer numD = xt3.D(ut3Var, contextW);
            Preference preferenceC06 = c0("slider_length");
            preferenceC06.getClass();
            AdvancedSeekBarPreference advancedSeekBarPreference = (AdvancedSeekBarPreference) preferenceC06;
            advancedSeekBarPreference.H(numD != null);
            if (numD != null) {
                advancedSeekBarPreference.N(numD.intValue(), true);
            }
            Integer numE = xt3.E(ut3Var, contextW);
            Preference preferenceC07 = c0("slider_thickness");
            preferenceC07.getClass();
            AdvancedSeekBarPreference advancedSeekBarPreference2 = (AdvancedSeekBarPreference) preferenceC07;
            advancedSeekBarPreference2.H(numE != null);
            if (numE != null) {
                advancedSeekBarPreference2.N(numE.intValue(), true);
            }
            k0(ut3Var, contextW);
            l0(ut3Var, um1.n(contextW));
            Preference preferenceC08 = c0("accent_gradient_colors");
            preferenceC08.getClass();
            ((MultiColorListPreference) preferenceC08).R = 19;
            SharedPreferences sharedPreferencesD = this.W.d();
            sharedPreferencesD.getClass();
            sharedPreferencesD.edit().putString("accent_gradient_type", xt3.u(ut3Var, contextW)).apply();
            ColorsPreferenceGroup colorsPreferenceGroup = this.j0;
            colorsPreferenceGroup.getClass();
            colorsPreferenceGroup.P();
            Preference preferenceC09 = c0("slider_jump_to_touch");
            preferenceC09.getClass();
            CustomSwitchPreference customSwitchPreference = (CustomSwitchPreference) preferenceC09;
            customSwitchPreference.L(xt3.C(ut3Var, contextW));
            customSwitchPreference.H(!ei4.s(ut3.k, ut3.t, ut3.e, ut3.m).contains(ut3Var));
            if (z2) {
                b();
            }
            Preference preferenceC010 = c0("apply_settings_to_all_styles");
            if (preferenceC010 != null) {
                preferenceC010.e = new xu2(this) { // from class: lt3
                    public final /* synthetic */ qt3 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r12v4, types: [jl] */
                    @Override // defpackage.xu2
                    public final void d(Preference preference2) {
                        int i6 = i;
                        qt3 qt3Var = this.b;
                        int i7 = 0;
                        switch (i6) {
                            case 0:
                                z61 z61VarV = qt3Var.V();
                                gj2 gj2Var = new gj2(qt3Var);
                                String string = z61VarV.getString(R.string.colors);
                                string.getClass();
                                gm2 gm2Var = new gm2(1, new ll(string, true));
                                String string2 = z61VarV.getString(R.string.panel_position);
                                string2.getClass();
                                gm2 gm2Var2 = new gm2(2, new ll(string2));
                                String string3 = z61VarV.getString(R.string.panel_corner_radius);
                                string3.getClass();
                                gm2 gm2Var3 = new gm2(3, new ll(string3));
                                String string4 = z61VarV.getString(R.string.slider_length);
                                string4.getClass();
                                gm2 gm2Var4 = new gm2(4, new ll(string4));
                                String string5 = z61VarV.getString(R.string.slider_thickness);
                                string5.getClass();
                                gm2 gm2Var5 = new gm2(5, new ll(string5));
                                String string6 = z61VarV.getString(R.string.slider_jump_on_touch);
                                string6.getClass();
                                HashMap mapK = y32.K(gm2Var, gm2Var2, gm2Var3, gm2Var4, gm2Var5, new gm2(6, new ll(string6)));
                                ArrayList arrayList = new ArrayList(mapK.size());
                                Iterator it2 = mapK.entrySet().iterator();
                                while (it2.hasNext()) {
                                    arrayList.add(((ll) ((Map.Entry) it2.next()).getValue()).a);
                                }
                                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                                ArrayList arrayList2 = new ArrayList(mapK.size());
                                Iterator it3 = mapK.entrySet().iterator();
                                while (it3.hasNext()) {
                                    arrayList2.add(Boolean.valueOf(((ll) ((Map.Entry) it3.next()).getValue()).b));
                                }
                                final boolean[] zArrB0 = l50.b0(arrayList2);
                                d42 d42Var = new d42(z61VarV);
                                String string7 = z61VarV.getString(R.string.dialog_apply_styles_settings_all_title);
                                wa waVar = (wa) d42Var.c;
                                waVar.d = string7;
                                waVar.m = true;
                                d42Var.s(strArr, zArrB0, new DialogInterface.OnMultiChoiceClickListener() { // from class: jl
                                    @Override // android.content.DialogInterface.OnMultiChoiceClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i8, boolean z3) {
                                        zArrB0[i8] = z3;
                                    }
                                });
                                d42Var.v(android.R.string.ok, new kl(mapK, zArrB0, gj2Var, i7));
                                d42Var.t(android.R.string.cancel, new k(1));
                                d42Var.o();
                                break;
                            default:
                                q74.X(qt3Var.V(), new mt3(qt3Var, i7));
                                break;
                        }
                    }
                };
            }
            Preference preferenceC011 = c0(v(R.string.key_reset_to_default));
            if (preferenceC011 != null) {
                preferenceC011.e = new xu2(this) { // from class: lt3
                    public final /* synthetic */ qt3 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r12v4, types: [jl] */
                    @Override // defpackage.xu2
                    public final void d(Preference preference2) {
                        int i6 = i2;
                        qt3 qt3Var = this.b;
                        int i7 = 0;
                        switch (i6) {
                            case 0:
                                z61 z61VarV = qt3Var.V();
                                gj2 gj2Var = new gj2(qt3Var);
                                String string = z61VarV.getString(R.string.colors);
                                string.getClass();
                                gm2 gm2Var = new gm2(1, new ll(string, true));
                                String string2 = z61VarV.getString(R.string.panel_position);
                                string2.getClass();
                                gm2 gm2Var2 = new gm2(2, new ll(string2));
                                String string3 = z61VarV.getString(R.string.panel_corner_radius);
                                string3.getClass();
                                gm2 gm2Var3 = new gm2(3, new ll(string3));
                                String string4 = z61VarV.getString(R.string.slider_length);
                                string4.getClass();
                                gm2 gm2Var4 = new gm2(4, new ll(string4));
                                String string5 = z61VarV.getString(R.string.slider_thickness);
                                string5.getClass();
                                gm2 gm2Var5 = new gm2(5, new ll(string5));
                                String string6 = z61VarV.getString(R.string.slider_jump_on_touch);
                                string6.getClass();
                                HashMap mapK = y32.K(gm2Var, gm2Var2, gm2Var3, gm2Var4, gm2Var5, new gm2(6, new ll(string6)));
                                ArrayList arrayList = new ArrayList(mapK.size());
                                Iterator it2 = mapK.entrySet().iterator();
                                while (it2.hasNext()) {
                                    arrayList.add(((ll) ((Map.Entry) it2.next()).getValue()).a);
                                }
                                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                                ArrayList arrayList2 = new ArrayList(mapK.size());
                                Iterator it3 = mapK.entrySet().iterator();
                                while (it3.hasNext()) {
                                    arrayList2.add(Boolean.valueOf(((ll) ((Map.Entry) it3.next()).getValue()).b));
                                }
                                final boolean[] zArrB0 = l50.b0(arrayList2);
                                d42 d42Var = new d42(z61VarV);
                                String string7 = z61VarV.getString(R.string.dialog_apply_styles_settings_all_title);
                                wa waVar = (wa) d42Var.c;
                                waVar.d = string7;
                                waVar.m = true;
                                d42Var.s(strArr, zArrB0, new DialogInterface.OnMultiChoiceClickListener() { // from class: jl
                                    @Override // android.content.DialogInterface.OnMultiChoiceClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i8, boolean z3) {
                                        zArrB0[i8] = z3;
                                    }
                                });
                                d42Var.v(android.R.string.ok, new kl(mapK, zArrB0, gj2Var, i7));
                                d42Var.t(android.R.string.cancel, new k(1));
                                d42Var.o();
                                break;
                            default:
                                q74.X(qt3Var.V(), new mt3(qt3Var, i7));
                                break;
                        }
                    }
                };
            }
        }
        Preference preferenceC012 = c0("custom_style_pref");
        preferenceC012.getClass();
        preferenceC012.H(z);
        Preference preferenceC013 = c0(v(R.string.key_style_settings_category));
        preferenceC013.getClass();
        boolean z3 = !z;
        preferenceC013.H(z3);
        Preference preferenceC014 = c0(v(R.string.key_style_settings_end));
        if (preferenceC014 != null) {
            preferenceC014.H(z3);
        }
    }

    public final void k0(ut3 ut3Var, Context context) throws Exception {
        ToggleButtonDirectionPreference toggleButtonDirectionPreference = (ToggleButtonDirectionPreference) c0("panel_position");
        ut3 ut3Var2 = xt3.a;
        st3 st3VarB = xt3.B(ut3Var);
        int iOrdinal = st3VarB.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    ki4.a();
                    return;
                } else {
                    if (toggleButtonDirectionPreference != null) {
                        toggleButtonDirectionPreference.H(false);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (toggleButtonDirectionPreference != null) {
            toggleButtonDirectionPreference.O(st3VarB);
        }
        if (toggleButtonDirectionPreference != null) {
            String strA = xt3.A(ut3Var, context);
            strA.getClass();
            toggleButtonDirectionPreference.N(strA);
        }
        if (toggleButtonDirectionPreference != null) {
            toggleButtonDirectionPreference.H(true);
        }
    }

    public final void l0(ut3 ut3Var, boolean z) {
        String string = z ? W().getString(R.string.color_linked_to_night_mode) : null;
        ColorPreferenceCompat colorPreferenceCompat = (ColorPreferenceCompat) c0("background_color");
        if (colorPreferenceCompat != null) {
            colorPreferenceCompat.G(string);
        }
        ut3 ut3Var2 = xt3.a;
        ut3Var.getClass();
        boolean zContains = ei4.s(ut3.E, ut3.D, ut3.u, ut3.t, ut3.c, ut3.p).contains(ut3Var);
        ColorPreferenceCompat colorPreferenceCompat2 = (ColorPreferenceCompat) c0("accent_color");
        if (colorPreferenceCompat2 != null) {
            boolean z2 = (zContains && z) ? false : true;
            if (colorPreferenceCompat2.o != z2) {
                colorPreferenceCompat2.o = z2;
                colorPreferenceCompat2.r(colorPreferenceCompat2.I());
                colorPreferenceCompat2.q();
            }
            colorPreferenceCompat2.G(zContains ? string : null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x0325, code lost:
    
        if (r8 != r10) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x032a, code lost:
    
        if (r8 != r13) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x032f, code lost:
    
        if (r8 != r10) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0332, code lost:
    
        com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance().recordException(defpackage.nm4.h("Selected panel position is not valid", "VolumeStyles", ""));
        defpackage.q04.b(r0, com.tombayley.volumepanel.R.string.error_message, 0).show();
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x034a, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0350  */
    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSharedPreferenceChanged(android.content.SharedPreferences r17, java.lang.String r18) {
        /*
            Method dump skipped, instruction units count: 1101
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qt3.onSharedPreferenceChanged(android.content.SharedPreferences, java.lang.String):void");
    }
}
