package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oo1 implements yo1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ xo1 b;

    public /* synthetic */ oo1(xo1 xo1Var, int i) {
        this.a = i;
        this.b = xo1Var;
    }

    @Override // defpackage.yo1
    /* JADX INFO: renamed from: run */
    public final void mo20run() throws IOException {
        List list;
        Network network = null;
        int i = 0;
        switch (this.a) {
            case 0:
                xo1 xo1Var = this.b;
                uo1 uo1Var = xo1Var.a;
                if (xo1Var.q == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                String headerField = "http/1.1";
                int i2 = 0;
                while (true) {
                    String headerFieldKey = xo1Var.q.getHeaderFieldKey(i2);
                    if (headerFieldKey == null) {
                        int responseCode = xo1Var.q.getResponseCode();
                        x64 x64Var = new x64(new ArrayList(xo1Var.e), responseCode, xo1Var.q.getResponseMessage(), Collections.unmodifiableList(arrayList), headerField);
                        if (responseCode >= 300 && responseCode < 400 && (list = (List) x64Var.g.getAsMap().get("location")) != null) {
                            xo1Var.g(1, 2, new ya0(xo1Var, (String) list.get(0), x64Var, 6));
                            return;
                        }
                        xo1Var.o = x64Var;
                        xo1Var.e();
                        HttpURLConnection httpURLConnection = xo1Var.q;
                        int i3 = 14;
                        if (responseCode >= 400) {
                            InputStream errorStream = httpURLConnection.getErrorStream();
                            xo1Var.n = errorStream != null ? errorStream instanceof FileInputStream ? ((FileInputStream) errorStream).getChannel() : new bl1(errorStream) : null;
                            uo1Var.getClass();
                            uo1Var.b(new g7(i3, uo1Var), "onResponseStarted");
                            return;
                        }
                        InputStream inputStream = httpURLConnection.getInputStream();
                        xo1Var.n = inputStream instanceof FileInputStream ? ((FileInputStream) inputStream).getChannel() : new bl1(inputStream);
                        uo1Var.getClass();
                        uo1Var.b(new g7(i3, uo1Var), "onResponseStarted");
                        return;
                    }
                    if ("X-Android-Selected-Transport".equalsIgnoreCase(headerFieldKey)) {
                        headerField = xo1Var.q.getHeaderField(i2);
                    }
                    if (!headerFieldKey.startsWith("X-Android")) {
                        arrayList.add(new AbstractMap.SimpleEntry(headerFieldKey, xo1Var.q.getHeaderField(i2)));
                    }
                    i2++;
                }
                break;
            default:
                xo1 xo1Var2 = this.b;
                if (xo1Var2.f.get() == 8) {
                    return;
                }
                URL url = new URL(xo1Var2.m);
                HttpURLConnection httpURLConnection2 = xo1Var2.q;
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                    xo1Var2.q = null;
                }
                long j = xo1Var2.v;
                if (j == -1) {
                    xo1Var2.q = (HttpURLConnection) url.openConnection();
                } else {
                    Network[] allNetworks = ((ConnectivityManager) xo1Var2.s.g.getSystemService("connectivity")).getAllNetworks();
                    int length = allNetworks.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 < length) {
                            Network network2 = allNetworks[i4];
                            if (network2.getNetworkHandle() == j) {
                                network = network2;
                            } else {
                                i4++;
                            }
                        }
                    }
                    if (network == null) {
                        throw new xe2();
                    }
                    xo1Var2.q = (HttpURLConnection) network.openConnection(url);
                }
                xo1Var2.q.setInstanceFollowRedirects(false);
                if (!xo1Var2.d.containsKey("User-Agent")) {
                    xo1Var2.d.put("User-Agent", xo1Var2.c);
                }
                for (Map.Entry entry : xo1Var2.d.entrySet()) {
                    xo1Var2.q.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                xo1Var2.q.setRequestMethod(xo1Var2.i);
                m64 m64Var = xo1Var2.j;
                if (m64Var != null) {
                    vo1 vo1Var = new vo1(xo1Var2, xo1Var2.k, xo1Var2.b, xo1Var2.q, m64Var);
                    xo1Var2.r = vo1Var;
                    vo1Var.b(new io1(vo1Var, xo1Var2.e.size() == 1, i), "start");
                    return;
                } else {
                    xo1Var2.l = 10;
                    xo1Var2.q.connect();
                    xo1Var2.l = 13;
                    xo1Var2.d(new no1(xo1Var2, new oo1(xo1Var2, i), 2), "fireGetHeaders");
                    return;
                }
        }
    }
}
