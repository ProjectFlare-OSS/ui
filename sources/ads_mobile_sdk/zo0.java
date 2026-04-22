package ads_mobile_sdk;

import android.content.Context;
import android.content.SharedPreferences;
import defpackage.bd4;
import defpackage.ki4;
import defpackage.ld4;
import defpackage.n52;
import defpackage.rl5;
import java.util.HashSet;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zo0 {
    public static final /* synthetic */ zo0 a = new zo0();
    public static final cd1 b = new cd1();
    public static final defpackage.ku1 c = n52.w(yo0.a);

    public static void a(Context context) {
        Executor np0Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("GoogleMobileAds", 0);
        int i = sharedPreferences.getInt("early_webview_init_count", 0);
        if (i > 0) {
            defpackage.nm0 nm0Var = defpackage.pp0.a;
            defpackage.am0 am0Var = defpackage.am0.c;
            defpackage.am0 am0Var2 = am0Var != null ? am0Var : null;
            if (am0Var2 == null || (np0Var = am0Var2.Y()) == null) {
                np0Var = new defpackage.np0(am0Var);
            }
            rl5 rl5Var = new rl5(np0Var, true, new HashSet(defpackage.bm.q0(new String[]{"GMA_WEBVIEW_PROFILE", "Default"})), 5);
            ki4 ki4Var = new ki4();
            WeakHashMap weakHashMap = bd4.a;
            np0Var.execute(new defpackage.ya0(rl5Var, ki4Var, context, 16));
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putInt("early_webview_init_count", i - 1);
            editorEdit.apply();
        }
    }

    public static final void a(ld4 ld4Var) {
    }
}
