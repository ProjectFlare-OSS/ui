package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vw implements hm1 {
    public final /* synthetic */ int a = 0;
    public final Object b;

    public vw(ke1 ke1Var) {
        ke1Var.getClass();
        this.b = ke1Var;
    }

    public static int c(a73 a73Var, int i) {
        String strB = a73.b(a73Var, "Retry-After");
        if (strB == null) {
            return i;
        }
        Pattern patternCompile = Pattern.compile("\\d+");
        patternCompile.getClass();
        if (!patternCompile.matcher(strB).matches()) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strB);
        numValueOf.getClass();
        return numValueOf.intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.s53 a(defpackage.a73 r11, defpackage.oe r12) throws java.net.ProtocolException {
        /*
            Method dump skipped, instruction units count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vw.a(a73, oe):s53");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean b(java.io.IOException r3, defpackage.q13 r4, defpackage.s53 r5, boolean r6) {
        /*
            r2 = this;
            java.lang.Object r2 = r2.b
            sh2 r2 = (defpackage.sh2) r2
            boolean r2 = r2.f
            r5 = 0
            if (r2 != 0) goto Lb
            goto L9d
        Lb:
            if (r6 == 0) goto L12
            boolean r2 = r3 instanceof java.io.FileNotFoundException
            if (r2 == 0) goto L12
            return r5
        L12:
            boolean r2 = r3 instanceof java.net.ProtocolException
            if (r2 == 0) goto L17
            return r5
        L17:
            boolean r2 = r3 instanceof java.io.InterruptedIOException
            if (r2 == 0) goto L22
            boolean r2 = r3 instanceof java.net.SocketTimeoutException
            if (r2 == 0) goto L9d
            if (r6 != 0) goto L9d
            goto L35
        L22:
            boolean r2 = r3 instanceof javax.net.ssl.SSLHandshakeException
            if (r2 == 0) goto L30
            java.lang.Throwable r2 = r3.getCause()
            boolean r2 = r2 instanceof java.security.cert.CertificateException
            if (r2 == 0) goto L30
            goto L9d
        L30:
            boolean r2 = r3 instanceof javax.net.ssl.SSLPeerUnverifiedException
            if (r2 == 0) goto L35
            return r5
        L35:
            ux0 r2 = r4.g
            r2.getClass()
            int r3 = r2.f
            r4 = 1
            if (r3 != 0) goto L49
            int r6 = r2.g
            if (r6 != 0) goto L49
            int r6 = r2.h
            if (r6 != 0) goto L49
            r2 = r5
            goto L9b
        L49:
            n93 r6 = r2.i
            if (r6 == 0) goto L4e
            goto L96
        L4e:
            r6 = 0
            if (r3 > r4) goto L81
            int r3 = r2.g
            if (r3 > r4) goto L81
            int r3 = r2.h
            if (r3 <= 0) goto L5a
            goto L81
        L5a:
            q13 r3 = r2.c
            t13 r3 = r3.h
            if (r3 != 0) goto L61
            goto L81
        L61:
            monitor-enter(r3)
            int r0 = r3.l     // Catch: java.lang.Throwable -> L7e
            if (r0 == 0) goto L68
            monitor-exit(r3)
            goto L81
        L68:
            n93 r0 = r3.b     // Catch: java.lang.Throwable -> L7e
            z6 r0 = r0.a     // Catch: java.lang.Throwable -> L7e
            ih1 r0 = r0.h     // Catch: java.lang.Throwable -> L7e
            z6 r1 = r2.b     // Catch: java.lang.Throwable -> L7e
            ih1 r1 = r1.h     // Catch: java.lang.Throwable -> L7e
            boolean r0 = defpackage.k74.a(r0, r1)     // Catch: java.lang.Throwable -> L7e
            if (r0 != 0) goto L7a
            monitor-exit(r3)
            goto L81
        L7a:
            n93 r6 = r3.b     // Catch: java.lang.Throwable -> L7e
            monitor-exit(r3)
            goto L81
        L7e:
            r2 = move-exception
            monitor-exit(r3)
            throw r2
        L81:
            if (r6 == 0) goto L87
            r2.i = r6
        L85:
            r2 = r4
            goto L9b
        L87:
            y75 r3 = r2.d
            if (r3 == 0) goto L92
            boolean r3 = r3.g()
            if (r3 != r4) goto L92
            goto L96
        L92:
            v6 r2 = r2.e
            if (r2 != 0) goto L97
        L96:
            goto L85
        L97:
            boolean r2 = r2.w()
        L9b:
            if (r2 != 0) goto L9e
        L9d:
            return r5
        L9e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vw.b(java.io.IOException, q13, s53, boolean):boolean");
    }

    @Override // defpackage.hm1
    public final a73 intercept(gm1 gm1Var) {
        boolean z;
        c73 c73Var;
        SSLSocketFactory sSLSocketFactory;
        jh2 jh2Var;
        p00 p00Var;
        switch (this.a) {
            case 0:
                ke1 ke1Var = (ke1) this.b;
                v13 v13Var = (v13) gm1Var;
                s53 s53Var = v13Var.e;
                r53 r53VarA = s53Var.a();
                ih1 ih1Var = s53Var.a;
                ge1 ge1Var = s53Var.c;
                v53 v53Var = s53Var.d;
                long j = -1;
                if (v53Var != null) {
                    e72 e72VarB = v53Var.b();
                    if (e72VarB != null) {
                        r53VarA.b("Content-Type", e72VarB.a);
                    }
                    long jA = v53Var.a();
                    if (jA != -1) {
                        r53VarA.b("Content-Length", String.valueOf(jA));
                        r53VarA.c.y("Transfer-Encoding");
                    } else {
                        r53VarA.b("Transfer-Encoding", "chunked");
                        r53VarA.c.y("Content-Length");
                    }
                }
                if (ge1Var.a("Host") == null) {
                    z = false;
                    r53VarA.b("Host", k74.u(ih1Var, false));
                } else {
                    z = false;
                }
                if (ge1Var.a("Connection") == null) {
                    r53VarA.b("Connection", "Keep-Alive");
                }
                if (ge1Var.a("Accept-Encoding") == null && ge1Var.a("Range") == null) {
                    r53VarA.b("Accept-Encoding", "gzip");
                    z = true;
                }
                ke1Var.getClass();
                ih1Var.getClass();
                if (ge1Var.a("User-Agent") == null) {
                    r53VarA.b("User-Agent", "okhttp/4.12.0");
                }
                a73 a73VarB = v13Var.b(r53VarA.a());
                ge1 ge1Var2 = a73VarB.f;
                dh1.b(ke1Var, ih1Var, ge1Var2);
                y63 y63VarD = a73VarB.d();
                y63VarD.a = s53Var;
                if (z && "gzip".equalsIgnoreCase(a73.b(a73VarB, "Content-Encoding")) && dh1.a(a73VarB) && (c73Var = a73VarB.g) != null) {
                    jd1 jd1Var = new jd1(c73Var.h());
                    te2 te2VarC = ge1Var2.c();
                    te2VarC.y("Content-Encoding");
                    te2VarC.y("Content-Length");
                    y63VarD.f = te2VarC.q().c();
                    y63VarD.g = new w13(a73.b(a73VarB, "Content-Type"), j, new m13(jd1Var), 0);
                }
                return y63VarD.a();
            default:
                v13 v13Var2 = (v13) gm1Var;
                s53 s53Var2 = v13Var2.e;
                q13 q13Var = v13Var2.a;
                List listY = cw0.a;
                a73 a73Var = null;
                int i = 0;
                s53 s53VarA = s53Var2;
                while (true) {
                    boolean z2 = true;
                    while (true) {
                        s53VarA.getClass();
                        if (q13Var.i != null) {
                            xw.p("Check failed.");
                            return null;
                        }
                        synchronized (q13Var) {
                            try {
                                if (q13Var.k) {
                                    throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                                }
                                if (q13Var.j) {
                                    throw new IllegalStateException("Check failed.");
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (z2) {
                            u13 u13Var = q13Var.c;
                            ih1 ih1Var2 = s53VarA.a;
                            sh2 sh2Var = q13Var.a;
                            if (ih1Var2.j) {
                                SSLSocketFactory sSLSocketFactory2 = sh2Var.o;
                                if (sSLSocketFactory2 == null) {
                                    xw.p("CLEARTEXT-only client");
                                    return null;
                                }
                                jh2 jh2Var2 = sh2Var.s;
                                p00Var = sh2Var.t;
                                sSLSocketFactory = sSLSocketFactory2;
                                jh2Var = jh2Var2;
                            } else {
                                sSLSocketFactory = null;
                                jh2Var = null;
                                p00Var = null;
                            }
                            q13Var.g = new ux0(u13Var, new z6(ih1Var2.d, ih1Var2.e, sh2Var.k, sh2Var.n, sSLSocketFactory, jh2Var, p00Var, sh2Var.m, sh2Var.r, sh2Var.q, sh2Var.l), q13Var);
                        }
                        try {
                            if (q13Var.m) {
                                throw new IOException("Canceled");
                            }
                            try {
                                a73 a73VarB2 = v13Var2.b(s53VarA);
                                if (a73Var != null) {
                                    y63 y63VarD2 = a73VarB2.d();
                                    y63 y63VarD3 = a73Var.d();
                                    y63VarD3.g = null;
                                    a73 a73VarA = y63VarD3.a();
                                    if (a73VarA.g != null) {
                                        throw new IllegalArgumentException("priorResponse.body != null");
                                    }
                                    y63VarD2.j = a73VarA;
                                    a73VarB2 = y63VarD2.a();
                                }
                                a73Var = a73VarB2;
                                s53VarA = a(a73Var, q13Var.i);
                                if (s53VarA == null) {
                                    q13Var.g(false);
                                    return a73Var;
                                }
                                c73 c73Var2 = a73Var.g;
                                if (c73Var2 != null) {
                                    k74.c(c73Var2);
                                }
                                i++;
                                if (i > 20) {
                                    throw new ProtocolException("Too many follow-up requests: " + i);
                                }
                                q13Var.g(true);
                            } catch (IOException e) {
                                if (!b(e, q13Var, s53VarA, !(e instanceof qb0))) {
                                    Iterator it = listY.iterator();
                                    while (it.hasNext()) {
                                        sg0.f(e, (Exception) it.next());
                                    }
                                    throw e;
                                }
                                listY = l50.Y(listY, e);
                                q13Var.g(true);
                                z2 = false;
                            } catch (o93 e2) {
                                if (!b(e2.b, q13Var, s53VarA, false)) {
                                    IOException iOException = e2.a;
                                    iOException.getClass();
                                    Iterator it2 = listY.iterator();
                                    while (it2.hasNext()) {
                                        sg0.f(iOException, (Exception) it2.next());
                                    }
                                    throw iOException;
                                }
                                listY = l50.Y(listY, e2.a);
                                q13Var.g(true);
                                z2 = false;
                            }
                        } catch (Throwable th2) {
                            q13Var.g(true);
                            throw th2;
                        }
                        z2 = false;
                    }
                }
                break;
        }
    }

    public vw(sh2 sh2Var) {
        sh2Var.getClass();
        this.b = sh2Var;
    }
}
