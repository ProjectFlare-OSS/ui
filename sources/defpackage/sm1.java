package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sm1 implements qm1 {
    public final /* synthetic */ tm1 a;

    public sm1(tm1 tm1Var) {
        this.a = tm1Var;
    }

    @Override // defpackage.d6
    public final void a() {
        Context context = this.a.a;
        context.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
        sharedPreferences.getClass();
        sharedPreferences.edit().putLong("last_interstitial_ad_show_time", jCurrentTimeMillis).apply();
    }

    @Override // defpackage.d6
    public final void b() {
        tm1 tm1Var = this.a;
        Context context = tm1Var.a;
        context.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
        sharedPreferences.getClass();
        sharedPreferences.edit().putLong("last_interstitial_ad_show_time", jCurrentTimeMillis).apply();
        tm1Var.a();
    }

    @Override // defpackage.d6
    public final void d(m81 m81Var) {
        m81Var.getClass();
        Exception exc = new Exception("onAdFailedToShowFullScreenContent code: ".concat(nm4.r(m81Var.k)));
        nm4.n("VolumeStyles", "", exc, exc);
    }
}
