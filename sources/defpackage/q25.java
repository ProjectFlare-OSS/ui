package defpackage;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q25 {
    public final String a;
    public final int b;
    public Boolean c;
    public Boolean d;
    public Long e;
    public Long f;
    public final /* synthetic */ int g;
    public final /* synthetic */ x25 h;
    public final mp5 i;

    public q25(x25 x25Var, String str, int i, mp5 mp5Var, int i2) {
        this.g = i2;
        this.h = x25Var;
        this.a = str;
        this.b = i;
        this.i = mp5Var;
    }

    public static Boolean c(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Boolean d(String str, ed5 ed5Var, if5 if5Var) {
        List listT;
        n95.j(ed5Var);
        if (str != null && ed5Var.o() && ed5Var.w() != 1 && (ed5Var.w() != 7 ? ed5Var.p() : ed5Var.u() != 0)) {
            int iW = ed5Var.w();
            boolean zS = ed5Var.s();
            String strQ = (zS || iW == 2 || iW == 7) ? ed5Var.q() : ed5Var.q().toUpperCase(Locale.ENGLISH);
            if (ed5Var.u() == 0) {
                listT = null;
            } else {
                listT = ed5Var.t();
                if (!zS) {
                    ArrayList arrayList = new ArrayList(listT.size());
                    Iterator it = listT.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                    }
                    listT = Collections.unmodifiableList(arrayList);
                }
            }
            String str2 = iW == 2 ? strQ : null;
            if (iW != 7 ? strQ != null : listT != null && !listT.isEmpty()) {
                if (!zS && iW != 2) {
                    str = str.toUpperCase(Locale.ENGLISH);
                }
                switch (iW - 1) {
                    case 1:
                        if (str2 != null) {
                            try {
                                return Boolean.valueOf(Pattern.compile(str2, true != zS ? 66 : 0).matcher(str).matches());
                            } catch (PatternSyntaxException unused) {
                                if (if5Var != null) {
                                    if5Var.j.c(str2, "Invalid regular expression in REGEXP audience filter. expression");
                                }
                            }
                        }
                        break;
                    case 2:
                        return Boolean.valueOf(str.startsWith(strQ));
                    case 3:
                        return Boolean.valueOf(str.endsWith(strQ));
                    case 4:
                        return Boolean.valueOf(str.contains(strQ));
                    case 5:
                        return Boolean.valueOf(str.equals(strQ));
                    case 6:
                        if (listT != null) {
                            return Boolean.valueOf(listT.contains(str));
                        }
                        break;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Boolean e(java.math.BigDecimal r8, defpackage.vc5 r9, double r10) {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q25.e(java.math.BigDecimal, vc5, double):java.lang.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03c9 A[EDGE_INSN: B:234:0x03c9->B:161:0x03c9 BREAK  A[LOOP:3: B:89:0x0246->B:238:0x0246], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x017c  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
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
    public boolean a(java.lang.Long r22, java.lang.Long r23, defpackage.oh5 r24, long r25, defpackage.k55 r27, boolean r28) {
        /*
            Method dump skipped, instruction units count: 1085
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q25.a(java.lang.Long, java.lang.Long, oh5, long, k55, boolean):boolean");
    }

    public boolean b(Long l, Long l2, lj5 lj5Var, boolean z) {
        boolean z2;
        Boolean boolC;
        Boolean boolE;
        Boolean boolE2;
        Boolean boolE3;
        nu5.a();
        ji5 ji5Var = (ji5) this.h.b;
        u35 u35Var = ji5Var.d;
        we5 we5Var = ji5Var.j;
        if5 if5Var = ji5Var.f;
        boolean z3 = u35Var.z(this.a, nd5.D0);
        ad5 ad5Var = (ad5) this.i;
        boolean zS = ad5Var.s();
        boolean zT = ad5Var.t();
        boolean zV = ad5Var.v();
        boolean z4 = zS || zT || zV;
        if (z && !z4) {
            ji5.l(if5Var);
            if5Var.o.d(Integer.valueOf(this.b), ad5Var.o() ? Integer.valueOf(ad5Var.p()) : null, "Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID");
            return true;
        }
        pc5 pc5VarR = ad5Var.r();
        boolean zT2 = pc5VarR.t();
        if (!lj5Var.t()) {
            z2 = zV;
            if (!lj5Var.x()) {
                if (!lj5Var.r()) {
                    ji5.l(if5Var);
                    if5Var.j.c(we5Var.c(lj5Var.q()), "User property has no value, property");
                } else if (pc5VarR.o()) {
                    String strS = lj5Var.s();
                    ed5 ed5VarP = pc5VarR.p();
                    ji5.l(if5Var);
                    boolC = c(d(strS, ed5VarP, if5Var), zT2);
                } else if (!pc5VarR.q()) {
                    ji5.l(if5Var);
                    if5Var.j.c(we5Var.c(lj5Var.q()), "No string or number filter defined. property");
                } else if (xf5.V(lj5Var.s())) {
                    String strS2 = lj5Var.s();
                    vc5 vc5VarR = pc5VarR.r();
                    if (xf5.V(strS2)) {
                        try {
                            boolE = e(new BigDecimal(strS2), vc5VarR, 0.0d);
                        } catch (NumberFormatException unused) {
                            boolE = null;
                        }
                        boolC = c(boolE, zT2);
                    } else {
                        boolE = null;
                        boolC = c(boolE, zT2);
                    }
                } else {
                    ji5.l(if5Var);
                    if5Var.j.d(we5Var.c(lj5Var.q()), lj5Var.s(), "Invalid user property value for Numeric number filter. property, value");
                }
                boolC = null;
            } else if (pc5VarR.q()) {
                double dY = lj5Var.y();
                try {
                    boolE2 = e(new BigDecimal(dY), pc5VarR.r(), Math.ulp(dY));
                } catch (NumberFormatException unused2) {
                    boolE2 = null;
                }
                boolC = c(boolE2, zT2);
            } else {
                ji5.l(if5Var);
                if5Var.j.c(we5Var.c(lj5Var.q()), "No number filter for double property. property");
                boolC = null;
            }
        } else if (pc5VarR.q()) {
            z2 = zV;
            try {
                boolE3 = e(new BigDecimal(lj5Var.u()), pc5VarR.r(), 0.0d);
            } catch (NumberFormatException unused3) {
                boolE3 = null;
            }
            boolC = c(boolE3, zT2);
        } else {
            ji5.l(if5Var);
            if5Var.j.c(we5Var.c(lj5Var.q()), "No number filter for long property. property");
            z2 = zV;
            boolC = null;
        }
        ji5.l(if5Var);
        if5Var.o.c(boolC == null ? "null" : boolC, "Property filter result");
        if (boolC == null) {
            return false;
        }
        this.c = Boolean.TRUE;
        if (!z2 || boolC.booleanValue()) {
            if (!z || ad5Var.s()) {
                this.d = boolC;
            }
            if (boolC.booleanValue() && z4 && lj5Var.o()) {
                long jP = lj5Var.p();
                if (l != null) {
                    jP = l.longValue();
                }
                if (z3 && ad5Var.s() && !ad5Var.t() && l2 != null) {
                    jP = l2.longValue();
                }
                if (ad5Var.t()) {
                    this.f = Long.valueOf(jP);
                } else {
                    this.e = Long.valueOf(jP);
                }
            }
        }
        return true;
    }
}
