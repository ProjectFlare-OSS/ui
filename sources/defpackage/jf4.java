package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import com.tombayley.volumepanel.R;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jf4 {
    public static final LinkedHashMap a = new LinkedHashMap();

    public static final xq3 a(Context context) {
        xq3 xq3Var;
        LinkedHashMap linkedHashMap = a;
        synchronized (linkedHashMap) {
            try {
                Object k13Var = linkedHashMap.get(context);
                if (k13Var == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    lx lxVarA = nl1.a(-1, 6, null);
                    kt ktVar = new kt(4, new if4(contentResolver, uriFor, new bh0(lxVarA, vk5.h(Looper.getMainLooper())), lxVarA, context, null));
                    ju3 ju3VarA = rj2.a();
                    nm0 nm0Var = pp0.a;
                    ce0 ce0Var = new ce0(z34.J(ju3VarA, v22.a));
                    tq3 tq3Var = new tq3();
                    Float fValueOf = Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f));
                    ig igVarR = qg0.r(ktVar, 1);
                    zq3 zq3VarB = rd.b(fValueOf);
                    mk5.S(ce0Var, (ye0) igVarR.d, tq3Var.equals(lk3.a) ? nf0.a : nf0.d, new f41(tq3Var, (i31) igVarR.b, zq3VarB, fValueOf, (ee0) null));
                    k13Var = new k13(zq3VarB);
                    linkedHashMap.put(context, k13Var);
                }
                xq3Var = (xq3) k13Var;
            } catch (Throwable th) {
                throw th;
            }
        }
        return xq3Var;
    }

    public static final v90 b(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof v90) {
            return (v90) tag;
        }
        return null;
    }
}
