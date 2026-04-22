package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class x64 extends UrlResponseInfo {
    public final List a;
    public final int b;
    public final String c;
    public final String d;
    public final String e = "";
    public final AtomicLong f = new AtomicLong(0);
    public final w64 g;

    public x64(ArrayList arrayList, int i, String str, List list, String str2) {
        this.a = Collections.unmodifiableList(arrayList);
        this.b = i;
        this.c = str;
        this.g = new w64(Collections.unmodifiableList(list));
        this.d = str2;
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final Map getAllHeaders() {
        return this.g.getAsMap();
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final List getAllHeadersAsList() {
        return this.g.a;
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final int getHttpStatusCode() {
        return this.b;
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final String getHttpStatusText() {
        return this.c;
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final String getNegotiatedProtocol() {
        return this.d;
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final String getProxyServer() {
        return this.e;
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final long getReceivedByteCount() {
        return this.f.get();
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final String getUrl() {
        return (String) this.a.get(r1.size() - 1);
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final List getUrlChain() {
        return this.a;
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String url = getUrl();
        String string = this.a.toString();
        String string2 = this.g.a.toString();
        long j = this.f.get();
        StringBuilder sbT = pk4.t("UrlResponseInfo@[", hexString, "][", url, "]: urlChain = ");
        sbT.append(string);
        sbT.append(", httpStatus = ");
        sbT.append(this.b);
        sbT.append(" ");
        pk4.u(sbT, this.c, ", headers = ", string2, ", wasCached = false, negotiatedProtocol = ");
        pk4.u(sbT, this.d, ", proxyServer= ", this.e, ", receivedByteCount = ");
        sbT.append(j);
        return sbT.toString();
    }

    @Override // org.chromium.net.UrlResponseInfo
    public final boolean wasCached() {
        return false;
    }
}
