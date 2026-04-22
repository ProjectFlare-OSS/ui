package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m43 extends r62 implements ServiceConnection {
    public static final /* synthetic */ int q = 0;
    public final ComponentName i;
    public final i43 j;
    public final ArrayList k;
    public boolean l;
    public boolean m;
    public g43 n;
    public boolean o;
    public g7 p;

    static {
        Log.isLoggable("MediaRouteProviderProxy", 3);
    }

    public m43(Context context, ComponentName componentName) {
        super(context, new ye2(28, componentName));
        this.k = new ArrayList();
        this.i = componentName;
        this.j = new i43();
    }

    @Override // defpackage.r62
    public final o62 a(String str, q62 q62Var) {
        if (str == null) {
            xw.l("initialMemberRouteId cannot be null.");
            return null;
        }
        gv gvVar = this.g;
        if (gvVar != null) {
            List list = (List) gvVar.c;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((l62) list.get(i)).d().equals(str)) {
                    k43 k43Var = new k43(this, str, q62Var);
                    this.k.add(k43Var);
                    if (this.o) {
                        k43Var.b(this.n);
                    }
                    l();
                    return k43Var;
                }
            }
        }
        return null;
    }

    @Override // defpackage.r62
    public final p62 c(String str, q62 q62Var) {
        if (str != null) {
            return i(str, null, q62Var);
        }
        xw.l("routeId cannot be null");
        return null;
    }

    @Override // defpackage.r62
    public final p62 d(String str, String str2) {
        if (str == null) {
            xw.l("routeId cannot be null");
            return null;
        }
        if (str2 != null) {
            return i(str, str2, q62.b);
        }
        xw.l("routeGroupId cannot be null");
        return null;
    }

    @Override // defpackage.r62
    public final void e(m62 m62Var) {
        if (this.o) {
            g43 g43Var = this.n;
            int i = g43Var.d;
            g43Var.d = i + 1;
            g43Var.b(10, i, 0, m62Var != null ? m62Var.a : null, null);
        }
        l();
    }

    public final void h() {
        if (this.m) {
            return;
        }
        Intent intent = new Intent("android.media.MediaRouteProviderService");
        intent.setComponent(this.i);
        try {
            this.m = this.a.bindService(intent, this, Build.VERSION.SDK_INT >= 29 ? 4097 : 1);
        } catch (SecurityException unused) {
        }
    }

    public final l43 i(String str, String str2, q62 q62Var) {
        gv gvVar = this.g;
        if (gvVar == null) {
            return null;
        }
        List list = (List) gvVar.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((l62) list.get(i)).d().equals(str)) {
                l43 l43Var = new l43(this, str, str2, q62Var);
                this.k.add(l43Var);
                if (this.o) {
                    l43Var.b(this.n);
                }
                l();
                return l43Var;
            }
        }
        return null;
    }

    public final void j() {
        if (this.n != null) {
            f(null);
            this.o = false;
            ArrayList arrayList = this.k;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((h43) arrayList.get(i)).c();
            }
            g43 g43Var = this.n;
            g43Var.b(2, 0, 0, null, null);
            g43Var.b.b.clear();
            g43Var.a.getBinder().unlinkToDeath(g43Var, 0);
            g43Var.i.j.post(new f43(g43Var, 0));
            this.n = null;
        }
    }

    public final void k() {
        if (this.m) {
            this.m = false;
            j();
            try {
                this.a.unbindService(this);
            } catch (IllegalArgumentException e) {
                Log.e("MediaRouteProviderProxy", this + ": unbindService failed", e);
            }
        }
    }

    public final void l() {
        if (!this.l || (this.e == null && this.k.isEmpty())) {
            k();
        } else {
            h();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (this.m) {
            j();
            Messenger messenger = iBinder != null ? new Messenger(iBinder) : null;
            if (messenger != null) {
                try {
                    if (messenger.getBinder() != null) {
                        g43 g43Var = new g43(this, messenger);
                        int i = g43Var.d;
                        g43Var.d = i + 1;
                        g43Var.g = i;
                        if (g43Var.b(1, i, 4, null, null)) {
                            try {
                                g43Var.a.getBinder().linkToDeath(g43Var, 0);
                                this.n = g43Var;
                                return;
                            } catch (RemoteException unused) {
                                g43Var.binderDied();
                                return;
                            }
                        }
                        return;
                    }
                } catch (NullPointerException unused2) {
                }
            }
            Log.e("MediaRouteProviderProxy", this + ": Service returned invalid messenger binder");
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        j();
    }

    public final String toString() {
        return "Service connection " + this.i.flattenToShortString();
    }
}
