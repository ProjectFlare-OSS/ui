package defpackage;

import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class eo {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;
    public Object k;

    public eo(du1 du1Var) {
        this.a = 1;
        this.b = du1Var;
        tf2 tf2Var = new tf2();
        tf2Var.e = -1;
        this.c = tf2Var;
        rk1 rk1Var = new rk1(du1Var);
        this.d = rk1Var;
        this.e = rk1Var;
        dx3 dx3Var = rk1Var.Q;
        this.f = dx3Var;
        this.g = dx3Var;
        this.j = new wc2(new x92[16]);
    }

    public static final void a(eo eoVar, w92 w92Var, yf2 yf2Var) {
        for (w92 w92Var2 = w92Var.f; w92Var2 != null; w92Var2 = w92Var2.f) {
            if (w92Var2 == ((tf2) eoVar.c)) {
                du1 du1VarQ = ((du1) eoVar.b).q();
                yf2Var.q = du1VarQ != null ? (rk1) du1VarQ.F.d : null;
                eoVar.e = yf2Var;
                return;
            } else {
                if ((w92Var2.d & 2) != 0) {
                    return;
                }
                w92Var2.Y(yf2Var);
            }
        }
    }

    public static w92 d(v92 v92Var, w92 w92Var) {
        w92 w92VarD;
        if (v92Var instanceof aa2) {
            w92VarD = ((aa2) v92Var).d();
            w92VarD.d = zf2.d(w92VarD);
        } else {
            fq fqVar = new fq();
            dc2 dc2Var = zf2.a;
            int i = v92Var instanceof yq0 ? 5 : 1;
            if (v92Var instanceof gl) {
                i |= 8;
            }
            if (v92Var instanceof tc) {
                i |= 524288;
            }
            fqVar.d = i;
            fqVar.p = v92Var;
            new HashSet();
            w92VarD = fqVar;
        }
        if (w92VarD.o) {
            mk1.b("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        w92VarD.j = true;
        w92 w92Var2 = w92Var.g;
        if (w92Var2 != null) {
            w92Var2.f = w92VarD;
            w92VarD.g = w92Var2;
        }
        w92Var.g = w92VarD;
        w92VarD.f = w92Var;
        return w92VarD;
    }

    public static w92 e(w92 w92Var) {
        boolean z = w92Var.o;
        if (z) {
            dc2 dc2Var = zf2.a;
            if (!z) {
                mk1.b("autoInvalidateRemovedNode called on unattached node");
            }
            zf2.a(w92Var, -1, 2);
            w92Var.X();
            w92Var.R();
        }
        w92 w92Var2 = w92Var.g;
        w92 w92Var3 = w92Var.f;
        if (w92Var2 != null) {
            w92Var2.f = w92Var3;
            w92Var.g = null;
        }
        if (w92Var3 != null) {
            w92Var3.g = w92Var2;
            w92Var.f = null;
        }
        w92Var3.getClass();
        return w92Var3;
    }

    public static void i(v92 v92Var, v92 v92Var2, w92 w92Var) {
        if ((v92Var instanceof aa2) && (v92Var2 instanceof aa2)) {
            w92Var.getClass();
            ((aa2) v92Var2).e(w92Var);
            if (w92Var.o) {
                zf2.c(w92Var);
                return;
            } else {
                w92Var.k = true;
                return;
            }
        }
        if (!(w92Var instanceof fq)) {
            mk1.b("Unknown Modifier.Node type");
            return;
        }
        fq fqVar = (fq) w92Var;
        boolean z = fqVar.o;
        if (z) {
            if (!z) {
                mk1.b("unInitializeModifier called on unattached node");
            }
            if ((fqVar.d & 8) != 0) {
                jg0.y(fqVar).z();
            }
        }
        fqVar.p = v92Var2;
        dc2 dc2Var = zf2.a;
        int i = v92Var2 instanceof yq0 ? 5 : 1;
        if (v92Var2 instanceof gl) {
            i |= 8;
        }
        if (v92Var2 instanceof tc) {
            i |= 524288;
        }
        fqVar.d = i;
        if (fqVar.o) {
            fqVar.Z(false);
        }
        if (w92Var.o) {
            zf2.c(w92Var);
        } else {
            w92Var.k = true;
        }
    }

    public void b(String str, String str2) {
        HashMap map = (HashMap) this.i;
        if (map != null) {
            map.put(str, str2);
        } else {
            xw.p("Property \"autoMetadata\" has not been set");
        }
    }

    public fo c() {
        String strConcat = ((String) this.b) == null ? " transportName" : "";
        if (((hw0) this.f) == null) {
            strConcat = strConcat.concat(" encodedPayload");
        }
        if (((Long) this.g) == null) {
            strConcat = strConcat.concat(" eventMillis");
        }
        if (((Long) this.h) == null) {
            strConcat = strConcat.concat(" uptimeMillis");
        }
        if (((HashMap) this.i) == null) {
            strConcat = strConcat.concat(" autoMetadata");
        }
        if (strConcat.isEmpty()) {
            return new fo((String) this.b, (Integer) this.d, (hw0) this.f, ((Long) this.g).longValue(), ((Long) this.h).longValue(), (HashMap) this.i, (Integer) this.e, (String) this.c, (byte[]) this.j, (byte[]) this.k);
        }
        xw.p("Missing required properties:".concat(strConcat));
        return null;
    }

    public boolean f(int i) {
        return (((w92) this.g).e & i) != 0;
    }

    public void g() {
        for (w92 w92Var = (w92) this.g; w92Var != null; w92Var = w92Var.g) {
            w92Var.W();
            if (w92Var.j) {
                dc2 dc2Var = zf2.a;
                if (!w92Var.o) {
                    mk1.b("autoInvalidateInsertedNode called on unattached node");
                }
                zf2.a(w92Var, -1, 1);
            }
            if (w92Var.k) {
                zf2.c(w92Var);
            }
            w92Var.j = false;
            w92Var.k = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x0264, code lost:
    
        r13 = r28 + 2;
        r11 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x026a, code lost:
    
        r3 = r3 + 1;
        r12 = r20;
        r11 = r21;
        r13 = r26;
        r14 = r29;
        r35 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x014a, code lost:
    
        r26 = r13;
        r29 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0150, code lost:
    
        if ((r19 & 1) != 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0152, code lost:
    
        r11 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0154, code lost:
    
        r11 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0156, code lost:
    
        r13 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0157, code lost:
    
        if (r13 > r3) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0159, code lost:
    
        if (r13 == r12) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x015b, code lost:
    
        if (r13 == r3) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x015d, code lost:
    
        r24 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x016b, code lost:
    
        if (r20[(r13 + 1) + r17] >= r20[(r13 - 1) + r17]) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x016e, code lost:
    
        r24 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0170, code lost:
    
        r11 = r20[(r13 - 1) + r17];
        r14 = r11 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0179, code lost:
    
        r24 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x017b, code lost:
    
        r11 = r20[(r13 + 1) + r17];
        r14 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0182, code lost:
    
        r22 = r10 - ((r6 - r14) - r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0188, code lost:
    
        if (r3 == 0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x018a, code lost:
    
        r25 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x018d, code lost:
    
        r25 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x018f, code lost:
    
        if (r14 != r11) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0191, code lost:
    
        r27 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0194, code lost:
    
        r27 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0196, code lost:
    
        r25 = r22 + (r25 & r27);
        r22 = r11;
        r11 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01a0, code lost:
    
        if (r14 <= r7) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01a2, code lost:
    
        if (r11 <= r15) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a4, code lost:
    
        r27 = r11;
        r28 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01b0, code lost:
    
        if (r0.a(r14 - 1, r27 - 1) == false) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01b2, code lost:
    
        r14 = r14 - 1;
        r11 = r27 - 1;
        r13 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01b9, code lost:
    
        r27 = r11;
        r28 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01bd, code lost:
    
        r20[r17 + r28] = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01c1, code lost:
    
        if (r24 == 0) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01c3, code lost:
    
        r11 = r19 - r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01c5, code lost:
    
        if (r11 < r12) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01c7, code lost:
    
        if (r11 > r3) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01cd, code lost:
    
        if (r16[r17 + r11] < r14) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01cf, code lost:
    
        r26[r33] = r14;
        r11 = 1;
        r26[1] = r27;
        r26[r32] = r22;
        r26[3] = r25;
        r26[4] = 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void h(int r32, defpackage.wc2 r33, defpackage.wc2 r34, defpackage.w92 r35, boolean r36) {
        /*
            Method dump skipped, instruction units count: 929
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eo.h(int, wc2, wc2, w92, boolean):void");
    }

    public String toString() {
        switch (this.a) {
            case 1:
                StringBuilder sb = new StringBuilder("[");
                w92 w92Var = (w92) this.g;
                dx3 dx3Var = (dx3) this.f;
                if (w92Var == dx3Var) {
                    sb.append("]");
                } else {
                    while (true) {
                        if (w92Var != null && w92Var != dx3Var) {
                            sb.append(String.valueOf(w92Var));
                            if (w92Var.g == dx3Var) {
                                sb.append("]");
                            } else {
                                sb.append(",");
                                w92Var = w92Var.g;
                            }
                        }
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ eo(int i) {
        this.a = i;
    }
}
