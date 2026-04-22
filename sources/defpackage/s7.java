package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class s7 {
    public hu a;
    public bc5 b;
    public boolean c;
    public final Object d = new Object();
    public e55 e;
    public final Context f;
    public final long g;

    public s7(Context context) {
        n95.j(context);
        Context applicationContext = context.getApplicationContext();
        this.f = applicationContext != null ? applicationContext : context;
        this.c = false;
        this.g = -1L;
    }

    public static r7 a(Context context) {
        s7 s7Var = new s7(context);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            s7Var.c();
            r7 r7VarE = s7Var.e();
            d(r7VarE, SystemClock.elapsedRealtime() - jElapsedRealtime, null);
            return r7VarE;
        } finally {
        }
    }

    public static void d(r7 r7Var, long j, Throwable th) {
        if (Math.random() <= 0.0d) {
            HashMap map = new HashMap();
            map.put("app_context", "1");
            if (r7Var != null) {
                map.put("limit_ad_tracking", true != r7Var.b ? "0" : "1");
                String str = r7Var.a;
                if (str != null) {
                    map.put("ad_id_size", Integer.toString(str.length()));
                }
            }
            if (th != null) {
                map.put("error", th.getClass().getName());
            }
            map.put("tag", "AdvertisingIdClient");
            map.put("time_spent", Long.toString(j));
            new n25(map).start();
        }
    }

    public final void b() {
        n95.i("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f == null || this.a == null) {
                    return;
                }
                try {
                    if (this.c) {
                        b93.r().v(this.f, this.a);
                    }
                } catch (Throwable th) {
                    Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th);
                }
                this.c = false;
                this.b = null;
                this.a = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c() {
        n95.i("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.c) {
                    b();
                }
                Context context = this.f;
                try {
                    context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    int iB = nb1.b.b(context, 12451000);
                    if (iB != 0 && iB != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    hu huVar = new hu();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!b93.r().x(context, context.getClass().getName(), intent, huVar, 1, null)) {
                            throw new IOException("Connection failure");
                        }
                        this.a = huVar;
                        try {
                            IBinder iBinderA = huVar.a();
                            int i = ua5.a;
                            IInterface iInterfaceQueryLocalInterface = iBinderA.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                            this.b = iInterfaceQueryLocalInterface instanceof bc5 ? (bc5) iInterfaceQueryLocalInterface : new h95(iBinderA);
                            this.c = true;
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        } catch (Throwable th) {
                            throw new IOException(th);
                        }
                    } finally {
                        IOException iOException = new IOException(th);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new rb1();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final r7 e() {
        r7 r7Var;
        n95.i("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.c) {
                    synchronized (this.d) {
                        e55 e55Var = this.e;
                        if (e55Var == null || !e55Var.d) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        c();
                        if (!this.c) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e);
                    }
                }
                n95.j(this.a);
                n95.j(this.b);
                try {
                    h95 h95Var = (h95) this.b;
                    h95Var.getClass();
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    boolean z = true;
                    Parcel parcelU = h95Var.u(parcelObtain, 1);
                    String string = parcelU.readString();
                    parcelU.recycle();
                    h95 h95Var2 = (h95) this.b;
                    h95Var2.getClass();
                    Parcel parcelObtain2 = Parcel.obtain();
                    parcelObtain2.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    int i = v65.a;
                    parcelObtain2.writeInt(1);
                    Parcel parcelU2 = h95Var2.u(parcelObtain2, 2);
                    if (parcelU2.readInt() == 0) {
                        z = false;
                    }
                    parcelU2.recycle();
                    r7Var = new r7(string, z);
                } catch (RemoteException e2) {
                    Log.i("AdvertisingIdClient", "GMS remote exception ", e2);
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.d) {
            e55 e55Var2 = this.e;
            if (e55Var2 != null) {
                e55Var2.c.countDown();
                try {
                    this.e.join();
                } catch (InterruptedException unused) {
                }
            }
            long j = this.g;
            if (j > 0) {
                this.e = new e55(this, j);
            }
        }
        return r7Var;
    }

    public final void finalize() throws Throwable {
        b();
        super.finalize();
    }
}
