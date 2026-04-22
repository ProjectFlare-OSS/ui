package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import org.chromium.net.ApiVersion;
import org.chromium.net.ICronetEngineBuilder;
import org.chromium.net.impl.ImplVersion;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hg0 extends ICronetEngineBuilder {
    public static final Pattern n = Pattern.compile("^[0-9\\.]*$");
    public static final int o = rx.z();
    public final k85 a;
    public final Context b;
    public final LinkedList c = new LinkedList();
    public final LinkedList d = new LinkedList();
    public boolean e;
    public String f;
    public String g;
    public boolean h;
    public boolean i;
    public boolean j;
    public int k;
    public String l;
    public boolean m;

    public hg0(Context context) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.a = qg0.s(applicationContext, og0.d);
        try {
            this.h = true;
            this.i = true;
            this.j = false;
            a(0);
            this.m = false;
            this.e = true;
            b(jUptimeMillis, true);
        } catch (Throwable th) {
            b(jUptimeMillis, false);
            throw th;
        }
    }

    public final void a(int i) {
        int i2;
        if (i == 0) {
            i2 = 1;
        } else if (i != 1) {
            i2 = 3;
            if (i != 2) {
                if (i != 3) {
                    xw.l("Unknown public builder cache mode");
                    return;
                }
                i2 = 2;
            }
        } else {
            i2 = 4;
        }
        char c = 1;
        if (i2 == 1) {
            c = 0;
        } else if (i2 != 2 && i2 != 3) {
            if (i2 != 4) {
                throw null;
            }
            c = 2;
        }
        if (c == 1 && this.g == null) {
            xw.l("Storage path must be set");
        } else {
            this.k = i2;
        }
    }

    public final void b(long j, boolean z) {
        og0 og0Var = og0.d;
        k85 k85Var = this.a;
        if (o >= 30) {
            return;
        }
        ng0 ng0Var = new ng0();
        ng0Var.e = Boolean.FALSE;
        try {
            ng0Var.b = 2;
            ng0Var.h = Process.myUid();
            ng0Var.g = new ru(ImplVersion.getCronetVersion());
            ng0Var.d = og0Var;
            ng0Var.f = new ru(ApiVersion.getCronetVersion());
            ng0Var.a = getLogCronetInitializationRef();
            ng0Var.e = Boolean.valueOf(z);
        } finally {
            ng0Var.c = (int) (SystemClock.uptimeMillis() - j);
            k85Var.u(ng0Var);
        }
    }

    public final mg0 c() {
        int i;
        int i2;
        boolean z = this.e;
        boolean z2 = this.h;
        boolean z3 = this.i;
        boolean z4 = this.j;
        int iQ = nm4.q(this.k);
        if (iQ != 0) {
            i = 3;
            if (iQ != 1) {
                if (iQ == 2) {
                    i2 = 2;
                } else {
                    if (iQ != 3) {
                        xw.l("Unknown internal builder cache mode");
                        return null;
                    }
                    i2 = 1;
                }
            }
            return new mg0(z, z2, z3, z4, i2, this.l, this.m, getLogCronetInitializationRef());
        }
        i = 0;
        i2 = i;
        return new mg0(z, z2, z3, z4, i2, this.l, this.m, getLogCronetInitializationRef());
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public final String getDefaultUserAgent() {
        int i;
        Context context = this.b;
        StringBuilder sb = new StringBuilder();
        sb.append(context.getPackageName());
        sb.append('/');
        synchronized (jg0.c) {
            if (jg0.d == 0) {
                try {
                    jg0.d = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
                } catch (PackageManager.NameNotFoundException unused) {
                    throw new IllegalStateException("Cannot determine package version");
                }
            }
            i = jg0.d;
        }
        sb.append(i);
        sb.append(" (Linux; U; Android ");
        sb.append(Build.VERSION.RELEASE);
        sb.append("; ");
        sb.append(Locale.getDefault().toString());
        String str = Build.MODEL;
        if (str.length() > 0) {
            sb.append("; ");
            sb.append(str);
        }
        String str2 = Build.ID;
        if (str2.length() > 0) {
            sb.append("; Build/");
            sb.append(str2);
        }
        sb.append("; Cronet/");
        sb.append(ImplVersion.getCronetVersion());
        sb.append(')');
        return sb.toString();
    }

    @Override // org.chromium.net.ICronetEngineBuilder
    public abstract long getLogCronetInitializationRef();

    @Override // org.chromium.net.ICronetEngineBuilder
    public final Set getSupportedConfigOptions() {
        HashSet hashSet = new HashSet();
        hashSet.add(4);
        return Collections.unmodifiableSet(hashSet);
    }
}
