package defpackage;

import ads_mobile_sdk.be;
import ads_mobile_sdk.tz0;
import ads_mobile_sdk.xc1;
import ads_mobile_sdk.xd;
import ads_mobile_sdk.zd;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.KeyEvent;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.ProtocolException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.DigestException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.chromium.net.ApiVersion;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rx {
    public static final long f = Long.MIN_VALUE;
    public static final /* synthetic */ int g = 0;
    public static Method i;
    public static Method j;
    public static boolean k;
    public static final float[][] a = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] b = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] c = {95.047f, 100.0f, 108.883f};
    public static final float[][] d = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};
    public static final vn0 e = new vn0(1.0f, 1.0f);
    public static final ii4 h = new ii4(24);

    public static final int A(int i2, int i3, int i4) {
        if (i4 > 0) {
            if (i2 < i3) {
                int i5 = i3 % i4;
                if (i5 < 0) {
                    i5 += i4;
                }
                int i6 = i2 % i4;
                if (i6 < 0) {
                    i6 += i4;
                }
                int i7 = (i5 - i6) % i4;
                if (i7 < 0) {
                    i7 += i4;
                }
                return i3 - i7;
            }
        } else {
            if (i4 >= 0) {
                xw.l("Step is zero.");
                return 0;
            }
            if (i2 > i3) {
                int i8 = -i4;
                int i9 = i2 % i8;
                if (i9 < 0) {
                    i9 += i8;
                }
                int i10 = i3 % i8;
                if (i10 < 0) {
                    i10 += i8;
                }
                int i11 = (i9 - i10) % i8;
                if (i11 < 0) {
                    i11 += i8;
                }
                return i11 + i3;
            }
        }
        return i3;
    }

    public static final int B(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    public static int C(float f2) {
        if (f2 < 1.0f) {
            return -16777216;
        }
        if (f2 > 99.0f) {
            return -1;
        }
        float f3 = (f2 + 16.0f) / 116.0f;
        float f4 = f2 > 8.0f ? f3 * f3 * f3 : f2 / 903.2963f;
        float f5 = f3 * f3 * f3;
        boolean z = f5 > 0.008856452f;
        float f6 = z ? f5 : ((f3 * 116.0f) - 16.0f) / 903.2963f;
        if (!z) {
            f5 = ((f3 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = c;
        return x60.a(f6 * fArr[0], f4 * fArr[1], f5 * fArr[2]);
    }

    public static float D(int i2) {
        float f2 = i2 / 255.0f;
        return (f2 <= 0.04045f ? f2 / 12.92f : (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0134, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.gl2 E(defpackage.ly... r13) {
        /*
            Method dump skipped, instruction units count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx.E(ly[]):gl2");
    }

    public static ve F(String str) throws ProtocolException {
        int i2;
        String strSubstring;
        boolean zK = is3.K(str, "HTTP/1.", false);
        wy2 wy2Var = wy2.b;
        if (zK) {
            i2 = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt != 0) {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                wy2Var = wy2.c;
            }
        } else {
            if (!is3.K(str, "ICY ", false)) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            i2 = 4;
        }
        int i3 = i2 + 3;
        if (str.length() < i3) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        try {
            int i4 = Integer.parseInt(str.substring(i2, i3));
            if (str.length() <= i3) {
                strSubstring = "";
            } else {
                if (str.charAt(i3) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                strSubstring = str.substring(i2 + 4);
            }
            return new ve(wy2Var, i4, 11, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }

    public static final boolean G(String str) {
        str.getClass();
        return (str.equals("GET") || str.equals("HEAD")) ? false : true;
    }

    public static n92 J(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j2;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i2 = byteBufferDuplicate.getShort() & 65535;
        if (i2 > 100) {
            zz0.j("Cannot read metadata.");
            return null;
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                j2 = -1;
                break;
            }
            int i4 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j2 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i4) {
                break;
            }
            i3++;
        }
        if (j2 != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j2 - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j3 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            for (int i5 = 0; i5 < j3; i5++) {
                int i6 = byteBufferDuplicate.getInt();
                long j4 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i6 || 1701669481 == i6) {
                    byteBufferDuplicate.position((int) (j4 + j2));
                    n92 n92Var = new n92();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    n92Var.d = byteBufferDuplicate;
                    n92Var.a = iPosition;
                    int i7 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    n92Var.b = i7;
                    n92Var.c = ((ByteBuffer) n92Var.d).getShort(i7);
                    return n92Var;
                }
            }
        }
        zz0.j("Cannot read metadata.");
        return null;
    }

    public static final List K(rb3 rb3Var) {
        int iH = w22.h(rb3Var, "id");
        int iH2 = w22.h(rb3Var, "seq");
        int iH3 = w22.h(rb3Var, "from");
        int iH4 = w22.h(rb3Var, "to");
        mx1 mx1VarI = ei4.i();
        while (rb3Var.N()) {
            mx1VarI.add(new i61((int) rb3Var.getLong(iH), (int) rb3Var.getLong(iH2), rb3Var.C(iH3), rb3Var.C(iH4)));
        }
        return l50.Z(ei4.f(mx1VarI));
    }

    public static final ax3 L(lb3 lb3Var, String str, boolean z) throws Exception {
        rb3 rb3VarR = lb3Var.R("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iH = w22.h(rb3VarR, "seqno");
            int iH2 = w22.h(rb3VarR, "cid");
            int iH3 = w22.h(rb3VarR, "name");
            int iH4 = w22.h(rb3VarR, "desc");
            if (iH != -1 && iH2 != -1 && iH3 != -1 && iH4 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (rb3VarR.N()) {
                    if (((int) rb3VarR.getLong(iH2)) >= 0) {
                        int i2 = (int) rb3VarR.getLong(iH);
                        String strC = rb3VarR.C(iH3);
                        String str2 = rb3VarR.getLong(iH4) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(i2), strC);
                        linkedHashMap2.put(Integer.valueOf(i2), str2);
                    }
                }
                List listA0 = l50.a0(linkedHashMap.entrySet(), new w41(17));
                ArrayList arrayList = new ArrayList(m50.E(listA0, 10));
                Iterator it = listA0.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List listE0 = l50.e0(arrayList);
                List listA02 = l50.a0(linkedHashMap2.entrySet(), new w41(18));
                ArrayList arrayList2 = new ArrayList(m50.E(listA02, 10));
                Iterator it2 = listA02.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                ax3 ax3Var = new ax3(str, z, listE0, l50.e0(arrayList2));
                rj2.k(rb3VarR, null);
                return ax3Var;
            }
            rj2.k(rb3VarR, null);
            return null;
        } finally {
        }
    }

    public static final ed M(du1 du1Var) {
        ed edVar = du1Var.p;
        if (edVar != null) {
            return edVar;
        }
        throw nm4.g("LayoutNode should be attached to an owner");
    }

    public static final long N(long j2) {
        int i2 = es0.d;
        boolean z = j2 > 0;
        if (z) {
            return es0.e(es0.h(j2, as4.H(999999L, gs0.NANOSECONDS)));
        }
        if (!z) {
            return 0L;
        }
        ki4.a();
        return 0L;
    }

    public static float O() {
        return ((float) Math.pow(0.5689655172413793d, 3.0d)) * 100.0f;
    }

    public static void P(int i2, Object[] objArr) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (objArr[i3] == null) {
                ki4.q(pk4.k(i3, "at index "));
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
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
    public static final void a(defpackage.zh r11, defpackage.e91 r12, defpackage.q90 r13, int r14) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx.a(zh, e91, q90, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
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
    public static final void b(defpackage.zh[] r8, defpackage.e91 r9, defpackage.q90 r10, int r11) {
        /*
            r0 = 415205898(0x18bf8a0a, float:4.9511727E-24)
            r10.O(r0)
            dm1 r0 = r10.x
            zr2 r1 = r10.h()
            r2 = 201(0xc9, float:2.82E-43)
            qj2 r3 = defpackage.s90.b
            r10.L(r2, r3)
            boolean r2 = r10.R
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L27
            zr2 r2 = defpackage.zr2.d
            zr2 r2 = defpackage.jg0.D(r8, r1, r2)
            zr2 r1 = r10.V(r1, r2)
            r10.J = r3
        L25:
            r2 = r4
            goto L72
        L27:
            nn3 r2 = r10.G
            int r5 = r2.g
            java.lang.Object r2 = r2.h(r5, r4)
            r2.getClass()
            zr2 r2 = (defpackage.zr2) r2
            nn3 r5 = r10.G
            int r6 = r5.g
            java.lang.Object r5 = r5.h(r6, r3)
            r5.getClass()
            zr2 r5 = (defpackage.zr2) r5
            zr2 r6 = defpackage.jg0.D(r8, r1, r5)
            boolean r7 = r10.t()
            if (r7 == 0) goto L63
            boolean r7 = r10.y
            if (r7 != 0) goto L63
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L56
            goto L63
        L56:
            int r1 = r10.l
            nn3 r5 = r10.G
            int r5 = r5.s()
            int r5 = r5 + r1
            r10.l = r5
            r1 = r2
            goto L25
        L63:
            zr2 r1 = r10.V(r1, r6)
            boolean r5 = r10.y
            if (r5 != 0) goto L71
            boolean r2 = defpackage.um1.d(r1, r2)
            if (r2 != 0) goto L25
        L71:
            r2 = r3
        L72:
            if (r2 == 0) goto L7b
            boolean r5 = r10.R
            if (r5 != 0) goto L7b
            r10.C(r1)
        L7b:
            boolean r5 = r10.w
            r0.c(r5)
            r10.w = r2
            r10.K = r1
            r2 = 202(0xca, float:2.83E-43)
            qj2 r5 = defpackage.s90.c
            r10.K(r2, r5, r4, r1)
            int r1 = r11 >> 3
            r1 = r1 & 14
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r9.invoke(r10, r1)
            r10.l(r4)
            r10.l(r4)
            int r0 = r0.b()
            if (r0 == 0) goto La3
            goto La4
        La3:
            r3 = r4
        La4:
            r10.w = r3
            r0 = 0
            r10.K = r0
            x13 r10 = r10.m()
            if (r10 == 0) goto Lb7
            b00 r0 = new b00
            r1 = 3
            r0.<init>(r8, r11, r1, r9)
            r10.d = r0
        Lb7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx.b(zh[], e91, q90, int):void");
    }

    public static int c(int i2, int i3) {
        int iM = m(i2);
        int iM2 = m(i3);
        if (iM == 1) {
            if (iM2 == 1) {
                return 0;
            }
            if (iM2 == 2) {
                return -1;
            }
            xw.l(rj2.c(iM2, "Unknown digestAlgorithm2: "));
            return 0;
        }
        if (iM != 2) {
            xw.l(rj2.c(iM, "Unknown digestAlgorithm1: "));
            return 0;
        }
        if (iM2 == 1) {
            return 1;
        }
        if (iM2 == 2) {
            return 0;
        }
        xw.l(rj2.c(iM2, "Unknown digestAlgorithm2: "));
        return 0;
    }

    public static tz0 d(fq1 fq1Var) {
        String str;
        String str2;
        fq1 fq1Var2;
        boolean z;
        pp1 pp1VarD;
        fq1 fq1VarA;
        pp1 pp1VarD2;
        fq1 fq1VarA2;
        String strA;
        fq1 fq1VarA3;
        xp1 xp1VarA = fq1Var.A("ad_html");
        String strA2 = null;
        String strS = xp1VarA != null ? xp1VarA.s() : null;
        xp1 xp1VarA2 = fq1Var.A("ad_base_url");
        String strS2 = xp1VarA2 != null ? xp1VarA2.s() : null;
        xp1 xp1VarA3 = fq1Var.A("ad_json");
        fq1 fq1VarO = xp1VarA3 != null ? xp1VarA3.o() : null;
        xp1 xp1VarA4 = fq1Var.A("ad_json");
        pp1 pp1VarD3 = xc1.d(xp1VarA4 != null ? xp1VarA4.o() : null, "ads");
        if (pp1VarD3 != null && (fq1VarA3 = xc1.a(pp1VarD3, 0)) != null) {
            strA2 = xc1.a(fq1VarA3, "ad_mid", "");
        }
        xp1 xp1VarA5 = fq1Var.A("ad_json");
        if (xp1VarA5 == null || (pp1VarD = xc1.d(xp1VarA5.o(), "slots")) == null || (fq1VarA = xc1.a(pp1VarD, 0)) == null || (pp1VarD2 = xc1.d(fq1VarA, "ads")) == null || (fq1VarA2 = xc1.a(pp1VarD2, 0)) == null || (strA = xc1.a(fq1VarA2, "ad_mid", "")) == null || !(!bs3.U(strA))) {
            str = strA2;
            str2 = strS2;
            fq1Var2 = fq1VarO;
            z = false;
        } else {
            str = strA2;
            str2 = strS2;
            fq1Var2 = fq1VarO;
            z = true;
        }
        return new tz0(strS, str2, fq1Var2, str, z);
    }

    public static String e(int i2) {
        if (i2 == 1) {
            return "SHA-256";
        }
        if (i2 == 2) {
            return "SHA-512";
        }
        xw.l(rj2.c(i2, "Unknown content digest algorthm: "));
        return null;
    }

    public static ByteBuffer f(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.remaining() < 4) {
            throw new IOException("Remaining buffer too short to contain length of length-prefixed field. Remaining: " + byteBuffer.remaining());
        }
        int i2 = byteBuffer.getInt();
        if (i2 < 0) {
            xw.l("Negative length");
            return null;
        }
        if (i2 <= byteBuffer.remaining()) {
            return g(byteBuffer, i2);
        }
        StringBuilder sbR = pk4.r(i2, "Length-prefixed field longer than remaining buffer. Field length: ", ", remaining: ");
        sbR.append(byteBuffer.remaining());
        throw new IOException(sbR.toString());
    }

    public static ByteBuffer g(ByteBuffer byteBuffer, int i2) {
        if (i2 < 0) {
            xw.l(rj2.c(i2, "size: "));
            return null;
        }
        int iLimit = byteBuffer.limit();
        int iPosition = byteBuffer.position();
        int i3 = i2 + iPosition;
        if (i3 < iPosition || i3 > iLimit) {
            throw new BufferUnderflowException();
        }
        byteBuffer.limit(i3);
        try {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBufferSlice.order(byteBuffer.order());
            byteBuffer.position(i3);
            return byteBufferSlice;
        } finally {
            byteBuffer.limit(iLimit);
        }
    }

    public static void h(byte[] bArr, int i2) {
        bArr[1] = (byte) (i2 & 255);
        bArr[2] = (byte) ((i2 >>> 8) & 255);
        bArr[3] = (byte) ((i2 >>> 16) & 255);
        bArr[4] = (byte) ((i2 >>> 24) & 255);
    }

    public static X509Certificate[] i(ByteBuffer byteBuffer, HashMap map, CertificateFactory certificateFactory) throws IOException {
        String str;
        Pair pairCreate;
        ByteBuffer byteBufferF = f(byteBuffer);
        ByteBuffer byteBufferF2 = f(byteBuffer);
        byte[] bArrN = n(byteBuffer);
        ArrayList arrayList = new ArrayList();
        byte[] bArrN2 = null;
        int i2 = 0;
        int i3 = -1;
        byte[] bArrN3 = null;
        while (byteBufferF2.hasRemaining()) {
            i2++;
            try {
                ByteBuffer byteBufferF3 = f(byteBufferF2);
                if (byteBufferF3.remaining() < 8) {
                    throw new SecurityException("Signature record too short");
                }
                int i4 = byteBufferF3.getInt();
                arrayList.add(Integer.valueOf(i4));
                if (i4 != 513 && i4 != 514 && i4 != 769) {
                    switch (i4) {
                        case 257:
                        case 258:
                        case 259:
                        case 260:
                            break;
                        default:
                            continue;
                    }
                }
                if (i3 == -1 || c(i4, i3) > 0) {
                    bArrN3 = n(byteBufferF3);
                    i3 = i4;
                }
            } catch (IOException e2) {
                e = e2;
                throw new SecurityException(rj2.c(i2, "Failed to parse signature record #"), e);
            } catch (BufferUnderflowException e3) {
                e = e3;
                throw new SecurityException(rj2.c(i2, "Failed to parse signature record #"), e);
            }
        }
        if (i3 == -1) {
            if (i2 == 0) {
                throw new SecurityException("No signatures found");
            }
            throw new SecurityException("No supported signatures found");
        }
        if (i3 == 513 || i3 == 514) {
            str = "EC";
        } else if (i3 != 769) {
            switch (i3) {
                case 257:
                case 258:
                case 259:
                case 260:
                    str = "RSA";
                    break;
                default:
                    ki4.f(Long.toHexString(i3), "Unknown signature algorithm: 0x");
                    return null;
            }
        } else {
            str = "DSA";
        }
        if (i3 == 513) {
            pairCreate = Pair.create("SHA256withECDSA", null);
        } else if (i3 == 514) {
            pairCreate = Pair.create("SHA512withECDSA", null);
        } else if (i3 != 769) {
            switch (i3) {
                case 257:
                    pairCreate = Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                    break;
                case 258:
                    pairCreate = Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
                    break;
                case 259:
                    pairCreate = Pair.create("SHA256withRSA", null);
                    break;
                case 260:
                    pairCreate = Pair.create("SHA512withRSA", null);
                    break;
                default:
                    ki4.f(Long.toHexString(i3), "Unknown signature algorithm: 0x");
                    return null;
            }
        } else {
            pairCreate = Pair.create("SHA256withDSA", null);
        }
        String str2 = (String) pairCreate.first;
        AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) pairCreate.second;
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(bArrN));
            Signature signature = Signature.getInstance(str2);
            signature.initVerify(publicKeyGeneratePublic);
            if (algorithmParameterSpec != null) {
                signature.setParameter(algorithmParameterSpec);
            }
            signature.update(byteBufferF);
            if (!signature.verify(bArrN3)) {
                throw new SecurityException(str2 + " signature did not verify");
            }
            byteBufferF.clear();
            ByteBuffer byteBufferF4 = f(byteBufferF);
            ArrayList arrayList2 = new ArrayList();
            int i5 = 0;
            while (byteBufferF4.hasRemaining()) {
                i5++;
                try {
                    ByteBuffer byteBufferF5 = f(byteBufferF4);
                    if (byteBufferF5.remaining() < 8) {
                        throw new IOException("Record too short");
                    }
                    int i6 = byteBufferF5.getInt();
                    arrayList2.add(Integer.valueOf(i6));
                    if (i6 == i3) {
                        bArrN2 = n(byteBufferF5);
                    }
                } catch (IOException e4) {
                    e = e4;
                    throw new IOException(rj2.c(i5, "Failed to parse digest record #"), e);
                } catch (BufferUnderflowException e5) {
                    e = e5;
                    throw new IOException(rj2.c(i5, "Failed to parse digest record #"), e);
                }
            }
            if (!arrayList.equals(arrayList2)) {
                throw new SecurityException("Signature algorithms don't match between digests and signatures records");
            }
            int iM = m(i3);
            byte[] bArr = (byte[]) map.put(Integer.valueOf(iM), bArrN2);
            if (bArr != null && !MessageDigest.isEqual(bArr, bArrN2)) {
                throw new SecurityException(e(iM).concat(" contents digest does not match the digest specified by a preceding signer"));
            }
            ByteBuffer byteBufferF6 = f(byteBufferF);
            ArrayList arrayList3 = new ArrayList();
            int i7 = 0;
            while (byteBufferF6.hasRemaining()) {
                i7++;
                byte[] bArrN4 = n(byteBufferF6);
                try {
                    arrayList3.add(new be((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrN4)), bArrN4));
                } catch (CertificateException e6) {
                    throw new SecurityException(rj2.c(i7, "Failed to decode certificate #"), e6);
                }
            }
            if (arrayList3.isEmpty()) {
                throw new SecurityException("No certificates listed");
            }
            if (Arrays.equals(bArrN, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                return (X509Certificate[]) arrayList3.toArray(new X509Certificate[arrayList3.size()]);
            }
            throw new SecurityException("Public key mismatch between certificate and signature record");
        } catch (InvalidAlgorithmParameterException e7) {
            e = e7;
            throw new SecurityException(s82.q("Failed to verify ", str2, " signature"), e);
        } catch (InvalidKeyException e8) {
            e = e8;
            throw new SecurityException(s82.q("Failed to verify ", str2, " signature"), e);
        } catch (NoSuchAlgorithmException e9) {
            e = e9;
            throw new SecurityException(s82.q("Failed to verify ", str2, " signature"), e);
        } catch (SignatureException e10) {
            e = e10;
            throw new SecurityException(s82.q("Failed to verify ", str2, " signature"), e);
        } catch (InvalidKeySpecException e11) {
            e = e11;
            throw new SecurityException(s82.q("Failed to verify ", str2, " signature"), e);
        }
    }

    public static byte[][] j(int[] iArr, vy4[] vy4VarArr) throws DigestException {
        long j2;
        byte[][] bArr;
        String str;
        int i2;
        int i3;
        vy4[] vy4VarArr2 = vy4VarArr;
        int length = vy4VarArr2.length;
        int i4 = 0;
        long size = 0;
        while (true) {
            j2 = 1048576;
            if (i4 >= length) {
                break;
            }
            size += (vy4VarArr2[i4].size() + 1048575) / 1048576;
            i4++;
        }
        if (size >= 2097151) {
            throw new DigestException(pk4.m(size, "Too many chunks: "));
        }
        int i5 = (int) size;
        byte[][] bArr2 = new byte[iArr.length][];
        int i6 = 0;
        while (true) {
            byte[][] bArr3 = null;
            if (i6 >= iArr.length) {
                byte[] bArr4 = new byte[5];
                bArr4[0] = -91;
                int length2 = iArr.length;
                MessageDigest[] messageDigestArr = new MessageDigest[length2];
                int i7 = 0;
                while (true) {
                    bArr = bArr3;
                    str = " digest not supported";
                    if (i7 >= iArr.length) {
                        break;
                    }
                    String strE = e(iArr[i7]);
                    try {
                        messageDigestArr[i7] = MessageDigest.getInstance(strE);
                        i7++;
                        bArr3 = bArr;
                    } catch (NoSuchAlgorithmException e2) {
                        ki4.m(strE.concat(" digest not supported"), e2);
                        return bArr;
                    }
                }
                int length3 = vy4VarArr2.length;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                while (i8 < length3) {
                    vy4 vy4Var = vy4VarArr2[i8];
                    int i11 = i8;
                    long size2 = vy4Var.size();
                    long j3 = 0;
                    int i12 = i10;
                    while (size2 > 0) {
                        String str2 = str;
                        int i13 = i9;
                        int iMin = (int) Math.min(size2, j2);
                        h(bArr4, iMin);
                        for (int i14 = 0; i14 < length2; i14++) {
                            messageDigestArr[i14].update(bArr4);
                        }
                        long j4 = j3;
                        try {
                            vy4Var.a(messageDigestArr, j4, iMin);
                            int i15 = 0;
                            while (i15 < iArr.length) {
                                int i16 = iArr[i15];
                                byte[] bArr5 = bArr2[i15];
                                byte[] bArr6 = bArr4;
                                if (i16 == 1) {
                                    i2 = 32;
                                } else {
                                    if (i16 != 2) {
                                        xw.l(rj2.c(i16, "Unknown content digest algorthm: "));
                                        return bArr;
                                    }
                                    i2 = 64;
                                }
                                MessageDigest messageDigest = messageDigestArr[i15];
                                int i17 = length3;
                                int i18 = i12;
                                long j5 = size2;
                                int iDigest = messageDigest.digest(bArr5, (i18 * i2) + 5, i2);
                                if (iDigest != i2) {
                                    throw new RuntimeException("Unexpected output size of " + messageDigest.getAlgorithm() + " digest: " + iDigest);
                                }
                                i15++;
                                i12 = i18;
                                bArr4 = bArr6;
                                length3 = i17;
                                size2 = j5;
                            }
                            long j6 = iMin;
                            i12++;
                            bArr4 = bArr4;
                            j3 = j4 + j6;
                            size2 -= j6;
                            str = str2;
                            i9 = i13;
                            length3 = length3;
                            j2 = 1048576;
                        } catch (IOException e3) {
                            throw new DigestException(pk4.j(i12, i13, "Failed to digest chunk #", " of section #"), e3);
                        }
                    }
                    i9++;
                    i8 = i11 + 1;
                    vy4VarArr2 = vy4VarArr;
                    i10 = i12;
                    length3 = length3;
                    j2 = 1048576;
                }
                String str3 = str;
                byte[][] bArr7 = new byte[iArr.length][];
                for (int i19 = 0; i19 < iArr.length; i19++) {
                    int i20 = iArr[i19];
                    byte[] bArr8 = bArr2[i19];
                    String strE2 = e(i20);
                    try {
                        bArr7[i19] = MessageDigest.getInstance(strE2).digest(bArr8);
                    } catch (NoSuchAlgorithmException e4) {
                        ki4.m(strE2.concat(str3), e4);
                        return bArr;
                    }
                }
                return bArr7;
            }
            int i21 = iArr[i6];
            if (i21 == 1) {
                i3 = 32;
            } else {
                if (i21 != 2) {
                    xw.l(rj2.c(i21, "Unknown content digest algorthm: "));
                    return null;
                }
                i3 = 64;
            }
            byte[] bArr9 = new byte[(i3 * i5) + 5];
            bArr9[0] = 90;
            h(bArr9, i5);
            bArr2[i6] = bArr9;
            i6++;
        }
    }

    public static X509Certificate[][] k(RandomAccessFile randomAccessFile) throws IOException, ti4 {
        Pair pairB;
        if (randomAccessFile.length() < 22) {
            pairB = null;
        } else {
            pairB = yi1.b(randomAccessFile, 0);
            if (pairB == null) {
                pairB = yi1.b(randomAccessFile, 65535);
            }
        }
        if (pairB == null) {
            throw new ti4("Not an APK file: ZIP End of Central Directory record not found in file with " + randomAccessFile.length() + " bytes");
        }
        ByteBuffer byteBuffer = (ByteBuffer) pairB.first;
        long jLongValue = ((Long) pairB.second).longValue();
        long j2 = jLongValue - 20;
        if (j2 >= 0) {
            randomAccessFile.seek(j2);
            if (randomAccessFile.readInt() == 1347094023) {
                throw new ti4("ZIP64 APK not supported");
            }
        }
        ByteOrder byteOrderOrder = byteBuffer.order();
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        if (byteOrderOrder != byteOrder) {
            xw.l("ByteBuffer byte order must be little endian");
            return null;
        }
        long j3 = ((long) byteBuffer.getInt(byteBuffer.position() + 16)) & 4294967295L;
        if (j3 >= jLongValue) {
            throw new ti4("ZIP Central Directory offset out of range: " + j3 + ". ZIP End of Central Directory offset: " + jLongValue);
        }
        if (byteBuffer.order() != byteOrder) {
            xw.l("ByteBuffer byte order must be little endian");
            return null;
        }
        if (j3 + (((long) byteBuffer.getInt(byteBuffer.position() + 12)) & 4294967295L) != jLongValue) {
            throw new ti4("ZIP Central Directory is not immediately followed by End of Central Directory");
        }
        if (j3 < 32) {
            throw new ti4(pk4.m(j3, "APK too small for APK Signing Block. ZIP Central Directory offset: "));
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(24);
        byteBufferAllocate.order(byteOrder);
        randomAccessFile.seek(j3 - ((long) byteBufferAllocate.capacity()));
        randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
        int i2 = 8;
        if (byteBufferAllocate.getLong(8) != 2334950737559900225L || byteBufferAllocate.getLong(16) != 3617552046287187010L) {
            throw new ti4("No APK Signing Block before ZIP Central Directory");
        }
        long j4 = byteBufferAllocate.getLong(0);
        if (j4 < byteBufferAllocate.capacity() || j4 > 2147483639) {
            throw new ti4(pk4.m(j4, "APK Signing Block size out of range: "));
        }
        int i3 = (int) (8 + j4);
        long j5 = j3 - ((long) i3);
        if (j5 < 0) {
            throw new ti4(pk4.m(j5, "APK Signing Block offset out of range: "));
        }
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i3);
        byteBufferAllocate2.order(byteOrder);
        randomAccessFile.seek(j5);
        randomAccessFile.readFully(byteBufferAllocate2.array(), byteBufferAllocate2.arrayOffset(), byteBufferAllocate2.capacity());
        long j6 = byteBufferAllocate2.getLong(0);
        if (j6 != j4) {
            throw new ti4("APK Signing Block sizes in header and footer do not match: " + j6 + " vs " + j4);
        }
        Pair pairCreate = Pair.create(byteBufferAllocate2, Long.valueOf(j5));
        ByteBuffer byteBuffer2 = (ByteBuffer) pairCreate.first;
        long jLongValue2 = ((Long) pairCreate.second).longValue();
        if (byteBuffer2.order() != byteOrder) {
            xw.l("ByteBuffer byte order must be little endian");
            return null;
        }
        int iCapacity = byteBuffer2.capacity() - 24;
        if (iCapacity < 8) {
            xw.l(pk4.l(iCapacity, "end < start: ", " < 8"));
            return null;
        }
        int iCapacity2 = byteBuffer2.capacity();
        if (iCapacity > byteBuffer2.capacity()) {
            xw.l(pk4.j(iCapacity, iCapacity2, "end > capacity: ", " > "));
            return null;
        }
        int iLimit = byteBuffer2.limit();
        int iPosition = byteBuffer2.position();
        try {
            byteBuffer2.position(0);
            byteBuffer2.limit(iCapacity);
            byteBuffer2.position(8);
            ByteBuffer byteBufferSlice = byteBuffer2.slice();
            byteBufferSlice.order(byteBuffer2.order());
            byteBuffer2.position(0);
            byteBuffer2.limit(iLimit);
            byteBuffer2.position(iPosition);
            int i4 = 0;
            while (byteBufferSlice.hasRemaining()) {
                i4++;
                if (byteBufferSlice.remaining() < i2) {
                    throw new ti4(rj2.c(i4, "Insufficient data to read size of APK Signing Block entry #"));
                }
                long j7 = byteBufferSlice.getLong();
                if (j7 < 4 || j7 > 2147483647L) {
                    throw new ti4("APK Signing Block entry #" + i4 + " size out of range: " + j7);
                }
                int i5 = (int) j7;
                int iPosition2 = byteBufferSlice.position() + i5;
                if (i5 > byteBufferSlice.remaining()) {
                    StringBuilder sbV = s82.v(i4, i5, "APK Signing Block entry #", " size out of range: ", ", available: ");
                    sbV.append(byteBufferSlice.remaining());
                    throw new ti4(sbV.toString());
                }
                if (byteBufferSlice.getInt() == 1896449818) {
                    ByteBuffer byteBufferG = g(byteBufferSlice, i5 - 4);
                    FileChannel channel = randomAccessFile.getChannel();
                    HashMap map = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    try {
                        CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                        try {
                            ByteBuffer byteBufferF = f(byteBufferG);
                            int i6 = 0;
                            while (byteBufferF.hasRemaining()) {
                                i6++;
                                try {
                                    arrayList.add(i(f(byteBufferF), map, certificateFactory));
                                } catch (IOException | SecurityException | BufferUnderflowException e2) {
                                    throw new SecurityException(pk4.l(i6, "Failed to parse/verify signer #", " block"), e2);
                                }
                            }
                            if (i6 < 1) {
                                throw new SecurityException("No signers found");
                            }
                            if (map.isEmpty()) {
                                throw new SecurityException("No content digests found");
                            }
                            if (map.isEmpty()) {
                                throw new SecurityException("No digests provided");
                            }
                            zd zdVar = new zd(channel, 0L, jLongValue2);
                            zd zdVar2 = new zd(channel, j3, jLongValue - j3);
                            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                            ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
                            byteBufferDuplicate.order(byteOrder2);
                            if (byteBufferDuplicate.order() != byteOrder2) {
                                xw.l("ByteBuffer byte order must be little endian");
                                return null;
                            }
                            int iPosition3 = byteBufferDuplicate.position() + 16;
                            if (jLongValue2 < 0 || jLongValue2 > 4294967295L) {
                                xw.l(pk4.m(jLongValue2, "uint32 value of out range: "));
                                return null;
                            }
                            byteBufferDuplicate.putInt(byteBufferDuplicate.position() + iPosition3, (int) jLongValue2);
                            xd xdVar = new xd(byteBufferDuplicate);
                            int size = map.size();
                            int[] iArr = new int[size];
                            Iterator it = map.keySet().iterator();
                            int i7 = 0;
                            while (it.hasNext()) {
                                iArr[i7] = ((Integer) it.next()).intValue();
                                i7++;
                            }
                            try {
                                byte[][] bArrJ = j(iArr, new vy4[]{zdVar, zdVar2, xdVar});
                                for (int i8 = 0; i8 < size; i8++) {
                                    int i9 = iArr[i8];
                                    if (!MessageDigest.isEqual((byte[]) map.get(Integer.valueOf(i9)), bArrJ[i8])) {
                                        throw new SecurityException(e(i9).concat(" digest of contents did not verify"));
                                    }
                                }
                                return (X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()][]);
                            } catch (DigestException e3) {
                                throw new SecurityException("Failed to compute digest(s) of contents", e3);
                            }
                        } catch (IOException e4) {
                            throw new SecurityException("Failed to read list of signers", e4);
                        }
                    } catch (CertificateException e5) {
                        ki4.m("Failed to obtain X.509 CertificateFactory", e5);
                        return null;
                    }
                }
                byteBufferSlice.position(iPosition2);
                i2 = 8;
            }
            throw new ti4("No APK Signature Scheme v2 block in APK Signing Block");
        } catch (Throwable th) {
            byteBuffer2.position(0);
            byteBuffer2.limit(iLimit);
            byteBuffer2.position(iPosition);
            throw th;
        }
    }

    public static X509Certificate[][] l(String str) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
        try {
            X509Certificate[][] x509CertificateArrK = k(randomAccessFile);
            randomAccessFile.close();
            return x509CertificateArrK;
        } finally {
            try {
                randomAccessFile.close();
            } catch (IOException unused) {
            }
        }
    }

    public static int m(int i2) {
        if (i2 == 513) {
            return 1;
        }
        if (i2 == 514) {
            return 2;
        }
        if (i2 == 769) {
            return 1;
        }
        switch (i2) {
            case 257:
            case 259:
                return 1;
            case 258:
            case 260:
                return 2;
            default:
                ki4.f(Long.toHexString(i2), "Unknown signature algorithm: 0x");
                return 0;
        }
    }

    public static byte[] n(ByteBuffer byteBuffer) throws IOException {
        int i2 = byteBuffer.getInt();
        if (i2 < 0) {
            zz0.j("Negative length");
            return null;
        }
        if (i2 <= byteBuffer.remaining()) {
            byte[] bArr = new byte[i2];
            byteBuffer.get(bArr);
            return bArr;
        }
        StringBuilder sbR = pk4.r(i2, "Underflow while reading length-prefixed value. Length: ", ", available: ");
        sbR.append(byteBuffer.remaining());
        throw new IOException(sbR.toString());
    }

    public static void o(long j2, ex exVar, int i2, ArrayList arrayList, int i3, int i4, ArrayList arrayList2) {
        int i5;
        int i6;
        ArrayList arrayList3;
        long j3;
        int i7;
        int i8 = i2;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i3 >= i4) {
            xw.l("Failed requirement.");
            return;
        }
        for (int i9 = i3; i9 < i4; i9++) {
            if (((ly) arrayList4.get(i9)).a() < i8) {
                xw.l("Failed requirement.");
                return;
            }
        }
        ly lyVar = (ly) arrayList.get(i3);
        ly lyVar2 = (ly) arrayList4.get(i4 - 1);
        if (i8 == lyVar.a()) {
            int iIntValue = ((Number) arrayList5.get(i3)).intValue();
            int i10 = i3 + 1;
            ly lyVar3 = (ly) arrayList4.get(i10);
            i5 = i10;
            i6 = iIntValue;
            lyVar = lyVar3;
        } else {
            i5 = i3;
            i6 = -1;
        }
        if (lyVar.d(i8) == lyVar2.d(i8)) {
            int iMin = Math.min(lyVar.a(), lyVar2.a());
            int i11 = 0;
            for (int i12 = i8; i12 < iMin && lyVar.d(i12) == lyVar2.d(i12); i12++) {
                i11++;
            }
            long j4 = (exVar.b / 4) + j2 + 2 + ((long) i11) + 1;
            exVar.a0(-i11);
            exVar.a0(i6);
            int i13 = i8 + i11;
            while (i8 < i13) {
                exVar.a0(lyVar.d(i8) & 255);
                i8++;
            }
            if (i5 + 1 == i4) {
                if (i13 == ((ly) arrayList4.get(i5)).a()) {
                    exVar.a0(((Number) arrayList5.get(i5)).intValue());
                    return;
                } else {
                    xw.p("Check failed.");
                    return;
                }
            }
            ex exVar2 = new ex();
            exVar.a0(((int) ((exVar2.b / 4) + j4)) * (-1));
            o(j4, exVar2, i13, arrayList4, i5, i4, arrayList5);
            exVar.W(exVar2);
            return;
        }
        int i14 = 1;
        for (int i15 = i5 + 1; i15 < i4; i15++) {
            if (((ly) arrayList4.get(i15 - 1)).d(i8) != ((ly) arrayList4.get(i15)).d(i8)) {
                i14++;
            }
        }
        long j5 = (exVar.b / 4) + j2 + 2 + ((long) (i14 * 2));
        exVar.a0(i14);
        exVar.a0(i6);
        for (int i16 = i5; i16 < i4; i16++) {
            int iD = ((ly) arrayList4.get(i16)).d(i8);
            if (i16 == i5 || iD != ((ly) arrayList4.get(i16 - 1)).d(i8)) {
                exVar.a0(iD & 255);
            }
        }
        ex exVar3 = new ex();
        int i17 = i5;
        while (i17 < i4) {
            byte bD = ((ly) arrayList4.get(i17)).d(i8);
            int i18 = i17 + 1;
            int i19 = i18;
            while (true) {
                if (i19 >= i4) {
                    i19 = i4;
                    break;
                } else if (bD != ((ly) arrayList4.get(i19)).d(i8)) {
                    break;
                } else {
                    i19++;
                }
            }
            if (i18 == i19 && i8 + 1 == ((ly) arrayList4.get(i17)).a()) {
                exVar.a0(((Number) arrayList5.get(i17)).intValue());
                arrayList3 = arrayList5;
                j3 = j5;
                i7 = i19;
            } else {
                exVar.a0(((int) ((exVar3.b / 4) + j5)) * (-1));
                arrayList3 = arrayList5;
                j3 = j5;
                i7 = i19;
                o(j3, exVar3, i8 + 1, arrayList, i17, i7, arrayList3);
                arrayList4 = arrayList;
            }
            j5 = j3;
            i17 = i7;
            arrayList5 = arrayList3;
        }
        exVar.W(exVar3);
    }

    public static final Object s(long j2, ee0 ee0Var) {
        if (j2 > 0) {
            rz rzVar = new rz(1, y25.t(ee0Var));
            rzVar.t();
            if (j2 < Long.MAX_VALUE) {
                x(rzVar.e).E(j2, rzVar);
            }
            Object objS = rzVar.s();
            if (objS == lf0.a) {
                return objS;
            }
        }
        return y44.a;
    }

    public static final Object t(long j2, ee0 ee0Var) {
        Object objS = s(N(j2), ee0Var);
        return objS == lf0.a ? objS : y44.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
    
        if (r1.emit(r10, r0) == r5) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0071 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x002f, B:25:0x0054, B:29:0x0069, B:31:0x0071, B:20:0x0045, B:24:0x0050), top: B:50:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0083 -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object u(defpackage.j31 r7, defpackage.j10 r8, boolean r9, defpackage.ee0 r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof defpackage.k31
            if (r0 == 0) goto L13
            r0 = r10
            k31 r0 = (defpackage.k31) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            k31 r0 = new k31
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.x
            int r1 = r0.y
            r2 = 0
            r3 = 2
            r4 = 1
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L49
            if (r1 == r4) goto L3d
            if (r1 != r3) goto L37
            boolean r9 = r0.w
            ix r7 = r0.v
            j10 r8 = r0.u
            j31 r1 = r0.t
            defpackage.wx4.L(r10)     // Catch: java.lang.Throwable -> L35
        L32:
            r10 = r7
            r7 = r1
            goto L54
        L35:
            r7 = move-exception
            goto L8e
        L37:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r2
        L3d:
            boolean r9 = r0.w
            ix r7 = r0.v
            j10 r8 = r0.u
            j31 r1 = r0.t
            defpackage.wx4.L(r10)     // Catch: java.lang.Throwable -> L35
            goto L69
        L49:
            defpackage.wx4.L(r10)
            boolean r10 = r7 instanceof defpackage.rz3
            if (r10 != 0) goto La9
            ix r10 = r8.iterator()     // Catch: java.lang.Throwable -> L35
        L54:
            r0.t = r7     // Catch: java.lang.Throwable -> L35
            r0.u = r8     // Catch: java.lang.Throwable -> L35
            r0.v = r10     // Catch: java.lang.Throwable -> L35
            r0.w = r9     // Catch: java.lang.Throwable -> L35
            r0.y = r4     // Catch: java.lang.Throwable -> L35
            java.lang.Object r1 = r10.b(r0)     // Catch: java.lang.Throwable -> L35
            if (r1 != r5) goto L65
            goto L85
        L65:
            r6 = r1
            r1 = r7
            r7 = r10
            r10 = r6
        L69:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L35
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto L86
            java.lang.Object r10 = r7.c()     // Catch: java.lang.Throwable -> L35
            r0.t = r1     // Catch: java.lang.Throwable -> L35
            r0.u = r8     // Catch: java.lang.Throwable -> L35
            r0.v = r7     // Catch: java.lang.Throwable -> L35
            r0.w = r9     // Catch: java.lang.Throwable -> L35
            r0.y = r3     // Catch: java.lang.Throwable -> L35
            java.lang.Object r10 = r1.emit(r10, r0)     // Catch: java.lang.Throwable -> L35
            if (r10 != r5) goto L32
        L85:
            return r5
        L86:
            if (r9 == 0) goto L8b
            r8.c(r2)
        L8b:
            y44 r7 = defpackage.y44.a
            return r7
        L8e:
            throw r7     // Catch: java.lang.Throwable -> L8f
        L8f:
            r10 = move-exception
            if (r9 == 0) goto La8
            boolean r9 = r7 instanceof java.util.concurrent.CancellationException
            if (r9 == 0) goto L99
            r2 = r7
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L99:
            if (r2 != 0) goto La5
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            java.lang.String r9 = "Channel was consumed, consumer had failed"
            r2.<init>(r9)
            r2.initCause(r7)
        La5:
            r8.c(r2)
        La8:
            throw r10
        La9:
            rz3 r7 = (defpackage.rz3) r7
            java.lang.Throwable r7 = r7.a
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx.u(j31, j10, boolean, ee0):java.lang.Object");
    }

    public static void v(Canvas canvas, boolean z) {
        Method method;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            if (z) {
                canvas.enableZ();
                return;
            } else {
                canvas.disableZ();
                return;
            }
        }
        if (!k) {
            try {
                if (i2 == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    i = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    j = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    i = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    j = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = i;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = j;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            k = true;
        }
        if (z) {
            try {
                Method method4 = i;
                if (method4 != null) {
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z || (method = j) == null) {
            return;
        }
        method.invoke(canvas, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static p04 w(String str) {
        str.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode != 79201641) {
            if (iHashCode != 79923350) {
                switch (iHashCode) {
                    case -503070503:
                        if (str.equals("TLSv1.1")) {
                            return p04.d;
                        }
                        break;
                    case -503070502:
                        if (str.equals("TLSv1.2")) {
                            return p04.c;
                        }
                        break;
                    case -503070501:
                        if (str.equals("TLSv1.3")) {
                            return p04.b;
                        }
                        break;
                }
            } else if (str.equals("TLSv1")) {
                return p04.e;
            }
        } else if (str.equals("SSLv3")) {
            return p04.f;
        }
        xw.l("Unexpected TLS version: ".concat(str));
        return null;
    }

    public static final dn0 x(ye0 ye0Var) {
        we0 we0Var = ye0Var.get(ju0.f);
        dn0 dn0Var = we0Var instanceof dn0 ? (dn0) we0Var : null;
        return dn0Var == null ? tl0.a : dn0Var;
    }

    public static Drawable y(Context context, int i2) {
        return t63.c().d(context, i2);
    }

    public static int z() {
        return Integer.parseInt(ApiVersion.getCronetVersion().split("\\.")[0]) < 59 ? ApiVersion.getApiLevel() : ApiVersion.getMaximumAvailableApiLevel();
    }

    public abstract void H(l1 l1Var, l1 l1Var2);

    public abstract void I(l1 l1Var, Thread thread);

    public abstract boolean p(n1 n1Var, w0 w0Var, w0 w0Var2);

    public abstract boolean q(n1 n1Var, Object obj, Object obj2);

    public abstract boolean r(n1 n1Var, l1 l1Var, l1 l1Var2);
}
