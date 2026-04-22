package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.XmlResourceParser;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lv2 {
    public boolean a;
    public long b;
    public final Object c;
    public Object d;
    public Object e;
    public final Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public lv2(zc zcVar) {
        this.c = zcVar;
        this.d = new AtomicReference(null);
        this.e = new r90(3, this);
        this.f = new h(28, this);
        this.g = new wc2(new po3[16]);
        this.h = new Object();
        this.b = -1L;
    }

    public static String b(Context context) {
        return context.getPackageName() + "_preferences";
    }

    public boolean a() {
        boolean z;
        Set set;
        Set set2;
        synchronized (this.h) {
            z = this.a;
        }
        if (z) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            AtomicReference atomicReference = (AtomicReference) this.d;
            while (true) {
                Object obj = atomicReference.get();
                set = null;
                Object obj2 = null;
                Object objSubList = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof Set) {
                    set2 = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        s90.b("Unexpected notification");
                        throw new x70();
                    }
                    List list = (List) obj;
                    Set set3 = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                    set2 = set3;
                    obj2 = objSubList;
                }
                while (!atomicReference.compareAndSet(obj, obj2)) {
                    if (atomicReference.get() != obj) {
                        break;
                    }
                }
                set = set2;
                break;
            }
            if (set == null) {
                return z2;
            }
            synchronized (this.h) {
                wc2 wc2Var = (wc2) this.g;
                Object[] objArr = wc2Var.a;
                int i = wc2Var.c;
                for (int i2 = 0; i2 < i; i2++) {
                    z2 = ((po3) objArr[i2]).a(set) || z2;
                }
            }
        }
    }

    public SharedPreferences.Editor c() {
        if (!this.a) {
            return d().edit();
        }
        if (((SharedPreferences.Editor) this.e) == null) {
            this.e = d().edit();
        }
        return (SharedPreferences.Editor) this.e;
    }

    public SharedPreferences d() {
        if (((SharedPreferences) this.d) == null) {
            this.d = ((Context) this.c).getSharedPreferences((String) this.f, 0);
        }
        return (SharedPreferences) this.d;
    }

    public PreferenceScreen e(Context context, int i, PreferenceScreen preferenceScreen) {
        this.a = true;
        kv2 kv2Var = new kv2(context, this);
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            PreferenceGroup preferenceGroupC = kv2Var.c(xml, preferenceScreen);
            xml.close();
            PreferenceScreen preferenceScreen2 = (PreferenceScreen) preferenceGroupC;
            preferenceScreen2.t(this);
            SharedPreferences.Editor editor = (SharedPreferences.Editor) this.e;
            if (editor != null) {
                editor.apply();
            }
            this.a = false;
            return preferenceScreen2;
        } catch (Throwable th) {
            xml.close();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0163 A[Catch: all -> 0x00b7, TryCatch #3 {all -> 0x00b7, blocks: (B:25:0x0084, B:27:0x00a8, B:30:0x00ba, B:62:0x0152, B:64:0x0163, B:67:0x016b, B:69:0x0182, B:71:0x0190, B:73:0x019a, B:78:0x01b4, B:80:0x01bf, B:82:0x01c5, B:85:0x01d4, B:87:0x01e0, B:94:0x01fb, B:96:0x0208, B:111:0x022a, B:112:0x0231), top: B:123:0x0084 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0207  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void f(java.lang.Object r23, defpackage.q81 r24, defpackage.o81 r25) {
        /*
            Method dump skipped, instruction units count: 569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv2.f(java.lang.Object, q81, o81):void");
    }

    public lv2(Context context) {
        this.b = 0L;
        this.c = context;
        this.f = b(context);
        this.d = null;
    }
}
