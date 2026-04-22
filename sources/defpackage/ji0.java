package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.google.gson.a;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.model.stylecreator.gson.deserializer.ColorArrayJsonAdapter;
import com.tombayley.volumepanel.app.model.stylecreator.gson.deserializer.ColorJsonAdapter;
import com.tombayley.volumepanel.app.model.stylecreator.gson.deserializer.LenientTypeAdapterFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ji0 {

    @wg3("wrapper_items_start")
    private String[] A;

    @wg3("wrapper_items_start_inside")
    private String[] B;

    @wg3("wrapper_items_center_inside")
    private String[] C;

    @wg3("wrapper_items_end_inside")
    private String[] D;

    @wg3("wrapper_items_end")
    private String[] E;

    @wg3("expand_btn_position")
    private String F;

    @wg3("use_accent_for_icons")
    private boolean G;

    @wg3("corner_radius")
    private int H;

    @wg3("panel_pos")
    private String I;

    @wg3("slider_orientation")
    private String J;

    @op1(ColorJsonAdapter.class)
    @wg3("background_color")
    @k63
    private int K;

    @wg3("wrapper_layout_type")
    @k63
    private String L;

    @op1(ColorArrayJsonAdapter.class)
    @wg3("panel_outline_colors")
    @j63
    private int[] M;

    @wg3("panel_outline_thickness")
    private int N;

    @wg3("panel_outline_anim_duration")
    private int O;

    @wg3("panel_outline_animate")
    private boolean P;

    @wg3("panel_screen_animation")
    @k63
    private String Q;

    @wg3("icon_style_brightness")
    private String R;

    @wg3("icon_style_media")
    private String S;

    @wg3("icon_style_ring")
    private String T;

    @wg3("icon_style_alarm")
    private String U;

    @wg3("icon_style_voice_call")
    private String V;

    @wg3("icon_style_notification")
    private String W;

    @wg3("icon_style_cast")
    private String X;

    @wg3("icon_style_voice_call_bt")
    private String Y;

    @wg3("icon_style_system")
    private String Z;

    @wg3("app_version_code")
    private int a;

    @wg3("slider_length")
    private int b;

    @wg3("slider_thickness")
    private int c;

    @wg3("slider_type")
    private String d;

    @wg3("slider_corner_radius")
    private int e;

    @wg3("accent_color_type")
    @j63
    private String f;

    @op1(ColorJsonAdapter.class)
    @wg3("primary_accent_color")
    @j63
    private int g;

    @op1(ColorArrayJsonAdapter.class)
    @wg3("gradient_accent_colors")
    @j63
    private int[] h;

    @wg3("gradient_accent_color_type")
    private String i;

    @wg3("gradient_accent_color_duration")
    private long j;

    @wg3("slider_direction")
    private String k;

    @wg3("thumb_size")
    private int l;

    @wg3("thumb_outline_thickness")
    private int m;

    @op1(ColorJsonAdapter.class)
    @wg3("thumb_outline_color")
    private int n;

    @wg3("thumb_shadow_size")
    private int o;

    @wg3("thumb_modifier_scale")
    private float p;

    @wg3("slider_modifier_scale")
    private float q;

    @wg3("slider_modifier_thickness_scale")
    private float r;

    @wg3("slider_jump_to_touch")
    private Boolean s;

    @wg3("slider_wave_velocity")
    private float t;

    @wg3("slider_wave_height")
    private int u;

    @wg3("slider_wave_number")
    private int v;

    @wg3("slider_wave_particles")
    private Boolean w;

    @wg3("slider_fire_particles")
    private Boolean x;

    @wg3("wrapper_thickness")
    private int y;

    @wg3("wrapper_spacing")
    private int z;

    public ji0(int i, int i2, int i3, String str, int i4, String str2, int i5, int[] iArr, String str3, long j, String str4, int i6, int i7, int i8, int i9, float f, float f2, float f3, Boolean bool, float f4, int i10, int i11, Boolean bool2, Boolean bool3, int i12, int i13, String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4, String[] strArr5, String str5, boolean z, int i14, String str6, String str7, int i15, String str8, int[] iArr2, int i16, int i17, boolean z2, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
        this.e = i4;
        this.f = str2;
        this.g = i5;
        this.h = iArr;
        this.i = str3;
        this.j = j;
        this.k = str4;
        this.l = i6;
        this.m = i7;
        this.n = i8;
        this.o = i9;
        this.p = f;
        this.q = f2;
        this.r = f3;
        this.s = bool;
        this.t = f4;
        this.u = i10;
        this.v = i11;
        this.w = bool2;
        this.x = bool3;
        this.y = i12;
        this.z = i13;
        this.A = strArr;
        this.B = strArr2;
        this.C = strArr3;
        this.D = strArr4;
        this.E = strArr5;
        this.F = str5;
        this.G = z;
        this.H = i14;
        this.I = str6;
        this.J = str7;
        this.K = i15;
        this.L = str8;
        this.M = iArr2;
        this.N = i16;
        this.O = i17;
        this.P = z2;
        this.Q = str9;
        this.R = str10;
        this.S = str11;
        this.T = str12;
        this.U = str13;
        this.V = str14;
        this.W = str15;
        this.X = str16;
        this.Y = str17;
        this.Z = str18;
    }

    public static ji0 c(ji0 ji0Var) {
        return new ji0(ji0Var.a, ji0Var.b, ji0Var.c, ji0Var.d, ji0Var.e, ji0Var.f, ji0Var.g, ji0Var.h, ji0Var.i, ji0Var.j, ji0Var.k, ji0Var.l, ji0Var.m, ji0Var.n, ji0Var.o, ji0Var.p, ji0Var.q, ji0Var.r, ji0Var.s, ji0Var.t, ji0Var.u, ji0Var.v, ji0Var.w, ji0Var.x, ji0Var.y, ji0Var.z, ji0Var.A, ji0Var.B, ji0Var.C, ji0Var.D, ji0Var.E, ji0Var.F, ji0Var.G, ji0Var.H, ji0Var.I, ji0Var.J, ji0Var.K, ji0Var.L, ji0Var.M, ji0Var.N, ji0Var.O, ji0Var.P, ji0Var.Q, ji0Var.R, ji0Var.S, ji0Var.T, ji0Var.U, ji0Var.V, ji0Var.W, ji0Var.X, ji0Var.Y, ji0Var.Z);
    }

    public final String A() {
        return this.Q;
    }

    public final void A0(boolean z) {
        this.P = z;
    }

    public final int B() {
        return this.g;
    }

    public final void B0(int[] iArr) {
        this.M = iArr;
    }

    public final int C() {
        return this.e;
    }

    public final void C0(int i) {
        this.N = i;
    }

    public final String D() {
        return this.k;
    }

    public final void D0(Context context, String str) {
        this.I = str;
        int iOrdinal = f0(context).ordinal();
        String str2 = "vertical";
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2 || iOrdinal == 3) {
                str2 = "horizontal";
            } else {
                Exception exc = new Exception("Unexpected position: ".concat(str));
                nm4.n("VolumeStyles", "", exc, exc);
            }
        }
        this.J = str2;
    }

    public final Boolean E() {
        return this.x;
    }

    public final void E0(String str) {
        this.Q = str;
    }

    public final Boolean F() {
        return this.s;
    }

    public final void F0(int i) {
        this.g = i;
    }

    public final int G() {
        return this.b;
    }

    public final void G0(int i) {
        this.e = i;
    }

    public final float H() {
        return this.q;
    }

    public final void H0(String str) {
        this.k = str;
    }

    public final float I() {
        return this.r;
    }

    public final void I0(Boolean bool) {
        this.x = bool;
    }

    public final int J() {
        return this.c;
    }

    public final void J0(Boolean bool) {
        this.s = bool;
    }

    public final String K() {
        return this.d;
    }

    public final void K0(int i) {
        this.b = i;
    }

    public final int L() {
        return this.u;
    }

    public final void L0(float f) {
        this.q = f;
    }

    public final int M() {
        return this.v;
    }

    public final void M0(float f) {
        this.r = f;
    }

    public final Boolean N() {
        return this.w;
    }

    public final void N0(int i) {
        this.c = i;
    }

    public final float O() {
        return this.t;
    }

    public final void O0(String str) {
        this.d = str;
    }

    public final float P() {
        return this.p;
    }

    public final void P0(int i) {
        this.u = i;
    }

    public final int Q() {
        return this.n;
    }

    public final void Q0(int i) {
        this.v = i;
    }

    public final int R() {
        return this.m;
    }

    public final void R0(Boolean bool) {
        this.w = bool;
    }

    public final int S() {
        return this.o;
    }

    public final void S0(float f) {
        this.t = f;
    }

    public final int T() {
        return this.l;
    }

    public final void T0(float f) {
        this.p = f;
    }

    public final boolean U() {
        return this.G;
    }

    public final void U0(int i) {
        this.n = i;
    }

    public final float V() {
        return this.t / 10.0f;
    }

    public final void V0(int i) {
        this.m = i;
    }

    public final String[] W() {
        return this.C;
    }

    public final void W0(int i) {
        this.o = i;
    }

    public final String[] X() {
        return this.E;
    }

    public final void X0(int i) {
        this.l = i;
    }

    public final String[] Y() {
        return this.D;
    }

    public final void Y0(boolean z) {
        this.G = z;
    }

    public final String[] Z() {
        return this.A;
    }

    public final void Z0(String[] strArr) {
        this.C = strArr;
    }

    public final tt3 a(Context context) {
        ut3 ut3Var = xt3.a;
        String str = this.f;
        str.getClass();
        boolean zEquals = str.equals(context.getString(R.string.value_custom_style_accent_color_type_solid));
        tt3 tt3Var = tt3.a;
        return (!zEquals && str.equals(context.getString(R.string.value_custom_style_accent_color_type_gradient))) ? tt3.b : tt3Var;
    }

    public final String[] a0() {
        return this.B;
    }

    public final void a1(String[] strArr) {
        this.E = strArr;
    }

    public final z2 b(Context context) {
        String str = this.i;
        if (um1.d(str, context.getString(R.string.value_custom_style_accent_gradient_type_none))) {
            return z2.a;
        }
        boolean zD = um1.d(str, context.getString(R.string.value_custom_style_accent_gradient_type_reflect));
        z2 z2Var = z2.b;
        return (!zD && um1.d(str, context.getString(R.string.value_custom_style_accent_gradient_type_pulse))) ? z2.c : z2Var;
    }

    public final int b0() {
        return this.z;
    }

    public final void b1(String[] strArr) {
        this.D = strArr;
    }

    public final int c0() {
        return this.y;
    }

    public final void c1(String[] strArr) {
        this.A = strArr;
    }

    public final void d(Context context, ji0 ji0Var) {
        context.getClass();
        Resources resources = context.getResources();
        if (ji0Var == null) {
            ji0Var = vk5.j(context);
        }
        if (this.a < 129 && this.n == 0) {
            this.n = -16777216;
        }
        if (this.b == 0) {
            this.b = ji0Var.b;
        }
        if (this.c == 0) {
            this.c = ji0Var.c;
        }
        if (this.d == null) {
            this.d = ji0Var.d;
        }
        if (this.f == null) {
            this.f = ji0Var.f;
        }
        if (this.g == 0) {
            this.g = ji0Var.g;
        }
        if (this.h == null) {
            this.h = ji0Var.h;
        }
        if (this.i == null) {
            this.i = ji0Var.i;
        }
        if (this.j <= 0) {
            this.j = ji0Var.j;
        }
        if (this.k == null) {
            this.k = ji0Var.k;
        }
        if (this.s == null) {
            this.s = ji0Var.s;
        }
        if (this.y == 0) {
            this.y = ji0Var.y;
        }
        if (this.A == null) {
            this.A = ji0Var.A;
        }
        if (this.B == null) {
            this.B = ji0Var.B;
        }
        if (this.C == null) {
            this.C = ji0Var.C;
        }
        if (this.D == null) {
            this.D = ji0Var.D;
        }
        if (this.E == null) {
            this.E = ji0Var.E;
        }
        if (this.F == null) {
            this.F = ji0Var.F;
        }
        if (this.I == null) {
            this.I = ji0Var.I;
        }
        if (this.J == null) {
            this.J = ji0Var.J;
        }
        if (this.L == null) {
            this.L = ji0Var.L;
        }
        if (this.M == null) {
            this.M = ji0Var.M;
        }
        if (this.O == 0) {
            this.O = ji0Var.O;
        }
        if (this.Q == null) {
            this.Q = ji0Var.Q;
        }
        String str = bi0.b;
        HashSet hashSet = new HashSet();
        ut3 ut3Var = xt3.a;
        ArrayList arrayListA = xt3.a();
        int size = arrayListA.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListA.get(i);
            i++;
            ut3 ut3Var2 = xt3.a;
            hashSet.add(xt3.m((ut3) obj));
        }
        if (!l50.L(hashSet, this.R)) {
            this.R = str;
        }
        if (!l50.L(hashSet, this.S)) {
            this.S = str;
        }
        if (!l50.L(hashSet, this.T)) {
            this.T = str;
        }
        if (!l50.L(hashSet, this.U)) {
            this.U = str;
        }
        if (!l50.L(hashSet, this.V)) {
            this.V = str;
        }
        if (!l50.L(hashSet, this.W)) {
            this.W = str;
        }
        if (!l50.L(hashSet, this.X)) {
            this.X = str;
        }
        if (!l50.L(hashSet, this.Y)) {
            this.Y = str;
        }
        if (!l50.L(hashSet, this.Z)) {
            this.Z = str;
        }
        String[] stringArray = context.getResources().getStringArray(R.array.value_custom_style_slider_types);
        stringArray.getClass();
        if (!bm.U(this.d, stringArray)) {
            this.d = ji0Var.d;
        }
        String[] stringArray2 = context.getResources().getStringArray(R.array.value_custom_style_accent_color_types);
        stringArray2.getClass();
        if (!bm.U(this.f, stringArray2)) {
            this.f = ji0Var.f;
        }
        String[] stringArray3 = context.getResources().getStringArray(R.array.value_custom_style_accent_gradient_types);
        stringArray3.getClass();
        if (!bm.U(this.i, stringArray3)) {
            this.i = ji0Var.i;
        }
        String[] stringArray4 = context.getResources().getStringArray(R.array.value_custom_style_slider_directions);
        stringArray4.getClass();
        if (!bm.U(this.k, stringArray4)) {
            this.k = ji0Var.k;
        }
        String[] stringArray5 = context.getResources().getStringArray(R.array.value_custom_style_expand_btn_positions);
        stringArray5.getClass();
        if (!bm.U(this.F, stringArray5)) {
            this.F = ji0Var.F;
        }
        if (!bm.U(this.J, n52.b)) {
            this.J = ji0Var.J;
        }
        String[] stringArray6 = context.getResources().getStringArray(R.array.value_custom_style_wrappers_layout_types);
        stringArray6.getClass();
        if (!bm.U(this.L, stringArray6)) {
            this.L = ji0Var.L;
        }
        if (!bm.U(this.Q, n52.c)) {
            this.Q = ji0Var.Q;
        }
        float integer = resources.getInteger(R.integer.wave_speed_min);
        float integer2 = resources.getInteger(R.integer.wave_speed_max);
        int integer3 = resources.getInteger(R.integer.wave_height_min);
        int integer4 = resources.getInteger(R.integer.wave_height_max);
        int integer5 = resources.getInteger(R.integer.wave_count_min);
        int integer6 = resources.getInteger(R.integer.wave_count_max);
        float f = this.t;
        if (integer > f || f > integer2) {
            this.t = ji0Var.t;
        }
        int i2 = this.u;
        if (integer3 > i2 || i2 > integer4) {
            this.u = ji0Var.u;
        }
        int i3 = this.v;
        if (integer5 > i3 || i3 > integer6) {
            this.v = ji0Var.v;
        }
        if (this.w == null) {
            this.w = ji0Var.w;
        }
        if (this.x == null) {
            this.x = ji0Var.x;
        }
        if (this.b > resources.getInteger(R.integer.custom_style_slider_length_max)) {
            this.b = resources.getInteger(R.integer.custom_style_slider_length_max);
        } else if (this.b < resources.getInteger(R.integer.custom_style_slider_length_min)) {
            this.b = resources.getInteger(R.integer.custom_style_slider_length_min);
        }
        if (this.c > resources.getInteger(R.integer.custom_style_slider_thickness_max)) {
            this.c = resources.getInteger(R.integer.custom_style_slider_thickness_max);
        } else if (this.c < resources.getInteger(R.integer.custom_style_slider_thickness_min)) {
            this.c = resources.getInteger(R.integer.custom_style_slider_thickness_min);
        }
        if (this.l > resources.getInteger(R.integer.custom_style_thumb_size_max)) {
            this.l = resources.getInteger(R.integer.custom_style_thumb_size_max);
        } else if (this.l < resources.getInteger(R.integer.custom_style_thumb_size_min)) {
            this.l = resources.getInteger(R.integer.custom_style_thumb_size_min);
        }
        int[] iArr = this.h;
        if (iArr != null && iArr.length > 20) {
            iArr.getClass();
            nl1.n(20, iArr.length);
            int[] iArrCopyOfRange = Arrays.copyOfRange(iArr, 0, 20);
            iArrCopyOfRange.getClass();
            this.h = iArrCopyOfRange;
        }
        if (this.j > resources.getInteger(R.integer.custom_style_accent_gradient_duration_max)) {
            this.j = resources.getInteger(R.integer.custom_style_accent_gradient_duration_max);
        } else if (this.j < resources.getInteger(R.integer.custom_style_accent_gradient_duration_min)) {
            this.j = resources.getInteger(R.integer.custom_style_accent_gradient_duration_min);
        }
        if (this.y > resources.getInteger(R.integer.custom_style_wrapper_thickness_max)) {
            this.y = resources.getInteger(R.integer.custom_style_wrapper_thickness_max);
        } else if (this.y < resources.getInteger(R.integer.custom_style_wrapper_thickness_min)) {
            this.y = resources.getInteger(R.integer.custom_style_wrapper_thickness_min);
        }
        if (this.z > resources.getInteger(R.integer.custom_style_wrapper_spacing_max)) {
            this.z = resources.getInteger(R.integer.custom_style_wrapper_spacing_max);
        } else if (this.z < resources.getInteger(R.integer.custom_style_wrapper_spacing_min)) {
            this.z = resources.getInteger(R.integer.custom_style_wrapper_spacing_min);
        }
        int[] iArr2 = this.M;
        if (iArr2 != null && iArr2.length > 20) {
            iArr2.getClass();
            nl1.n(20, iArr2.length);
            int[] iArrCopyOfRange2 = Arrays.copyOfRange(iArr2, 0, 20);
            iArrCopyOfRange2.getClass();
            this.M = iArrCopyOfRange2;
        }
        if (this.O > resources.getInteger(R.integer.custom_style_outline_duration_max)) {
            this.O = resources.getInteger(R.integer.custom_style_outline_duration_max);
        } else if (this.O < resources.getInteger(R.integer.custom_style_outline_duration_min)) {
            this.O = resources.getInteger(R.integer.custom_style_outline_duration_min);
        }
        hi0 hi0VarJ1 = j1(context);
        hi0 hi0Var = hi0.c;
        sn2 sn2Var = sn2.b;
        sn2 sn2Var2 = sn2.a;
        pm3 pm3Var = pm3.d;
        pm3 pm3Var2 = pm3.c;
        if (hi0VarJ1 == hi0Var) {
            pm3 pm3VarI1 = i1(context);
            if (pm3VarI1 != pm3Var2 && pm3VarI1 != pm3Var) {
                this.I = ji0Var.I;
                this.k = ji0Var.k;
            }
            sn2 sn2VarF0 = f0(context);
            if (sn2VarF0 != sn2Var2 && sn2VarF0 != sn2Var) {
                this.I = ji0Var.I;
                this.k = ji0Var.k;
            }
        } else if (hi0VarJ1 == hi0.d) {
            if (i1(context) != pm3Var2) {
                this.I = ji0Var.I;
                this.k = ji0Var.k;
            }
            sn2 sn2VarF02 = f0(context);
            if (sn2VarF02 != sn2Var2 && sn2VarF02 != sn2Var) {
                this.I = ji0Var.I;
                this.k = ji0Var.k;
            }
        }
        pm3 pm3VarI12 = i1(context);
        int iOrdinal = f0(context).ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            if (pm3VarI12 == pm3Var2 || pm3VarI12 == pm3Var) {
                return;
            }
            this.k = context.getResources().getString(R.string.value_custom_style_slider_direction_bot_top);
            return;
        }
        if (iOrdinal != 2 && iOrdinal != 3) {
            this.I = ji0Var.I;
        } else {
            if (pm3VarI12 == pm3.a || pm3VarI12 == pm3.b) {
                return;
            }
            this.k = context.getResources().getString(R.string.value_custom_style_slider_direction_left_right);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d0(android.content.Context r4) {
        /*
            r3 = this;
            fi0 r4 = r3.e(r4)
            fi0 r0 = defpackage.fi0.a
            r1 = 0
            r2 = 1
            if (r4 != r0) goto Lc
            r4 = r2
            goto Ld
        Lc:
            r4 = r1
        Ld:
            java.lang.String[] r0 = r3.A
            if (r0 == 0) goto L19
            int r0 = r0.length
            if (r0 != 0) goto L16
            r0 = r2
            goto L17
        L16:
            r0 = r1
        L17:
            r0 = r0 ^ r2
            goto L1a
        L19:
            r0 = r1
        L1a:
            if (r0 != 0) goto L2e
            java.lang.String[] r3 = r3.E
            if (r3 == 0) goto L28
            int r3 = r3.length
            if (r3 != 0) goto L25
            r3 = r2
            goto L26
        L25:
            r3 = r1
        L26:
            r3 = r3 ^ r2
            goto L29
        L28:
            r3 = r1
        L29:
            if (r3 == 0) goto L2c
            goto L2e
        L2c:
            r3 = r1
            goto L2f
        L2e:
            r3 = r2
        L2f:
            if (r3 != 0) goto L35
            if (r4 == 0) goto L34
            goto L35
        L34:
            return r1
        L35:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ji0.d0(android.content.Context):boolean");
    }

    public final void d1(String[] strArr) {
        this.B = strArr;
    }

    public final fi0 e(Context context) {
        String str = this.F;
        boolean zD = um1.d(str, context.getString(R.string.value_custom_style_expand_btn_position_inside_wrapper_end));
        fi0 fi0Var = fi0.a;
        return (!zD && um1.d(str, context.getString(R.string.value_custom_style_expand_btn_position_outside_wrapper_end))) ? fi0.b : fi0Var;
    }

    public final boolean e0(Context context) {
        boolean z = k1(context) == ii0.a;
        hi0 hi0VarJ1 = j1(context);
        return z && (hi0VarJ1 == hi0.b || hi0VarJ1 == hi0.c || hi0VarJ1 == hi0.d || hi0VarJ1 == hi0.e) && !d0(context);
    }

    public final void e1(int i) {
        this.z = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ji0)) {
            return false;
        }
        ji0 ji0Var = (ji0) obj;
        return this.a == ji0Var.a && this.b == ji0Var.b && this.c == ji0Var.c && um1.d(this.d, ji0Var.d) && this.e == ji0Var.e && um1.d(this.f, ji0Var.f) && this.g == ji0Var.g && um1.d(this.h, ji0Var.h) && um1.d(this.i, ji0Var.i) && this.j == ji0Var.j && um1.d(this.k, ji0Var.k) && this.l == ji0Var.l && this.m == ji0Var.m && this.n == ji0Var.n && this.o == ji0Var.o && Float.compare(this.p, ji0Var.p) == 0 && Float.compare(this.q, ji0Var.q) == 0 && Float.compare(this.r, ji0Var.r) == 0 && um1.d(this.s, ji0Var.s) && Float.compare(this.t, ji0Var.t) == 0 && this.u == ji0Var.u && this.v == ji0Var.v && um1.d(this.w, ji0Var.w) && um1.d(this.x, ji0Var.x) && this.y == ji0Var.y && this.z == ji0Var.z && um1.d(this.A, ji0Var.A) && um1.d(this.B, ji0Var.B) && um1.d(this.C, ji0Var.C) && um1.d(this.D, ji0Var.D) && um1.d(this.E, ji0Var.E) && um1.d(this.F, ji0Var.F) && this.G == ji0Var.G && this.H == ji0Var.H && um1.d(this.I, ji0Var.I) && um1.d(this.J, ji0Var.J) && this.K == ji0Var.K && um1.d(this.L, ji0Var.L) && um1.d(this.M, ji0Var.M) && this.N == ji0Var.N && this.O == ji0Var.O && this.P == ji0Var.P && um1.d(this.Q, ji0Var.Q) && um1.d(this.R, ji0Var.R) && um1.d(this.S, ji0Var.S) && um1.d(this.T, ji0Var.T) && um1.d(this.U, ji0Var.U) && um1.d(this.V, ji0Var.V) && um1.d(this.W, ji0Var.W) && um1.d(this.X, ji0Var.X) && um1.d(this.Y, ji0Var.Y) && um1.d(this.Z, ji0Var.Z);
    }

    public final String f() {
        return this.f;
    }

    public final sn2 f0(Context context) {
        context.getClass();
        String str = this.I;
        if (um1.d(str, context.getString(R.string.value_custom_style_panel_position_left))) {
            return sn2.a;
        }
        if (um1.d(str, context.getString(R.string.value_custom_style_panel_position_top))) {
            return sn2.c;
        }
        boolean zD = um1.d(str, context.getString(R.string.value_custom_style_panel_position_right));
        sn2 sn2Var = sn2.b;
        return (!zD && um1.d(str, context.getString(R.string.value_custom_style_panel_position_bottom))) ? sn2.d : sn2Var;
    }

    public final void f1(int i) {
        this.y = i;
    }

    public final long g() {
        return this.j;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final gi0 g0() {
        String str = this.Q;
        str.getClass();
        int iHashCode = str.hashCode();
        gi0 gi0Var = gi0.a;
        switch (iHashCode) {
            case -1393025834:
                return !str.equals("slide_bounce") ? gi0Var : gi0.c;
            case -583802564:
                return !str.equals("slide_scale") ? gi0Var : gi0.b;
            case 60913387:
                return !str.equals("slide_scale_bounce") ? gi0Var : gi0.d;
            case 1089157194:
                str.equals("slide_fade");
                return gi0Var;
            default:
                return gi0Var;
        }
    }

    public final void g1(String str) {
        this.L = str;
    }

    public final int h() {
        return this.K;
    }

    public final void h0(String str) {
        this.f = str;
    }

    public final void h1() {
        if (this.b > 180) {
            this.b = 180;
        }
        if (this.y > 100) {
            this.y = 100;
        }
        if (this.z > 30) {
            this.y = 30;
        }
    }

    public final int hashCode() {
        int iE = pk4.e(this.c, pk4.e(this.b, Integer.hashCode(this.a) * 31, 31), 31);
        String str = this.d;
        int iE2 = pk4.e(this.e, (iE + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.f;
        int iE3 = pk4.e(this.g, (iE2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        int[] iArr = this.h;
        int iHashCode = (iE3 + (iArr == null ? 0 : Arrays.hashCode(iArr))) * 31;
        String str3 = this.i;
        int iH = pk4.h((iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31, this.j, 31);
        String str4 = this.k;
        int iJ = s82.j(s82.j(s82.j(pk4.e(this.o, pk4.e(this.n, pk4.e(this.m, pk4.e(this.l, (iH + (str4 == null ? 0 : str4.hashCode())) * 31, 31), 31), 31), 31), this.p, 31), this.q, 31), this.r, 31);
        Boolean bool = this.s;
        int iE4 = pk4.e(this.v, pk4.e(this.u, s82.j((iJ + (bool == null ? 0 : bool.hashCode())) * 31, this.t, 31), 31), 31);
        Boolean bool2 = this.w;
        int iHashCode2 = (iE4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.x;
        int iE5 = pk4.e(this.z, pk4.e(this.y, (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31, 31), 31);
        String[] strArr = this.A;
        int iHashCode3 = (iE5 + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
        String[] strArr2 = this.B;
        int iHashCode4 = (iHashCode3 + (strArr2 == null ? 0 : Arrays.hashCode(strArr2))) * 31;
        String[] strArr3 = this.C;
        int iHashCode5 = (iHashCode4 + (strArr3 == null ? 0 : Arrays.hashCode(strArr3))) * 31;
        String[] strArr4 = this.D;
        int iHashCode6 = (iHashCode5 + (strArr4 == null ? 0 : Arrays.hashCode(strArr4))) * 31;
        String[] strArr5 = this.E;
        int iHashCode7 = (iHashCode6 + (strArr5 == null ? 0 : Arrays.hashCode(strArr5))) * 31;
        String str5 = this.F;
        int iE6 = pk4.e(this.H, nm4.e((iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.G), 31);
        String str6 = this.I;
        int iHashCode8 = (iE6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.J;
        int iE7 = pk4.e(this.K, (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31, 31);
        String str8 = this.L;
        int iHashCode9 = (iE7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        int[] iArr2 = this.M;
        int iE8 = nm4.e(pk4.e(this.O, pk4.e(this.N, (iHashCode9 + (iArr2 == null ? 0 : Arrays.hashCode(iArr2))) * 31, 31), 31), 31, this.P);
        String str9 = this.Q;
        int iHashCode10 = (iE8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.R;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.S;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.T;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.U;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.V;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.W;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.X;
        int iHashCode17 = (iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.Y;
        int iHashCode18 = (iHashCode17 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.Z;
        return iHashCode18 + (str18 != null ? str18.hashCode() : 0);
    }

    public final int i() {
        return this.H;
    }

    public final void i0(long j) {
        this.j = j;
    }

    public final pm3 i1(Context context) {
        context.getClass();
        String str = this.k;
        boolean zD = um1.d(str, context.getString(R.string.value_custom_style_slider_direction_left_right));
        pm3 pm3Var = pm3.a;
        return zD ? pm3Var : um1.d(str, context.getString(R.string.value_custom_style_slider_direction_right_left)) ? pm3.b : um1.d(str, context.getString(R.string.value_custom_style_slider_direction_bot_top)) ? pm3.c : um1.d(str, context.getString(R.string.value_custom_style_slider_direction_top_bot)) ? pm3.d : pm3Var;
    }

    public final ArrayList j(Map map) {
        bd1 bd1Var = new bd1();
        bd1Var.e.add(new LenientTypeAdapterFactory());
        a aVarA = bd1Var.a();
        Map map2 = (Map) aVarA.d(aVarA.i(this), new a44(new di0().b));
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (map2.containsKey(str)) {
                Object obj = map2.get(str);
                value.getClass();
                boolean zEquals = true;
                if (obj != null) {
                    if (obj instanceof int[]) {
                        if (value instanceof int[]) {
                            zEquals = Arrays.equals((int[]) obj, (int[]) value);
                        }
                    } else if (obj instanceof Object[]) {
                        if (value instanceof Object[]) {
                            zEquals = Arrays.equals((Object[]) obj, (Object[]) value);
                        }
                    } else if (obj.equals(value)) {
                        zEquals = false;
                    }
                }
                if (zEquals) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    public final void j0(String str) {
        this.i = str;
    }

    public final hi0 j1(Context context) {
        context.getClass();
        String str = this.d;
        boolean zD = um1.d(str, context.getString(R.string.value_custom_style_slider_type_track));
        hi0 hi0Var = hi0.a;
        return zD ? hi0Var : um1.d(str, context.getString(R.string.value_custom_style_slider_type_fill)) ? hi0.b : um1.d(str, context.getString(R.string.value_custom_style_slider_type_wave)) ? hi0.c : um1.d(str, context.getString(R.string.value_custom_style_slider_type_fire)) ? hi0.d : um1.d(str, context.getString(R.string.value_custom_style_slider_type_android_17)) ? hi0.e : hi0Var;
    }

    public final String k() {
        return this.F;
    }

    public final void k0(int i) {
        this.K = i;
    }

    public final ii0 k1(Context context) {
        String str = this.L;
        boolean zD = um1.d(str, context.getString(R.string.value_custom_style_wrappers_layout_type_separate));
        ii0 ii0Var = ii0.a;
        return (!zD && um1.d(str, context.getString(R.string.value_custom_style_wrappers_layout_type_merged))) ? ii0.b : ii0Var;
    }

    public final int[] l() {
        return this.h;
    }

    public final void l0(int i) {
        this.H = i;
    }

    public final String m() {
        return this.U;
    }

    public final void m0(String str) {
        this.F = str;
    }

    public final String n() {
        return this.R;
    }

    public final void n0(int[] iArr) {
        this.h = iArr;
    }

    public final String o() {
        return this.X;
    }

    public final void o0(String str) {
        this.U = str;
    }

    public final String p() {
        return this.S;
    }

    public final void p0(String str) {
        this.R = str;
    }

    public final String q() {
        return this.W;
    }

    public final void q0(String str) {
        this.X = str;
    }

    public final String r() {
        return this.T;
    }

    public final void r0(String str) {
        this.S = str;
    }

    public final String s() {
        return this.Z;
    }

    public final void s0(String str) {
        this.W = str;
    }

    public final String t() {
        return this.V;
    }

    public final void t0(String str) {
        this.T = str;
    }

    public final String toString() {
        int i = this.a;
        int i2 = this.b;
        int i3 = this.c;
        String str = this.d;
        int i4 = this.e;
        String str2 = this.f;
        int i5 = this.g;
        String string = Arrays.toString(this.h);
        String str3 = this.i;
        long j = this.j;
        String str4 = this.k;
        int i6 = this.l;
        int i7 = this.m;
        int i8 = this.n;
        int i9 = this.o;
        float f = this.p;
        float f2 = this.q;
        float f3 = this.r;
        Boolean bool = this.s;
        float f4 = this.t;
        int i10 = this.u;
        int i11 = this.v;
        Boolean bool2 = this.w;
        Boolean bool3 = this.x;
        int i12 = this.y;
        int i13 = this.z;
        String string2 = Arrays.toString(this.A);
        String string3 = Arrays.toString(this.B);
        String string4 = Arrays.toString(this.C);
        String string5 = Arrays.toString(this.D);
        String string6 = Arrays.toString(this.E);
        String str5 = this.F;
        boolean z = this.G;
        int i14 = this.H;
        String str6 = this.I;
        String str7 = this.J;
        int i15 = this.K;
        String str8 = this.L;
        String string7 = Arrays.toString(this.M);
        int i16 = this.N;
        int i17 = this.O;
        boolean z2 = this.P;
        String str9 = this.Q;
        String str10 = this.R;
        String str11 = this.S;
        String str12 = this.T;
        String str13 = this.U;
        String str14 = this.V;
        String str15 = this.W;
        String str16 = this.X;
        String str17 = this.Y;
        String str18 = this.Z;
        StringBuilder sbV = s82.v(i, i2, "CustomStyleData(appVersionCode=", ", sliderLength=", ", sliderThickness=");
        sbV.append(i3);
        sbV.append(", sliderType=");
        sbV.append(str);
        sbV.append(", sliderCornerRadius=");
        sbV.append(i4);
        sbV.append(", accentColorType=");
        sbV.append(str2);
        sbV.append(", primaryAccentColor=");
        sbV.append(i5);
        sbV.append(", gradientAccentColors=");
        sbV.append(string);
        sbV.append(", accentGradientType=");
        sbV.append(str3);
        sbV.append(", accentGradientDuration=");
        sbV.append(j);
        sbV.append(", sliderDirection=");
        sbV.append(str4);
        sbV.append(", thumbSize=");
        sbV.append(i6);
        sbV.append(", thumbOutlineThickness=");
        sbV.append(i7);
        sbV.append(", thumbOutlineColor=");
        sbV.append(i8);
        sbV.append(", thumbShadowSize=");
        sbV.append(i9);
        sbV.append(", thumbModifierScale=");
        sbV.append(f);
        sbV.append(", sliderModifierScale=");
        sbV.append(f2);
        sbV.append(", sliderModifierThicknessScale=");
        sbV.append(f3);
        sbV.append(", sliderJumpToTouch=");
        sbV.append(bool);
        sbV.append(", sliderWaveVelocity=");
        sbV.append(f4);
        sbV.append(", sliderWaveHeight=");
        sbV.append(i10);
        sbV.append(", sliderWaveNumber=");
        sbV.append(i11);
        sbV.append(", sliderWaveParticles=");
        sbV.append(bool2);
        sbV.append(", sliderFireParticles=");
        sbV.append(bool3);
        sbV.append(", wrapperThickness=");
        sbV.append(i12);
        sbV.append(", wrapperSpacing=");
        sbV.append(i13);
        pk4.u(sbV, ", wrapperItemsStart=", string2, ", wrapperItemsStartInside=", string3);
        pk4.u(sbV, ", wrapperItemsCenterInside=", string4, ", wrapperItemsEndInside=", string5);
        pk4.u(sbV, ", wrapperItemsEnd=", string6, ", expandBtnPosition=", str5);
        sbV.append(", useAccentForIcons=");
        sbV.append(z);
        sbV.append(", cornerRadius=");
        sbV.append(i14);
        pk4.u(sbV, ", panelPosition=", str6, ", sliderOrientation=", str7);
        sbV.append(", backgroundColor=");
        sbV.append(i15);
        sbV.append(", wrappersLayoutType=");
        sbV.append(str8);
        sbV.append(", panelOutlineColors=");
        sbV.append(string7);
        sbV.append(", panelOutlineThickness=");
        sbV.append(i16);
        sbV.append(", panelOutlineAnimDuration=");
        sbV.append(i17);
        sbV.append(", panelOutlineAnimate=");
        sbV.append(z2);
        pk4.u(sbV, ", panelScreenAnimation=", str9, ", iconStyleBrightness=", str10);
        pk4.u(sbV, ", iconStyleMedia=", str11, ", iconStyleRing=", str12);
        pk4.u(sbV, ", iconStyleAlarm=", str13, ", iconStyleVoiceCall=", str14);
        pk4.u(sbV, ", iconStyleNotification=", str15, ", iconStyleCast=", str16);
        pk4.u(sbV, ", iconStyleVoiceCallBt=", str17, ", iconStyleSystem=", str18);
        sbV.append(")");
        return sbV.toString();
    }

    public final String u() {
        return this.Y;
    }

    public final void u0(String str) {
        this.Z = str;
    }

    public final int v() {
        return this.O;
    }

    public final void v0(String str) {
        this.V = str;
    }

    public final boolean w() {
        return this.P;
    }

    public final void w0(String str) {
        this.Y = str;
    }

    public final int[] x() {
        return this.M;
    }

    public final void x0(Context context) {
        String[] strArr;
        String[] strArr2;
        String string = context.getString(R.string.value_custom_style_wrapper_item_icon);
        string.getClass();
        String[] strArr3 = this.B;
        if (strArr3 != null && !bm.U(string, strArr3) && (strArr = this.C) != null && !bm.U(string, strArr) && (strArr2 = this.D) != null && !bm.U(string, strArr2)) {
            String[] strArr4 = this.D;
            if (strArr4 == null) {
                strArr4 = new String[0];
            }
            int length = strArr4.length;
            Object[] objArrCopyOf = Arrays.copyOf(strArr4, length + 1);
            objArrCopyOf[length] = string;
            this.D = (String[]) objArrCopyOf;
        }
        this.A = new String[0];
        this.E = new String[0];
    }

    public final int y() {
        return this.N;
    }

    public final void y0(Context context) {
        String[] strArr;
        String string = context.getString(R.string.value_custom_style_wrapper_item_icon);
        string.getClass();
        String[] strArr2 = this.A;
        if (strArr2 != null && !bm.U(string, strArr2) && (strArr = this.E) != null && !bm.U(string, strArr)) {
            String[] strArr3 = this.E;
            if (strArr3 == null) {
                strArr3 = new String[0];
            }
            int length = strArr3.length;
            Object[] objArrCopyOf = Arrays.copyOf(strArr3, length + 1);
            objArrCopyOf[length] = string;
            this.E = (String[]) objArrCopyOf;
        }
        this.B = new String[0];
        this.C = new String[0];
        this.D = new String[0];
    }

    public final String z() {
        return this.I;
    }

    public final void z0(int i) {
        this.O = i;
    }
}
