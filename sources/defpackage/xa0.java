package defpackage;

import android.app.Application;
import android.net.Uri;
import android.os.Handler;
import android.text.format.DateUtils;
import android.util.Log;
import android.view.View;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import java.net.HttpURLConnection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xa0 implements o41, j95, zx5 {
    public static final int[] i = {2, 4, 8, 16, 32, 64, UserMetadata.MAX_ROLLOUT_ASSIGNMENTS, 256};
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public Object f;
    public final Object g;
    public Object h;

    public xa0(ed edVar, ed edVar2) {
        this.a = edVar;
        this.b = edVar2;
        this.c = new v41(2, null, 14);
        this.d = new m41(this, edVar2);
        this.e = new p41(this);
        this.g = new ec2(1);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        if (r5.equals("non_personalized") != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
    
        if (r5.equals("CONSENT_SIGNAL_PERSONALIZED_ADS") != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
    
        if (r5.equals("CONSENT_SIGNAL_SUFFICIENT") != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        if (r5.equals("personalized") != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005a, code lost:
    
        if (r5.equals("CONSENT_SIGNAL_NON_PERSONALIZED_ADS") != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005c, code lost:
    
        r5 = 3;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cd  */
    @Override // defpackage.j95
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(org.json.JSONObject r6, java.lang.String r7) {
        /*
            Method dump skipped, instruction units count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa0.a(org.json.JSONObject, java.lang.String):boolean");
    }

    public boolean b(boolean z) {
        eo eoVar;
        if (l() != null) {
            v41 v41VarL = l();
            o(null);
            if (v41VarL != null) {
                t41 t41Var = t41.a;
                t41 t41Var2 = t41.c;
                v41VarL.a0(t41Var, t41Var2);
                if (!v41VarL.b.o) {
                    mk1.b("visitAncestors called on an unattached node");
                }
                w92 w92Var = v41VarL.b.f;
                du1 du1VarX = jg0.x(v41VarL);
                while (du1VarX != null) {
                    if ((((w92) du1VarX.F.g).e & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                        while (w92Var != null) {
                            if ((w92Var.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                                w92 w92VarG = w92Var;
                                wc2 wc2Var = null;
                                while (w92VarG != null) {
                                    if (w92VarG instanceof v41) {
                                        ((v41) w92VarG).a0(t41.b, t41Var2);
                                    } else if ((w92VarG.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0 && (w92VarG instanceof hn0)) {
                                        int i2 = 0;
                                        for (w92 w92Var2 = null; w92Var2 != null; w92Var2 = w92Var2.g) {
                                            if ((w92Var2.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    w92VarG = w92Var2;
                                                } else {
                                                    if (wc2Var == null) {
                                                        wc2Var = new wc2(new w92[16]);
                                                    }
                                                    if (w92VarG != null) {
                                                        wc2Var.b(w92VarG);
                                                        w92VarG = null;
                                                    }
                                                    wc2Var.b(w92Var2);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    w92VarG = jg0.g(wc2Var);
                                }
                            }
                            w92Var = w92Var.f;
                        }
                    }
                    du1VarX = du1VarX.q();
                    w92Var = (du1VarX == null || (eoVar = du1VarX.F) == null) ? null : (dx3) eoVar.f;
                }
            }
        }
        return true;
    }

    public boolean c(int i2, boolean z, boolean z2) {
        int iOrdinal;
        boolean z3 = true;
        if (z || (iOrdinal = yi1.s((v41) this.c).ordinal()) == 0) {
            b(z);
        } else {
            if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
                ki4.a();
                return false;
            }
            z3 = false;
        }
        if (z3 && z2) {
            d();
        }
        return z3;
    }

    public void d() {
        ed edVar = (ed) this.a;
        if (edVar.isFocused() || edVar.hasFocus()) {
            edVar.clearFocus();
        } else if (edVar.hasFocus()) {
            View viewFindFocus = edVar.findFocus();
            if (viewFindFocus != null) {
                viewFindFocus.clearFocus();
            }
            edVar.clearFocus();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e3 A[Catch: all -> 0x02ca, TryCatch #0 {all -> 0x02ca, blocks: (B:3:0x0009, B:5:0x0012, B:8:0x001d, B:12:0x0027, B:15:0x0033, B:17:0x0039, B:18:0x003e, B:20:0x0046, B:22:0x004b, B:24:0x0051, B:28:0x0057, B:126:0x016b, B:128:0x0171, B:129:0x0174, B:131:0x017f, B:134:0x018d, B:138:0x0197, B:141:0x019d, B:142:0x01a2, B:162:0x01d8, B:143:0x01a6, B:145:0x01ac, B:149:0x01b4, B:151:0x01ba, B:155:0x01c2, B:157:0x01cb, B:158:0x01cf, B:159:0x01d2, B:163:0x01dd, B:164:0x01e0, B:166:0x01e6, B:168:0x01ea, B:171:0x01f3, B:173:0x01fb, B:177:0x020b, B:179:0x0210, B:181:0x0214, B:201:0x0249, B:182:0x0217, B:184:0x021d, B:188:0x0225, B:190:0x022b, B:194:0x0233, B:196:0x023c, B:197:0x0240, B:198:0x0243, B:202:0x024e, B:206:0x025e, B:208:0x0263, B:210:0x0267, B:233:0x02a5, B:214:0x0273, B:216:0x0279, B:220:0x0281, B:222:0x0287, B:226:0x028f, B:228:0x0298, B:229:0x029c, B:230:0x029f, B:235:0x02ac, B:237:0x02b3, B:32:0x005f, B:34:0x0065, B:35:0x0068, B:37:0x0070, B:40:0x007e, B:44:0x0088, B:75:0x00d9, B:77:0x00dd, B:47:0x008d, B:49:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x015f, B:123:0x0163, B:93:0x0113, B:95:0x0119, B:99:0x0121, B:101:0x0127, B:105:0x012f, B:107:0x0138, B:108:0x013c, B:109:0x013f, B:112:0x0145, B:113:0x014a, B:114:0x014d, B:116:0x0153, B:118:0x0157), top: B:247:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean e(android.view.KeyEvent r13, defpackage.o81 r14) {
        /*
            Method dump skipped, instruction units count: 719
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa0.e(android.view.KeyEvent, o81):boolean");
    }

    @Override // defpackage.j95
    public Executor f() {
        Handler handler = (Handler) this.d;
        Objects.requireNonNull(handler);
        return new ye(handler, 4);
    }

    public wa0 h(String str, String str2, Date date, HashMap map) throws p11, l11, n11 {
        String str3;
        try {
            HttpURLConnection httpURLConnectionB = ((ConfigFetchHttpClient) this.f).b();
            ConfigFetchHttpClient configFetchHttpClient = (ConfigFetchHttpClient) this.f;
            HashMap mapM = m();
            String string = ((eb0) this.g).a.getString("last_fetch_etag", null);
            mb mbVar = (mb) ((az2) this.b).get();
            wa0 wa0VarFetch = configFetchHttpClient.fetch(httpURLConnectionB, str, str2, mapM, string, map, mbVar != null ? (Long) ((nb) mbVar).a.getUserProperties(null, null, true).get("_fot") : null, date, ((eb0) this.g).b());
            ta0 ta0Var = wa0VarFetch.b;
            if (ta0Var != null) {
                eb0 eb0Var = (eb0) this.g;
                long j = ta0Var.f;
                synchronized (eb0Var.b) {
                    eb0Var.a.edit().putLong("last_template_version", j).apply();
                }
            }
            String str4 = wa0VarFetch.c;
            if (str4 != null) {
                eb0 eb0Var2 = (eb0) this.g;
                synchronized (eb0Var2.b) {
                    eb0Var2.a.edit().putString("last_fetch_etag", str4).apply();
                }
            }
            ((eb0) this.g).d(0, eb0.f);
            return wa0VarFetch;
        } catch (p11 e) {
            int i2 = e.a;
            eb0 eb0Var3 = (eb0) this.g;
            if (i2 == 429 || i2 == 502 || i2 == 503 || i2 == 504) {
                int i3 = eb0Var3.a().a + 1;
                long millis = TimeUnit.MINUTES.toMillis(i[Math.min(i3, 8) - 1]);
                eb0Var3.d(i3, new Date(date.getTime() + (millis / 2) + ((long) ((Random) this.d).nextInt((int) millis))));
            }
            db0 db0VarA = eb0Var3.a();
            int i4 = e.a;
            if (db0VarA.a > 1 || i4 == 429) {
                db0VarA.b.getTime();
                throw new n11("Fetch was throttled.");
            }
            if (i4 == 401) {
                str3 = "The request did not have the required credentials. Please make sure your google-services.json is valid.";
            } else if (i4 == 403) {
                str3 = "The user is not authorized to access the project. Please make sure you are using the API key that corresponds to your Firebase project.";
            } else {
                if (i4 == 429) {
                    throw new l11("The throttled response from the server was not handled correctly by the FRC SDK.");
                }
                if (i4 != 500) {
                    switch (i4) {
                        case 502:
                        case 503:
                        case 504:
                            str3 = "The server is unavailable. Please try again later.";
                            break;
                        default:
                            str3 = "The server returned an unexpected error.";
                            break;
                    }
                } else {
                    str3 = "There was an internal server error.";
                }
            }
            throw new p11(e.a, "Fetch failed: ".concat(str3), e);
        }
    }

    public ey5 i(gx3 gx3Var, long j, final HashMap map) {
        final xa0 xa0Var;
        ey5 ey5VarE;
        Executor executor = (Executor) this.c;
        g11 g11Var = (g11) this.a;
        eb0 eb0Var = (eb0) this.g;
        final Date date = new Date(System.currentTimeMillis());
        if (gx3Var.i()) {
            Date date2 = new Date(eb0Var.a.getLong("last_fetch_time_in_millis", -1L));
            if (date2.equals(eb0.e) ? false : date.before(new Date(TimeUnit.SECONDS.toMillis(j) + date2.getTime()))) {
                return wx4.A(new wa0(2, null, null));
            }
        }
        Date date3 = eb0Var.a().b;
        Date date4 = date.before(date3) ? date3 : null;
        if (date4 != null) {
            String str = "Fetch is throttled. Please wait before calling fetch again: " + DateUtils.formatElapsedTime((date4.getTime() - date.getTime()) / 1000);
            date4.getTime();
            ey5VarE = wx4.z(new n11(str));
            xa0Var = this;
        } else {
            f11 f11Var = (f11) g11Var;
            final ey5 ey5VarC = f11Var.c();
            final ey5 ey5VarE2 = f11Var.e();
            xa0Var = this;
            ey5VarE = wx4.U(ey5VarC, ey5VarE2).e(executor, new fe0() { // from class: va0
                @Override // defpackage.fe0
                public final Object b(gx3 gx3Var2) {
                    xa0 xa0Var2 = this.a;
                    Date date5 = date;
                    HashMap map2 = map;
                    gx3 gx3Var3 = ey5VarC;
                    if (!gx3Var3.i()) {
                        return wx4.z(new l11("Firebase Installations failed to get installation ID for fetch.", gx3Var3.f()));
                    }
                    gx3 gx3Var4 = ey5VarE2;
                    if (!gx3Var4.i()) {
                        return wx4.z(new l11("Firebase Installations failed to get installation auth token for fetch.", gx3Var4.f()));
                    }
                    try {
                        wa0 wa0VarH = xa0Var2.h((String) gx3Var3.g(), ((mo) gx3Var4.g()).a, date5, map2);
                        return wa0VarH.a != 0 ? wx4.A(wa0VarH) : ((ra0) xa0Var2.e).d(wa0VarH.b).j((Executor) xa0Var2.c, new g7(4, wa0VarH));
                    } catch (m11 e) {
                        return wx4.z(e);
                    }
                }
            });
        }
        return ey5VarE.e(executor, new h7(6, xa0Var, date));
    }

    public ey5 j(int i2) {
        HashMap map = new HashMap((Map) this.h);
        map.put("X-Firebase-RC-Fetch-Type", "REALTIME/" + i2);
        return ((ra0) this.e).b().e((Executor) this.c, new h7(7, this, map));
    }

    /* JADX WARN: Code restructure failed: missing block: B:227:0x0110, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Boolean k(int r20, defpackage.f23 r21, defpackage.q81 r22) {
        /*
            Method dump skipped, instruction units count: 701
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa0.k(int, f23, q81):java.lang.Boolean");
    }

    public v41 l() {
        v41 v41Var = (v41) this.h;
        if (v41Var == null || !v41Var.o) {
            return null;
        }
        return v41Var;
    }

    public HashMap m() {
        HashMap map = new HashMap();
        mb mbVar = (mb) ((az2) this.b).get();
        if (mbVar != null) {
            for (Map.Entry<String, Object> entry : ((nb) mbVar).a.getUserProperties(null, null, false).entrySet()) {
                map.put(entry.getKey(), entry.getValue().toString());
            }
        }
        return map;
    }

    public boolean n(int i2) {
        if (!c(i2, false, false)) {
            return false;
        }
        Boolean boolK = k(i2, null, new ad(i2, 2));
        boolean zBooleanValue = boolK != null ? boolK.booleanValue() : false;
        if (!zBooleanValue) {
            d();
        }
        return zBooleanValue;
    }

    public void o(v41 v41Var) {
        v41 v41Var2 = (v41) this.h;
        this.h = v41Var;
        ec2 ec2Var = (ec2) this.g;
        Object[] objArr = ec2Var.a;
        int i2 = ec2Var.b;
        for (int i3 = 0; i3 < i2; i3++) {
            ((n41) objArr[i3]).a(v41Var2, v41Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009f, code lost:
    
        r33 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00a9, code lost:
    
        if (((r8 & ((~r8) << 6)) & (-9187201950435737472L)) == r33) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00ab, code lost:
    
        r0 = r4.b(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00b1, code lost:
    
        if (r4.e != 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00c2, code lost:
    
        if (((r4.a[r0 >> 3] >> ((r0 & 7) << 3)) & 255) != 254) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00c4, code lost:
    
        r37 = 1;
        r39 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00ca, code lost:
    
        r0 = r4.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00cc, code lost:
    
        if (r0 <= 8) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00e3, code lost:
    
        if (java.lang.Long.compare((((long) r4.d) * 32) ^ Long.MIN_VALUE, (((long) r0) * 25) ^ Long.MIN_VALUE) > 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00e5, code lost:
    
        r0 = r4.a;
        r6 = r4.c;
        r12 = r4.b;
        r13 = (r6 + 7) >> 3;
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00f1, code lost:
    
        if (r14 >= r13) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00f3, code lost:
    
        r8 = r0[r14] & (-9187201950435737472L);
        r0[r14] = ((~r8) + (r8 >>> 7)) & (-72340172838076674L);
        r14 = r14 + 1;
        r5 = r5;
        r6 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x010e, code lost:
    
        r15 = r5;
        r18 = r6;
        r39 = 128;
        r5 = defpackage.bm.h0(r0);
        r6 = r5 - 1;
        r13 = 72057594037927935L;
        r0[r6] = (r0[r6] & 72057594037927935L) | (-72057594037927936L);
        r0[r5] = r0[0];
        r5 = r18;
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x012f, code lost:
    
        if (r6 == r5) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0131, code lost:
    
        r8 = r6 >> 3;
        r9 = (r6 & 7) << 3;
        r22 = (r0[r8] >> r9) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x013f, code lost:
    
        if (r22 != 128) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0141, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0146, code lost:
    
        if (r22 == 254) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0149, code lost:
    
        r18 = java.lang.Long.hashCode(r12[r6]) * r28;
        r18 = r18 ^ (r18 << 16);
        r22 = r13;
        r13 = r18 >>> 7;
        r14 = r4.b(r13);
        r13 = r13 & r5;
        r29 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x016b, code lost:
    
        if ((((r14 - r13) & r5) / 8) != (((r6 - r13) & r5) / 8)) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x016d, code lost:
    
        r15 = r7;
        r0[r8] = (r0[r8] & (~(255 << r9))) | (((long) (r18 & 127)) << r9);
        r0[r0.length - r15] = (r0[0] & r22) | Long.MIN_VALUE;
        r6 = r6 + 1;
        r7 = r15;
        r13 = r22;
        r15 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0190, code lost:
    
        r15 = r7;
        r7 = r14 >> 3;
        r25 = r0[r7];
        r8 = (r14 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x01a1, code lost:
    
        if (((r25 >> r8) & 255) != 128) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x01a3, code lost:
    
        r35 = r5;
        r36 = r6;
        r0[r7] = (r25 & (~(255 << r8))) | (((long) (r18 & 127)) << r8);
        r0[r8] = (r0[r8] & (~(255 << r9))) | (128 << r9);
        r12[r14] = r12[r36];
        r12[r36] = r33;
        r6 = r36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x01cb, code lost:
    
        r35 = r5;
        r36 = r6;
        r0[r7] = (r25 & (~(255 << r8))) | (((long) (r18 & 127)) << r8);
        r5 = r12[r14];
        r12[r14] = r12[r36];
        r12[r36] = r5;
        r6 = r36 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x01e8, code lost:
    
        r0[r0.length - r15] = (r0[0] & r22) | Long.MIN_VALUE;
        r6 = r6 + r15;
        r7 = r15;
        r13 = r22;
        r15 = r29;
        r5 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01fc, code lost:
    
        r15 = r7;
        r4.e = defpackage.fd3.a(r4.c) - r4.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0208, code lost:
    
        r37 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x020c, code lost:
    
        r15 = 1;
        r39 = 128;
        r0 = defpackage.fd3.b(r4.c);
        r5 = r4.a;
        r6 = r4.b;
        r7 = r4.c;
        r4.c(r0);
        r0 = r4.a;
        r8 = r4.b;
        r9 = r4.c;
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0226, code lost:
    
        if (r12 >= r7) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0236, code lost:
    
        if (((r5[r12 >> 3] >> ((r12 & 7) << 3)) & 255) >= 128) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0238, code lost:
    
        r13 = r6[r12];
        r16 = java.lang.Long.hashCode(r13) * r28;
        r16 = r16 ^ (r16 << 16);
        r37 = r15;
        r15 = r4.b(r16 >>> 7);
        r17 = r0;
        r0 = r16 & 127;
        r16 = r5;
        r18 = r6;
        r5 = r0;
        r0 = r15 >> 3;
        r19 = (r15 & 7) << 3;
        r5 = (r17[r0] & (~(255 << r19))) | (r5 << r19);
        r17[r0] = r5;
        r17[(((r15 - 7) & r9) + (r9 & 7)) >> 3] = r5;
        r8[r15] = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0278, code lost:
    
        r17 = r0;
        r16 = r5;
        r18 = r6;
        r37 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0280, code lost:
    
        r12 = r12 + 1;
        r5 = r16;
        r0 = r17;
        r6 = r18;
        r15 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x028b, code lost:
    
        r0 = r4.b(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x028f, code lost:
    
        r14 = r0;
        r4.d++;
        r0 = r4.e;
        r3 = r4.a;
        r5 = r14 >> 3;
        r6 = r3[r5];
        r8 = (r14 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x02a8, code lost:
    
        if (((r6 >> r8) & 255) != r39) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x02aa, code lost:
    
        r21 = r37 == true ? 1 : 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x02ac, code lost:
    
        r4.e = r0 - r21;
        r0 = r4.c;
        r6 = (r6 & (~(255 << r8))) | (r10 << r8);
        r3[r5] = r6;
        r3[(((r14 - 7) & r0) + (r0 & 7)) >> 3] = r6;
        r37 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0356, code lost:
    
        if (((r6 & ((~r6) << 6)) & (-9187201950435737472L)) == 0) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0358, code lost:
    
        r10 = -1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean p(android.view.KeyEvent r40) {
        /*
            Method dump skipped, instruction units count: 910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xa0.p(android.view.KeyEvent):boolean");
    }

    @Override // defpackage.ay5
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public l35 g() {
        Application application = (Application) ((ml1) this.a).a;
        Handler handler = w85.a;
        rd.K(handler);
        t85 t85Var = w85.b;
        rd.K(t85Var);
        return new l35(application, handler, t85Var, (j45) ((yx5) this.c).g(), (a65) ((yx5) this.d).g(), ((dp5) this.e).a(), ((k24) this.f).d(), (va5) ((yx5) this.g).g(), (h85) ((yx5) this.h).g());
    }

    public void r(String str) {
        Log.d("UserMessagingPlatform", "Receive consent action: ".concat(String.valueOf(str)));
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("action");
        String queryParameter2 = uri.getQueryParameter("args");
        j95[] j95VarArr = {this, (k24) this.f};
        va5 va5Var = (va5) this.e;
        va5Var.getClass();
        va5Var.a.execute(new rc0(queryParameter, queryParameter2, j95VarArr, 12));
    }

    public /* synthetic */ xa0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
        this.f = obj6;
        this.g = obj7;
        this.h = obj8;
    }

    public xa0(Application application, o65 o65Var, Handler handler, Executor executor, va5 va5Var, k24 k24Var, o55 o55Var, j45 j45Var) {
        this.a = application;
        this.b = o65Var;
        this.d = handler;
        this.c = executor;
        this.e = va5Var;
        this.f = k24Var;
        this.g = o55Var;
        this.h = j45Var;
    }
}
