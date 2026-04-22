package defpackage;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cu0 {
    public static final int a = Color.argb(230, 255, 255, 255);
    public static final int b = Color.argb(UserMetadata.MAX_ROLLOUT_ASSIGNMENTS, 27, 27, 27);
    public static d55 c;

    public static void a(tq tqVar, gw3 gw3Var, int i) {
        uc3 uc3Var = new uc3(25);
        gw3 gw3Var2 = new gw3(0, 0, uc3Var);
        gw3 gw3Var3 = (i & 2) != 0 ? new gw3(a, b, new uc3(25)) : gw3Var;
        View decorView = tqVar.getWindow().getDecorView();
        decorView.getClass();
        Resources resources = decorView.getResources();
        resources.getClass();
        boolean zBooleanValue = ((Boolean) uc3Var.invoke(resources)).booleanValue();
        q81 q81Var = gw3Var3.c;
        Resources resources2 = decorView.getResources();
        resources2.getClass();
        boolean zBooleanValue2 = ((Boolean) q81Var.invoke(resources2)).booleanValue();
        d55 iu0Var = c;
        if (iu0Var == null) {
            int i2 = Build.VERSION.SDK_INT;
            iu0Var = i2 >= 35 ? new iu0() : i2 >= 30 ? new hu0() : i2 >= 29 ? new gu0() : i2 >= 28 ? new fu0() : i2 >= 26 ? new eu0() : new du0();
            c = iu0Var;
        }
        d55 d55Var = iu0Var;
        Window window = tqVar.getWindow();
        window.getClass();
        d55Var.D(gw3Var2, gw3Var3, window, decorView, zBooleanValue, zBooleanValue2);
        Window window2 = tqVar.getWindow();
        window2.getClass();
        d55Var.f(window2);
    }
}
