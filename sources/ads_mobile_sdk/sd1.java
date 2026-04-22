package ads_mobile_sdk;

import android.util.Base64;
import android.view.MotionEvent;
import defpackage.ey5;
import defpackage.ls4;
import defpackage.qx4;
import defpackage.wk4;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sd1 {
    public final Object a;
    public final ls4 b;
    public final qx4 c;
    public final boolean d;

    public sd1(Object obj, ls4 ls4Var, qx4 qx4Var, boolean z) {
        this.a = obj;
        this.b = ls4Var;
        this.c = qx4Var;
        this.d = z;
    }

    public final synchronized void a(MotionEvent motionEvent) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((ze0) this.b).getClass();
            HashMap map = new HashMap();
            map.put("t", new Throwable());
            map.put("aid", null);
            map.put("evt", motionEvent);
            this.a.getClass().getDeclaredMethod("he", Map.class).invoke(this.a, map);
            qx4 qx4Var = this.c;
            ((fe1) ((x4) qx4Var).a).a(3003, System.currentTimeMillis() - jCurrentTimeMillis, null, null);
            new ey5().m(Boolean.TRUE);
        } catch (Exception e) {
            throw new l93(2005, e);
        }
    }

    public final synchronized int b() {
        try {
        } catch (Exception e) {
            throw new l93(2006, e);
        }
        return ((Integer) this.a.getClass().getDeclaredMethod("lcs", null).invoke(this.a, null)).intValue();
    }

    public final synchronized boolean c() {
        try {
        } catch (Exception e) {
            throw new l93(2001, e);
        }
        return ((Boolean) this.a.getClass().getDeclaredMethod("init", null).invoke(this.a, null)).booleanValue();
    }

    public final synchronized void a() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.a.getClass().getDeclaredMethod("close", null).invoke(this.a, null);
            qx4 qx4Var = this.c;
            ((fe1) ((x4) qx4Var).a).a(3001, System.currentTimeMillis() - jCurrentTimeMillis, null, null);
            new ey5().m(Boolean.TRUE);
        } catch (Exception e) {
            throw new l93(2003, e);
        }
    }

    public static String a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        wk4 wk4VarO = ec.o();
        sb sbVar = sb.DG;
        wk4VarO.b();
        ec ecVar = (ec) wk4VarO.b;
        ecVar.getClass();
        ecVar.encryptionMethod_ = sbVar.a;
        ecVar.bitField0_ |= 4;
        wk4VarO.e(go.a(bArr, 0, bArr.length));
        return Base64.encodeToString(((ec) wk4VarO.a()).a(), 11);
    }

    public final synchronized byte[] a(HashMap map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
        } catch (Exception e) {
            this.c.a(2007, System.currentTimeMillis() - jCurrentTimeMillis, e);
            return null;
        }
        return (byte[]) this.a.getClass().getDeclaredMethod("xss", Map.class, Map.class).invoke(this.a, null, map);
    }
}
