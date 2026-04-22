package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b51 {
    public final ArrayList a;
    public final char b;
    public final double c;
    public final String d;
    public final String e;

    public b51(ArrayList arrayList, char c, double d, String str, String str2) {
        this.a = arrayList;
        this.b = c;
        this.c = d;
        this.d = str;
        this.e = str2;
    }

    public static int a(char c, String str, String str2) {
        return str2.hashCode() + s82.k(c * 31, str, 31);
    }

    public final int hashCode() {
        return a(this.b, this.e, this.d);
    }
}
