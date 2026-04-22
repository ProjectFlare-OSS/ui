package ads_mobile_sdk;

import defpackage.ev4;
import defpackage.sp3;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import org.chromium.net.CronetException;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gz extends UrlRequest.Callback {
    public final ByteArrayOutputStream a;
    public final WritableByteChannel b;
    public final ByteBuffer c;
    public defpackage.pz d;

    public gz(defpackage.rz rzVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.a = byteArrayOutputStream;
        this.b = Channels.newChannel(byteArrayOutputStream);
        this.c = ByteBuffer.allocateDirect(32768);
        this.d = rzVar;
    }

    public final void a(ev4 ev4Var) {
        try {
            this.b.close();
        } catch (Throwable th) {
            sp3 sp3Var = fp0.a;
            fp0.a(new fz(th));
        }
        defpackage.pz pzVar = this.d;
        if (pzVar != null && pzVar.b()) {
            pzVar.resumeWith(ev4Var);
        }
        this.d = null;
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onCanceled(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        a(new mp0("Request was cancelled", h61.CANCELLED));
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onFailed(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, CronetException cronetException) {
        urlRequest.getClass();
        cronetException.getClass();
        a(new jp0(cronetException, h61.NETWORK_ERROR, null, 4));
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onReadCompleted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer) throws IOException {
        urlRequest.getClass();
        urlResponseInfo.getClass();
        byteBuffer.getClass();
        byteBuffer.flip();
        this.b.write(byteBuffer);
        byteBuffer.clear();
        urlRequest.read(byteBuffer);
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onRedirectReceived(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, String str) {
        urlRequest.getClass();
        urlResponseInfo.getClass();
        vv0 vv0Var = new vv0();
        vv0Var.a = urlResponseInfo.getHttpStatusCode();
        vv0 vv0VarA = vv0Var.a(urlResponseInfo.getAllHeaders());
        vv0VarA.b = urlResponseInfo.getHttpStatusText();
        vv0VarA.e = str;
        a(new op0(vv0VarA.a()));
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onResponseStarted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        urlRequest.getClass();
        urlResponseInfo.getClass();
        urlRequest.read(this.c);
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onSucceeded(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        urlRequest.getClass();
        urlResponseInfo.getClass();
        vv0 vv0Var = new vv0();
        vv0Var.a = urlResponseInfo.getHttpStatusCode();
        vv0 vv0VarA = vv0Var.a(urlResponseInfo.getAllHeaders());
        vv0VarA.b = urlResponseInfo.getHttpStatusText();
        byte[] byteArray = this.a.toByteArray();
        if (byteArray != null) {
            vv0VarA.d = new wh2(byteArray);
        }
        a(new op0(vv0VarA.a()));
    }
}
