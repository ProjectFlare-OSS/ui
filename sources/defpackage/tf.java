package defpackage;

import android.net.http.HttpException;
import android.net.http.UrlRequest$Callback;
import android.net.http.UrlResponseInfo;
import java.nio.ByteBuffer;
import java.util.Objects;
import org.chromium.net.CronetException;
import org.chromium.net.UrlRequest;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tf implements UrlRequest$Callback {
    public final UrlRequest.Callback a;
    public vf b;

    public tf(UrlRequest.Callback callback) {
        Objects.requireNonNull(callback, "Callback is required.");
        this.a = callback;
    }

    public final void onCanceled(android.net.http.UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        xf xfVarB = xf.b(urlResponseInfo);
        try {
            this.a.onCanceled(this.b, xfVarB);
        } finally {
            this.b.a(2, xfVarB, null);
        }
    }

    public final void onFailed(android.net.http.UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, HttpException httpException) {
        xf xfVarB = xf.b(urlResponseInfo);
        CronetException cronetExceptionF = d55.F(httpException);
        try {
            this.a.onFailed(this.b, xfVarB, cronetExceptionF);
        } finally {
            this.b.a(1, xfVarB, cronetExceptionF);
        }
    }

    public final void onReadCompleted(android.net.http.UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer) throws Exception {
        d55.q(new j(this, urlResponseInfo, byteBuffer, 1), Exception.class);
    }

    public final void onRedirectReceived(android.net.http.UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, String str) throws Exception {
        d55.q(new j(this, urlResponseInfo, str, 2), Exception.class);
    }

    public final void onResponseStarted(android.net.http.UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) throws Exception {
        d55.q(new h7(2, this, urlResponseInfo), Exception.class);
    }

    public final void onSucceeded(android.net.http.UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        xf xfVarB = xf.b(urlResponseInfo);
        try {
            this.a.onSucceeded(this.b, xfVarB);
        } finally {
            this.b.a(0, xfVarB, null);
        }
    }
}
