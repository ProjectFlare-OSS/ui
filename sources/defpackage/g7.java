package defpackage;

import android.content.ClipData;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.preference.Preference;
import com.google.android.material.internal.CheckableImageButton;
import com.google.firebase.crashlytics.CrashlyticsRegistrar;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponentDeferredProxy;
import com.google.firebase.crashlytics.internal.CrashlyticsRemoteConfigListener;
import com.google.firebase.crashlytics.internal.RemoteConfigDeferredProxy;
import com.google.firebase.crashlytics.internal.common.SessionReportingCoordinator;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorker;
import com.tombayley.volumepanel.app.ui.permissions.PermissionActivity;
import com.tombayley.volumepanel.service.MyAccessibilityService;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g7 implements xu2, o0, du3, tg2, xm0, t80, fe0, yo1, ki2, k20 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g7(m00 m00Var, m43 m43Var) {
        this.a = 21;
        this.b = m00Var;
    }

    @Override // defpackage.k20
    public void a() {
        qq3 qq3Var = (qq3) this.b;
        CheckableImageButton checkableImageButton = qq3Var.d;
        ll0.R(checkableImageButton, qq3Var.i, checkableImageButton.getContentDescription());
    }

    @Override // defpackage.fe0
    public Object b(gx3 gx3Var) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 10:
                return CrashlyticsWorker.lambda$submitTaskOnSuccess$5((du3) obj, gx3Var);
            default:
                return Boolean.valueOf(((SessionReportingCoordinator) obj).onReportSendComplete(gx3Var));
        }
    }

    @Override // defpackage.o0
    public void c(q7 q7Var) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 1:
                q7Var.n();
                ((gj0) obj).run();
                break;
            case 2:
                q7Var.n();
                ((f62) obj).run();
                break;
            case 11:
                q7Var.n();
                ((ma) obj).run();
                break;
            case 16:
                q7Var.n();
                ((d5) obj).run();
                break;
            case 18:
                tq tqVar = (tq) obj;
                q7Var.n();
                MyAccessibilityService myAccessibilityService = MyAccessibilityService.z;
                int i2 = tq.B;
                Intent intentPutExtra = new Intent(tqVar, (Class<?>) PermissionActivity.class).putExtra("extra_permissions", ei4.e(vr2.a));
                intentPutExtra.getClass();
                z34.P(tqVar, intentPutExtra, 1, 2);
                break;
            case 20:
                ((mt3) obj).run();
                q7Var.n();
                break;
            case 24:
                q7Var.n();
                ((ma) obj).run();
                break;
            case 25:
                ((n24) obj).run();
                break;
            default:
                q7Var.n();
                ((ra) obj).run();
                break;
        }
    }

    @Override // defpackage.xu2
    public void d(Preference preference) {
        j7 j7Var = (j7) this.b;
        q74.X(j7Var.V(), new d5(2, j7Var));
    }

    @Override // defpackage.xm0
    public void e(az2 az2Var) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 8:
                ((CrashlyticsNativeComponentDeferredProxy) obj).lambda$new$0(az2Var);
                break;
            default:
                RemoteConfigDeferredProxy.lambda$setupListener$0((CrashlyticsRemoteConfigListener) obj, az2Var);
                break;
        }
    }

    public n00 f(s15 s15Var) throws IOException {
        o00 o00Var = (o00) this.b;
        URL url = (URL) s15Var.b;
        String strE = wx4.E("CctTransportBackend");
        if (Log.isLoggable(strE, 4)) {
            Log.i(strE, String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(o00Var.g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.3.0 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = (String) s15Var.d;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    wa1 wa1Var = o00Var.a;
                    yn ynVar = (yn) s15Var.c;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    up1 up1Var = (up1) wa1Var.b;
                    tq1 tq1Var = new tq1(bufferedWriter, up1Var.a, up1Var.b, up1Var.c, up1Var.d);
                    tq1Var.h(ynVar);
                    tq1Var.j();
                    tq1Var.b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer numValueOf = Integer.valueOf(responseCode);
                    String strE2 = wx4.E("CctTransportBackend");
                    if (Log.isLoggable(strE2, 4)) {
                        Log.i(strE2, String.format("Status Code: %d", numValueOf));
                    }
                    wx4.w("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    wx4.w("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new n00(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new n00(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            n00 n00Var = new n00(responseCode, null, qo.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return n00Var;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (ConnectException e) {
            e = e;
            wx4.x("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new n00(500, null, 0L);
        } catch (UnknownHostException e2) {
            e = e2;
            wx4.x("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new n00(500, null, 0L);
        } catch (IOException e3) {
            e = e3;
            wx4.x("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new n00(400, null, 0L);
        } catch (lw0 e4) {
            e = e4;
            wx4.x("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new n00(400, null, 0L);
        }
    }

    public void g() {
        e91 e91Var = (e91) this.b;
        synchronized (fo3.c) {
            List list = fo3.h;
            list.getClass();
            ArrayList arrayList = new ArrayList(m50.E(list, 10));
            boolean z = false;
            for (Object obj : list) {
                boolean z2 = true;
                if (!z && um1.d(obj, e91Var)) {
                    z = true;
                    z2 = false;
                }
                if (z2) {
                    arrayList.add(obj);
                }
            }
            fo3.h = arrayList;
        }
    }

    @Override // defpackage.tg2
    public Object h() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 6:
                Constructor constructor = (Constructor) obj;
                try {
                    return constructor.newInstance(null);
                } catch (IllegalAccessException e) {
                    t83 t83Var = b43.a;
                    ki4.m("Unexpected IllegalAccessException occurred (Gson 2.13.2). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
                    return null;
                } catch (InstantiationException e2) {
                    throw new RuntimeException("Failed to invoke constructor '" + b43.b(constructor) + "' with no args", e2);
                } catch (InvocationTargetException e3) {
                    ki4.m("Failed to invoke constructor '" + b43.b(constructor) + "' with no args", e3.getCause());
                    return null;
                }
            default:
                Class cls = (Class) obj;
                try {
                    return q54.a.a(cls);
                } catch (Exception e4) {
                    throw new RuntimeException("Unable to create instance of " + cls + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e4);
                }
        }
    }

    public boolean i(b93 b93Var, int i, Bundle bundle) {
        rd0 b93Var2;
        wi wiVar = (wi) this.b;
        int i2 = Build.VERSION.SDK_INT;
        int i3 = 0;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((wk1) b93Var.b).d();
                Parcelable parcelable = (Parcelable) ((wk1) b93Var.b).g();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        wk1 wk1Var = (wk1) b93Var.b;
        ClipData clipData = new ClipData(wk1Var.getDescription(), new ClipData.Item(wk1Var.c()));
        if (i2 >= 31) {
            b93Var2 = new b93(clipData, 2);
        } else {
            sd0 sd0Var = new sd0(i3);
            sd0Var.b = clipData;
            sd0Var.c = 2;
            b93Var2 = sd0Var;
        }
        b93Var2.b(wk1Var.f());
        b93Var2.setExtras(bundle);
        return s94.j(wiVar, b93Var2.build()) == null;
    }

    public void j(y75 y75Var) {
        b7 b7Var = (b7) this.b;
        Exception exc = new Exception("Consent info update failed: " + y75Var.b + " " + ((String) y75Var.c));
        Log.e("VolumeStyles", "", exc);
        FirebaseCrashlytics.getInstance().recordException(exc);
        b7Var.invoke();
    }

    @Override // defpackage.ki2
    public void onComplete(gx3 gx3Var) {
        jo2 jo2Var = (jo2) this.b;
        gx3Var.getClass();
        if (gx3Var.i()) {
            Objects.toString(gx3Var.g());
        }
        mk5.T(cb1.a, null, new d7(jo2Var, null, 1), 3);
    }

    @Override // defpackage.yo1
    /* JADX INFO: renamed from: run */
    public void mo20run() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 13:
                ((m64) obj).close();
                break;
            default:
                uo1 uo1Var = (uo1) obj;
                xo1 xo1Var = uo1Var.d;
                if (xo1Var.f.compareAndSet(1, 4)) {
                    uo1Var.a.onResponseStarted(xo1Var, xo1Var.o);
                }
                break;
        }
    }

    @Override // defpackage.du3
    public gx3 then(Object obj) {
        return wx4.A((wa0) this.b);
    }

    @Override // defpackage.t80
    public Object x(q7 q7Var) {
        return ((CrashlyticsRegistrar) this.b).buildCrashlytics(q7Var);
    }

    public /* synthetic */ g7(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}
