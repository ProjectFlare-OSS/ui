package defpackage;

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yl0 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ zl0 b;

    public /* synthetic */ yl0(zl0 zl0Var, int i) {
        this.a = i;
        this.b = zl0Var;
    }

    private final Object a() {
        String string;
        zl0 zl0Var = this.b;
        synchronized (zl0Var) {
            try {
                ne1 ne1Var = (ne1) zl0Var.a.get();
                ArrayList arrayListA = ne1Var.a();
                synchronized (ne1Var) {
                    do1 do1Var = ne1Var.a;
                    h hVar = new h(14, ne1Var);
                    do1Var.getClass();
                }
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < arrayListA.size(); i++) {
                    ko koVar = (ko) arrayListA.get(i);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("agent", koVar.a);
                    jSONObject.put("dates", new JSONArray((Collection) koVar.b));
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put("version", "2");
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                    try {
                        gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                        gZIPOutputStream.close();
                        base64OutputStream.close();
                        string = byteArrayOutputStream.toString("UTF-8");
                    } finally {
                    }
                } finally {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return string;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Set setUnmodifiableSet;
        Set setUnmodifiableSet2;
        switch (this.a) {
            case 0:
                return a();
            default:
                zl0 zl0Var = this.b;
                synchronized (zl0Var) {
                    ne1 ne1Var = (ne1) zl0Var.a.get();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    wm0 wm0Var = (wm0) zl0Var.c.get();
                    wa1 wa1Var = wm0Var.b;
                    synchronized (((HashSet) wa1Var.b)) {
                        setUnmodifiableSet = Collections.unmodifiableSet((HashSet) wa1Var.b);
                        break;
                    }
                    boolean zIsEmpty = setUnmodifiableSet.isEmpty();
                    String string = wm0Var.a;
                    if (!zIsEmpty) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(string);
                        sb.append(' ');
                        synchronized (((HashSet) wa1Var.b)) {
                            setUnmodifiableSet2 = Collections.unmodifiableSet((HashSet) wa1Var.b);
                            break;
                        }
                        sb.append(wm0.a(setUnmodifiableSet2));
                        string = sb.toString();
                    }
                    synchronized (ne1Var) {
                        String strB = ne1Var.b(jCurrentTimeMillis);
                        string.getClass();
                        pv2 pv2Var = new pv2(string);
                        do1 do1Var = ne1Var.a;
                        dj0 dj0Var = new dj0(ne1Var, strB, string, pv2Var, 3);
                        do1Var.getClass();
                    }
                }
                return null;
        }
    }
}
