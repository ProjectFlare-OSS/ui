package defpackage;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ir {
    private volatile String zzA;
    private pb0 zzC;
    private boolean zzD;
    private volatile vj5 zzE;
    dx5 zza;
    final Handler zzb;
    protected gr zzc;
    protected AtomicInteger zzd;
    private int zzf;
    private long zzg;
    private long zzh;
    private int zzi;
    private long zzj;
    private volatile String zzk;
    private final Context zzl;
    private final Looper zzm;
    private final ib1 zzn;
    private final nb1 zzo;
    private final Object zzp;
    private final Object zzq;
    private rh1 zzr;
    private IInterface zzs;
    private final ArrayList zzt;
    private ta5 zzu;
    private int zzv;
    private final er zzw;
    private final fr zzx;
    private final int zzy;
    private final String zzz;
    private static final fz0[] zze = new fz0[0];
    public static final String[] GOOGLE_PLUS_REQUIRED_FEATURES = {"service_esmobile", "service_googleme"};

    public ir(Context context, Looper looper, vu5 vu5Var, nb1 nb1Var, int i, er erVar, fr frVar, String str) {
        this.zzk = null;
        this.zzp = new Object();
        this.zzq = new Object();
        this.zzt = new ArrayList();
        this.zzv = 1;
        this.zzC = null;
        this.zzD = false;
        this.zzE = null;
        this.zzd = new AtomicInteger(0);
        n95.k(context, "Context must not be null");
        this.zzl = context;
        n95.k(looper, "Looper must not be null");
        this.zzm = looper;
        n95.k(vu5Var, "Supervisor must not be null");
        this.zzn = vu5Var;
        n95.k(nb1Var, "API availability must not be null");
        this.zzo = nb1Var;
        this.zzb = new b55(this, looper);
        this.zzy = i;
        this.zzw = erVar;
        this.zzx = frVar;
        this.zzz = str;
    }

    public final void b(int i, IInterface iInterface) {
        dx5 dx5Var;
        n95.e((i == 4) == (iInterface != null));
        synchronized (this.zzp) {
            try {
                this.zzv = i;
                this.zzs = iInterface;
                Bundle bundle = null;
                if (i == 1) {
                    ta5 ta5Var = this.zzu;
                    if (ta5Var != null) {
                        ib1 ib1Var = this.zzn;
                        String str = this.zza.a;
                        n95.j(str);
                        String str2 = this.zza.b;
                        zza();
                        ib1Var.c(str, str2, ta5Var, this.zza.c);
                        this.zzu = null;
                    }
                } else if (i == 2 || i == 3) {
                    ta5 ta5Var2 = this.zzu;
                    if (ta5Var2 != null && (dx5Var = this.zza) != null) {
                        String str3 = dx5Var.a;
                        String str4 = dx5Var.b;
                        StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 70 + String.valueOf(str4).length());
                        sb.append("Calling connect() while still connected, missing disconnect() for ");
                        sb.append(str3);
                        sb.append(" on ");
                        sb.append(str4);
                        Log.e("GmsClient", sb.toString());
                        ib1 ib1Var2 = this.zzn;
                        String str5 = this.zza.a;
                        n95.j(str5);
                        String str6 = this.zza.b;
                        zza();
                        ib1Var2.c(str5, str6, ta5Var2, this.zza.c);
                        this.zzd.incrementAndGet();
                    }
                    ta5 ta5Var3 = new ta5(this, this.zzd.get());
                    this.zzu = ta5Var3;
                    dx5 dx5Var2 = (this.zzv != 3 || getLocalStartServiceAction() == null) ? new dx5(getStartServicePackage(), getStartServiceAction(), getUseDynamicLookup()) : new dx5(getContext().getPackageName(), getLocalStartServiceAction(), false);
                    this.zza = dx5Var2;
                    if (dx5Var2.c && getMinApkVersion() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.zza.a)));
                    }
                    ib1 ib1Var3 = this.zzn;
                    String str7 = this.zza.a;
                    n95.j(str7);
                    pb0 pb0VarB = ib1Var3.b(new kq5(str7, this.zza.b, this.zza.c), ta5Var3, zza(), getBindServiceExecutor());
                    if (!(pb0VarB.g == 0)) {
                        dx5 dx5Var3 = this.zza;
                        String str8 = dx5Var3.a;
                        String str9 = dx5Var3.b;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str8).length() + 34 + String.valueOf(str9).length());
                        sb2.append("unable to connect to service: ");
                        sb2.append(str8);
                        sb2.append(" on ");
                        sb2.append(str9);
                        Log.w("GmsClient", sb2.toString());
                        int i2 = pb0VarB.g;
                        if (i2 == -1) {
                            i2 = 16;
                        }
                        if (pb0VarB.h != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", pb0VarB.h);
                        }
                        zzb(i2, bundle, this.zzd.get());
                    }
                } else if (i == 4) {
                    n95.j(iInterface);
                    onConnectedLocked(iInterface);
                }
            } finally {
            }
        }
    }

    public void checkAvailabilityAndConnect() {
        int iB = this.zzo.b(this.zzl, getMinApkVersion());
        if (iB == 0) {
            connect(new te2(this));
        } else {
            b(1, null);
            triggerNotAvailable(new te2(this), iB, null);
        }
    }

    public final void checkConnected() {
        if (isConnected()) {
            return;
        }
        xw.p("Not connected. Call connect() and wait for onConnected() to be called.");
    }

    public void connect(gr grVar) {
        n95.k(grVar, "Connection progress callbacks cannot be null.");
        this.zzc = grVar;
        b(2, null);
    }

    public abstract IInterface createServiceInterface(IBinder iBinder);

    public void disconnect() {
        this.zzd.incrementAndGet();
        ArrayList arrayList = this.zzt;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    k25 k25Var = (k25) arrayList.get(i);
                    synchronized (k25Var) {
                        k25Var.a = null;
                    }
                }
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.zzq) {
            this.zzr = null;
        }
        b(1, null);
    }

    public boolean enableLocalFallback() {
        return false;
    }

    public Account getAccount() {
        return null;
    }

    public fz0[] getApiFeatures() {
        return zze;
    }

    public final fz0[] getAvailableFeatures() {
        vj5 vj5Var = this.zzE;
        if (vj5Var == null) {
            return null;
        }
        return vj5Var.g;
    }

    public Executor getBindServiceExecutor() {
        return null;
    }

    public Bundle getConnectionHint() {
        return null;
    }

    public final Context getContext() {
        return this.zzl;
    }

    public String getEndpointPackageName() {
        dx5 dx5Var;
        if (isConnected() && (dx5Var = this.zza) != null) {
            return dx5Var.b;
        }
        ki4.g("Failed to connect when checking package");
        return null;
    }

    public int getGCoreServiceId() {
        return this.zzy;
    }

    public Bundle getGetServiceRequestExtraArgs() {
        return new Bundle();
    }

    public String getLastDisconnectMessage() {
        return this.zzk;
    }

    public String getLocalStartServiceAction() {
        return null;
    }

    public abstract int getMinApkVersion();

    /* JADX WARN: Multi-variable type inference failed */
    public void getRemoteService(lh1 lh1Var, Set<Scope> set) {
        Bundle getServiceRequestExtraArgs = getGetServiceRequestExtraArgs();
        String str = this.zzA;
        int i = this.zzy;
        int i2 = nb1.a;
        Scope[] scopeArr = ra1.t;
        Bundle bundle = new Bundle();
        fz0[] fz0VarArr = ra1.u;
        ra1 ra1Var = new ra1(6, i, i2, null, null, scopeArr, bundle, null, fz0VarArr, fz0VarArr, true, 0, false, str);
        ra1Var.i = this.zzl.getPackageName();
        ra1Var.l = getServiceRequestExtraArgs;
        if (set != null) {
            ra1Var.k = (Scope[]) set.toArray(new Scope[0]);
        }
        if (requiresSignIn()) {
            Account account = getAccount();
            if (account == null) {
                account = new Account("<<default account>>", "com.google");
            }
            ra1Var.m = account;
            if (lh1Var != 0) {
                ra1Var.j = ((oz4) lh1Var).b;
            }
        } else if (requiresAccount()) {
            ra1Var.m = getAccount();
        }
        ra1Var.n = zze;
        ra1Var.o = getApiFeatures();
        if (usesClientTelemetry()) {
            ra1Var.r = true;
        }
        try {
            synchronized (this.zzq) {
                try {
                    rh1 rh1Var = this.zzr;
                    if (rh1Var != null) {
                        ((o25) rh1Var).u(new g95(this, this.zzd.get()), ra1Var);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } finally {
                }
            }
        } catch (DeadObjectException e) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            triggerConnectionSuspended(3);
        } catch (RemoteException e2) {
            e = e2;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            onPostInitHandler(8, null, null, this.zzd.get());
        } catch (SecurityException e3) {
            throw e3;
        } catch (RuntimeException e4) {
            e = e4;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            onPostInitHandler(8, null, null, this.zzd.get());
        }
    }

    public Set<Scope> getScopes() {
        return Collections.EMPTY_SET;
    }

    public final IInterface getService() {
        IInterface iInterface;
        synchronized (this.zzp) {
            try {
                if (this.zzv == 5) {
                    throw new DeadObjectException();
                }
                checkConnected();
                iInterface = this.zzs;
                n95.k(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public abstract String getServiceDescriptor();

    public abstract String getStartServiceAction();

    public String getStartServicePackage() {
        return "com.google.android.gms";
    }

    public tb0 getTelemetryConfiguration() {
        vj5 vj5Var = this.zzE;
        if (vj5Var == null) {
            return null;
        }
        return vj5Var.i;
    }

    public boolean getUseDynamicLookup() {
        return getMinApkVersion() >= 211700000;
    }

    public boolean hasConnectionInfo() {
        return this.zzE != null;
    }

    public boolean isConnected() {
        boolean z;
        synchronized (this.zzp) {
            z = this.zzv == 4;
        }
        return z;
    }

    public boolean isConnecting() {
        boolean z;
        synchronized (this.zzp) {
            int i = this.zzv;
            z = true;
            if (i != 2 && i != 3) {
                z = false;
            }
        }
        return z;
    }

    public void onConnectedLocked(IInterface iInterface) {
        this.zzh = System.currentTimeMillis();
    }

    public void onConnectionFailed(pb0 pb0Var) {
        this.zzi = pb0Var.g;
        this.zzj = System.currentTimeMillis();
    }

    public void onConnectionSuspended(int i) {
        this.zzf = i;
        this.zzg = System.currentTimeMillis();
    }

    public void onPostInitHandler(int i, IBinder iBinder, Bundle bundle, int i2) {
        ac5 ac5Var = new ac5(this, i, iBinder, bundle);
        Handler handler = this.zzb;
        handler.sendMessage(handler.obtainMessage(1, i2, -1, ac5Var));
    }

    public void onUserSignOut(hr hrVar) {
        gj2 gj2Var = (gj2) hrVar;
        ((xz4) gj2Var.a).m.n.post(new wz4(1, gj2Var));
    }

    public boolean requiresAccount() {
        return false;
    }

    public boolean requiresGooglePlayServices() {
        return true;
    }

    public boolean requiresSignIn() {
        return false;
    }

    public void setAttributionTag(String str) {
        this.zzA = str;
    }

    public void triggerConnectionSuspended(int i) {
        int i2 = this.zzd.get();
        Handler handler = this.zzb;
        handler.sendMessage(handler.obtainMessage(6, i2, i));
    }

    public void triggerNotAvailable(gr grVar, int i, PendingIntent pendingIntent) {
        n95.k(grVar, "Connection progress callbacks cannot be null.");
        this.zzc = grVar;
        int i2 = this.zzd.get();
        Handler handler = this.zzb;
        handler.sendMessage(handler.obtainMessage(3, i2, i, pendingIntent));
    }

    public boolean usesClientTelemetry() {
        return false;
    }

    public final String zza() {
        String str = this.zzz;
        return str == null ? this.zzl.getClass().getName() : str;
    }

    public final void zzb(int i, Bundle bundle, int i2) {
        rd5 rd5Var = new rd5(this, i, bundle);
        Handler handler = this.zzb;
        handler.sendMessage(handler.obtainMessage(7, i2, -1, rd5Var));
    }

    public final void zzc(vj5 vj5Var) {
        this.zzE = vj5Var;
        if (usesClientTelemetry()) {
            tb0 tb0Var = vj5Var.i;
            b93 b93VarQ = b93.q();
            c93 c93Var = tb0Var == null ? null : tb0Var.f;
            synchronized (b93VarQ) {
                if (c93Var == null) {
                    b93VarQ.b = b93.d;
                    return;
                }
                c93 c93Var2 = (c93) b93VarQ.b;
                if (c93Var2 == null || c93Var2.f < c93Var.f) {
                    b93VarQ.b = c93Var;
                }
            }
        }
    }

    public final /* synthetic */ void zzd(int i, IInterface iInterface) {
        b(i, null);
    }

    public final /* synthetic */ boolean zze(int i, int i2, IInterface iInterface) {
        synchronized (this.zzp) {
            try {
                if (this.zzv != i) {
                    return false;
                }
                b(i2, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final /* synthetic */ void zzf(int i) {
        int i2;
        int i3;
        synchronized (this.zzp) {
            i2 = this.zzv;
        }
        if (i2 == 3) {
            this.zzD = true;
            i3 = 5;
        } else {
            i3 = 4;
        }
        Handler handler = this.zzb;
        handler.sendMessage(handler.obtainMessage(i3, this.zzd.get(), 16));
    }

    public final /* synthetic */ boolean zzg() {
        if (this.zzD || TextUtils.isEmpty(getServiceDescriptor()) || TextUtils.isEmpty(getLocalStartServiceAction())) {
            return false;
        }
        try {
            Class.forName(getServiceDescriptor());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public final /* synthetic */ Object zzh() {
        return this.zzq;
    }

    public final /* synthetic */ void zzi(rh1 rh1Var) {
        this.zzr = rh1Var;
    }

    public final /* synthetic */ ArrayList zzj() {
        return this.zzt;
    }

    public final /* synthetic */ er zzk() {
        return this.zzw;
    }

    public final /* synthetic */ fr zzl() {
        return this.zzx;
    }

    public final /* synthetic */ pb0 zzm() {
        return this.zzC;
    }

    public final /* synthetic */ void zzn(pb0 pb0Var) {
        this.zzC = pb0Var;
    }

    public final /* synthetic */ boolean zzo() {
        return this.zzD;
    }

    public void disconnect(String str) {
        this.zzk = str;
        disconnect();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ir(Context context, Looper looper, er erVar, fr frVar, int i) {
        vu5 vu5VarA = ib1.a(context);
        nb1 nb1Var = nb1.b;
        n95.j(erVar);
        n95.j(frVar);
        this(context, looper, vu5VarA, nb1Var, i, erVar, frVar, null);
    }
}
