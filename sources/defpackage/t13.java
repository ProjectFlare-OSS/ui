package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class t13 extends lg1 {
    public final n93 b;
    public Socket c;
    public Socket d;
    public vd1 e;
    public wy2 f;
    public tg1 g;
    public m13 h;
    public l13 i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public int o;
    public final ArrayList p;
    public long q;

    public t13(u13 u13Var, n93 n93Var) {
        u13Var.getClass();
        n93Var.getClass();
        this.b = n93Var;
        this.o = 1;
        this.p = new ArrayList();
        this.q = Long.MAX_VALUE;
    }

    public static void d(sh2 sh2Var, n93 n93Var, IOException iOException) {
        sh2Var.getClass();
        n93Var.getClass();
        iOException.getClass();
        if (n93Var.b.type() != Proxy.Type.DIRECT) {
            z6 z6Var = n93Var.a;
            z6Var.g.connectFailed(z6Var.h.g(), n93Var.b.address(), iOException);
        }
        io2 io2Var = sh2Var.A;
        synchronized (io2Var) {
            ((LinkedHashSet) io2Var.b).add(n93Var);
        }
    }

    @Override // defpackage.lg1
    public final synchronized void a(tg1 tg1Var, ci3 ci3Var) {
        ci3Var.getClass();
        this.o = (ci3Var.a & 16) != 0 ? ci3Var.b[4] : Integer.MAX_VALUE;
    }

    @Override // defpackage.lg1
    public final void b(ah1 ah1Var) {
        ah1Var.c(8, null);
    }

    public final void c(int i, int i2, int i3, boolean z, wy wyVar) throws Throwable {
        n93 n93Var;
        if (this.f != null) {
            xw.p("already connected");
            return;
        }
        List list = this.b.a.j;
        sb0 sb0Var = new sb0(list);
        z6 z6Var = this.b.a;
        if (z6Var.c == null) {
            if (!list.contains(rb0.f)) {
                throw new o93(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.b.a.h.d;
            us2 us2Var = us2.a;
            if (!us2.a.h(str)) {
                throw new o93(new UnknownServiceException(s82.q("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (z6Var.i.contains(wy2.f)) {
            throw new o93(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        o93 o93Var = null;
        do {
            try {
                n93 n93Var2 = this.b;
                if (n93Var2.a.c != null && n93Var2.b.type() == Proxy.Type.HTTP) {
                    f(i, i2, i3, wyVar);
                    if (this.c == null) {
                    }
                    n93Var = this.b;
                    if (n93Var.a.c == null && n93Var.b.type() == Proxy.Type.HTTP && this.c == null) {
                        throw new o93(new ProtocolException("Too many tunnel connections attempted: 21"));
                    }
                    this.q = System.nanoTime();
                    return;
                }
                e(i, i2, wyVar);
                g(sb0Var, wyVar);
                this.b.c.getClass();
                n93Var = this.b;
                if (n93Var.a.c == null) {
                }
                this.q = System.nanoTime();
                return;
            } catch (IOException e) {
                Socket socket = this.d;
                if (socket != null) {
                    k74.d(socket);
                }
                Socket socket2 = this.c;
                if (socket2 != null) {
                    k74.d(socket2);
                }
                this.d = null;
                this.c = null;
                this.h = null;
                this.i = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.o = 1;
                this.b.c.getClass();
                if (o93Var == null) {
                    o93Var = new o93(e);
                } else {
                    sg0.f(o93Var.a, e);
                    o93Var.b = e;
                }
                if (!z) {
                    throw o93Var;
                }
                sb0Var.c = true;
                if (!sb0Var.b) {
                    throw o93Var;
                }
                if (e instanceof ProtocolException) {
                    throw o93Var;
                }
                if (e instanceof InterruptedIOException) {
                    throw o93Var;
                }
                if ((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) {
                    throw o93Var;
                }
                if (e instanceof SSLPeerUnverifiedException) {
                    throw o93Var;
                }
            }
        } while (e instanceof SSLException);
        throw o93Var;
    }

    public final void e(int i, int i2, wy wyVar) throws IOException {
        Socket socketCreateSocket;
        n93 n93Var = this.b;
        Proxy proxy = n93Var.b;
        z6 z6Var = n93Var.a;
        Proxy.Type type = proxy.type();
        int i3 = type == null ? -1 : r13.a[type.ordinal()];
        if (i3 == 1 || i3 == 2) {
            socketCreateSocket = z6Var.b.createSocket();
            socketCreateSocket.getClass();
        } else {
            socketCreateSocket = new Socket(proxy);
        }
        this.c = socketCreateSocket;
        this.b.c.getClass();
        socketCreateSocket.setSoTimeout(i2);
        try {
            us2 us2Var = us2.a;
            us2.a.e(socketCreateSocket, this.b.c, i);
            try {
                Logger logger = th2.a;
                ro3 ro3Var = new ro3(socketCreateSocket);
                InputStream inputStream = socketCreateSocket.getInputStream();
                inputStream.getClass();
                this.h = new m13(new mm(ro3Var, new mm(inputStream, ro3Var)));
                ro3 ro3Var2 = new ro3(socketCreateSocket);
                OutputStream outputStream = socketCreateSocket.getOutputStream();
                outputStream.getClass();
                this.i = new l13(new lm(ro3Var2, new lm(outputStream, ro3Var2)));
            } catch (NullPointerException e) {
                if (um1.d(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.b.c);
            connectException.initCause(e2);
            throw connectException;
        }
    }

    public final void f(int i, int i2, int i3, wy wyVar) throws IOException {
        r53 r53Var = new r53();
        n93 n93Var = this.b;
        ih1 ih1Var = n93Var.a.h;
        ih1Var.getClass();
        r53Var.a = ih1Var;
        r53Var.c("CONNECT", null);
        z6 z6Var = n93Var.a;
        r53Var.b("Host", k74.u(z6Var.h, true));
        r53Var.b("Proxy-Connection", "Keep-Alive");
        r53Var.b("User-Agent", "okhttp/4.12.0");
        s53 s53VarA = r53Var.a();
        ArrayList arrayList = new ArrayList(20);
        sg0.m("Proxy-Authenticate");
        sg0.o("OkHttp-Preemptive", "Proxy-Authenticate");
        int i4 = 0;
        while (i4 < arrayList.size()) {
            if ("Proxy-Authenticate".equalsIgnoreCase((String) arrayList.get(i4))) {
                arrayList.remove(i4);
                arrayList.remove(i4);
                i4 -= 2;
            }
            i4 += 2;
        }
        arrayList.add("Proxy-Authenticate");
        arrayList.add(bs3.i0("OkHttp-Preemptive").toString());
        z6Var.f.getClass();
        ih1 ih1Var2 = s53VarA.a;
        e(i, i2, wyVar);
        String str = "CONNECT " + k74.u(ih1Var2, true) + " HTTP/1.1";
        m13 m13Var = this.h;
        m13Var.getClass();
        l13 l13Var = this.i;
        l13Var.getClass();
        ig1 ig1Var = new ig1(null, this, m13Var, l13Var);
        m13Var.a.j().g(i2);
        l13Var.a.j().g(i3);
        ig1Var.j(s53VarA.c, str);
        ig1Var.b();
        y63 y63VarE = ig1Var.e(false);
        y63VarE.getClass();
        y63VarE.a = s53VarA;
        a73 a73VarA = y63VarE.a();
        int i5 = a73VarA.d;
        long jI = k74.i(a73VarA);
        if (jI != -1) {
            fg1 fg1VarI = ig1Var.i(jI);
            k74.s(fg1VarI, Integer.MAX_VALUE);
            fg1VarI.close();
        }
        if (i5 == 200) {
            if (m13Var.b.n() && l13Var.b.n()) {
                return;
            }
            zz0.j("TLS tunnel buffered too many bytes!");
            return;
        }
        if (i5 != 407) {
            zz0.j(pk4.k(i5, "Unexpected response code for CONNECT: "));
        } else {
            z6Var.f.getClass();
            zz0.j("Failed to authenticate with proxy");
        }
    }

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
    public final void g(sb0 sb0Var, wy wyVar) throws Throwable {
        wy2 wy2VarN = wy2.c;
        z6 z6Var = this.b.a;
        SSLSocketFactory sSLSocketFactory = z6Var.c;
        if (sSLSocketFactory == null) {
            List list = z6Var.i;
            wy2 wy2Var = wy2.f;
            boolean zContains = list.contains(wy2Var);
            Socket socket = this.c;
            if (!zContains) {
                this.d = socket;
                this.f = wy2VarN;
                return;
            } else {
                this.d = socket;
                this.f = wy2Var;
                l();
                return;
            }
        }
        SSLSocket sSLSocket = null;
        String strF = null;
        try {
            sSLSocketFactory.getClass();
            Socket socket2 = this.c;
            ih1 ih1Var = z6Var.h;
            Socket socketCreateSocket = sSLSocketFactory.createSocket(socket2, ih1Var.d, ih1Var.e, true);
            socketCreateSocket.getClass();
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                rb0 rb0VarA = sb0Var.a(sSLSocket2);
                if (rb0VarA.b) {
                    us2 us2Var = us2.a;
                    us2.a.d(sSLSocket2, z6Var.h.d, z6Var.i);
                }
                sSLSocket2.startHandshake();
                SSLSession session = sSLSocket2.getSession();
                session.getClass();
                vd1 vd1VarQ = vl5.q(session);
                HostnameVerifier hostnameVerifier = z6Var.d;
                hostnameVerifier.getClass();
                boolean zVerify = hostnameVerifier.verify(z6Var.h.d, session);
                int i = 0;
                if (!zVerify) {
                    List listA = vd1VarQ.a();
                    if (listA.isEmpty()) {
                        throw new SSLPeerUnverifiedException("Hostname " + z6Var.h.d + " not verified (no certificates)");
                    }
                    Object obj = listA.get(0);
                    obj.getClass();
                    X509Certificate x509Certificate = (X509Certificate) obj;
                    StringBuilder sb = new StringBuilder("\n              |Hostname ");
                    sb.append(z6Var.h.d);
                    sb.append(" not verified:\n              |    certificate: ");
                    p00 p00Var = p00.c;
                    sb.append(dk0.J(x509Certificate));
                    sb.append("\n              |    DN: ");
                    sb.append(x509Certificate.getSubjectDN().getName());
                    sb.append("\n              |    subjectAltNames: ");
                    sb.append(l50.X(jh2.a(x509Certificate, 7), jh2.a(x509Certificate, 2)));
                    sb.append("\n              ");
                    throw new SSLPeerUnverifiedException(cs3.C(sb.toString()));
                }
                p00 p00Var2 = z6Var.e;
                p00Var2.getClass();
                this.e = new vd1(vd1VarQ.a, vd1VarQ.b, vd1VarQ.c, new s13(p00Var2, vd1VarQ, z6Var, i));
                z6Var.h.d.getClass();
                Iterator it = p00Var2.a.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    throw new ClassCastException();
                }
                if (rb0VarA.b) {
                    us2 us2Var2 = us2.a;
                    strF = us2.a.f(sSLSocket2);
                }
                this.d = sSLSocket2;
                Logger logger = th2.a;
                ro3 ro3Var = new ro3(sSLSocket2);
                InputStream inputStream = sSLSocket2.getInputStream();
                inputStream.getClass();
                this.h = new m13(new mm(ro3Var, new mm(inputStream, ro3Var)));
                ro3 ro3Var2 = new ro3(sSLSocket2);
                OutputStream outputStream = sSLSocket2.getOutputStream();
                outputStream.getClass();
                this.i = new l13(new lm(ro3Var2, new lm(outputStream, ro3Var2)));
                if (strF != null) {
                    wy2VarN = jg0.n(strF);
                }
                this.f = wy2VarN;
                us2 us2Var3 = us2.a;
                us2.a.a(sSLSocket2);
                if (this.f == wy2.e) {
                    l();
                }
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    us2 us2Var4 = us2.a;
                    us2.a.a(sSLSocket);
                }
                if (sSLSocket != null) {
                    k74.d(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h(defpackage.z6 r9, java.util.List r10) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t13.h(z6, java.util.List):boolean");
    }

    public final boolean i(boolean z) {
        long j;
        byte[] bArr = k74.a;
        long jNanoTime = System.nanoTime();
        Socket socket = this.c;
        socket.getClass();
        Socket socket2 = this.d;
        socket2.getClass();
        this.h.getClass();
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        tg1 tg1Var = this.g;
        if (tg1Var != null) {
            synchronized (tg1Var) {
                if (tg1Var.f) {
                    return false;
                }
                if (tg1Var.n < tg1Var.m) {
                    if (jNanoTime >= tg1Var.o) {
                        return false;
                    }
                }
                return true;
            }
        }
        synchronized (this) {
            j = jNanoTime - this.q;
        }
        if (j < 10000000000L || !z) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                return !r4.b();
            } finally {
                socket2.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final tx0 j(sh2 sh2Var, v13 v13Var) throws SocketException {
        sh2Var.getClass();
        int i = v13Var.g;
        Socket socket = this.d;
        socket.getClass();
        m13 m13Var = this.h;
        m13Var.getClass();
        l13 l13Var = this.i;
        l13Var.getClass();
        tg1 tg1Var = this.g;
        if (tg1Var != null) {
            return new ug1(sh2Var, this, v13Var, tg1Var);
        }
        socket.setSoTimeout(i);
        m13Var.a.j().g(i);
        l13Var.a.j().g(v13Var.h);
        return new ig1(sh2Var, this, m13Var, l13Var);
    }

    public final synchronized void k() {
        this.j = true;
    }

    public final void l() throws SocketException {
        Socket socket = this.d;
        socket.getClass();
        m13 m13Var = this.h;
        m13Var.getClass();
        l13 l13Var = this.i;
        l13Var.getClass();
        socket.setSoTimeout(0);
        lx3 lx3Var = lx3.h;
        lx3Var.getClass();
        q7 q7Var = new q7();
        q7Var.a = lx3Var;
        q7Var.f = lg1.a;
        String str = this.b.a.h.d;
        str.getClass();
        q7Var.b = socket;
        q7Var.c = k74.g + ' ' + str;
        q7Var.d = m13Var;
        q7Var.e = l13Var;
        q7Var.f = this;
        tg1 tg1Var = new tg1(q7Var);
        this.g = tg1Var;
        ci3 ci3Var = tg1.z;
        this.o = (ci3Var.a & 16) != 0 ? ci3Var.b[4] : Integer.MAX_VALUE;
        bh1 bh1Var = tg1Var.w;
        synchronized (bh1Var) {
            try {
                if (bh1Var.d) {
                    throw new IOException("closed");
                }
                Logger logger = bh1.f;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(k74.g(">> CONNECTION " + jg1.a.b(), new Object[0]));
                }
                bh1Var.a.S(jg1.a);
                bh1Var.a.flush();
            } finally {
            }
        }
        bh1 bh1Var2 = tg1Var.w;
        ci3 ci3Var2 = tg1Var.p;
        synchronized (bh1Var2) {
            try {
                ci3Var2.getClass();
                if (bh1Var2.d) {
                    throw new IOException("closed");
                }
                bh1Var2.d(0, Integer.bitCount(ci3Var2.a) * 6, 4, 0);
                int i = 0;
                while (i < 10) {
                    boolean z = true;
                    if (((1 << i) & ci3Var2.a) == 0) {
                        z = false;
                    }
                    if (z) {
                        bh1Var2.a.writeShort(i != 4 ? i != 7 ? i : 4 : 3);
                        bh1Var2.a.writeInt(ci3Var2.b[i]);
                    }
                    i++;
                }
                bh1Var2.a.flush();
            } finally {
            }
        }
        if (tg1Var.p.a() != 65535) {
            tg1Var.w.q(0, r9 - 65535);
        }
        lx3Var.e().c(new rg1(tg1Var.c, tg1Var.x, 2), 0L);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        n93 n93Var = this.b;
        sb.append(n93Var.a.h.d);
        sb.append(':');
        sb.append(n93Var.a.h.e);
        sb.append(", proxy=");
        sb.append(n93Var.b);
        sb.append(" hostAddress=");
        sb.append(n93Var.c);
        sb.append(" cipherSuite=");
        vd1 vd1Var = this.e;
        sb.append(vd1Var != null ? vd1Var.b : "none");
        sb.append(" protocol=");
        sb.append(this.f);
        sb.append('}');
        return sb.toString();
    }
}
