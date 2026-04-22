package defpackage;

import android.util.Log;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n34 {
    public static final String[] k = {"INSERT", "UPDATE", "DELETE"};
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public Object j;

    public n34(s83 s83Var, HashMap map, HashMap map2, String[] strArr, boolean z, jn1 jn1Var) {
        String lowerCase;
        this.b = s83Var;
        this.c = map;
        this.a = z;
        this.d = jn1Var;
        this.i = new AtomicBoolean(false);
        this.j = new r5(19);
        this.e = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            Locale locale = Locale.ROOT;
            String lowerCase2 = str.toLowerCase(locale);
            lowerCase2.getClass();
            ((LinkedHashMap) this.e).put(lowerCase2, Integer.valueOf(i));
            String str2 = (String) ((HashMap) this.c).get(strArr[i]);
            if (str2 != null) {
                lowerCase = str2.toLowerCase(locale);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i] = lowerCase2;
        }
        this.f = strArr2;
        for (Map.Entry entry : ((HashMap) this.c).entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = str3.toLowerCase(locale2);
            lowerCase3.getClass();
            if (((LinkedHashMap) this.e).containsKey(lowerCase3)) {
                String lowerCase4 = ((String) entry.getKey()).toLowerCase(locale2);
                lowerCase4.getClass();
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.e;
                linkedHashMap.put(lowerCase4, y32.J(lowerCase3, linkedHashMap));
            }
        }
        this.g = new bh2(((String[]) this.f).length);
        this.h = new hl0(((String[]) this.f).length);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(defpackage.n34 r4, defpackage.au2 r5, defpackage.ge0 r6) throws java.lang.Throwable {
        /*
            boolean r0 = r6 instanceof defpackage.g34
            if (r0 == 0) goto L13
            r0 = r6
            g34 r0 = (defpackage.g34) r0
            int r1 = r0.w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w = r1
            goto L18
        L13:
            g34 r0 = new g34
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r4 = r0.u
            int r6 = r0.w
            r1 = 2
            r2 = 1
            lf0 r3 = defpackage.lf0.a
            if (r6 == 0) goto L3d
            if (r6 == r2) goto L35
            if (r6 != r1) goto L2e
            java.lang.Object r5 = r0.t
            java.util.Set r5 = (java.util.Set) r5
            defpackage.wx4.L(r4)
            return r5
        L2e:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            r4 = 0
            return r4
        L35:
            java.lang.Object r5 = r0.t
            au2 r5 = (defpackage.au2) r5
            defpackage.wx4.L(r4)
            goto L54
        L3d:
            defpackage.wx4.L(r4)
            uc3 r4 = new uc3
            r6 = 27
            r4.<init>(r6)
            r0.t = r5
            r0.w = r2
            java.lang.String r6 = "SELECT * FROM room_table_modification_log WHERE invalidated = 1"
            java.lang.Object r4 = r5.c(r6, r4, r0)
            if (r4 != r3) goto L54
            goto L6b
        L54:
            java.util.Set r4 = (java.util.Set) r4
            r6 = r4
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L6c
            r0.t = r4
            r0.w = r1
            java.lang.String r6 = "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1"
            java.lang.Object r5 = defpackage.ll0.s(r5, r6, r0)
            if (r5 != r3) goto L6c
        L6b:
            return r3
        L6c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n34.a(n34, au2, ge0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(defpackage.n34 r11, defpackage.ge0 r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n34.b(n34, ge0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0078, code lost:
    
        if (defpackage.ll0.s(r1, r3, r4) == r8) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00da, code lost:
    
        if (defpackage.ll0.s(r11, r3, r4) == r8) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00dc, code lost:
    
        return r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00da -> B:28:0x00dd). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(defpackage.n34 r17, defpackage.s14 r18, int r19, defpackage.ge0 r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n34.c(n34, s14, int, ge0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0083 -> B:19:0x0086). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(defpackage.n34 r7, defpackage.s14 r8, int r9, defpackage.ge0 r10) throws java.lang.Throwable {
        /*
            r7.getClass()
            boolean r0 = r10 instanceof defpackage.k34
            if (r0 == 0) goto L16
            r0 = r10
            k34 r0 = (defpackage.k34) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.A = r1
            goto L1b
        L16:
            k34 r0 = new k34
            r0.<init>(r7, r10)
        L1b:
            java.lang.Object r10 = r0.y
            int r1 = r0.A
            r2 = 1
            if (r1 == 0) goto L3b
            if (r1 != r2) goto L34
            int r7 = r0.x
            int r8 = r0.w
            java.lang.String[] r9 = r0.v
            java.lang.String r1 = r0.u
            au2 r3 = r0.t
            defpackage.wx4.L(r10)
            r10 = r9
            r9 = r3
            goto L86
        L34:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            r7 = 0
            return r7
        L3b:
            defpackage.wx4.L(r10)
            java.lang.Object r7 = r7.f
            java.lang.String[] r7 = (java.lang.String[]) r7
            r7 = r7[r9]
            java.lang.String[] r9 = defpackage.n34.k
            r10 = 0
            r1 = 3
            r6 = r1
            r1 = r7
            r7 = r6
            r6 = r9
            r9 = r8
            r8 = r10
            r10 = r6
        L4f:
            if (r8 >= r7) goto L88
            r3 = r10[r8]
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "room_table_modification_trigger_"
            r4.<init>(r5)
            r4.append(r1)
            r5 = 95
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.String r4 = "DROP TRIGGER IF EXISTS `"
            r5 = 96
            java.lang.String r3 = defpackage.s82.o(r5, r4, r3)
            r0.t = r9
            r0.u = r1
            r0.v = r10
            r0.w = r8
            r0.x = r7
            r0.A = r2
            java.lang.Object r3 = defpackage.ll0.s(r9, r3, r0)
            lf0 r4 = defpackage.lf0.a
            if (r3 != r4) goto L86
            return r4
        L86:
            int r8 = r8 + r2
            goto L4f
        L88:
            y44 r7 = defpackage.y44.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n34.d(n34, s14, int, ge0):java.lang.Object");
    }

    public void e(int i, long j) {
        if (i == 0) {
            new p11("Unable to fetch the latest version of the template.");
            h();
        } else {
            ((ScheduledExecutorService) this.g).schedule(new na0(this, i, j), ((Random) this.h).nextInt(4), TimeUnit.SECONDS);
        }
    }

    public void f(InputStream inputStream) throws IOException {
        JSONObject jSONObject;
        boolean zIsEmpty;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "utf-8"));
        String strConcat = "";
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            strConcat = strConcat.concat(line);
            if (line.contains("}")) {
                int iIndexOf = strConcat.indexOf(123);
                int iLastIndexOf = strConcat.lastIndexOf(125);
                strConcat = (iIndexOf < 0 || iLastIndexOf < 0 || iIndexOf >= iLastIndexOf) ? "" : strConcat.substring(iIndexOf, iLastIndexOf + 1);
                if (!strConcat.isEmpty()) {
                    try {
                        jSONObject = new JSONObject(strConcat);
                    } catch (JSONException e) {
                        new l11("Unable to parse config update message.", e.getCause());
                        h();
                        Log.e("FirebaseRemoteConfig", "Unable to parse latest config update message.", e);
                    }
                    if (jSONObject.has("featureDisabled") && jSONObject.getBoolean("featureDisabled")) {
                        bb0 bb0Var = (bb0) this.f;
                        new p11("The server is temporarily unavailable. Try again in a few minutes.");
                        bb0Var.a();
                        break;
                    }
                    synchronized (this) {
                        zIsEmpty = ((LinkedHashSet) this.b).isEmpty();
                    }
                    if (zIsEmpty) {
                        break;
                    }
                    if (jSONObject.has("latestTemplateVersionNumber")) {
                        long j = ((eb0) ((xa0) this.d).g).a.getLong("last_template_version", 0L);
                        long j2 = jSONObject.getLong("latestTemplateVersionNumber");
                        if (j2 > j) {
                            e(3, j2);
                        }
                    }
                    if (jSONObject.has("retryIntervalSeconds")) {
                        k(jSONObject.getInt("retryIntervalSeconds"));
                    }
                    strConcat = "";
                } else {
                    continue;
                }
            }
        }
        bufferedReader.close();
    }

    public void g() {
        HttpURLConnection httpURLConnection = (HttpURLConnection) this.c;
        if (httpURLConnection == null) {
            return;
        }
        InputStream inputStream = null;
        try {
            try {
                try {
                    inputStream = httpURLConnection.getInputStream();
                    f(inputStream);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (IOException e) {
                    Log.d("FirebaseRemoteConfig", "Exception thrown when closing connection stream. Retrying connection...", e);
                }
            } catch (IOException e2) {
                if (!this.a) {
                    Log.d("FirebaseRemoteConfig", "Real-time connection was closed due to an exception.", e2);
                }
                if (inputStream != null) {
                    inputStream.close();
                }
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    Log.d("FirebaseRemoteConfig", "Exception thrown when closing connection stream. Retrying connection...", e3);
                }
            }
            throw th;
        }
    }

    public synchronized void h() {
        Iterator it = ((LinkedHashSet) this.b).iterator();
        while (it.hasNext()) {
            ((bb0) it.next()).a();
        }
    }

    public void i(o81 o81Var, o81 o81Var2) {
        o81Var.getClass();
        o81Var2.getClass();
        int i = 1;
        if (((AtomicBoolean) this.i).compareAndSet(false, true)) {
            o81Var.invoke();
            ce0 ce0Var = ((s83) this.b).a;
            ee0 ee0Var = null;
            if (ce0Var != null) {
                mk5.T(ce0Var, new gf0(), new zy3(this, o81Var2, ee0Var, i), 2);
            } else {
                um1.w("coroutineScope");
                throw null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object j(defpackage.ge0 r8) throws java.lang.Throwable {
        /*
            r7 = this;
            java.lang.Object r0 = r7.b
            s83 r0 = (defpackage.s83) r0
            boolean r1 = r8 instanceof defpackage.l34
            if (r1 == 0) goto L17
            r1 = r8
            l34 r1 = (defpackage.l34) r1
            int r2 = r1.w
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.w = r2
            goto L1c
        L17:
            l34 r1 = new l34
            r1.<init>(r7, r8)
        L1c:
            java.lang.Object r8 = r1.u
            int r2 = r1.w
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2e
            ly2 r7 = r1.t
            defpackage.wx4.L(r8)     // Catch: java.lang.Throwable -> L2c
            goto L5d
        L2c:
            r8 = move-exception
            goto L6d
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r3
        L34:
            defpackage.wx4.L(r8)
            ly2 r8 = r0.f
            boolean r2 = r8.b()
            if (r2 == 0) goto L71
            c0 r2 = new c0     // Catch: java.lang.Throwable -> L6b
            r5 = 17
            r2.<init>(r7, r3, r5)     // Catch: java.lang.Throwable -> L6b
            r1.t = r8     // Catch: java.lang.Throwable -> L6b
            r1.w = r4     // Catch: java.lang.Throwable -> L6b
            co0 r7 = r0.d     // Catch: java.lang.Throwable -> L6b
            if (r7 == 0) goto L61
            java.lang.Object r7 = r7.f     // Catch: java.lang.Throwable -> L6b
            kb0 r7 = (defpackage.kb0) r7     // Catch: java.lang.Throwable -> L6b
            r0 = 0
            java.lang.Object r7 = r7.o(r0, r2, r1)     // Catch: java.lang.Throwable -> L6b
            lf0 r0 = defpackage.lf0.a
            if (r7 != r0) goto L5c
            return r0
        L5c:
            r7 = r8
        L5d:
            r7.C()
            goto L71
        L61:
            java.lang.String r7 = "connectionManager"
            defpackage.um1.w(r7)     // Catch: java.lang.Throwable -> L6b
            throw r3     // Catch: java.lang.Throwable -> L6b
        L67:
            r6 = r8
            r8 = r7
            r7 = r6
            goto L6d
        L6b:
            r7 = move-exception
            goto L67
        L6d:
            r7.C()
            throw r8
        L71:
            y44 r7 = defpackage.y44.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n34.j(ge0):java.lang.Object");
    }

    public synchronized void k(int i) {
        ((ke1) this.i).getClass();
        Date date = new Date(new Date(System.currentTimeMillis()).getTime() + (((long) i) * 1000));
        eb0 eb0Var = (eb0) this.j;
        synchronized (eb0Var.d) {
            eb0Var.a.edit().putLong("realtime_backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    public n34(HttpURLConnection httpURLConnection, xa0 xa0Var, ra0 ra0Var, LinkedHashSet linkedHashSet, bb0 bb0Var, ScheduledExecutorService scheduledExecutorService, eb0 eb0Var) {
        this.c = httpURLConnection;
        this.d = xa0Var;
        this.e = ra0Var;
        this.b = linkedHashSet;
        this.f = bb0Var;
        this.g = scheduledExecutorService;
        this.h = new Random();
        this.a = false;
        this.j = eb0Var;
        this.i = ke1.g;
    }
}
