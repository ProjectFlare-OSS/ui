package defpackage;

import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cc {
    public final String a;
    public final String b;
    public final String c;
    public final lx2 d;
    public final ArrayList e;

    public cc(String str, String str2, String str3, lx2 lx2Var, ArrayList arrayList) {
        String str4 = Build.MANUFACTURER;
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = lx2Var;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cc)) {
            return false;
        }
        cc ccVar = (cc) obj;
        if (!this.a.equals(ccVar.a) || !um1.d(this.b, ccVar.b) || !um1.d(this.c, ccVar.c)) {
            return false;
        }
        String str = Build.MANUFACTURER;
        return um1.d(str, str) && this.d.equals(ccVar.d) && this.e.equals(ccVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + s82.k(s82.k(s82.k(this.a.hashCode() * 31, this.b, 31), this.c, 31), Build.MANUFACTURER, 31)) * 31);
    }

    public final String toString() {
        return "AndroidApplicationInfo(packageName=" + this.a + ", versionName=" + this.b + ", appBuildVersion=" + this.c + ", deviceManufacturer=" + Build.MANUFACTURER + ", currentProcessDetails=" + this.d + ", appProcessDetails=" + this.e + ')';
    }
}
