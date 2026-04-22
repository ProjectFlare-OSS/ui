package ads_mobile_sdk;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import defpackage.gx3;
import defpackage.h7;
import defpackage.hx3;
import defpackage.ki4;
import defpackage.lm4;
import defpackage.pk4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jo2 {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final ce1 b;
    public final String c;
    public final ArrayList d;
    public final HashSet e;
    public final Object f;
    public boolean g;
    public final Intent h;
    public final lm4 i;
    public final WeakReference j;
    public final IBinder.DeathRecipient k;
    public final AtomicInteger l;
    public io2 m;
    public IInterface n;

    public jo2(Context context, ce1 ce1Var, Intent intent, lm4 lm4Var, int i) {
        this.d = new ArrayList();
        this.e = new HashSet();
        this.f = new Object();
        this.k = new IBinder.DeathRecipient() { // from class: np4
            @Override // android.os.IBinder.DeathRecipient
            public final void binderDied() {
                this.a.a();
            }
        };
        this.l = new AtomicInteger(0);
        this.a = context;
        this.b = ce1Var;
        this.c = "PrewarmService";
        this.h = intent;
        this.i = lm4Var;
        this.j = new WeakReference(null);
    }

    public final void a() {
        int i = 0;
        this.b.a("reportBinderDeath", new Object[0]);
        if (this.j.get() != null) {
            ki4.p();
            return;
        }
        this.b.a("%s : Binder has died.", this.c);
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            RemoteException remoteException = new RemoteException(pk4.p(new StringBuilder(), this.c, " : Binder has died."));
            hx3 hx3Var = ((em2) obj).a;
            if (hx3Var != null) {
                hx3Var.b(remoteException);
            }
        }
        this.d.clear();
        synchronized (this.f) {
            try {
                Iterator it = this.e.iterator();
                while (it.hasNext()) {
                    ((hx3) it.next()).b(new RemoteException(this.c + " : Binder has died."));
                }
                this.e.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(em2 em2Var) {
        Handler handler;
        HashMap map = o;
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
        handler.post(em2Var);
    }

    public jo2(Context context, ce1 ce1Var, Intent intent, lm4 lm4Var) {
        this(context, ce1Var, intent, lm4Var, 0);
    }

    public final void a(em2 em2Var) {
        int i = 0;
        if (this.n == null && !this.g) {
            this.b.a("Initiate binding to the service.", new Object[0]);
            this.d.add(em2Var);
            io2 io2Var = new io2(this);
            this.m = io2Var;
            this.g = true;
            if (this.a.bindService(this.h, io2Var, 1)) {
                return;
            }
            this.b.a("Failed to bind to the service.", new Object[0]);
            this.g = false;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                defpackage.x70 x70Var = new defpackage.x70("Failed to bind to the service.");
                hx3 hx3Var = ((em2) obj).a;
                if (hx3Var != null) {
                    hx3Var.b(x70Var);
                }
            }
            this.d.clear();
            return;
        }
        if (this.g) {
            this.b.a("Waiting to bind to the service.", new Object[0]);
            this.d.add(em2Var);
        } else {
            em2Var.run();
        }
    }

    public final /* synthetic */ void a(hx3 hx3Var, gx3 gx3Var) {
        synchronized (this.f) {
            this.e.remove(hx3Var);
        }
    }

    public final void a(hx3 hx3Var) {
        this.e.add(hx3Var);
        hx3Var.a.k(new h7(23, this, hx3Var));
    }
}
