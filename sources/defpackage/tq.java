package defpackage;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import com.tombayley.volumepanel.R;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tq extends vh {
    public static final /* synthetic */ int B = 0;
    public final boolean A = true;

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        Intent intent = getIntent();
        Integer numValueOf = intent != null ? Integer.valueOf(intent.getIntExtra("extra_slide_from", 0)) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            overridePendingTransition(R.anim.activity_slide_up_finish_enter, R.anim.activity_slide_up_finish_exit);
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            overridePendingTransition(R.anim.activity_finish_enter, R.anim.activity_finish_exit);
        }
    }

    @Override // defpackage.z61, defpackage.n80, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 4321 && i2 == -1) {
            qg0.L(this, !jg0.q(this));
        }
    }

    @Override // defpackage.z61, defpackage.n80, defpackage.m80, android.app.Activity
    public void onCreate(Bundle bundle) {
        vv1 vv1Var;
        Locale locale;
        int i = 0;
        SharedPreferences sharedPreferences = getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
        sharedPreferences.getClass();
        ee0 ee0Var = null;
        String string = sharedPreferences.getString("app_language_code", null);
        if (string != null) {
            if (bs3.O(string, '-')) {
                List listE0 = bs3.e0(string, new char[]{'-'});
                locale = new Locale((String) listE0.get(0), (String) listE0.get(1));
            } else {
                locale = new Locale(string);
            }
            Resources resources = getResources();
            Configuration configuration = resources.getConfiguration();
            configuration.setLocale(locale);
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            if (Build.VERSION.SDK_INT > 24) {
                createConfigurationContext(configuration);
                resources.updateConfiguration(configuration, displayMetrics);
            } else {
                resources.updateConfiguration(configuration, displayMetrics);
            }
        }
        gw3 gw3VarR = r();
        if (gw3VarR != null) {
            cu0.a(this, gw3VarR, 1);
        } else {
            cu0.a(this, null, 3);
        }
        super.onCreate(bundle);
        SharedPreferences sharedPreferences2 = getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
        sharedPreferences2.getClass();
        if (sharedPreferences2.getLong("key_first_open_time", 0L) == 0) {
            sharedPreferences2.edit().putLong("key_first_open_time", System.currentTimeMillis()).apply();
        }
        if (s()) {
            SharedPreferences sharedPreferences3 = getSharedPreferences("com.tombayley.volumepanel.private_prefs", 0);
            sharedPreferences3.getClass();
            if (sharedPreferences3.getBoolean("is_premium_cached", false)) {
                return;
            }
            dw1 dw1Var = this.a;
            dw1Var.getClass();
            rm rmVar = dw1Var.a;
            loop0: while (true) {
                vv1Var = (vv1) rmVar.a.get();
                if (vv1Var == null) {
                    ju3 ju3VarA = rj2.a();
                    nm0 nm0Var = pp0.a;
                    vv1Var = new vv1(dw1Var, z34.J(ju3VarA, v22.a.f));
                    AtomicReference atomicReference = rmVar.a;
                    while (!atomicReference.compareAndSet(null, vv1Var)) {
                        if (atomicReference.get() != null) {
                            break;
                        }
                    }
                    nm0 nm0Var2 = pp0.a;
                    mk5.T(vv1Var, v22.a.f, new fl(vv1Var, ee0Var, 8), 2);
                    break loop0;
                }
                break;
            }
            mk5.T(vv1Var, null, new sq(this, ee0Var, i), 3);
        }
    }

    public gw3 r() {
        return null;
    }

    public boolean s() {
        return this.A;
    }

    public void t() {
    }
}
