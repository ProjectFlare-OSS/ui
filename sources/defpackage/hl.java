package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hl {
    public final String a;
    public final cc b;

    public hl(String str, cc ccVar) {
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = ccVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hl)) {
            return false;
        }
        hl hlVar = (hl) obj;
        if (!um1.d(this.a, hlVar.a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!um1.d(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return um1.d(str2, str2) && this.b.equals(hlVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((yz1.LOG_ENVIRONMENT_PROD.hashCode() + s82.k((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517563) * 31, Build.VERSION.RELEASE, 31)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.4, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + yz1.LOG_ENVIRONMENT_PROD + ", androidAppInfo=" + this.b + ')';
    }
}
