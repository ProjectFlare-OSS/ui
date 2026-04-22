package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.net.CronetException;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mh2 extends UrlRequest.Callback {
    public final ai3 e;
    public final AtomicBoolean f;
    public final AtomicBoolean g;
    public final ArrayBlockingQueue h;
    public final ai3 i;
    public final long j;
    public final ArrayList k;
    public final u11 l;
    public volatile UrlRequest m;

    public mh2(long j) {
        u11 u11Var = y25.b;
        this.e = new ai3();
        this.f = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
        this.h = new ArrayBlockingQueue(2);
        this.i = new ai3();
        this.k = new ArrayList();
        mk5.o(j >= 0);
        if (j == 0) {
            this.j = 2147483647L;
        } else {
            this.j = j;
        }
        this.l = u11Var;
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onCanceled(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        this.g.set(true);
        this.h.add(new kh2(4, null));
        IOException iOException = new IOException("The request was canceled!");
        this.i.n(iOException);
        this.e.n(iOException);
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onFailed(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, CronetException cronetException) {
        if (this.i.n(cronetException) && this.e.n(cronetException)) {
            return;
        }
        this.h.add(new kh2(3, cronetException));
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onReadCompleted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer) {
        this.h.add(new kh2(1, null));
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onRedirectReceived(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, String str) {
        this.l.getClass();
        this.k.add(urlResponseInfo);
        if (urlResponseInfo.getUrlChain().size() <= 16) {
            urlRequest.followRedirect();
            return;
        }
        urlRequest.cancel();
        StringBuilder sb = new StringBuilder(String.valueOf(17).length() + 29);
        sb.append("Too many follow-up requests: 17");
        ProtocolException protocolException = new ProtocolException(sb.toString());
        this.i.n(protocolException);
        this.e.n(protocolException);
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onResponseStarted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        this.m = urlRequest;
        if (!this.i.m(urlResponseInfo)) {
            ki4.i();
        } else {
            if (this.e.m(new lh2(this))) {
                return;
            }
            ki4.i();
        }
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onSucceeded(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        this.h.add(new kh2(2, null));
    }
}
