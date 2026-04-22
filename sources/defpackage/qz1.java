package defpackage;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qz1 {
    public static final qz1 b = new qz1(new rz1(new LocaleList(new Locale[0])));
    public final rz1 a;

    public qz1(rz1 rz1Var) {
        this.a = rz1Var;
    }

    public static qz1 a(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            String str2 = strArrSplit[i];
            int i2 = pz1.a;
            localeArr[i] = Locale.forLanguageTag(str2);
        }
        return new qz1(new rz1(new LocaleList(localeArr)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qz1) {
            return this.a.equals(((qz1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return this.a.a.toString();
    }
}
