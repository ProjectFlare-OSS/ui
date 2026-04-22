package defpackage;

import android.content.Context;
import android.os.Build;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ne1 {
    public static final pv2 b = new pv2("fire-global");
    public static final pv2 c = new pv2("fire-count");
    public static final pv2 d = new pv2("last-used-date");
    public final do1 a;

    public ne1(Context context, String str) {
        this.a = new do1(context, "FirebaseHeartBeat".concat(str));
    }

    public final synchronized ArrayList a() {
        try {
            ArrayList arrayList = new ArrayList();
            String strB = b(System.currentTimeMillis());
            do1 do1Var = this.a;
            do1Var.getClass();
            ee0 ee0Var = null;
            for (Map.Entry entry : ((Map) mk5.d0(zv0.a, new sq(do1Var, ee0Var, 5))).entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(strB);
                    if (!hashSet.isEmpty()) {
                        arrayList.add(new ko(((pv2) entry.getKey()).a, new ArrayList(hashSet)));
                    }
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (this) {
                do1 do1Var2 = this.a;
                vb vbVar = new vb(3, jCurrentTimeMillis);
                do1Var2.getClass();
            }
            return arrayList;
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public final synchronized String b(long j) {
        if (Build.VERSION.SDK_INT < 26) {
            return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
        }
        Instant instant = new Date(j).toInstant();
        ZoneOffset unused = ZoneOffset.UTC;
        LocalDateTime localDateTime = instant.atOffset(ZoneOffset.UTC).toLocalDateTime();
        DateTimeFormatter unused2 = DateTimeFormatter.ISO_LOCAL_DATE;
        return localDateTime.format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    public final synchronized pv2 c(hc2 hc2Var, String str) {
        for (Map.Entry entry : hc2Var.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        String str2 = ((pv2) entry.getKey()).a;
                        str2.getClass();
                        return new pv2(str2);
                    }
                }
            }
        }
        return null;
    }

    public final synchronized void d(hc2 hc2Var, String str) {
        pv2 pv2VarC = c(hc2Var, str);
        if (pv2VarC == null) {
            return;
        }
        HashSet hashSet = new HashSet((Collection) mk5.J(hc2Var, pv2VarC, new HashSet()));
        hashSet.remove(str);
        if (hashSet.isEmpty()) {
            hc2Var.b();
            hc2Var.a.remove(pv2VarC);
        } else {
            hc2Var.d(pv2VarC, hashSet);
        }
    }
}
