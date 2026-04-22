package defpackage;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Trace;
import android.os.UserManager;
import android.util.Base64;
import android.util.Log;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a11 {
    public static final Object k = new Object();
    public static final xl l = new xl(0);
    public final Context a;
    public final String b;
    public final i11 c;
    public final w80 d;
    public final lu1 g;
    public final az2 h;
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final AtomicBoolean f = new AtomicBoolean();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList j = new CopyOnWriteArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.List] */
    public a11(Context context, String str, i11 i11Var) {
        ?? arrayList;
        int i = 0;
        this.a = context;
        n95.g(str);
        this.b = str;
        this.c = i11Var;
        ap apVar = FirebaseInitProvider.a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList arrayList2 = new ArrayList();
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) ComponentDiscoveryService.class), UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", ComponentDiscoveryService.class + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str2 : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str2)) && str2.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str2.substring(31));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new s80(i, (String) it.next()));
        }
        Trace.endSection();
        Trace.beginSection("Runtime");
        p44 p44Var = p44.a;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        arrayList3.addAll(arrayList2);
        int i2 = 1;
        arrayList3.add(new s80(i2, new FirebaseCommonRegistrar()));
        arrayList3.add(new s80(i2, new ExecutorsRegistrar()));
        arrayList4.add(c80.c(context, Context.class, new Class[0]));
        arrayList4.add(c80.c(this, a11.class, new Class[0]));
        arrayList4.add(c80.c(i11Var, i11.class, new Class[0]));
        xm5 xm5Var = new xm5(19);
        if (((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked() && FirebaseInitProvider.b.get()) {
            arrayList4.add(c80.c(apVar, ap.class, new Class[0]));
        }
        w80 w80Var = new w80(arrayList3, arrayList4, xm5Var);
        this.d = w80Var;
        Trace.endSection();
        this.g = new lu1(new v80(2, this, context));
        this.h = w80Var.c(zl0.class);
        x01 x01Var = new x01(this);
        a();
        if (this.e.get()) {
            wp.e.a.get();
        }
        this.i.add(x01Var);
        Trace.endSection();
    }

    public static a11 b() {
        a11 a11Var;
        synchronized (k) {
            try {
                a11Var = (a11) l.get("[DEFAULT]");
                if (a11Var == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + jw.q() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                ((zl0) a11Var.h.get()).b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return a11Var;
    }

    public static a11 e(Context context) {
        synchronized (k) {
            try {
                if (l.containsKey("[DEFAULT]")) {
                    return b();
                }
                i11 i11VarA = i11.a(context);
                if (i11VarA == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return f(context, i11VarA);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static a11 f(Context context, i11 i11Var) {
        a11 a11Var;
        AtomicReference atomicReference = y01.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = y01.a;
            if (atomicReference2.get() == null) {
                y01 y01Var = new y01();
                while (true) {
                    if (atomicReference2.compareAndSet(null, y01Var)) {
                        wp.b(application);
                        wp.e.a(y01Var);
                        break;
                    }
                    if (atomicReference2.get() != null) {
                        break;
                    }
                }
            }
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (k) {
            xl xlVar = l;
            n95.l("FirebaseApp name [DEFAULT] already exists!", !xlVar.containsKey("[DEFAULT]"));
            n95.k(context, "Application context cannot be null.");
            a11Var = new a11(context, "[DEFAULT]", i11Var);
            xlVar.put("[DEFAULT]", a11Var);
        }
        a11Var.d();
        return a11Var;
    }

    public final void a() {
        n95.l("FirebaseApp was deleted", !this.f.get());
    }

    public final String c() {
        StringBuilder sb = new StringBuilder();
        a();
        byte[] bytes = this.b.getBytes(Charset.defaultCharset());
        sb.append(bytes == null ? null : Base64.encodeToString(bytes, 11));
        sb.append("+");
        a();
        byte[] bytes2 = this.c.b.getBytes(Charset.defaultCharset());
        sb.append(bytes2 != null ? Base64.encodeToString(bytes2, 11) : null);
        return sb.toString();
    }

    public final void d() {
        HashMap map;
        if (!((UserManager) this.a.getSystemService(UserManager.class)).isUserUnlocked()) {
            StringBuilder sb = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb.append(this.b);
            Log.i("FirebaseApp", sb.toString());
            Context context = this.a;
            AtomicReference atomicReference = z01.b;
            if (atomicReference.get() == null) {
                z01 z01Var = new z01(context);
                while (!atomicReference.compareAndSet(null, z01Var)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context.registerReceiver(z01Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                return;
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
        a();
        sb2.append(this.b);
        Log.i("FirebaseApp", sb2.toString());
        w80 w80Var = this.d;
        a();
        boolean zEquals = "[DEFAULT]".equals(this.b);
        AtomicReference atomicReference2 = (AtomicReference) w80Var.g;
        Boolean boolValueOf = Boolean.valueOf(zEquals);
        while (true) {
            if (atomicReference2.compareAndSet(null, boolValueOf)) {
                synchronized (w80Var) {
                    map = new HashMap((HashMap) w80Var.b);
                }
                w80Var.j(map, zEquals);
                break;
            } else if (atomicReference2.get() != null) {
                break;
            }
        }
        ((zl0) this.h.get()).b();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a11)) {
            return false;
        }
        a11 a11Var = (a11) obj;
        a11Var.a();
        return this.b.equals(a11Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        l92 l92Var = new l92(this);
        l92Var.g(this.b, "name");
        l92Var.g(this.c, "options");
        return l92Var.toString();
    }
}
