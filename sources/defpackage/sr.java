package defpackage;

import ads_mobile_sdk.fp0;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sr {
    public final String a;
    public String c;
    public String i;
    public final LinkedHashSet b = new LinkedHashSet();
    public final LinkedHashMap d = new LinkedHashMap();
    public Bundle e = new Bundle();
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final LinkedHashMap h = new LinkedHashMap();

    public sr(String str) {
        this.a = str;
    }

    public abstract sr a();

    public final sr b(Bundle bundle) {
        bundle.getClass();
        if (Build.VERSION.SDK_INT >= 26) {
            bundle = bundle.deepCopy();
            bundle.getClass();
        }
        this.e = bundle;
        return a();
    }

    public final sr c(Set set) {
        set.getClass();
        HashSet hashSet = this.g;
        hashSet.clear();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str.length() == 0) {
                fp0.c("Neighboring content URL should not be empty.", null);
            } else {
                hashSet.add(str);
            }
        }
        return a();
    }
}
