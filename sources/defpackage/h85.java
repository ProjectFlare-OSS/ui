package defpackage;

import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class h85 {
    public final Application b;
    public final z75 c;
    public final Executor d;
    public final boolean e;
    public final AtomicReference f = new AtomicReference(new ArrayDeque());
    public final AtomicReference g = new AtomicReference(new ArrayDeque());
    public final AtomicReference h = new AtomicReference(new ArrayDeque());
    public final AtomicReference i = new AtomicReference(new ArrayDeque());
    public final AtomicReference j = new AtomicReference(new ArrayDeque());
    public final AtomicReference k = new AtomicReference(new ArrayDeque());
    public final AtomicReference l = new AtomicReference(new ArrayDeque());
    public final AtomicReference a = new AtomicReference(null);

    public h85(Application application, Executor executor, z75 z75Var, boolean z) {
        this.e = z;
        this.b = application;
        this.c = z75Var;
        this.d = executor;
    }

    public final void a(Queue queue, int i, int i2, String str) {
        Bundle bundle;
        Long l = (Long) queue.poll();
        if (l != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
            if (str != null) {
                i = i2;
            }
            AtomicReference atomicReference = this.k;
            Queue queue2 = (Queue) atomicReference.get();
            z75 z75Var = this.c;
            Application application = z75Var.a;
            mi5 mi5VarL = ri5.l();
            jf5 jf5VarL = hg5.l();
            rf5 rf5VarL = uf5.l();
            rf5VarL.c();
            uf5.o((uf5) rf5VarL.b, i);
            if (str != null) {
                rf5VarL.c();
                uf5.m((uf5) rf5VarL.b, str);
            }
            if (jCurrentTimeMillis > 0) {
                rf5VarL.c();
                uf5.n((uf5) rf5VarL.b, jCurrentTimeMillis);
            }
            uf5 uf5Var = (uf5) rf5VarL.a();
            jf5VarL.c();
            hg5.q((hg5) jf5VarL.b, uf5Var);
            String str2 = z75Var.e;
            PackageInfo packageInfo = null;
            if (str2 == null) {
                try {
                    bundle = application.getPackageManager().getApplicationInfo(application.getPackageName(), UserMetadata.MAX_ROLLOUT_ASSIGNMENTS).metaData;
                } catch (PackageManager.NameNotFoundException unused) {
                    bundle = null;
                }
                if (bundle != null) {
                    z75Var.e = bundle.getString("com.google.android.gms.ads.APPLICATION_ID");
                }
                if (TextUtils.isEmpty(z75Var.e)) {
                    Log.w("UserMessagingPlatform", "The UMP SDK requires a valid application ID in your AndroidManifest.xml through a com.google.android.gms.ads.APPLICATION_ID meta-data tag.\nExample AndroidManifest:\n    <meta-data\n        android:name=\"com.google.android.gms.ads.APPLICATION_ID\"\n        android:value=\"ca-app-pub-0000000000000000~0000000000\">");
                }
                str2 = z75Var.e;
            }
            if (str2 != null) {
                jf5VarL.c();
                hg5.n((hg5) jf5VarL.b, str2);
            }
            eg5 eg5Var = z75Var.b;
            if (eg5Var == null) {
                yf5 yf5VarL = eg5.l();
                yf5VarL.c();
                eg5.m((eg5) yf5VarL.b);
                eg5Var = (eg5) yf5VarL.a();
                z75Var.b = eg5Var;
            }
            jf5VarL.c();
            hg5.r((hg5) jf5VarL.b, eg5Var);
            of5 of5Var = z75Var.d;
            if (of5Var == null) {
                mf5 mf5VarL = of5.l();
                int i3 = Build.VERSION.SDK_INT;
                mf5VarL.c();
                of5.m((of5) mf5VarL.b, i3);
                String str3 = Build.MODEL;
                mf5VarL.c();
                of5.n((of5) mf5VarL.b);
                mf5VarL.c();
                of5.p((of5) mf5VarL.b);
                String str4 = Build.VERSION.RELEASE;
                mf5VarL.c();
                of5.o((of5) mf5VarL.b);
                of5Var = (of5) mf5VarL.a();
                z75Var.d = of5Var;
            }
            jf5VarL.c();
            hg5.p((hg5) jf5VarL.b, of5Var);
            hf5 hf5Var = z75Var.c;
            if (hf5Var == null) {
                String packageName = application.getPackageName();
                try {
                    packageInfo = application.getPackageManager().getPackageInfo(packageName, 0);
                } catch (PackageManager.NameNotFoundException unused2) {
                }
                if (packageInfo != null) {
                    ef5 ef5VarL = hf5.l();
                    String string = Long.toString(Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode);
                    ef5VarL.c();
                    hf5.n((hf5) ef5VarL.b, string);
                    ef5VarL.c();
                    hf5.m((hf5) ef5VarL.b, packageName);
                    z75Var.c = (hf5) ef5VarL.a();
                }
                hf5Var = z75Var.c;
            }
            if (hf5Var != null) {
                jf5VarL.c();
                hg5.o((hg5) jf5VarL.b, hf5Var);
            }
            String string2 = PreferenceManager.getDefaultSharedPreferences(application).getString("UMP_eids", "");
            if (string2 != null && !string2.isEmpty()) {
                z95 z95Var = new z95(string2);
                while (z95Var.hasNext()) {
                    String str5 = (String) z95Var.next();
                    jf5VarL.c();
                    hg5.m((hg5) jf5VarL.b, str5);
                }
            }
            hg5 hg5Var = (hg5) jf5VarL.a();
            mi5VarL.c();
            ri5.m((ri5) mi5VarL.b, hg5Var);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            mi5VarL.c();
            ri5.n((ri5) mi5VarL.b, jCurrentTimeMillis2);
            queue2.add((ri5) mi5VarL.a());
            if (this.e) {
                ((ArrayDeque) this.l.get()).addAll((Collection) atomicReference.get());
            }
            this.d.execute(new wz4(6, this));
        }
    }
}
