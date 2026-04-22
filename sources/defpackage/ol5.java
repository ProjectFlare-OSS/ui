package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.database.Cursor;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ol5 implements s91, ki2, bl5 {
    public Object a;
    public final Object b;

    public ol5() {
        this.a = new TreeMap();
        this.b = new TreeMap();
    }

    public void a(String str, String str2, Bundle bundle, long j) {
        try {
            ((l95) this.a).c(str, str2, bundle, j);
        } catch (RemoteException e) {
            ji5 ji5Var = ((AppMeasurementDynamiteService) this.b).a;
            if (ji5Var != null) {
                if5 if5Var = ji5Var.f;
                ji5.l(if5Var);
                if5Var.j.c(e, "Event interceptor threw exception");
            }
        }
    }

    public Object b() {
        Uri uri;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        String string;
        rl5 rl5Var = (rl5) this.a;
        String str = (String) this.b;
        Context context = (Context) rl5Var.c;
        context.getClass();
        ContentResolver contentResolver = context.getContentResolver();
        w80 w80Var = gk5.a;
        String str2 = null;
        if (contentResolver == null) {
            w80Var.getClass();
            xw.p("ContentResolver needed with GservicesDelegateSupplier.init()");
            return null;
        }
        synchronized (w80Var) {
            try {
                HashMap map = (HashMap) w80Var.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) w80Var.e;
                if (map == null) {
                    atomicBoolean.set(false);
                    w80Var.b = new HashMap(16, 1.0f);
                    w80Var.h = new Object();
                    contentResolver.registerContentObserver(kk5.a, true, new bh0(w80Var));
                } else if (atomicBoolean.getAndSet(false)) {
                    ((HashMap) w80Var.b).clear();
                    ((HashMap) w80Var.c).clear();
                    ((HashMap) w80Var.d).clear();
                    ((HashMap) w80Var.f).clear();
                    ((HashMap) w80Var.g).clear();
                    w80Var.h = new Object();
                }
                Object obj = w80Var.h;
                if (((HashMap) w80Var.b).containsKey(str)) {
                    String str3 = (String) ((HashMap) w80Var.b).get(str);
                    if (str3 != null) {
                        str2 = str3;
                    }
                    return str2;
                }
                try {
                    uri = kk5.a;
                    contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
                    try {
                    } catch (Throwable th) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th;
                    }
                } catch (qk5 unused) {
                }
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    throw new qk5("Unable to acquire ContentProviderClient");
                }
                try {
                    Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, null, null, new String[]{str}, null);
                    try {
                        if (cursorQuery == null) {
                            throw new qk5("ContentProvider query returned null cursor");
                        }
                        if (cursorQuery.moveToFirst()) {
                            string = cursorQuery.getString(1);
                            cursorQuery.close();
                            contentProviderClientAcquireUnstableContentProviderClient.release();
                        } else {
                            cursorQuery.close();
                            contentProviderClientAcquireUnstableContentProviderClient.release();
                            string = null;
                        }
                        if (string != null && string.equals(null)) {
                            string = null;
                        }
                        synchronized (w80Var) {
                            try {
                                if (obj == w80Var.h) {
                                    ((HashMap) w80Var.b).put(str, string);
                                }
                            } finally {
                            }
                        }
                        if (string != null) {
                            return string;
                        }
                        return null;
                    } finally {
                    }
                } catch (RemoteException e) {
                    throw new qk5("ContentProvider query failed", e);
                }
            } finally {
            }
        }
    }

    public void c() {
        ji5 ji5Var = (ji5) ((do5) this.b).b;
        ug5 ug5Var = ji5Var.e;
        ji5.j(ug5Var);
        SparseArray sparseArrayV = ug5Var.v();
        is5 is5Var = (is5) this.a;
        sparseArrayV.put(is5Var.h, Long.valueOf(is5Var.g));
        ug5 ug5Var2 = ji5Var.e;
        ji5.j(ug5Var2);
        int[] iArr = new int[sparseArrayV.size()];
        long[] jArr = new long[sparseArrayV.size()];
        for (int i = 0; i < sparseArrayV.size(); i++) {
            iArr[i] = sparseArrayV.keyAt(i);
            jArr[i] = ((Long) sparseArrayV.valueAt(i)).longValue();
        }
        Bundle bundle = new Bundle();
        bundle.putIntArray("uriSources", iArr);
        bundle.putLongArray("uriTimestamps", jArr);
        ug5Var2.o.l(bundle);
    }

    public void d(k24 k24Var, x24 x24Var) {
        rn5 rn5Var = new rn5(x24Var);
        TreeMap treeMap = (TreeMap) this.a;
        for (Integer num : treeMap.keySet()) {
            p25 p25VarA = ((p25) x24Var.c).clone();
            c45 c45VarF = ((a45) treeMap.get(num)).f(k24Var, Collections.singletonList(rn5Var));
            int iN0 = c45VarF instanceof m35 ? q74.n0(((m35) c45VarF).a.doubleValue()) : -1;
            if (iN0 == 2 || iN0 == -1) {
                x24Var.c = p25VarA;
            }
        }
        TreeMap treeMap2 = (TreeMap) this.b;
        Iterator it = treeMap2.keySet().iterator();
        while (it.hasNext()) {
            c45 c45VarF2 = ((a45) treeMap2.get((Integer) it.next())).f(k24Var, Collections.singletonList(rn5Var));
            if (c45VarF2 instanceof m35) {
                q74.n0(((m35) c45VarF2).a.doubleValue());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.util.ArrayList] */
    public l35 e(Activity activity, ul5 ul5Var) throws td5 {
        Bundle bundle;
        String string;
        List list;
        PackageInfo packageInfo;
        Application application = (Application) this.a;
        byte b = 0;
        boolean z = yi1.z() || new ArrayList().contains(k85.G(application.getApplicationContext()));
        l35 l35Var = new l35();
        l35Var.e = Collections.EMPTY_MAP;
        l35Var.i = Collections.EMPTY_LIST;
        if (TextUtils.isEmpty(null)) {
            try {
                bundle = application.getPackageManager().getApplicationInfo(application.getPackageName(), UserMetadata.MAX_ROLLOUT_ASSIGNMENTS).metaData;
            } catch (PackageManager.NameNotFoundException unused) {
                bundle = null;
            }
            string = bundle != null ? bundle.getString("com.google.android.gms.ads.APPLICATION_ID") : null;
            if (TextUtils.isEmpty(string)) {
                throw new td5(3, "The UMP SDK requires a valid application ID in your AndroidManifest.xml through a com.google.android.gms.ads.APPLICATION_ID meta-data tag.\nExample AndroidManifest:\n    <meta-data\n        android:name=\"com.google.android.gms.ads.APPLICATION_ID\"\n        android:value=\"ca-app-pub-0000000000000000~0000000000\">");
            }
        } else {
            string = null;
        }
        l35Var.a = string;
        if (z) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(f75.a);
            list = arrayList;
        } else {
            list = Collections.EMPTY_LIST;
        }
        l35Var.i = list;
        l35Var.e = ((j45) this.b).a();
        l35Var.d = Boolean.FALSE;
        l35Var.c = Locale.getDefault().toLanguageTag();
        ve veVar = new ve(15, b);
        veVar.b = 1;
        int i = Build.VERSION.SDK_INT;
        veVar.d = Integer.valueOf(i);
        veVar.c = Build.MODEL;
        veVar.b = 2;
        l35Var.b = veVar;
        Configuration configuration = application.getResources().getConfiguration();
        application.getResources().getConfiguration();
        k24 k24Var = new k24(8);
        Object arrayList2 = Collections.EMPTY_LIST;
        k24Var.e = arrayList2;
        k24Var.b = Integer.valueOf(configuration.screenWidthDp);
        k24Var.c = Integer.valueOf(configuration.screenHeightDp);
        k24Var.d = Double.valueOf(application.getResources().getDisplayMetrics().density);
        if (i >= 28) {
            Window window = activity == null ? null : activity.getWindow();
            View decorView = window == null ? null : window.getDecorView();
            WindowInsets rootWindowInsets = decorView == null ? null : decorView.getRootWindowInsets();
            DisplayCutout displayCutout = rootWindowInsets == null ? null : rootWindowInsets.getDisplayCutout();
            if (displayCutout != null) {
                displayCutout.getSafeInsetBottom();
                arrayList2 = new ArrayList();
                for (Rect rect : displayCutout.getBoundingRects()) {
                    if (rect != null) {
                        l75 l75Var = new l75();
                        l75Var.b = Integer.valueOf(rect.left);
                        l75Var.c = Integer.valueOf(rect.right);
                        l75Var.a = Integer.valueOf(rect.top);
                        l75Var.d = Integer.valueOf(rect.bottom);
                        arrayList2.add(l75Var);
                    }
                }
            }
        }
        k24Var.e = arrayList2;
        l35Var.f = k24Var;
        try {
            packageInfo = application.getPackageManager().getPackageInfo(application.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused2) {
            packageInfo = null;
        }
        x24 x24Var = new x24(10);
        x24Var.b = application.getPackageName();
        CharSequence applicationLabel = application.getPackageManager().getApplicationLabel(application.getApplicationInfo());
        x24Var.c = applicationLabel != null ? applicationLabel.toString() : null;
        if (packageInfo != null) {
            x24Var.d = Long.toString(Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode);
        }
        l35Var.g = x24Var;
        l35Var.h = new k14(21);
        return l35Var;
    }

    @Override // defpackage.ki2
    public void onComplete(gx3 gx3Var) {
        ux5 ux5Var = (ux5) this.a;
        hx3 hx3Var = (hx3) this.b;
        synchronized (ux5Var.f) {
            ux5Var.e.remove(hx3Var);
        }
    }

    @Override // defpackage.s91
    public void onFailure(Throwable th) {
        is5 is5Var = (is5) this.a;
        do5 do5Var = (do5) this.b;
        do5Var.p();
        do5Var.j = false;
        ji5 ji5Var = (ji5) do5Var.b;
        u35 u35Var = ji5Var.d;
        if5 if5Var = ji5Var.f;
        int i = 2;
        if (u35Var.z(null, nd5.T0)) {
            String message = th.getMessage();
            do5Var.o = false;
            if (message != null) {
                if ((th instanceof IllegalStateException) || message.contains("garbage collected") || th.getClass().getSimpleName().equals("ServiceUnavailableException")) {
                    if (message.contains("Background")) {
                        do5Var.o = true;
                    }
                    i = 1;
                } else if ((th instanceof SecurityException) && !message.endsWith("READ_DEVICE_CONFIG")) {
                    i = 3;
                }
            }
        }
        int i2 = i - 1;
        if (i2 == 0) {
            ji5.l(if5Var);
            if5Var.j.d(if5.x(ji5Var.q().v()), if5.x(th.toString()), "registerTriggerAsync failed with retriable error. Will try later. App ID, throwable");
            do5Var.k = 1;
            do5Var.N().add(is5Var);
            return;
        }
        if (i2 != 1) {
            ji5.l(if5Var);
            if5Var.g.d(if5.x(ji5Var.q().v()), th, "registerTriggerAsync failed. Dropping URI. App ID, Throwable");
            c();
            do5Var.k = 1;
            do5Var.O();
            return;
        }
        do5Var.N().add(is5Var);
        if (do5Var.k > ((Integer) nd5.w0.a(null)).intValue()) {
            do5Var.k = 1;
            ji5.l(if5Var);
            if5Var.j.d(if5.x(ji5Var.q().v()), if5.x(th.toString()), "registerTriggerAsync failed. May try later. App ID, throwable");
            return;
        }
        ji5.l(if5Var);
        if5Var.j.e("registerTriggerAsync failed. App ID, delay in seconds, throwable", if5.x(ji5Var.q().v()), if5.x(String.valueOf(do5Var.k)), if5.x(th.toString()));
        int i3 = do5Var.k;
        if (do5Var.l == null) {
            do5Var.l = new ml5(do5Var, ji5Var, 1);
        }
        do5Var.l.b(((long) i3) * 1000);
        int i4 = do5Var.k;
        do5Var.k = i4 + i4;
    }

    @Override // defpackage.s91
    public void onSuccess(Object obj) {
        do5 do5Var = (do5) this.b;
        do5Var.p();
        c();
        do5Var.j = false;
        do5Var.k = 1;
        if5 if5Var = ((ji5) do5Var.b).f;
        ji5.l(if5Var);
        if5Var.n.c(((is5) this.a).f, "Successfully registered trigger URI");
        do5Var.O();
    }

    public /* synthetic */ ol5(Object obj, Object obj2, boolean z) {
        this.a = obj;
        this.b = obj2;
    }

    public /* synthetic */ ol5(Object obj, Object obj2) {
        this.a = obj2;
        this.b = obj;
    }

    public ol5(cs5 cs5Var) {
        this.b = cs5Var;
    }
}
