package defpackage;

import ads_mobile_sdk.b80;
import ads_mobile_sdk.ga0;
import ads_mobile_sdk.m91;
import ads_mobile_sdk.r91;
import ads_mobile_sdk.rh2;
import ads_mobile_sdk.t71;
import ads_mobile_sdk.vc2;
import ads_mobile_sdk.zo0;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.tombayley.volumepanel.VolumeApp;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tm1 implements yv1 {
    public static tm1 g;
    public final Context a;
    public r91 b;
    public boolean c;
    public boolean d;
    public final jo2 e;
    public final sm1 f;

    public tm1(tq tqVar) {
        this.a = tqVar.getApplicationContext();
        this.d = true;
        q70 q70Var = VolumeApp.b;
        Application application = tqVar.getApplication();
        application.getClass();
        this.e = ei4.n(application).d;
        this.f = new sm1(this);
        SharedPreferences sharedPreferences = tqVar.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
        sharedPreferences.getClass();
        if (!sharedPreferences.getBoolean("is_premium_cached", false)) {
            tqVar.a.a(this);
        } else {
            this.c = false;
            this.d = false;
        }
    }

    public final void a() {
        q70 q70Var = VolumeApp.b;
        q70 q70Var2 = VolumeApp.b;
        if (q70Var2 != null && q70Var2.K() && !this.c && this.d && ((k11) this.e.d).a("show_interstitials")) {
            this.c = true;
            h6 h6Var = new h6("ca-app-pub-3982333830511491/1473595786", new LinkedHashSet(), null, new LinkedHashMap(), new Bundle(), new HashSet(), new HashSet(), new LinkedHashMap(), null);
            b93 b93Var = new b93(26, this);
            r91.d.getClass();
            vi4.a.getClass();
            ku1 ku1Var = zo0.c;
            t71 t71Var = (t71) ((b80) ((vi4) ku1Var.getValue())).r2.get();
            b80 b80Var = ((b80) ((vi4) ku1Var.getValue())).c;
            rh2 rh2Var = rh2.h;
            Boolean bool = Boolean.FALSE;
            t71Var.a((q81) new m91((vc2) new ga0(b80Var, h6Var, h6Var, rh2Var, bool, bool).i.get(), b93Var, null));
        }
    }

    @Override // defpackage.yv1
    public final void d(bw1 bw1Var, rv1 rv1Var) {
        switch (rm1.a[rv1Var.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
                break;
            case 6:
                this.c = false;
                this.d = false;
                break;
            default:
                ki4.a();
                break;
        }
    }

    public final void f(tq tqVar) {
        jo2 jo2Var = this.e;
        k11 k11Var = (k11) jo2Var.d;
        k11 k11Var2 = (k11) jo2Var.d;
        if (k11Var.a("show_interstitials")) {
            Context context = this.a;
            context.getClass();
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
            sharedPreferences.getClass();
            int i = sharedPreferences.getInt("num_interstitials_to_skip", 2);
            if (i > 2) {
                i = 2;
            }
            if (i > 0) {
                int i2 = i - 1;
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
                sharedPreferences2.getClass();
                sharedPreferences2.edit().putInt("num_interstitials_to_skip", i2 <= 2 ? i2 : 2).apply();
                return;
            }
            if (this.d) {
                SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
                sharedPreferences3.getClass();
                if (sharedPreferences3.getBoolean("is_premium_cached", false)) {
                    this.c = false;
                    this.d = false;
                    return;
                }
                r91 r91Var = this.b;
                if (r91Var == null && !this.c) {
                    a();
                    return;
                }
                if (r91Var == null && this.c) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                SharedPreferences sharedPreferences4 = context.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
                sharedPreferences4.getClass();
                long j = jCurrentTimeMillis - sharedPreferences4.getLong("last_interstitial_ad_show_time", 0L);
                if (j >= k11Var2.b("min_seconds_between_interstitial_ads") * 1000) {
                    r91 r91Var2 = this.b;
                    r91Var2.getClass();
                    r91Var2.show(tqVar);
                    return;
                }
                cs3.B("\n                Not showing interstitial. Not enough time has passed since last ad.\n                Seconds since last: " + (j / 1000) + "\n                Seconds since last required to show: " + ((k11Var2.b("min_seconds_between_interstitial_ads") * 1000) / 1000) + "\n                ");
            }
        }
    }
}
