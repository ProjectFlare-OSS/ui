package defpackage;

import ads_mobile_sdk.h42;
import ads_mobile_sdk.jq0;
import android.content.SharedPreferences;
import android.graphics.Path;
import com.tombayley.preferences.AdvancedSeekBarPreference;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.app.ui.preferences.CustomSwitchPreference;
import com.tombayley.volumepanel.service.ui.panels.PanelWave;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class z14 implements ei1, rm3, qj4, tp4, lr2, zx5, w55 {
    public static final /* synthetic */ z14 b = new z14(9);
    public static final /* synthetic */ z14 c = new z14(11);
    public static final /* synthetic */ z14 d = new z14(12);
    public static final /* synthetic */ z14 e = new z14(13);
    public static final /* synthetic */ z14 f = new z14(14);
    public static final /* synthetic */ z14 g = new z14(15);
    public static final /* synthetic */ z14 h = new z14(16);
    public static final /* synthetic */ z14 i = new z14(17);
    public static final /* synthetic */ z14 j = new z14(18);
    public static final /* synthetic */ z14 k = new z14(19);
    public static final /* synthetic */ z14 l = new z14(20);
    public static final /* synthetic */ z14 m = new z14(21);
    public static final /* synthetic */ z14 n = new z14(22);
    public static final /* synthetic */ z14 o = new z14(23);
    public static final /* synthetic */ z14 p = new z14(24);
    public static final /* synthetic */ z14 q = new z14(25);
    public static final /* synthetic */ z14 r = new z14(26);
    public static final /* synthetic */ z14 s = new z14(27);
    public static final /* synthetic */ z14 t = new z14(28);
    public static final /* synthetic */ z14 u = new z14(29);
    public final /* synthetic */ int a;

    public /* synthetic */ z14(int i2) {
        this.a = i2;
    }

    public static Path b(float f2, float f3, float f4, float f5) {
        Path path = new Path();
        path.moveTo(f2, f3);
        path.lineTo(f4, f5);
        return path;
    }

    @Override // defpackage.tp4
    public Object a(int i2) {
        jq0 jq0Var;
        switch (this.a) {
            case 6:
                h42 h42VarA = h42.a(i2);
                return h42VarA == null ? h42.USER_POPULATION_UNSPECIFIED : h42VarA;
            default:
                switch (i2) {
                    case 0:
                        jq0Var = jq0.FORMAT_UNKNOWN;
                        break;
                    case 1:
                        jq0Var = jq0.FORMAT_BANNER;
                        break;
                    case 2:
                        jq0Var = jq0.FORMAT_INTERSTITIAL;
                        break;
                    case 3:
                        jq0Var = jq0.FORMAT_REWARDED;
                        break;
                    case 4:
                        jq0Var = jq0.FORMAT_REWARDED_INTERSTITIAL;
                        break;
                    case 5:
                        jq0Var = jq0.FORMAT_APP_OPEN;
                        break;
                    case 6:
                        jq0Var = jq0.FORMAT_NATIVE;
                        break;
                    case 7:
                        jq0Var = jq0.FORMAT_ICON;
                        break;
                    default:
                        jq0Var = null;
                        break;
                }
                return jq0Var == null ? jq0.UNRECOGNIZED : jq0Var;
        }
    }

    @Override // defpackage.lr2
    public /* bridge */ /* synthetic */ Object c(k73 k73Var) {
        return null;
    }

    @Override // defpackage.rm3
    public void d() {
    }

    public boolean e(CharSequence charSequence) {
        return false;
    }

    @Override // defpackage.w55
    public Object f() {
        switch (this.a) {
            case 11:
                return new Boolean(((Boolean) zt5.a.b()).booleanValue());
            case 12:
                return new Boolean(((Boolean) ju5.a.b()).booleanValue());
            case 13:
                List list = nd5.a;
                nt5.b.get();
                Long l2 = (Long) rt5.b.b();
                l2.getClass();
                return l2;
            case 14:
                List list2 = nd5.a;
                Boolean bool = (Boolean) cw5.a.b();
                bool.getClass();
                return bool;
            case 15:
                List list3 = nd5.a;
                Boolean bool2 = (Boolean) lt5.a.b();
                bool2.getClass();
                return bool2;
            case 16:
                List list4 = nd5.a;
                nt5.b.get();
                return Integer.valueOf((int) ((Long) rt5.k0.b()).longValue());
            case 17:
                List list5 = nd5.a;
                nt5.b.get();
                return (String) rt5.u0.b();
            case 18:
                List list6 = nd5.a;
                nt5.b.get();
                return (String) rt5.N.b();
            case 19:
                List list7 = nd5.a;
                nt5.b.get();
                Long l3 = (Long) rt5.U.b();
                l3.getClass();
                return l3;
            case 20:
                List list8 = nd5.a;
                nt5.b.get();
                return Integer.valueOf((int) ((Long) rt5.K.b()).longValue());
            case 21:
                List list9 = nd5.a;
                nt5.b.get();
                return Integer.valueOf((int) ((Long) rt5.O.b()).longValue());
            case 22:
                List list10 = nd5.a;
                nt5.b.get();
                Long l4 = (Long) rt5.Q.b();
                l4.getClass();
                return l4;
            case 23:
                List list11 = nd5.a;
                nt5.b.get();
                Long l5 = (Long) rt5.f0.b();
                l5.getClass();
                return l5;
            case 24:
                List list12 = nd5.a;
                nt5.b.get();
                Long l6 = (Long) rt5.E.b();
                l6.getClass();
                return l6;
            case 25:
                List list13 = nd5.a;
                nt5.b.get();
                Long l7 = (Long) rt5.y.b();
                l7.getClass();
                return l7;
            case 26:
                List list14 = nd5.a;
                nt5.b.get();
                Long l8 = (Long) rt5.g0.b();
                l8.getClass();
                return l8;
            case 27:
                List list15 = nd5.a;
                nt5.b.get();
                return Integer.valueOf((int) ((Long) rt5.s0.b()).longValue());
            case 28:
                List list16 = nd5.a;
                nt5.b.get();
                return Integer.valueOf((int) ((Long) rt5.o.b()).longValue());
            default:
                List list17 = nd5.a;
                nt5.b.get();
                Long l9 = (Long) rt5.H.b();
                l9.getClass();
                return l9;
        }
    }

    @Override // defpackage.ay5
    public Object g() {
        return new w25();
    }

    @Override // defpackage.ei1
    public void j(gv2 gv2Var) {
        AdvancedSeekBarPreference advancedSeekBarPreference = (AdvancedSeekBarPreference) gv2Var.c0(gv2Var.v(R.string.key_wave_speed));
        if (advancedSeekBarPreference != null) {
            advancedSeekBarPreference.N(gv2Var.u().getInteger(R.integer.wave_speed_default), true);
        }
        AdvancedSeekBarPreference advancedSeekBarPreference2 = (AdvancedSeekBarPreference) gv2Var.c0(gv2Var.v(R.string.key_wave_height));
        if (advancedSeekBarPreference2 != null) {
            advancedSeekBarPreference2.N(gv2Var.u().getInteger(R.integer.wave_height_default), true);
        }
        AdvancedSeekBarPreference advancedSeekBarPreference3 = (AdvancedSeekBarPreference) gv2Var.c0(gv2Var.v(R.string.key_wave_count));
        if (advancedSeekBarPreference3 != null) {
            advancedSeekBarPreference3.N(gv2Var.u().getInteger(R.integer.wave_count_default), true);
        }
        CustomSwitchPreference customSwitchPreference = (CustomSwitchPreference) gv2Var.c0(gv2Var.v(R.string.key_wave_particles));
        if (customSwitchPreference != null) {
            customSwitchPreference.L(gv2Var.u().getBoolean(R.bool.default_wave_particles));
        }
    }

    @Override // defpackage.ei1
    public void o(ot3 ot3Var) {
        MainActivity mainActivity = ot3Var.a;
        PanelWave panelWave = (PanelWave) ot3Var.d;
        bi1 bi1Var = ot3Var.e;
        b93 b93Var = ot3Var.f;
        String str = ot3Var.c;
        boolean zEquals = str.equals(mainActivity.getString(R.string.key_wave_speed));
        ut3 ut3Var = ut3.i;
        if (zEquals) {
            float fA = as4.A(mainActivity);
            panelWave.setWaveVelocity(fA);
            if (bi1Var != null) {
                bi1Var.e(new ub(4, fA));
            }
            b93Var.w(ut3Var);
            return;
        }
        if (str.equals(mainActivity.getString(R.string.key_wave_height))) {
            SharedPreferences sharedPreferences = mainActivity.getSharedPreferences(lv2.b(mainActivity), 0);
            sharedPreferences.getClass();
            int i2 = sharedPreferences.getInt(mainActivity.getString(R.string.key_wave_height), mainActivity.getResources().getInteger(R.integer.wave_height_default));
            panelWave.setWaveHeight(i2);
            if (bi1Var != null) {
                bi1Var.e(new z50(i2, 17));
            }
            b93Var.w(ut3Var);
            return;
        }
        if (str.equals(mainActivity.getString(R.string.key_wave_count))) {
            SharedPreferences sharedPreferences2 = mainActivity.getSharedPreferences(lv2.b(mainActivity), 0);
            sharedPreferences2.getClass();
            int i3 = sharedPreferences2.getInt(mainActivity.getString(R.string.key_wave_count), mainActivity.getResources().getInteger(R.integer.wave_count_default));
            panelWave.setWaveCount(i3);
            if (bi1Var != null) {
                bi1Var.e(new z50(i3, 18));
            }
            b93Var.w(ut3Var);
            return;
        }
        if (str.equals(mainActivity.getString(R.string.key_wave_particles))) {
            SharedPreferences sharedPreferences3 = mainActivity.getSharedPreferences(lv2.b(mainActivity), 0);
            sharedPreferences3.getClass();
            boolean z = sharedPreferences3.getBoolean(mainActivity.getString(R.string.key_wave_particles), mainActivity.getResources().getBoolean(R.bool.default_wave_particles));
            panelWave.setParticles(z);
            if (bi1Var != null) {
                bi1Var.e(new b60(13, z));
            }
        }
    }

    @Override // defpackage.ei1
    public void onDestroy() {
    }

    @Override // defpackage.ei1
    public int s() {
        return R.xml.pref_style_settings_wave;
    }

    @Override // defpackage.qj4
    public byte[] a(byte[] bArr, int i2, int i3) {
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        return bArr2;
    }
}
