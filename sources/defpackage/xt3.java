package defpackage;

import ads_mobile_sdk.ib;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.media.AudioManager;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tombayley.volumepanel.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xt3 {
    public static final ut3 a = ut3.z;

    public static String A(ut3 ut3Var, Context context) {
        ut3Var.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        return sharedPreferences.getString(y(ut3Var, "panel_position"), f(ut3Var, context));
    }

    public static st3 B(ut3 ut3Var) throws Exception {
        ut3Var.getClass();
        switch (ut3Var.ordinal()) {
            case 0:
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 11:
            case 12:
            case 14:
            case 15:
            case 17:
            case 18:
            case 21:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 29:
                break;
            case 1:
            case 4:
            case 10:
            case 13:
            case 16:
            case 20:
            case 22:
                break;
            case 19:
            case 30:
                break;
            case 28:
                ki4.k(ut3Var, "Style has no panel linked: ");
                break;
            default:
                ki4.a();
                break;
        }
        return null;
    }

    public static boolean C(ut3 ut3Var, Context context) {
        ut3Var.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        return sharedPreferences.getBoolean(y(ut3Var, "slider_jump_to_touch"), g(ut3Var));
    }

    public static Integer D(ut3 ut3Var, Context context) {
        ut3Var.getClass();
        Integer numH = h(ut3Var);
        if (numH == null) {
            return null;
        }
        return Integer.valueOf(s82.m(context, 0).getInt(y(ut3Var, "slider_length"), numH.intValue()));
    }

    public static Integer E(ut3 ut3Var, Context context) {
        ut3Var.getClass();
        Integer numJ = j(ut3Var);
        if (numJ == null) {
            return null;
        }
        return Integer.valueOf(s82.m(context, 0).getInt(y(ut3Var, "slider_thickness"), numJ.intValue()));
    }

    public static vo2 F(ut3 ut3Var, LayoutInflater layoutInflater) throws Exception {
        int i;
        ut3Var.getClass();
        switch (ut3Var.ordinal()) {
            case 0:
                i = R.layout.volume_panel_android;
                break;
            case 1:
                i = R.layout.volume_panel_horizontal_android;
                break;
            case 2:
                i = R.layout.volume_panel_ios;
                break;
            case 3:
                i = R.layout.volume_panel_miui;
                break;
            case 4:
                i = R.layout.volume_panel_horizontal_rubber;
                break;
            case 5:
                i = R.layout.volume_panel_oxygen_os;
                break;
            case 6:
                i = R.layout.volume_panel_one_ui;
                break;
            case 7:
                i = R.layout.volume_panel_emui;
                break;
            case 8:
                i = R.layout.volume_panel_wave;
                break;
            case 9:
                i = R.layout.volume_panel_fire;
                break;
            case 10:
                i = R.layout.volume_panel_horizontal_emoji;
                break;
            case 11:
                i = R.layout.volume_panel_windows_10;
                break;
            case 12:
                i = R.layout.volume_panel_knob_croller;
                break;
            case 13:
                i = R.layout.volume_panel_horizontal_one_ui;
                break;
            case 14:
                i = R.layout.volume_panel_rgb;
                break;
            case 15:
                i = R.layout.volume_panel_color_os_6;
                break;
            case 16:
                i = R.layout.volume_panel_horizontal_windows_phone;
                break;
            case 17:
                i = R.layout.volume_panel_paranoid;
                break;
            case 18:
                i = R.layout.volume_panel_realme;
                break;
            case 19:
                i = R.layout.volume_panel_ios_overlay;
                break;
            case 20:
                i = R.layout.volume_panel_horizontal_ios_alt;
                break;
            case 21:
                i = R.layout.volume_panel_vivo;
                break;
            case 22:
                i = R.layout.volume_panel_horizontal_smartisan;
                break;
            case 23:
                i = R.layout.volume_panel_custom;
                break;
            case 24:
                i = R.layout.volume_panel_android_12;
                break;
            case 25:
                i = R.layout.volume_panel_android_16;
                break;
            case 26:
                i = R.layout.volume_panel_android_16_rgb;
                break;
            case 27:
                i = R.layout.volume_panel_android_17;
                break;
            case 28:
                ki4.k(ut3Var, "Style has no panel linked: ");
                return null;
            case 29:
                i = R.layout.volume_panel_one_ui_3;
                break;
            case 30:
                i = R.layout.volume_panel_one_ui_3_expanded;
                break;
            default:
                ki4.a();
                return null;
        }
        View viewInflate = layoutInflater.inflate(i, (ViewGroup) null);
        viewInflate.getClass();
        return (vo2) viewInflate;
    }

    public static void G(Context context, ut3 ut3Var, int i) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        sharedPreferences.edit().putInt(y(ut3Var, "accent_color"), i).apply();
    }

    public static void H(Context context, ut3 ut3Var, int i) {
        ut3Var.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        sharedPreferences.edit().putInt(y(ut3Var, "accent_gradient_anim_speed"), i).apply();
    }

    public static void I(Context context, ut3 ut3Var, ArrayList arrayList) {
        SharedPreferences sharedPreferencesM = s82.m(context, 0);
        sharedPreferencesM.edit().putString(y(ut3Var, "accent_gradient_colors"), l50.T(arrayList, ",", null, null, 0, null, 62)).apply();
    }

    public static void J(Context context, ut3 ut3Var, z2 z2Var) {
        String str;
        ut3Var.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        String strY = y(ut3Var, "accent_gradient_type");
        int iOrdinal = z2Var.ordinal();
        if (iOrdinal == 0) {
            str = "none";
        } else if (iOrdinal == 1) {
            str = "reflect";
        } else {
            if (iOrdinal != 2) {
                ki4.a();
                return;
            }
            str = "pulse";
        }
        editorEdit.putString(strY, str).apply();
    }

    public static void K(Context context, ut3 ut3Var, int i) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        sharedPreferences.edit().putInt(y(ut3Var, "background_color"), i).apply();
    }

    public static void L(Context context, ut3 ut3Var, int i) {
        ut3Var.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        sharedPreferences.edit().putInt(y(ut3Var, "panel_corner_radius"), i).apply();
    }

    public static void M(Context context, ut3 ut3Var, String str) {
        ut3Var.getClass();
        if (str.equals("gradient")) {
            if (ei4.s(ut3.t, ut3.e, ut3.k, ut3.m, ut3.j).contains(ut3Var)) {
                return;
            }
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        sharedPreferences.edit().putString(y(ut3Var, "panel_color_type"), str).apply();
    }

    public static void N(Context context, ut3 ut3Var, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        sharedPreferences.edit().putString(y(ut3Var, "panel_position"), str).apply();
    }

    public static void O(Context context, ut3 ut3Var, boolean z) {
        ut3Var.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        sharedPreferences.edit().putBoolean(y(ut3Var, "slider_jump_to_touch"), z).apply();
    }

    public static void P(Context context, ut3 ut3Var, int i) {
        ut3Var.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        sharedPreferences.edit().putInt(y(ut3Var, "slider_length"), i).apply();
    }

    public static void Q(Context context, ut3 ut3Var, int i) {
        ut3Var.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        sharedPreferences.edit().putInt(y(ut3Var, "slider_thickness"), i).apply();
    }

    public static ArrayList a() {
        return ei4.e(ut3.a, ut3.b, ut3.y, ut3.z, ut3.A, ut3.B, ut3.c, ut3.d, ut3.e, ut3.f, ut3.g, ut3.h, ut3.i, ut3.j, ut3.k, ut3.l, ut3.m, ut3.n, ut3.o, ut3.p, ut3.q, ut3.r, ut3.s, ut3.u, ut3.v, ut3.w, ut3.t, ut3.D, ut3.x);
    }

    public static int b(ut3 ut3Var, Context context) {
        ut3Var.getClass();
        int iOrdinal = ut3Var.ordinal();
        if (iOrdinal == 2) {
            return context.getColor(R.color.ios_slider);
        }
        if (iOrdinal == 3) {
            return context.getColor(R.color.miui_slider);
        }
        if (iOrdinal == 9) {
            return context.getColor(R.color.fire_accent);
        }
        if (iOrdinal == 15) {
            return context.getColor(R.color.color_os_6_accent);
        }
        if (iOrdinal == 19) {
            return context.getColor(R.color.ios_overlay_accent_color);
        }
        if (iOrdinal == 20) {
            return context.getColor(R.color.ios_alt_horz_accent_color);
        }
        if (iOrdinal == 29 || iOrdinal == 30) {
            return context.getColor(R.color.color_one_ui_3_accent);
        }
        switch (iOrdinal) {
            case 25:
            case 26:
            case 27:
                return Color.rgb(62, ib.W0, 184);
            default:
                return context.getColor(R.color.android_slider);
        }
    }

    public static ArrayList c(ut3 ut3Var, Context context) {
        ut3Var.getClass();
        int iOrdinal = ut3Var.ordinal();
        return iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 8 ? iOrdinal != 15 ? ei4.e(Integer.valueOf(context.getColor(R.color.gradient_default_1)), Integer.valueOf(context.getColor(R.color.gradient_default_2))) : ei4.e(Integer.valueOf(context.getColor(R.color.gradient_coloros6_1)), Integer.valueOf(context.getColor(R.color.gradient_coloros6_2))) : ei4.e(Integer.valueOf(context.getColor(R.color.gradient_wave_1)), Integer.valueOf(context.getColor(R.color.gradient_wave_2))) : ei4.e(Integer.valueOf(context.getColor(R.color.gradient_miui_1)), Integer.valueOf(context.getColor(R.color.gradient_miui_2))) : ei4.e(Integer.valueOf(context.getColor(R.color.gradient_ios_1)), Integer.valueOf(context.getColor(R.color.gradient_ios_2)));
    }

    public static int d(ut3 ut3Var, Context context) {
        ut3Var.getClass();
        int iOrdinal = ut3Var.ordinal();
        return iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 9 ? iOrdinal != 26 ? iOrdinal != 14 ? iOrdinal != 15 ? iOrdinal != 19 ? iOrdinal != 20 ? (iOrdinal == 29 || iOrdinal == 30) ? context.getColor(R.color.color_one_ui_3_background) : context.getColor(R.color.panel_background) : context.getColor(R.color.ios_alt_horz_background_color) : context.getColor(R.color.ios_overlay_background_color) : context.getColor(R.color.color_os_6_background) : context.getColor(R.color.rgb_background_color) : context.getColor(R.color.android_16_rgb_background_color) : context.getColor(R.color.fire_background_color) : context.getColor(R.color.miui_panel_background) : context.getColor(R.color.ios_panel_background);
    }

    public static int e(ut3 ut3Var, Context context) throws Exception {
        ut3Var.getClass();
        int i = 25;
        switch (ut3Var.ordinal()) {
            case 0:
            case 7:
            case 8:
            case 9:
            case 12:
            case 14:
            case 17:
                i = 8;
                break;
            case 1:
            case 4:
            case 10:
                i = 5;
                break;
            case 2:
            case 6:
            case 21:
            case 22:
                i = 16;
                break;
            case 3:
            case 24:
                break;
            case 5:
                i = 14;
                break;
            case 11:
            case 16:
                i = 0;
                break;
            case 13:
            case 29:
            case 30:
                i = 20;
                break;
            case 15:
            case 18:
            case 19:
                i = 12;
                break;
            case 20:
                i = 24;
                break;
            case 23:
                i = 6;
                break;
            case 25:
            case 26:
            case 27:
                i = 28;
                break;
            case 28:
                ki4.k(ut3Var, "Style has no panel linked: ");
                return 0;
            default:
                ki4.a();
                return 0;
        }
        return (int) (d55.p(context, Integer.valueOf(i)) / (context.getResources().getDisplayMetrics().densityDpi / 160.0f));
    }

    public static String f(ut3 ut3Var, Context context) {
        ut3Var.getClass();
        int iOrdinal = B(ut3Var).ordinal();
        if (iOrdinal == 0) {
            return context.getString(R.string.key_panel_position_top);
        }
        if (iOrdinal == 1) {
            return context.getString(R.string.key_panel_position_right);
        }
        if (iOrdinal != 2 && iOrdinal != 3) {
            ki4.a();
        }
        return null;
    }

    public static boolean g(ut3 ut3Var) {
        ut3Var.getClass();
        return wt3.a[ut3Var.ordinal()] != 9;
    }

    public static Integer h(ut3 ut3Var) {
        ut3Var.getClass();
        switch (ut3Var.ordinal()) {
            case 0:
            case 5:
            case 7:
            case 11:
            case 14:
            case 18:
            case 21:
            case 23:
                return 120;
            case 1:
            case 4:
            case 10:
            case 12:
            case 13:
            case 16:
            case 19:
            case 20:
            case 22:
            case 28:
            default:
                return null;
            case 2:
            case 8:
            case 9:
                return 135;
            case 3:
            case 24:
                return 160;
            case 6:
                return 150;
            case 15:
                return 180;
            case 17:
                return 170;
            case 25:
            case 26:
            case 27:
                return 200;
            case 29:
            case 30:
                return 190;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int i(defpackage.ut3 r5, android.content.Context r6) {
        /*
            r5.getClass()
            int r5 = r5.ordinal()
            r0 = 6
            if (r5 == 0) goto L45
            r1 = 5
            if (r5 == r1) goto L44
            r1 = 11
            if (r5 == r1) goto L44
            r1 = 21
            if (r5 == r1) goto L44
            r1 = 2
            r2 = 10
            if (r5 == r1) goto L3d
            r1 = 3
            r3 = 7
            if (r5 == r1) goto L3f
            if (r5 == r3) goto L45
            r1 = 8
            if (r5 == r1) goto L3f
            r4 = 9
            if (r5 == r4) goto L3f
            r4 = 17
            if (r5 == r4) goto L45
            r0 = 18
            if (r5 == r0) goto L44
            r0 = 29
            if (r5 == r0) goto L3d
            r0 = 30
            if (r5 == r0) goto L41
            switch(r5) {
                case 24: goto L3f;
                case 25: goto L3d;
                case 26: goto L3d;
                case 27: goto L3d;
                default: goto L3b;
            }
        L3b:
            r0 = r1
            goto L45
        L3d:
            r0 = r2
            goto L45
        L3f:
            r0 = r3
            goto L45
        L41:
            r0 = 28
            goto L45
        L44:
            r0 = 4
        L45:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            int r5 = defpackage.d55.o(r6, r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xt3.i(ut3, android.content.Context):int");
    }

    public static Integer j(ut3 ut3Var) {
        ut3Var.getClass();
        switch (ut3Var.ordinal()) {
            case 0:
            case 1:
            case 4:
            case 7:
            case 10:
            case 14:
            case 22:
            case 23:
                return 50;
            case 2:
            case 15:
                return 48;
            case 3:
            case 5:
                return 52;
            case 6:
            case 24:
                return 42;
            case 8:
            case 9:
                return 46;
            case 11:
            case 13:
            case 18:
            case 21:
                return 45;
            case 12:
            case 19:
            case 28:
            default:
                return null;
            case 16:
            case 25:
            case 26:
            case 27:
                return 40;
            case 17:
                return 53;
            case 20:
                return 35;
            case 29:
            case 30:
                return 38;
        }
    }

    public static int k(ut3 ut3Var, o44 o44Var, int i) {
        Integer numValueOf;
        ut3Var.getClass();
        o44Var.getClass();
        sh1 sh1VarL = l(ut3Var);
        switch (o44Var.ordinal()) {
            case 0:
                fc4 fc4Var = fc4.m;
                return (fc4Var == null || !fc4Var.l) ? sh1VarL.v(i) : sh1VarL.j(i);
            case 1:
                l92 l92Var = l92.d;
                numValueOf = l92Var != null ? Integer.valueOf(((AudioManager) l92Var.c).getRingerMode()) : null;
                return (numValueOf != null && numValueOf.intValue() == 0) ? sh1VarL.m() : (numValueOf != null && numValueOf.intValue() == 1) ? sh1VarL.g() : sh1VarL.f(i);
            case 2:
                return sh1VarL.r(i);
            case 3:
                return sh1VarL.t(i);
            case 4:
                ww wwVar = ww.g;
                numValueOf = wwVar != null ? Integer.valueOf(wwVar.a()) : null;
                return (numValueOf != null && numValueOf.intValue() == 1) ? sh1VarL.s() : sh1VarL.h(i);
            case 5:
                return sh1VarL.k(i);
            case 6:
                return sh1VarL.p(i);
            case 7:
                return sh1VarL.e();
            case 8:
                return sh1VarL.w();
            default:
                ki4.a();
                return 0;
        }
    }

    public static sh1 l(ut3 ut3Var) {
        ut3Var.getClass();
        switch (ut3Var.ordinal()) {
            case 0:
            case 1:
            case 4:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 17:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
                return ke1.k;
            case 2:
            case 19:
                return ri1.c;
            case 3:
                return ri1.e;
            case 5:
                return tx.x;
            case 6:
            case 13:
                return ke1.l;
            case 7:
                return ti1.a;
            case 11:
                return ri1.i;
            case 15:
                return ri1.b;
            case 16:
                return vi1.a;
            case 18:
                return ri1.f;
            case 20:
                return ri1.d;
            case 21:
                return ri1.h;
            case 22:
                return ri1.g;
            case 28:
                return tx.w;
            case 29:
            case 30:
                return ju0.k;
            default:
                ki4.a();
                return null;
        }
    }

    public static String m(ut3 ut3Var) {
        ut3Var.getClass();
        switch (ut3Var.ordinal()) {
            case 0:
                return "android";
            case 1:
                return "android_horizontal";
            case 2:
                return "ios";
            case 3:
                return "miui";
            case 4:
                return "rubber_horizontal";
            case 5:
                return "oxygen_os";
            case 6:
                return "one_ui";
            case 7:
                return "emui";
            case 8:
                return "wave";
            case 9:
                return "fire";
            case 10:
                return "emoji_horizontal";
            case 11:
                return "windows_10";
            case 12:
                return "knob_croller";
            case 13:
                return "one_ui_horizontal";
            case 14:
                return "rgb";
            case 15:
                return "color_os_6";
            case 16:
                return "windows_phone_horizontal";
            case 17:
                return "paranoid_android";
            case 18:
                return "realme";
            case 19:
                return "ios_overlay";
            case 20:
                return "ios_alt_horizontal";
            case 21:
                return "vivo";
            case 22:
                return "smartisan_os_6";
            case 23:
                return "custom";
            case 24:
                return "android_12";
            case 25:
                return "android_16";
            case 26:
                return "android_16_rgb";
            case 27:
                return "android_17";
            case 28:
                return "one_ui_3_style";
            case 29:
            case 30:
                return "one_ui_3";
            default:
                ki4.a();
                return null;
        }
    }

    public static vt3 n(ut3 ut3Var, z61 z61Var) {
        ut3Var.getClass();
        int iOrdinal = ut3Var.ordinal();
        Integer num = null;
        int i = R.drawable.ic_apple_logo;
        int i2 = 4;
        switch (iOrdinal) {
            case 0:
            case 1:
            case 25:
            case 26:
            case 27:
                return new vt3(R.drawable.ic_android_logo, Integer.valueOf(z61Var.getColor(R.color.logo_android)), i2);
            case 2:
                TypedValue typedValue = new TypedValue();
                z61Var.getTheme().resolveAttribute(R.attr.colorText, typedValue, true);
                return new vt3(i, Integer.valueOf(typedValue.data), i2);
            case 3:
                return new vt3(R.drawable.ic_xiaomi_logo, Integer.valueOf(z61Var.getColor(R.color.logo_miui)), i2);
            case 4:
                return new vt3(R.drawable.ic_elastic, Integer.valueOf(z61Var.getColor(R.color.logo_elastic)), i2);
            case 5:
                return new vt3(R.drawable.ic_oneplus_logo, Integer.valueOf(z61Var.getColor(R.color.logo_oneplus)), i2);
            case 6:
            case 13:
            case 28:
            case 29:
            case 30:
                return new vt3(R.drawable.ic_samsung_logo, Integer.valueOf(z61Var.getColor(R.color.logo_samsung)), i2);
            case 7:
                return new vt3(R.drawable.emui_logo, Integer.valueOf(z61Var.getColor(R.color.logo_emui)), i2);
            case 8:
                return new vt3(R.drawable.ic_waves, Integer.valueOf(z61Var.getColor(R.color.logo_wave)), i2);
            case 9:
                return new vt3(R.drawable.ic_fire, Integer.valueOf(z61Var.getColor(R.color.logo_fire)), i2);
            case 10:
                return new vt3(R.drawable.ic_emoji, Integer.valueOf(z61Var.getColor(R.color.logo_elastic)), false);
            case 11:
                return new vt3(R.drawable.windows_10_logo, Integer.valueOf(z61Var.getColor(R.color.logo_windows_10)), i2);
            case 12:
                return new vt3(R.drawable.ic_knob, Integer.valueOf(z61Var.getColor(R.color.logo_knob)), i2);
            case 14:
                return new vt3(R.drawable.ic_rgb, num, 6);
            case 15:
                return new vt3(R.drawable.logo_color_os_6, Integer.valueOf(z61Var.getColor(R.color.logo_color_os_6)), false);
            case 16:
                return new vt3(R.drawable.windows_phone_logo, Integer.valueOf(z61Var.getColor(R.color.logo_windows_phone)), i2);
            case 17:
                return new vt3(R.drawable.logo_paranoid_android, Integer.valueOf(z61Var.getColor(R.color.logo_paranoid_android)), false);
            case 18:
                TypedValue typedValue2 = new TypedValue();
                z61Var.getTheme().resolveAttribute(R.attr.colorText, typedValue2, true);
                return new vt3(R.drawable.ic_logo_realme, Integer.valueOf(typedValue2.data), i2);
            case 19:
                TypedValue typedValue3 = new TypedValue();
                z61Var.getTheme().resolveAttribute(R.attr.colorText, typedValue3, true);
                return new vt3(i, Integer.valueOf(typedValue3.data), i2);
            case 20:
                TypedValue typedValue4 = new TypedValue();
                z61Var.getTheme().resolveAttribute(R.attr.colorText, typedValue4, true);
                return new vt3(i, Integer.valueOf(typedValue4.data), i2);
            case 21:
                TypedValue typedValue5 = new TypedValue();
                z61Var.getTheme().resolveAttribute(R.attr.colorText, typedValue5, true);
                return new vt3(R.drawable.ic_logo_vivo, Integer.valueOf(typedValue5.data), i2);
            case 22:
                return new vt3(R.drawable.ic_logo_smartisan, Integer.valueOf(z61Var.getColor(R.color.logo_smartisan)), i2);
            case 23:
                return new vt3(R.drawable.ic_pencil_filled, Integer.valueOf(z61Var.getColor(R.color.colorAccent)), i2);
            case 24:
                return new vt3(R.drawable.ic_android_12_logo, Integer.valueOf(z61Var.getColor(R.color.logo_android_12)), false);
            default:
                ki4.a();
                return null;
        }
    }

    public static String o(ut3 ut3Var, Context context) {
        ut3Var.getClass();
        switch (ut3Var.ordinal()) {
            case 0:
                String string = context.getString(R.string.style_android);
                string.getClass();
                return string;
            case 1:
                String string2 = context.getString(R.string.style_android_horz);
                string2.getClass();
                return string2;
            case 2:
                String string3 = context.getString(R.string.style_ios);
                string3.getClass();
                return string3;
            case 3:
                String string4 = context.getString(R.string.style_miui);
                string4.getClass();
                return string4;
            case 4:
                String string5 = context.getString(R.string.style_rubber_picker_horz);
                string5.getClass();
                return string5;
            case 5:
                String string6 = context.getString(R.string.style_oxygen_os);
                string6.getClass();
                return string6;
            case 6:
                String string7 = context.getString(R.string.style_one_ui);
                string7.getClass();
                return string7;
            case 7:
                String string8 = context.getString(R.string.style_emui);
                string8.getClass();
                return string8;
            case 8:
                String string9 = context.getString(R.string.style_wave);
                string9.getClass();
                return string9;
            case 9:
                String string10 = context.getString(R.string.style_fire);
                string10.getClass();
                return string10;
            case 10:
                String string11 = context.getString(R.string.style_emoji);
                string11.getClass();
                return string11;
            case 11:
                String string12 = context.getString(R.string.style_windows_10);
                string12.getClass();
                return string12;
            case 12:
                String string13 = context.getString(R.string.style_knob);
                string13.getClass();
                return string13;
            case 13:
                String string14 = context.getString(R.string.style_one_ui_horz);
                string14.getClass();
                return string14;
            case 14:
                String string15 = context.getString(R.string.style_rgb);
                string15.getClass();
                return string15;
            case 15:
                String string16 = context.getString(R.string.style_color_os_6);
                string16.getClass();
                return string16;
            case 16:
                String string17 = context.getString(R.string.style_windows_phone_horizontal);
                string17.getClass();
                return string17;
            case 17:
                String string18 = context.getString(R.string.style_paranoid_android);
                string18.getClass();
                return string18;
            case 18:
                String string19 = context.getString(R.string.style_realme);
                string19.getClass();
                return string19;
            case 19:
                String string20 = context.getString(R.string.style_ios_overlay);
                string20.getClass();
                return string20;
            case 20:
                String string21 = context.getString(R.string.style_ios_alt_horz);
                string21.getClass();
                return string21;
            case 21:
                String string22 = context.getString(R.string.style_vivo);
                string22.getClass();
                return string22;
            case 22:
                String string23 = context.getString(R.string.style_smartisan);
                string23.getClass();
                return string23;
            case 23:
                String string24 = context.getString(R.string.style_custom);
                string24.getClass();
                return string24;
            case 24:
                String string25 = context.getString(R.string.style_android_12);
                string25.getClass();
                return string25;
            case 25:
                String string26 = context.getString(R.string.style_android_16);
                string26.getClass();
                return string26;
            case 26:
                String string27 = context.getString(R.string.style_android_16_rgb);
                string27.getClass();
                return string27;
            case 27:
                String string28 = context.getString(R.string.style_android_17);
                string28.getClass();
                return string28;
            case 28:
                String string29 = context.getString(R.string.style_one_ui_3);
                string29.getClass();
                return string29;
            case 29:
            case 30:
                String string30 = context.getString(R.string.style_one_ui_4);
                string30.getClass();
                return string30;
            default:
                ki4.a();
                return null;
        }
    }

    public static int p(ut3 ut3Var, Context context) {
        ut3Var.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        return sharedPreferences.getInt(y(ut3Var, "accent_color"), b(ut3Var, context));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.v50 q(android.content.Context r10, defpackage.ut3 r11, boolean r12) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xt3.q(android.content.Context, ut3, boolean):v50");
    }

    public static long r(ut3 ut3Var, Context context) {
        ut3Var.getClass();
        context.getSharedPreferences(lv2.b(context), 0).getClass();
        return r3.getInt(y(ut3Var, "accent_gradient_anim_speed"), 2000);
    }

    public static ArrayList s(ut3 ut3Var, Context context) {
        ut3Var.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        return um1.o(sharedPreferences, y(ut3Var, "accent_gradient_colors"), c(ut3Var, context));
    }

    public static z2 t(ut3 ut3Var, Context context) {
        ut3Var.getClass();
        String strU = u(ut3Var, context);
        int iHashCode = strU.hashCode();
        z2 z2Var = z2.a;
        if (iHashCode == 3387192) {
            strU.equals("none");
            return z2Var;
        }
        if (iHashCode != 107027353) {
            if (iHashCode == 1085265597 && strU.equals("reflect")) {
                return z2.b;
            }
        } else if (strU.equals("pulse")) {
            return z2.c;
        }
        return z2Var;
    }

    public static String u(ut3 ut3Var, Context context) {
        ut3Var.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        String string = sharedPreferences.getString(y(ut3Var, "accent_gradient_type"), "reflect");
        string.getClass();
        return string;
    }

    public static int v(ut3 ut3Var, Context context) {
        ut3Var.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        return sharedPreferences.getInt(y(ut3Var, "background_color"), d(ut3Var, context));
    }

    public static int w(ut3 ut3Var, Context context) {
        ut3Var.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        return sharedPreferences.getInt(y(ut3Var, "panel_corner_radius"), e(ut3Var, context));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static ut3 x(String str) {
        switch (str.hashCode()) {
            case -1965879572:
                if (str.equals("ios_alt_horizontal")) {
                    return ut3.u;
                }
                break;
            case -1663787020:
                if (str.equals("android_horizontal")) {
                    return ut3.b;
                }
                break;
            case -1465593981:
                if (str.equals("android_16_rgb")) {
                    return ut3.A;
                }
                break;
            case -1442878652:
                if (str.equals("knob_croller")) {
                    return ut3.m;
                }
                break;
            case -1378575939:
                if (str.equals("emoji_horizontal")) {
                    return ut3.k;
                }
                break;
            case -1349088399:
                if (str.equals("custom")) {
                    return ut3.x;
                }
                break;
            case -1315894045:
                if (str.equals("oxygen_os")) {
                    return ut3.f;
                }
                break;
            case -1012440307:
                if (str.equals("one_ui")) {
                    return ut3.g;
                }
                break;
            case -934971466:
                if (str.equals("realme")) {
                    return ut3.s;
                }
                break;
            case -884061743:
                if (str.equals("windows_phone_horizontal")) {
                    return ut3.q;
                }
                break;
            case -861391249:
                if (str.equals("android")) {
                    return ut3.a;
                }
                break;
            case -471390690:
                if (str.equals("ios_overlay")) {
                    return ut3.t;
                }
                break;
            case -393870186:
                if (str.equals("one_ui_horizontal")) {
                    return ut3.n;
                }
                break;
            case -366806157:
                if (str.equals("one_ui_3_style")) {
                    return ut3.C;
                }
                break;
            case -90819053:
                if (str.equals("rubber_horizontal")) {
                    return ut3.e;
                }
                break;
            case 104461:
                if (str.equals("ios")) {
                    return ut3.c;
                }
                break;
            case 112845:
                if (str.equals("rgb")) {
                    return ut3.o;
                }
                break;
            case 3117372:
                if (str.equals("emui")) {
                    return ut3.h;
                }
                break;
            case 3143222:
                if (str.equals("fire")) {
                    return ut3.j;
                }
                break;
            case 3351856:
                if (str.equals("miui")) {
                    return ut3.d;
                }
                break;
            case 3620012:
                if (str.equals("vivo")) {
                    return ut3.v;
                }
                break;
            case 3642105:
                if (str.equals("wave")) {
                    return ut3.i;
                }
                break;
            case 65979308:
                if (str.equals("paranoid_android")) {
                    return ut3.r;
                }
                break;
            case 722987505:
                if (str.equals("android_12")) {
                    return ut3.y;
                }
                break;
            case 722987509:
                if (str.equals("android_16")) {
                    return ut3.z;
                }
                break;
            case 722987510:
                if (str.equals("android_17")) {
                    return ut3.B;
                }
                break;
            case 879951194:
                if (str.equals("smartisan_os_6")) {
                    return ut3.w;
                }
                break;
            case 1289543671:
                if (str.equals("color_os_6")) {
                    return ut3.p;
                }
                break;
            case 1863456091:
                if (str.equals("windows_10")) {
                    return ut3.l;
                }
                break;
            case 2002444161:
                if (str.equals("one_ui_3")) {
                    return ut3.D;
                }
                break;
        }
        RuntimeException runtimeException = new RuntimeException("Unexpected style key: ".concat(str));
        Log.e("VolumeStyles", "", runtimeException);
        FirebaseCrashlytics.getInstance().recordException(runtimeException);
        return a;
    }

    public static String y(ut3 ut3Var, String str) {
        ut3Var.getClass();
        return s82.y(m(ut3Var), "_", str);
    }

    public static String z(ut3 ut3Var, Context context) {
        ut3Var.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        String string = sharedPreferences.getString(y(ut3Var, "panel_color_type"), "solid");
        string.getClass();
        return string;
    }
}
