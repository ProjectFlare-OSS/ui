package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ib1 {
    public static final Object a = new Object();
    public static vu5 b;
    public static HandlerThread c;

    public static vu5 a(Context context) {
        synchronized (a) {
            try {
                if (b == null) {
                    b = new vu5(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b;
    }

    public abstract pb0 b(kq5 kq5Var, ta5 ta5Var, String str, Executor executor);

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        kq5 kq5Var = new kq5(str, str2, z);
        vu5 vu5Var = (vu5) this;
        n95.k(serviceConnection, "ServiceConnection must not be null");
        HashMap map = vu5Var.d;
        synchronized (map) {
            try {
                ur5 ur5Var = (ur5) map.get(kq5Var);
                if (ur5Var == null) {
                    String string = kq5Var.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 50);
                    sb.append("Nonexistent connection status for service config: ");
                    sb.append(string);
                    throw new IllegalStateException(sb.toString());
                }
                if (!ur5Var.a.containsKey(serviceConnection)) {
                    String string2 = kq5Var.toString();
                    StringBuilder sb2 = new StringBuilder(string2.length() + 76);
                    sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb2.append(string2);
                    throw new IllegalStateException(sb2.toString());
                }
                ur5Var.a.remove(serviceConnection);
                if (ur5Var.a.isEmpty()) {
                    vu5Var.f.sendMessageDelayed(vu5Var.f.obtainMessage(0, kq5Var), vu5Var.h);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
