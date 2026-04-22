package defpackage;

import android.net.TrafficStats;
import android.util.Log;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f11 implements g11 {
    public static final Object m = new Object();
    public final a11 a;
    public final d11 b;
    public final l92 c;
    public final p74 d;
    public final lu1 e;
    public final b13 f;
    public final Object g;
    public final ExecutorService h;
    public final mg3 i;
    public String j;
    public final HashSet k;
    public final ArrayList l;

    static {
        new AtomicInteger(1);
    }

    public f11(a11 a11Var, az2 az2Var, ExecutorService executorService, mg3 mg3Var) {
        a11Var.a();
        d11 d11Var = new d11(a11Var.a, az2Var);
        l92 l92Var = new l92(13, a11Var);
        if (u11.c == null) {
            u11.c = new u11(29);
        }
        u11 u11Var = u11.c;
        if (p74.c == null) {
            p74.c = new p74(u11Var);
        }
        p74 p74Var = p74.c;
        lu1 lu1Var = new lu1(new s80(2, a11Var));
        b13 b13Var = new b13();
        this.g = new Object();
        this.k = new HashSet();
        this.l = new ArrayList();
        this.a = a11Var;
        this.b = d11Var;
        this.c = l92Var;
        this.d = p74Var;
        this.e = lu1Var;
        this.f = b13Var;
        this.h = executorService;
        this.i = mg3Var;
    }

    public static f11 d() {
        a11 a11VarB = a11.b();
        a11VarB.a();
        return (f11) a11VarB.d.a(g11.class);
    }

    /* JADX WARN: Finally extract failed */
    public final void a() {
        uo uoVarV;
        int i;
        synchronized (m) {
            try {
                a11 a11Var = this.a;
                a11Var.a();
                xg0 xg0VarG = xg0.g(a11Var.a);
                try {
                    uoVarV = this.c.v();
                    int i2 = uoVarV.b;
                    i = 2;
                    boolean z = true;
                    if (i2 != 2 && i2 != 1) {
                        z = false;
                    }
                    if (z) {
                        String strG = g(uoVarV);
                        l92 l92Var = this.c;
                        to toVarA = uoVarV.a();
                        toVarA.a = strG;
                        toVarA.b = 3;
                        uoVarV = toVarA.a();
                        l92Var.p(uoVarV);
                    }
                    if (xg0VarG != null) {
                        xg0VarG.P();
                    }
                } catch (Throwable th) {
                    if (xg0VarG != null) {
                        xg0VarG.P();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        j(uoVarV);
        this.i.execute(new e11(this, i));
    }

    public final uo b(uo uoVar) throws h11 {
        int i;
        int responseCode;
        bp bpVar;
        bp bpVarF;
        d11 d11Var = this.b;
        a11 a11Var = this.a;
        a11Var.a();
        String str = a11Var.c.a;
        String str2 = uoVar.a;
        a11 a11Var2 = this.a;
        a11Var2.a();
        String str3 = a11Var2.c.g;
        String str4 = uoVar.d;
        n00 n00Var = d11Var.c;
        if (!n00Var.a()) {
            throw new h11("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlA = d11.a("projects/" + str3 + "/installations/" + str2 + "/authTokens:generate");
        for (int i2 = 0; i2 <= 1; i2 = i + 1) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection httpURLConnectionC = d11Var.c(urlA, str);
            try {
                try {
                    httpURLConnectionC.setRequestMethod("POST");
                    httpURLConnectionC.addRequestProperty("Authorization", "FIS_v2 " + str4);
                    httpURLConnectionC.setDoOutput(true);
                    d11.h(httpURLConnectionC);
                    responseCode = httpURLConnectionC.getResponseCode();
                    n00Var.b(responseCode);
                } finally {
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (IOException | AssertionError unused) {
                i = i2;
            }
            if (responseCode >= 200 && responseCode < 300) {
                bpVarF = d11.f(httpURLConnectionC);
            } else {
                d11.b(httpURLConnectionC, null, str, str3);
                i = i2;
                if (responseCode == 401 || responseCode == 404) {
                    if (((byte) (0 | 1)) != 1) {
                        throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                    }
                    bpVar = new bp(3, 0L, null);
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    bpVarF = bpVar;
                } else {
                    if (responseCode == 429) {
                        throw new h11("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                        if (((byte) (0 | 1)) != 1) {
                            throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                        }
                        bpVar = new bp(2, 0L, null);
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        bpVarF = bpVar;
                    }
                }
            }
            int iQ = nm4.q(bpVarF.c);
            if (iQ == 0) {
                String str5 = bpVarF.a;
                long j = bpVarF.b;
                this.d.a.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                to toVarA = uoVar.a();
                toVarA.c = str5;
                toVarA.e = j;
                byte b = (byte) (toVarA.h | 1);
                toVarA.f = jCurrentTimeMillis;
                toVarA.h = (byte) (b | 2);
                return toVarA.a();
            }
            if (iQ == 1) {
                to toVarA2 = uoVar.a();
                toVarA2.g = "BAD CONFIG";
                toVarA2.b = 5;
                return toVarA2.a();
            }
            if (iQ != 2) {
                throw new h11("Firebase Installations Service is unavailable. Please try again later.");
            }
            synchronized (this) {
                this.j = null;
            }
            to toVarA3 = uoVar.a();
            toVarA3.b = 2;
            return toVarA3.a();
        }
        throw new h11("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final ey5 c() {
        String str;
        f();
        synchronized (this) {
            str = this.j;
        }
        if (str != null) {
            return wx4.A(str);
        }
        hx3 hx3Var = new hx3();
        qa1 qa1Var = new qa1(hx3Var);
        synchronized (this.g) {
            this.l.add(qa1Var);
        }
        ey5 ey5Var = hx3Var.a;
        this.h.execute(new e11(this, 0));
        return ey5Var;
    }

    public final ey5 e() {
        f();
        hx3 hx3Var = new hx3();
        pa1 pa1Var = new pa1(this.d, hx3Var);
        synchronized (this.g) {
            this.l.add(pa1Var);
        }
        ey5 ey5Var = hx3Var.a;
        this.h.execute(new e11(this, 1));
        return ey5Var;
    }

    public final void f() {
        a11 a11Var = this.a;
        a11Var.a();
        n95.h(a11Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        a11Var.a();
        n95.h(a11Var.c.g, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        a11Var.a();
        n95.h(a11Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        a11Var.a();
        String str = a11Var.c.b;
        Pattern pattern = p74.b;
        n95.d("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        a11Var.a();
        n95.d("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", p74.b.matcher(a11Var.c.a).matches());
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String g(defpackage.uo r6) {
        /*
            r5 = this;
            a11 r0 = r5.a
            r0.a()
            java.lang.String r0 = r0.b
            java.lang.String r1 = "CHIME_ANDROID_SDK"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1e
            a11 r0 = r5.a
            java.lang.String r1 = "[DEFAULT]"
            r0.a()
            java.lang.String r0 = r0.b
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L5c
        L1e:
            int r6 = r6.b
            r0 = 1
            if (r6 != r0) goto L5c
            lu1 r6 = r5.e
            java.lang.Object r6 = r6.get()
            aj1 r6 = (defpackage.aj1) r6
            android.content.SharedPreferences r0 = r6.a
            monitor-enter(r0)
            android.content.SharedPreferences r1 = r6.a     // Catch: java.lang.Throwable -> L3f
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L3f
            android.content.SharedPreferences r2 = r6.a     // Catch: java.lang.Throwable -> L57
            java.lang.String r3 = "|S|id"
            r4 = 0
            java.lang.String r2 = r2.getString(r3, r4)     // Catch: java.lang.Throwable -> L57
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L57
            if (r2 == 0) goto L41
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3f
            goto L46
        L3f:
            r5 = move-exception
            goto L5a
        L41:
            java.lang.String r2 = r6.a()     // Catch: java.lang.Throwable -> L3f
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3f
        L46:
            boolean r6 = android.text.TextUtils.isEmpty(r2)
            if (r6 == 0) goto L56
            b13 r5 = r5.f
            r5.getClass()
            java.lang.String r5 = defpackage.b13.a()
            return r5
        L56:
            return r2
        L57:
            r5 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L57
            throw r5     // Catch: java.lang.Throwable -> L3f
        L5a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3f
            throw r5
        L5c:
            b13 r5 = r5.f
            r5.getClass()
            java.lang.String r5 = defpackage.b13.a()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f11.g(uo):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [d11] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [lo] */
    public final uo h(uo uoVar) throws h11 {
        int responseCode;
        String str = uoVar.a;
        String string = null;
        if (str != null && str.length() == 11) {
            aj1 aj1Var = (aj1) this.e.get();
            synchronized (aj1Var.a) {
                try {
                    String[] strArr = aj1.c;
                    int i = 0;
                    while (true) {
                        if (i < 4) {
                            String str2 = strArr[i];
                            String string2 = aj1Var.a.getString("|T|" + aj1Var.b + "|" + str2, null);
                            if (string2 == null || string2.isEmpty()) {
                                i++;
                            } else if (string2.startsWith("{")) {
                                try {
                                    string = new JSONObject(string2).getString("token");
                                } catch (JSONException unused) {
                                }
                            } else {
                                string = string2;
                            }
                        }
                    }
                } finally {
                }
            }
        }
        d11 d11Var = this.b;
        a11 a11Var = this.a;
        a11Var.a();
        String str3 = a11Var.c.a;
        String str4 = uoVar.a;
        a11 a11Var2 = this.a;
        a11Var2.a();
        String str5 = a11Var2.c.g;
        a11 a11Var3 = this.a;
        a11Var3.a();
        String str6 = a11Var3.c.b;
        n00 n00Var = d11Var.c;
        if (!n00Var.a()) {
            throw new h11("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlA = d11.a("projects/" + str5 + "/installations");
        int i2 = 0;
        lo loVar = d11Var;
        while (i2 <= 1) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection httpURLConnectionC = loVar.c(urlA, str3);
            try {
                try {
                    httpURLConnectionC.setRequestMethod("POST");
                    httpURLConnectionC.setDoOutput(true);
                    if (string != null) {
                        httpURLConnectionC.addRequestProperty("x-goog-fis-android-iid-migration-auth", string);
                    }
                    d11.g(httpURLConnectionC, str4, str6);
                    responseCode = httpURLConnectionC.getResponseCode();
                    n00Var.b(responseCode);
                } finally {
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (IOException | AssertionError unused2) {
            }
            if (responseCode >= 200 && responseCode < 300) {
                lo loVarE = d11.e(httpURLConnectionC);
                httpURLConnectionC.disconnect();
                TrafficStats.clearThreadStatsTag();
                loVar = loVarE;
            } else {
                try {
                    d11.b(httpURLConnectionC, str6, str3, str5);
                } catch (IOException | AssertionError unused3) {
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
                if (responseCode == 429) {
                    throw new h11("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                }
                if (responseCode < 500 || responseCode >= 600) {
                    Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                    lo loVar2 = new lo(null, null, null, null, 2);
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    loVar = loVar2;
                } else {
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    i2++;
                    loVar = loVar;
                }
            }
            int iQ = nm4.q(loVar.e);
            if (iQ != 0) {
                if (iQ != 1) {
                    throw new h11("Firebase Installations Service is unavailable. Please try again later.");
                }
                to toVarA = uoVar.a();
                toVarA.g = "BAD CONFIG";
                toVarA.b = 5;
                return toVarA.a();
            }
            String str7 = loVar.b;
            String str8 = loVar.c;
            this.d.a.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            bp bpVar = loVar.d;
            String str9 = bpVar.a;
            long j = bpVar.b;
            to toVarA2 = uoVar.a();
            toVarA2.a = str7;
            toVarA2.b = 4;
            toVarA2.c = str9;
            toVarA2.d = str8;
            toVarA2.e = j;
            byte b = (byte) (toVarA2.h | 1);
            toVarA2.f = jCurrentTimeMillis;
            toVarA2.h = (byte) (b | 2);
            return toVarA2.a();
        }
        throw new h11("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void i(Exception exc) {
        synchronized (this.g) {
            try {
                Iterator it = this.l.iterator();
                while (it.hasNext()) {
                    if (((gr3) it.next()).a(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(uo uoVar) {
        synchronized (this.g) {
            try {
                Iterator it = this.l.iterator();
                while (it.hasNext()) {
                    if (((gr3) it.next()).b(uoVar)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
