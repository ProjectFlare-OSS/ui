package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.jaredrummler.android.colorpicker.ColorPreferenceCompat;
import com.tombayley.preferences.AdvancedSeekBarLayout;
import com.tombayley.preferences.AdvancedSeekBarPreference;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.modules.preferences.ColorOptionsPreference;
import com.tombayley.volumepanel.app.ui.modules.preferences.ColorsPreferenceGroup;
import com.tombayley.volumepanel.app.ui.modules.preferences.MultiColorListPreference;
import com.tombayley.volumepanel.app.ui.modules.preferences.SingleAdPreference;
import com.tombayley.volumepanel.app.ui.modules.preferences.ToggleButtonDirectionPreference;
import com.tombayley.volumepanel.app.ui.modules.preferences.ToggleButtonPreference;
import com.tombayley.volumepanel.app.ui.preferences.CustomSwitchPreference;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import com.tombayley.volumepanel.app.ui.stylecreator.views.ThumbPreview;
import com.tombayley.volumepanel.app.ui.views.ColorPickerView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ai0 extends gv2 implements SharedPreferences.OnSharedPreferenceChangeListener, fw2, mh1, p60 {
    public boolean e0;
    public ColorOptionsPreference f0;
    public MultiColorListPreference g0;
    public Preference h0;
    public ToggleButtonPreference i0;
    public AdvancedSeekBarPreference j0;
    public ColorsPreferenceGroup k0;
    public Preference l0;
    public Preference m0;
    public ToggleButtonDirectionPreference n0;
    public p60 o0;
    public final jg d0 = as4.l(this, x33.a(ws3.class), new zh0(this, 0), new zh0(this, 1));
    public final sh0 p0 = new sh0(this);

    @Override // defpackage.gv2, defpackage.w61
    public final void F(Bundle bundle) {
        super.F(bundle);
        g0().i().e(this, new o(new h(7, this), 4));
        h0(((StyleCreatorActivity) V()).x());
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

    @Override // defpackage.mh1
    public final void d(ji0 ji0Var) {
        ji0Var.getClass();
        boolean z = this.e0;
        j();
        StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) V();
        ColorOptionsPreference colorOptionsPreference = this.f0;
        colorOptionsPreference.getClass();
        String strF = ji0Var.f();
        strF.getClass();
        colorOptionsPreference.N(strF, true);
        Preference preferenceC0 = c0(v(R.string.key_custom_style_primary_accent_color));
        preferenceC0.getClass();
        ((ColorPreferenceCompat) preferenceC0).M(ji0Var.B());
        MultiColorListPreference multiColorListPreference = this.g0;
        multiColorListPreference.getClass();
        int[] iArrL = ji0Var.l();
        iArrL.getClass();
        multiColorListPreference.N(new ArrayList(bm.o0(iArrL)), false);
        ToggleButtonPreference toggleButtonPreference = this.i0;
        toggleButtonPreference.getClass();
        String strK = ji0Var.K();
        strK.getClass();
        toggleButtonPreference.S = strK;
        toggleButtonPreference.E(strK);
        toggleButtonPreference.N(strK);
        AdvancedSeekBarPreference advancedSeekBarPreference = this.j0;
        advancedSeekBarPreference.getClass();
        advancedSeekBarPreference.N(ji0Var.J(), true);
        Preference preferenceC02 = c0(v(R.string.key_custom_style_slider_length));
        preferenceC02.getClass();
        ((AdvancedSeekBarPreference) preferenceC02).N(ji0Var.G(), true);
        int iC = ji0Var.C();
        Preference preferenceC03 = c0(v(R.string.key_custom_style_slider_corner_radius));
        preferenceC03.getClass();
        ((AdvancedSeekBarPreference) preferenceC03).N(iC, true);
        ToggleButtonDirectionPreference toggleButtonDirectionPreference = this.n0;
        toggleButtonDirectionPreference.getClass();
        String strD = ji0Var.D();
        strD.getClass();
        toggleButtonDirectionPreference.S = strD;
        toggleButtonDirectionPreference.E(strD);
        toggleButtonDirectionPreference.N(strD);
        Preference preferenceC04 = c0(v(R.string.key_custom_style_slider_jump_to_touch));
        preferenceC04.getClass();
        Boolean boolF = ji0Var.F();
        boolF.getClass();
        ((CustomSwitchPreference) preferenceC04).L(boolF.booleanValue());
        h0(ji0Var);
        i0(styleCreatorActivity);
        if (z) {
            b();
        }
    }

    @Override // defpackage.gv2
    public final void d0(String str) throws Exception {
        f0(R.xml.pref_custom_slider, str);
        PreferenceScreen preferenceScreen = (PreferenceScreen) this.W.g;
        preferenceScreen.getClass();
        z51.C(preferenceScreen);
        final StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) V();
        Preference preferenceC0 = c0(v(R.string.key_custom_style_accent_color_type));
        preferenceC0.getClass();
        this.f0 = (ColorOptionsPreference) preferenceC0;
        Preference preferenceC02 = c0(v(R.string.key_custom_style_gradient_accent_colors));
        preferenceC02.getClass();
        this.g0 = (MultiColorListPreference) preferenceC02;
        Preference preferenceC03 = c0(v(R.string.key_custom_style_gradient_accent_type));
        preferenceC03.getClass();
        this.h0 = preferenceC03;
        Preference preferenceC04 = c0(v(R.string.key_custom_style_slider_type));
        preferenceC04.getClass();
        this.i0 = (ToggleButtonPreference) preferenceC04;
        Preference preferenceC05 = c0(v(R.string.key_custom_style_slider_thickness));
        preferenceC05.getClass();
        this.j0 = (AdvancedSeekBarPreference) preferenceC05;
        Preference preferenceC06 = c0("custom_style_slider_wave_settings");
        preferenceC06.getClass();
        this.l0 = preferenceC06;
        Preference preferenceC07 = c0("custom_style_slider_fire_settings");
        preferenceC07.getClass();
        this.m0 = preferenceC07;
        Preference preferenceC08 = c0("custom_style_colors_group");
        preferenceC08.getClass();
        this.k0 = (ColorsPreferenceGroup) preferenceC08;
        Preference preferenceC09 = c0(v(R.string.key_custom_style_slider_direction));
        preferenceC09.getClass();
        this.n0 = (ToggleButtonDirectionPreference) preferenceC09;
        Preference preference = this.h0;
        preference.getClass();
        final int i = 0;
        preference.e = new xu2() { // from class: qh0
            @Override // defpackage.xu2
            public final void d(Preference preference2) {
                int i2 = i;
                ai0 ai0Var = this;
                StyleCreatorActivity styleCreatorActivity2 = styleCreatorActivity;
                switch (i2) {
                    case 0:
                        n95.D(styleCreatorActivity2, new th0(styleCreatorActivity2, ai0Var));
                        break;
                    default:
                        vh0 vh0Var = new vh0(styleCreatorActivity2, ai0Var);
                        View viewInflate = LayoutInflater.from(styleCreatorActivity2).inflate(R.layout.dialog_thumb_editor, (ViewGroup) null, false);
                        int i3 = R.id.seekbar_layout_thumb_outline;
                        AdvancedSeekBarLayout advancedSeekBarLayout = (AdvancedSeekBarLayout) jg0.l(viewInflate, R.id.seekbar_layout_thumb_outline);
                        if (advancedSeekBarLayout != null) {
                            i3 = R.id.seekbar_layout_thumb_shadow;
                            AdvancedSeekBarLayout advancedSeekBarLayout2 = (AdvancedSeekBarLayout) jg0.l(viewInflate, R.id.seekbar_layout_thumb_shadow);
                            if (advancedSeekBarLayout2 != null) {
                                i3 = R.id.seekbar_layout_thumb_size;
                                AdvancedSeekBarLayout advancedSeekBarLayout3 = (AdvancedSeekBarLayout) jg0.l(viewInflate, R.id.seekbar_layout_thumb_size);
                                if (advancedSeekBarLayout3 != null) {
                                    i3 = R.id.thumb_outline_color;
                                    ColorPickerView colorPickerView = (ColorPickerView) jg0.l(viewInflate, R.id.thumb_outline_color);
                                    if (colorPickerView != null) {
                                        i3 = R.id.thumb_preview;
                                        ThumbPreview thumbPreview = (ThumbPreview) jg0.l(viewInflate, R.id.thumb_preview);
                                        if (thumbPreview != null) {
                                            LinearLayout linearLayout = (LinearLayout) viewInflate;
                                            o14 o14Var = new o14(linearLayout, advancedSeekBarLayout, advancedSeekBarLayout2, advancedSeekBarLayout3, colorPickerView, thumbPreview);
                                            vz3 thumb = thumbPreview.getThumb();
                                            thumb.getClass();
                                            thumb.a = thumbPreview;
                                            thumb.c(styleCreatorActivity2.z().getCustomStyleData().B());
                                            thumb.f(styleCreatorActivity2.z().getCustomStyleData().T());
                                            thumb.d(styleCreatorActivity2.z().getCustomStyleData().R());
                                            thumb.e(styleCreatorActivity2.z().getCustomStyleData().S());
                                            int iQ = styleCreatorActivity2.z().getCustomStyleData().Q();
                                            thumb.f.setColor(iQ);
                                            thumb.b().invalidate();
                                            advancedSeekBarLayout3.setProgress(styleCreatorActivity2.z().getCustomStyleData().T());
                                            advancedSeekBarLayout3.setSeekBarChangeListener(new zo0(thumb, 0));
                                            advancedSeekBarLayout.setProgress(styleCreatorActivity2.z().getCustomStyleData().R());
                                            advancedSeekBarLayout.setSeekBarChangeListener(new zo0(thumb, 1));
                                            advancedSeekBarLayout2.setProgress(styleCreatorActivity2.z().getCustomStyleData().S());
                                            advancedSeekBarLayout2.setSeekBarChangeListener(new zo0(thumb, 2));
                                            colorPickerView.setColor(iQ);
                                            ai0Var.o0 = new ap0(o14Var, thumb);
                                            d42 d42Var = new d42(styleCreatorActivity2);
                                            d42Var.y(R.string.thumb_editor);
                                            ((wa) d42Var.c).t = linearLayout;
                                            d42Var.v(android.R.string.ok, new l(4, vh0Var, o14Var));
                                            d42Var.t(android.R.string.cancel, new k(6));
                                            d42Var.d().show();
                                        }
                                    }
                                }
                            }
                        }
                        ki4.q("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
                        break;
                }
            }
        };
        Preference preferenceC010 = c0("custom_style_colors_group");
        preferenceC010.getClass();
        ((ColorsPreferenceGroup) preferenceC010).d0 = new kh0(styleCreatorActivity);
        AdvancedSeekBarPreference advancedSeekBarPreference = this.j0;
        advancedSeekBarPreference.getClass();
        q74.R(styleCreatorActivity, advancedSeekBarPreference, new rh0(styleCreatorActivity, i));
        Preference preferenceC011 = c0(v(R.string.key_custom_style_slider_length));
        preferenceC011.getClass();
        final int i2 = 1;
        q74.R(styleCreatorActivity, preferenceC011, new rh0(styleCreatorActivity, i2));
        Preference preferenceC012 = c0(v(R.string.key_custom_style_slider_corner_radius));
        preferenceC012.getClass();
        q74.R(styleCreatorActivity, preferenceC012, new ih0(styleCreatorActivity, this, i2));
        Preference preferenceC013 = c0("custom_style_slider_modifiers");
        preferenceC013.getClass();
        preferenceC013.e = new hh0(styleCreatorActivity, i2);
        Preference preferenceC014 = c0("custom_style_thumb_editor");
        preferenceC014.getClass();
        preferenceC014.e = new xu2() { // from class: qh0
            @Override // defpackage.xu2
            public final void d(Preference preference2) {
                int i22 = i2;
                ai0 ai0Var = this;
                StyleCreatorActivity styleCreatorActivity2 = styleCreatorActivity;
                switch (i22) {
                    case 0:
                        n95.D(styleCreatorActivity2, new th0(styleCreatorActivity2, ai0Var));
                        break;
                    default:
                        vh0 vh0Var = new vh0(styleCreatorActivity2, ai0Var);
                        View viewInflate = LayoutInflater.from(styleCreatorActivity2).inflate(R.layout.dialog_thumb_editor, (ViewGroup) null, false);
                        int i3 = R.id.seekbar_layout_thumb_outline;
                        AdvancedSeekBarLayout advancedSeekBarLayout = (AdvancedSeekBarLayout) jg0.l(viewInflate, R.id.seekbar_layout_thumb_outline);
                        if (advancedSeekBarLayout != null) {
                            i3 = R.id.seekbar_layout_thumb_shadow;
                            AdvancedSeekBarLayout advancedSeekBarLayout2 = (AdvancedSeekBarLayout) jg0.l(viewInflate, R.id.seekbar_layout_thumb_shadow);
                            if (advancedSeekBarLayout2 != null) {
                                i3 = R.id.seekbar_layout_thumb_size;
                                AdvancedSeekBarLayout advancedSeekBarLayout3 = (AdvancedSeekBarLayout) jg0.l(viewInflate, R.id.seekbar_layout_thumb_size);
                                if (advancedSeekBarLayout3 != null) {
                                    i3 = R.id.thumb_outline_color;
                                    ColorPickerView colorPickerView = (ColorPickerView) jg0.l(viewInflate, R.id.thumb_outline_color);
                                    if (colorPickerView != null) {
                                        i3 = R.id.thumb_preview;
                                        ThumbPreview thumbPreview = (ThumbPreview) jg0.l(viewInflate, R.id.thumb_preview);
                                        if (thumbPreview != null) {
                                            LinearLayout linearLayout = (LinearLayout) viewInflate;
                                            o14 o14Var = new o14(linearLayout, advancedSeekBarLayout, advancedSeekBarLayout2, advancedSeekBarLayout3, colorPickerView, thumbPreview);
                                            vz3 thumb = thumbPreview.getThumb();
                                            thumb.getClass();
                                            thumb.a = thumbPreview;
                                            thumb.c(styleCreatorActivity2.z().getCustomStyleData().B());
                                            thumb.f(styleCreatorActivity2.z().getCustomStyleData().T());
                                            thumb.d(styleCreatorActivity2.z().getCustomStyleData().R());
                                            thumb.e(styleCreatorActivity2.z().getCustomStyleData().S());
                                            int iQ = styleCreatorActivity2.z().getCustomStyleData().Q();
                                            thumb.f.setColor(iQ);
                                            thumb.b().invalidate();
                                            advancedSeekBarLayout3.setProgress(styleCreatorActivity2.z().getCustomStyleData().T());
                                            advancedSeekBarLayout3.setSeekBarChangeListener(new zo0(thumb, 0));
                                            advancedSeekBarLayout.setProgress(styleCreatorActivity2.z().getCustomStyleData().R());
                                            advancedSeekBarLayout.setSeekBarChangeListener(new zo0(thumb, 1));
                                            advancedSeekBarLayout2.setProgress(styleCreatorActivity2.z().getCustomStyleData().S());
                                            advancedSeekBarLayout2.setSeekBarChangeListener(new zo0(thumb, 2));
                                            colorPickerView.setColor(iQ);
                                            ai0Var.o0 = new ap0(o14Var, thumb);
                                            d42 d42Var = new d42(styleCreatorActivity2);
                                            d42Var.y(R.string.thumb_editor);
                                            ((wa) d42Var.c).t = linearLayout;
                                            d42Var.v(android.R.string.ok, new l(4, vh0Var, o14Var));
                                            d42Var.t(android.R.string.cancel, new k(6));
                                            d42Var.d().show();
                                        }
                                    }
                                }
                            }
                        }
                        ki4.q("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
                        break;
                }
            }
        };
        Preference preferenceC015 = c0("custom_style_thumb_modifiers");
        preferenceC015.getClass();
        preferenceC015.e = new hh0(styleCreatorActivity, 2);
        d(styleCreatorActivity.x());
        SingleAdPreference singleAdPreference = (SingleAdPreference) c0("ad");
        if (singleAdPreference != null) {
            g0().f.l(singleAdPreference);
        }
        Preference preference2 = this.l0;
        preference2.getClass();
        preference2.e = new hh0(styleCreatorActivity, 3);
        Preference preference3 = this.m0;
        preference3.getClass();
        preference3.e = new hh0(styleCreatorActivity, 4);
        StyleCreatorActivity styleCreatorActivity2 = (StyleCreatorActivity) V();
        PreferenceScreen preferenceScreen2 = (PreferenceScreen) this.W.g;
        preferenceScreen2.getClass();
        ju0.d(preferenceScreen2, ((ts3) X()).X);
        ColorOptionsPreference colorOptionsPreference = this.f0;
        colorOptionsPreference.getClass();
        colorOptionsPreference.R = new th0(this, styleCreatorActivity2);
        MultiColorListPreference multiColorListPreference = this.g0;
        multiColorListPreference.getClass();
        multiColorListPreference.T = new th0(this, styleCreatorActivity2);
        ToggleButtonPreference toggleButtonPreference = this.i0;
        toggleButtonPreference.getClass();
        toggleButtonPreference.U = new th0(this, styleCreatorActivity2);
    }

    @Override // defpackage.p60
    public final void g(int i) {
        p60 p60Var = this.o0;
        if (p60Var != null) {
            p60Var.g(i);
        }
    }

    public final ws3 g0() {
        return (ws3) this.d0.getValue();
    }

    @Override // defpackage.p60
    public final void h(int i, int i2) {
        p60 p60Var = this.o0;
        if (p60Var != null) {
            p60Var.h(i, i2);
        }
    }

    public final void h0(ji0 ji0Var) {
        st3 st3Var;
        ji0Var.getClass();
        int iOrdinal = ji0Var.f0((StyleCreatorActivity) V()).ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            st3Var = st3.a;
        } else if (iOrdinal != 2 && iOrdinal != 3) {
            return;
        } else {
            st3Var = st3.b;
        }
        ToggleButtonDirectionPreference toggleButtonDirectionPreference = this.n0;
        toggleButtonDirectionPreference.getClass();
        toggleButtonDirectionPreference.O(st3Var);
        String strD = ji0Var.D();
        strD.getClass();
        toggleButtonDirectionPreference.N(strD);
    }

    public final void i0(StyleCreatorActivity styleCreatorActivity) {
        ColorsPreferenceGroup colorsPreferenceGroup = this.k0;
        colorsPreferenceGroup.getClass();
        colorsPreferenceGroup.Q();
        ColorsPreferenceGroup colorsPreferenceGroup2 = this.k0;
        colorsPreferenceGroup2.getClass();
        colorsPreferenceGroup2.P();
        String strL = xm5.l(styleCreatorActivity);
        boolean zEquals = strL.equals(v(R.string.value_custom_style_slider_type_track));
        boolean zEquals2 = strL.equals(v(R.string.value_custom_style_slider_type_fill));
        boolean zEquals3 = strL.equals(v(R.string.value_custom_style_slider_type_wave));
        boolean zEquals4 = strL.equals(v(R.string.value_custom_style_slider_type_fire));
        AdvancedSeekBarPreference advancedSeekBarPreference = this.j0;
        advancedSeekBarPreference.getClass();
        advancedSeekBarPreference.H(zEquals);
        Preference preference = this.l0;
        preference.getClass();
        preference.H(zEquals3);
        Preference preference2 = this.m0;
        preference2.getClass();
        preference2.H(zEquals4);
        ToggleButtonDirectionPreference toggleButtonDirectionPreference = this.n0;
        toggleButtonDirectionPreference.getClass();
        toggleButtonDirectionPreference.H(zEquals || zEquals2 || zEquals3);
        if (!zEquals && !zEquals2 && !zEquals3 && !zEquals4) {
            RuntimeException runtimeException = new RuntimeException("Unexpected sliderType: ".concat(strL));
            Log.e("VolumeStyles", "", runtimeException);
            FirebaseCrashlytics.getInstance().recordException(runtimeException);
            AdvancedSeekBarPreference advancedSeekBarPreference2 = this.j0;
            advancedSeekBarPreference2.getClass();
            advancedSeekBarPreference2.H(true);
        }
        nh0 nh0Var = (nh0) ei4.l(X(), nh0.class);
        if (nh0Var != null) {
            nh0Var.h0();
        }
    }

    @Override // defpackage.fw2
    public final void j() {
        this.e0 = false;
        SharedPreferences sharedPreferencesD = this.W.d();
        sharedPreferencesD.getClass();
        sharedPreferencesD.unregisterOnSharedPreferenceChangeListener(this);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        sharedPreferences.getClass();
        StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) V();
        int i = 2;
        int i2 = 1;
        if (um1.d(str, v(R.string.key_custom_style_accent_color_type))) {
            gh0 gh0Var = new gh0(xm5.k(styleCreatorActivity), i);
            int i3 = StyleCreatorActivity.P;
            styleCreatorActivity.w(gh0Var, true);
            return;
        }
        int i4 = 0;
        if (um1.d(str, v(R.string.key_custom_style_primary_accent_color))) {
            SharedPreferences sharedPreferences2 = styleCreatorActivity.getSharedPreferences(lv2.b(styleCreatorActivity), 0);
            sharedPreferences2.getClass();
            z50 z50Var = new z50(sharedPreferences2.getInt(styleCreatorActivity.getString(R.string.key_custom_style_primary_accent_color), styleCreatorActivity.getColor(R.color.default_custom_style_primary_accent_color)), 4);
            int i5 = StyleCreatorActivity.P;
            styleCreatorActivity.w(z50Var, true);
            return;
        }
        if (um1.d(str, v(R.string.key_custom_style_gradient_accent_colors))) {
            SharedPreferences sharedPreferences3 = styleCreatorActivity.getSharedPreferences(lv2.b(styleCreatorActivity), 0);
            sharedPreferences3.getClass();
            String string = styleCreatorActivity.getString(R.string.key_custom_style_gradient_accent_colors);
            string.getClass();
            int[] intArray = styleCreatorActivity.getResources().getIntArray(R.array.default_custom_style_gradient_accent_colors);
            intArray.getClass();
            wb wbVar = new wb(i2, um1.o(sharedPreferences3, string, new ArrayList(bm.o0(intArray))));
            int i6 = StyleCreatorActivity.P;
            styleCreatorActivity.w(wbVar, true);
            return;
        }
        if (um1.d(str, v(R.string.key_custom_style_slider_thickness))) {
            SharedPreferences sharedPreferences4 = styleCreatorActivity.getSharedPreferences(lv2.b(styleCreatorActivity), 0);
            sharedPreferences4.getClass();
            z50 z50Var2 = new z50(sharedPreferences4.getInt(styleCreatorActivity.getString(R.string.key_custom_style_slider_thickness), styleCreatorActivity.getResources().getInteger(R.integer.default_custom_style_slider_thickness)), 5);
            int i7 = StyleCreatorActivity.P;
            styleCreatorActivity.w(z50Var2, true);
            return;
        }
        if (um1.d(str, v(R.string.key_custom_style_slider_direction))) {
            SharedPreferences sharedPreferences5 = styleCreatorActivity.getSharedPreferences(lv2.b(styleCreatorActivity), 0);
            sharedPreferences5.getClass();
            String string2 = sharedPreferences5.getString(styleCreatorActivity.getString(R.string.key_custom_style_slider_direction), styleCreatorActivity.getString(R.string.default_custom_style_slider_direction));
            string2.getClass();
            ph0 ph0Var = new ph0(string2, styleCreatorActivity, this, i4);
            int i8 = StyleCreatorActivity.P;
            styleCreatorActivity.w(ph0Var, true);
            return;
        }
        if (!um1.d(str, v(R.string.key_custom_style_slider_type))) {
            if (um1.d(str, v(R.string.key_custom_style_slider_jump_to_touch))) {
                SharedPreferences sharedPreferences6 = styleCreatorActivity.getSharedPreferences(lv2.b(styleCreatorActivity), 0);
                sharedPreferences6.getClass();
                b60 b60Var = new b60(i, sharedPreferences6.getBoolean(styleCreatorActivity.getString(R.string.key_custom_style_slider_jump_to_touch), styleCreatorActivity.getResources().getBoolean(R.bool.default_custom_style_slider_jump_to_touch)));
                int i9 = StyleCreatorActivity.P;
                styleCreatorActivity.w(b60Var, true);
                return;
            }
            return;
        }
        String strL = xm5.l(styleCreatorActivity);
        ph0 ph0Var2 = new ph0(this, strL, styleCreatorActivity);
        int i10 = StyleCreatorActivity.P;
        styleCreatorActivity.w(ph0Var2, true);
        if (strL.equals(v(R.string.value_custom_style_slider_type_fire)) && xm5.k(styleCreatorActivity).equals(v(R.string.value_custom_style_accent_color_type_gradient))) {
            ColorOptionsPreference colorOptionsPreference = this.f0;
            colorOptionsPreference.getClass();
            String strV = v(R.string.value_custom_style_accent_color_type_solid);
            strV.getClass();
            colorOptionsPreference.N(strV, true);
        }
        i0(styleCreatorActivity);
    }
}
