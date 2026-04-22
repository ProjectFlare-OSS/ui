package defpackage;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ph5 extends ys5 implements t35 {
    public final xl e;
    public final xl f;
    public final xl g;
    public final xl h;
    public final xl i;
    public final xl j;
    public final vb0 k;
    public final v15 l;
    public final xl m;
    public final xl n;
    public final xl o;

    public ph5(ut5 ut5Var) {
        super(ut5Var);
        this.e = new xl(0);
        this.f = new xl(0);
        this.g = new xl(0);
        this.h = new xl(0);
        this.i = new xl(0);
        this.m = new xl(0);
        this.n = new xl(0);
        this.o = new xl(0);
        this.j = new xl(0);
        this.k = new vb0(this);
        this.l = new v15(this);
    }

    public static final sk5 A(int i) {
        int i2 = i - 1;
        if (i2 == 1) {
            return sk5.b;
        }
        if (i2 == 2) {
            return sk5.c;
        }
        if (i2 == 3) {
            return sk5.d;
        }
        if (i2 != 4) {
            return null;
        }
        return sk5.e;
    }

    public static final xl z(se5 se5Var) {
        xl xlVar = new xl(0);
        for (ff5 ff5Var : se5Var.s()) {
            xlVar.put(ff5Var.o(), ff5Var.p());
        }
        return xlVar;
    }

    public final se5 B(String str) {
        q();
        p();
        n95.g(str);
        v(str);
        return (se5) this.i.get(str);
    }

    public final String C(String str) {
        p();
        v(str);
        return (String) this.m.get(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0411, code lost:
    
        if (r6.u() == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0413, code lost:
    
        r3 = java.lang.Boolean.valueOf(r6.v());
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x041c, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x041d, code lost:
    
        r5.put("session_scoped", r3);
        r5.put("data", r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x042f, code lost:
    
        if (r8.e0().insertWithOnConflict("property_filters", null, r5, 5) != (-1)) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0431, code lost:
    
        r0 = r13.f;
        defpackage.ji5.l(r0);
        r0.g.c(defpackage.if5.x(r30), "Failed to insert property filter (got -1). appId");
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0442, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0444, code lost:
    
        r5 = r23;
        r3 = r26;
        r0 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x044c, code lost:
    
        r1 = r13.f;
        defpackage.ji5.l(r1);
        r1.g.d(defpackage.if5.x(r30), r0, "Error storing property filter. appId");
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x045c, code lost:
    
        r8.q();
        r8.p();
        defpackage.n95.g(r30);
        r0 = r8.e0();
        r0.delete("property_filters", "app_id=? and audience_id=?", new java.lang.String[]{r30, java.lang.String.valueOf(r7)});
        r0.delete("event_filters", "app_id=? and audience_id=?", new java.lang.String[]{r30, java.lang.String.valueOf(r7)});
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x047f, code lost:
    
        r1 = r24;
        r3 = r25;
        r0 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x061d, code lost:
    
        r24.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0620, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0260, code lost:
    
        r0 = r5.q().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x026c, code lost:
    
        if (r0.hasNext() == false) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0278, code lost:
    
        if (((defpackage.ad5) r0.next()).o() != false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x027a, code lost:
    
        r0 = r13.f;
        defpackage.ji5.l(r0);
        r0.j.d(defpackage.if5.x(r30), java.lang.Integer.valueOf(r7), "Property filter with no ID. Audience definition ignored. appId, audienceId");
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x028f, code lost:
    
        r0 = r5.t().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0297, code lost:
    
        r14 = r0.hasNext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x029b, code lost:
    
        r23 = r0;
        r0 = "filter_id";
        r24 = r1;
        r25 = r3;
        r3 = "app_id";
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x02ad, code lost:
    
        if (r14 == false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x02af, code lost:
    
        r14 = (defpackage.mc5) r23.next();
        r8.q();
        r8.p();
        defpackage.n95.g(r30);
        defpackage.n95.j(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x02c9, code lost:
    
        if (r14.q().isEmpty() == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x02cb, code lost:
    
        r0 = r13.f;
        defpackage.ji5.l(r0);
        r0 = r0.j;
        r3 = defpackage.if5.x(r30);
        r4 = java.lang.Integer.valueOf(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x02e0, code lost:
    
        if (r14.o() == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x02e2, code lost:
    
        r5 = java.lang.Integer.valueOf(r14.p());
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x02eb, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x02ee, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x02ef, code lost:
    
        r0.e("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", r3, r4, java.lang.String.valueOf(r5));
        r27 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x02fa, code lost:
    
        r26 = r5;
        r5 = r14.a();
        r27 = r6;
        r6 = new android.content.ContentValues();
        r6.put("app_id", r30);
        r6.put("audience_id", java.lang.Integer.valueOf(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0315, code lost:
    
        if (r14.o() == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0317, code lost:
    
        r1 = java.lang.Integer.valueOf(r14.p());
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0320, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0321, code lost:
    
        r6.put("filter_id", r1);
        r6.put("event_name", r14.q());
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0331, code lost:
    
        if (r14.y() == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0333, code lost:
    
        r0 = java.lang.Boolean.valueOf(r14.z());
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x033c, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x033d, code lost:
    
        r6.put("session_scoped", r0);
        r6.put("data", r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x034f, code lost:
    
        if (r8.e0().insertWithOnConflict("event_filters", null, r6, 5) != (-1)) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0351, code lost:
    
        r0 = r13.f;
        defpackage.ji5.l(r0);
        r0.g.c(defpackage.if5.x(r30), "Failed to insert event filter (got -1). appId");
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0361, code lost:
    
        r0 = r23;
        r1 = r24;
        r3 = r25;
        r5 = r26;
        r6 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x036d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x036e, code lost:
    
        r1 = r13.f;
        defpackage.ji5.l(r1);
        r1.g.d(defpackage.if5.x(r30), r0, "Error storing event filter. appId");
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0380, code lost:
    
        r27 = r6;
        r5 = r5.q().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0390, code lost:
    
        if (r5.hasNext() == false) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0392, code lost:
    
        r6 = (defpackage.ad5) r5.next();
        r8.q();
        r8.p();
        defpackage.n95.g(r30);
        defpackage.n95.j(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x03ac, code lost:
    
        if (r6.q().isEmpty() == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x03ae, code lost:
    
        r0 = r13.f;
        defpackage.ji5.l(r0);
        r0 = r0.j;
        r3 = defpackage.if5.x(r30);
        r4 = java.lang.Integer.valueOf(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x03c3, code lost:
    
        if (r6.o() == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x03c5, code lost:
    
        r5 = java.lang.Integer.valueOf(r6.p());
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x03ce, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x03cf, code lost:
    
        r0.e("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", r3, r4, java.lang.String.valueOf(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x03d8, code lost:
    
        r14 = r6.a();
        r23 = r5;
        r5 = new android.content.ContentValues();
        r5.put(r3, r30);
        r26 = r3;
        r5.put("audience_id", java.lang.Integer.valueOf(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x03f3, code lost:
    
        if (r6.o() == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x03f5, code lost:
    
        r3 = java.lang.Integer.valueOf(r6.p());
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x03fe, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x03ff, code lost:
    
        r5.put(r0, r3);
        r28 = r0;
        r5.put("property_name", r6.q());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D(java.lang.String r30, byte[] r31, java.lang.String r32, java.lang.String r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ph5.D(java.lang.String, byte[], java.lang.String, java.lang.String):void");
    }

    public final boolean E(String str, String str2) {
        Boolean bool;
        p();
        v(str);
        if ("1".equals(d(str, "measurement.upload.blacklist_internal")) && iu5.N(str2)) {
            return true;
        }
        if ("1".equals(d(str, "measurement.upload.blacklist_public")) && iu5.n0(str2)) {
            return true;
        }
        Map map = (Map) this.g.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean F(String str, String str2) {
        Boolean bool;
        p();
        v(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.h.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final int G(String str, String str2) {
        Integer num;
        p();
        v(str);
        Map map = (Map) this.j.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    public final boolean H(String str) {
        p();
        v(str);
        xl xlVar = this.f;
        if (xlVar.get(str) != null) {
            return ((Set) xlVar.get(str)).contains("os_version") || ((Set) xlVar.get(str)).contains("device_info");
        }
        return false;
    }

    public final boolean I(String str) {
        p();
        v(str);
        xl xlVar = this.f;
        return xlVar.get(str) != null && ((Set) xlVar.get(str)).contains("app_instance_id");
    }

    public final boolean J(String str, sk5 sk5Var) {
        p();
        v(str);
        he5 he5VarK = K(str);
        if (he5VarK == null) {
            return false;
        }
        for (hd5 hd5Var : he5VarK.o()) {
            if (sk5Var == A(hd5Var.o())) {
                return hd5Var.p() == 2;
            }
        }
        return false;
    }

    public final he5 K(String str) {
        p();
        v(str);
        se5 se5VarB = B(str);
        if (se5VarB == null || !se5VarB.A()) {
            return null;
        }
        return se5VarB.B();
    }

    @Override // defpackage.t35
    public final String d(String str, String str2) {
        p();
        v(str);
        Map map = (Map) this.e.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    @Override // defpackage.ys5
    public final void s() {
    }

    public final ok5 t(String str, sk5 sk5Var) {
        p();
        v(str);
        he5 he5VarK = K(str);
        if (he5VarK != null) {
            Iterator it = he5VarK.t().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                hd5 hd5Var = (hd5) it.next();
                if (A(hd5Var.o()) == sk5Var) {
                    int iP = hd5Var.p() - 1;
                    if (iP == 1) {
                        return ok5.e;
                    }
                    if (iP == 2) {
                        return ok5.d;
                    }
                }
            }
        }
        return ok5.b;
    }

    public final boolean u(String str) {
        p();
        v(str);
        he5 he5VarK = K(str);
        if (he5VarK == null) {
            return false;
        }
        for (hd5 hd5Var : he5VarK.o()) {
            if (hd5Var.o() == 3 && hd5Var.q() == 3) {
                return true;
            }
        }
        return false;
    }

    public final void v(String str) {
        q();
        p();
        n95.g(str);
        xl xlVar = this.i;
        if (xlVar.get(str) == null) {
            s45 s45Var = this.c.c;
            ut5.T(s45Var);
            x24 x24VarV0 = s45Var.v0(str);
            xl xlVar2 = this.o;
            xl xlVar3 = this.n;
            xl xlVar4 = this.m;
            xl xlVar5 = this.e;
            if (x24VarV0 != null) {
                qe5 qe5Var = (qe5) y(str, (byte[]) x24VarV0.b).h();
                w(str, qe5Var);
                xlVar5.put(str, z((se5) qe5Var.f()));
                xlVar.put(str, (se5) qe5Var.f());
                x(str, (se5) qe5Var.f());
                xlVar4.put(str, ((se5) qe5Var.b).z());
                xlVar3.put(str, (String) x24VarV0.c);
                xlVar2.put(str, (String) x24VarV0.d);
                return;
            }
            xlVar5.put(str, null);
            this.g.put(str, null);
            this.f.put(str, null);
            this.h.put(str, null);
            xlVar.put(str, null);
            xlVar4.put(str, null);
            xlVar3.put(str, null);
            xlVar2.put(str, null);
            this.j.put(str, null);
        }
    }

    public final void w(String str, qe5 qe5Var) {
        ji5 ji5Var = (ji5) this.b;
        HashSet hashSet = new HashSet();
        xl xlVar = new xl(0);
        xl xlVar2 = new xl(0);
        xl xlVar3 = new xl(0);
        Iterator it = Collections.unmodifiableList(((se5) qe5Var.b).y()).iterator();
        while (it.hasNext()) {
            hashSet.add(((je5) it.next()).o());
        }
        for (int i = 0; i < ((se5) qe5Var.b).t(); i++) {
            me5 me5Var = (me5) ((se5) qe5Var.b).u(i).h();
            if (me5Var.i().isEmpty()) {
                if5 if5Var = ji5Var.f;
                ji5.l(if5Var);
                if5Var.j.b("EventConfig contained null event name");
            } else {
                String strI = me5Var.i();
                String strH = vk5.H(me5Var.i(), sg0.h, sg0.j);
                if (!TextUtils.isEmpty(strH)) {
                    me5Var.c();
                    ((ne5) me5Var.b).v(strH);
                    qe5Var.c();
                    ((se5) qe5Var.b).G(i, (ne5) me5Var.f());
                }
                if (((ne5) me5Var.b).p() && ((ne5) me5Var.b).q()) {
                    xlVar.put(strI, Boolean.TRUE);
                }
                if (((ne5) me5Var.b).r() && ((ne5) me5Var.b).s()) {
                    xlVar2.put(me5Var.i(), Boolean.TRUE);
                }
                if (((ne5) me5Var.b).t()) {
                    if (((ne5) me5Var.b).u() < 2 || ((ne5) me5Var.b).u() > 65535) {
                        if5 if5Var2 = ji5Var.f;
                        ji5.l(if5Var2);
                        if5Var2.j.d(me5Var.i(), Integer.valueOf(((ne5) me5Var.b).u()), "Invalid sampling rate. Event name, sample rate");
                    } else {
                        xlVar3.put(me5Var.i(), Integer.valueOf(((ne5) me5Var.b).u()));
                    }
                }
            }
        }
        this.f.put(str, hashSet);
        this.g.put(str, xlVar);
        this.h.put(str, xlVar2);
        this.j.put(str, xlVar3);
    }

    public final void x(String str, se5 se5Var) {
        ji5 ji5Var = (ji5) this.b;
        int iX = se5Var.x();
        vb0 vb0Var = this.k;
        if (iX == 0) {
            vb0Var.m(str);
            return;
        }
        if5 if5Var = ji5Var.f;
        ji5.l(if5Var);
        if5Var.o.c(Integer.valueOf(se5Var.x()), "EES programs found");
        int i = 0;
        ak5 ak5Var = (ak5) se5Var.w().get(0);
        try {
            y65 y65Var = new y65();
            k24 k24Var = y65Var.a;
            ((p63) k24Var.e).a.put("internal.remoteConfig", new jh5(this, str, 2));
            ((p63) k24Var.e).a.put("internal.appMetadata", new jh5(this, str, i));
            ((p63) k24Var.e).a.put("internal.logger", new t92(2, this));
            y65Var.b(ak5Var);
            vb0Var.l(str, y65Var);
            ji5.l(if5Var);
            sb0 sb0Var = if5Var.o;
            sb0Var.d(str, Integer.valueOf(ak5Var.p().p()), "EES program loaded for appId, activities");
            for (sj5 sj5Var : ak5Var.p().o()) {
                ji5.l(if5Var);
                sb0Var.c(sj5Var.o(), "EES program activity");
            }
        } catch (k95 unused) {
            if5 if5Var2 = ji5Var.f;
            ji5.l(if5Var2);
            if5Var2.g.c(str, "Failed to load EES program. appId");
        }
    }

    public final se5 y(String str, byte[] bArr) {
        ji5 ji5Var = (ji5) this.b;
        if (bArr == null) {
            return se5.F();
        }
        try {
            se5 se5Var = (se5) ((qe5) xf5.c0(se5.E(), bArr)).f();
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.o.d(se5Var.o() ? Long.valueOf(se5Var.p()) : null, se5Var.q() ? se5Var.r() : null, "Parsed config. version, gmp_app_id");
            return se5Var;
        } catch (dq5 e) {
            if5 if5Var2 = ji5Var.f;
            ji5.l(if5Var2);
            if5Var2.j.d(if5.x(str), e, "Unable to merge remote config. appId");
            return se5.F();
        } catch (RuntimeException e2) {
            if5 if5Var3 = ji5Var.f;
            ji5.l(if5Var3);
            if5Var3.j.d(if5.x(str), e2, "Unable to merge remote config. appId");
            return se5.F();
        }
    }
}
