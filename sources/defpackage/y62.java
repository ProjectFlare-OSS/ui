package defpackage;

import android.os.Looper;
import android.util.Log;
import com.tombayley.volumepanel.service.MyAccessibilityService;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y62 {
    public static za1 c;
    public final MyAccessibilityService a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public y62(MyAccessibilityService myAccessibilityService) {
        this.a = myAccessibilityService;
    }

    public static void a() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        xw.p("The media router service must only be accessed on the application's main thread.");
    }

    public static za1 b() {
        za1 za1Var = c;
        if (za1Var != null) {
            return za1Var;
        }
        xw.p("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }
}
