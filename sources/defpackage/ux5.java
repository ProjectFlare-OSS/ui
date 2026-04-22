package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ux5 {
    public static final HashMap n = new HashMap();
    public final Context a;
    public final n9 b;
    public boolean g;
    public final Intent h;
    public n85 l;
    public zb5 m;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final bm5 j = new IBinder.DeathRecipient() { // from class: bm5
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            ux5 ux5Var = this.a;
            int i = 0;
            ux5Var.b.a("reportBinderDeath", new Object[0]);
            if (ux5Var.i.get() != null) {
                ki4.p();
                return;
            }
            ux5Var.b.a("%s : Binder has died.", ux5Var.c);
            ArrayList arrayList = ux5Var.d;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                RemoteException remoteException = new RemoteException(String.valueOf(ux5Var.c).concat(" : Binder has died."));
                hx3 hx3Var = ((uj5) obj).a;
                if (hx3Var != null) {
                    hx3Var.b(remoteException);
                }
            }
            ux5Var.d.clear();
            synchronized (ux5Var.f) {
                ux5Var.c();
            }
        }
    };
    public final AtomicInteger k = new AtomicInteger(0);
    public final String c = "com.google.android.finsky.inappreviewservice.InAppReviewService";
    public final WeakReference i = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [bm5] */
    public ux5(Context context, n9 n9Var, Intent intent) {
        this.a = context;
        this.b = n9Var;
        this.h = intent;
    }

    public static void b(ux5 ux5Var, dc5 dc5Var) {
        zb5 zb5Var = ux5Var.m;
        n9 n9Var = ux5Var.b;
        ArrayList arrayList = ux5Var.d;
        int i = 0;
        if (zb5Var != null || ux5Var.g) {
            if (!ux5Var.g) {
                dc5Var.run();
                return;
            } else {
                n9Var.a("Waiting to bind to the service.", new Object[0]);
                arrayList.add(dc5Var);
                return;
            }
        }
        n9Var.a("Initiate binding to the service.", new Object[0]);
        arrayList.add(dc5Var);
        n85 n85Var = new n85(1, ux5Var);
        ux5Var.l = n85Var;
        ux5Var.g = true;
        if (ux5Var.a.bindService(ux5Var.h, n85Var, 1)) {
            return;
        }
        n9Var.a("Failed to bind to the service.", new Object[0]);
        ux5Var.g = false;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            x70 x70Var = new x70("Failed to bind to the service.");
            hx3 hx3Var = ((uj5) obj).a;
            if (hx3Var != null) {
                hx3Var.b(x70Var);
            }
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap map = n;
        synchronized (map) {
            try {
                if (!map.containsKey(this.c)) {
                    HandlerThread handlerThread = new HandlerThread(this.c, 10);
                    handlerThread.start();
                    map.put(this.c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final void c() {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((hx3) it.next()).b(new RemoteException(String.valueOf(this.c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
