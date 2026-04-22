package defpackage;

import android.content.Context;
import android.provider.Settings;
import android.util.Log;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ww {
    public static ww g;
    public boolean a;
    public boolean b;
    public int c;
    public int d;
    public Object e;
    public Object f;

    public int a() {
        try {
            return Settings.System.getInt(((Context) this.e).getContentResolver(), "screen_brightness_mode");
        } catch (Settings.SettingNotFoundException e) {
            Log.e("VolumeStyles", "", e);
            FirebaseCrashlytics.getInstance().recordException(e);
            return 0;
        }
    }

    public int b() {
        int i;
        try {
            i = Settings.System.getInt(((Context) this.e).getContentResolver(), "screen_brightness");
        } catch (Settings.SettingNotFoundException e) {
            Log.e("VolumeStyles", "", e);
            FirebaseCrashlytics.getInstance().recordException(e);
            i = 0;
        }
        if (!this.a) {
            return i;
        }
        int i2 = this.c;
        float f = i2;
        return ll0.o((int) Math.sqrt((((float) Math.pow(f, 2.0d)) / f) * i), 0, i2);
    }

    public void c(int i) {
        if (this.a) {
            if (i < 0) {
                i = 0;
            } else {
                float fPow = (float) Math.pow(i, 2.0d);
                int i2 = this.c;
                i = ll0.o((int) (fPow / i2), 0, i2);
            }
        }
        if (!this.b) {
            d(0);
        }
        Settings.System.putInt(((Context) this.e).getContentResolver(), "screen_brightness", i);
    }

    public void d(int i) {
        Settings.System.putInt(((Context) this.e).getContentResolver(), "screen_brightness_mode", i);
        for (vn2 vn2Var : (CopyOnWriteArrayList) this.f) {
            eo2 eo2Var = vn2Var.a;
            bi1 bi1VarG = eo2Var.g();
            ww wwVar = eo2Var.e;
            bi1VarG.e(new qn2(eo2Var, 1));
            vn2Var.a.g().e(new un2(wwVar.b(), wwVar.c, 0));
        }
    }
}
