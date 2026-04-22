package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.work.impl.WorkDatabase_Impl;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.ui.panels.PanelHorizontalSmartisan;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperHorizontalSmartisan;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class l92 implements xy0, cz, sz, al2, om3, xu2, tc3 {
    public static l92 d;
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    public l92(Context context, int i) {
        this.a = i;
        switch (i) {
            case 29:
                n95.j(context);
                Resources resources = context.getResources();
                this.b = resources;
                this.c = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
                break;
            default:
                this.b = new CopyOnWriteArrayList();
                Object systemService = context.getSystemService("audio");
                systemService.getClass();
                this.c = (AudioManager) systemService;
                if (gv.d == null) {
                    gv gvVar = new gv(3);
                    gvVar.c = new di3(0);
                    gv.d = gvVar;
                }
                gv gvVar2 = gv.d;
                gvVar2.getClass();
                if (!gvVar2.b) {
                    gvVar2.b = true;
                    int i2 = Build.VERSION.SDK_INT;
                    di3 di3Var = (di3) gvVar2.c;
                    if (i2 < 33) {
                        context.registerReceiver(di3Var, gv.c(), null, null);
                    } else {
                        context.registerReceiver(di3Var, gv.c(), null, null, 2);
                    }
                    break;
                }
                break;
        }
    }

    public static void j(du1 du1Var) {
        if (du1Var.M > 0) {
            if (du1Var.G.d == au1.e && !du1Var.m() && !du1Var.n() && !du1Var.N && du1Var.D()) {
                w92 w92Var = (w92) du1Var.F.g;
                if ((w92Var.e & 256) != 0) {
                    while (w92Var != null) {
                        if ((w92Var.d & 256) != 0) {
                            w92 w92VarG = w92Var;
                            wc2 wc2Var = null;
                            while (w92VarG != null) {
                                if (w92VarG instanceof fq) {
                                    fq fqVar = (fq) w92VarG;
                                    jg0.v(fqVar, 256);
                                    fqVar.p.getClass();
                                    throw new ClassCastException();
                                }
                                if ((w92VarG.d & 256) != 0 && (w92VarG instanceof hn0)) {
                                    int i = 0;
                                    for (w92 w92Var2 = null; w92Var2 != null; w92Var2 = w92Var2.g) {
                                        if ((w92Var2.d & 256) != 0) {
                                            i++;
                                            if (i == 1) {
                                                w92VarG = w92Var2;
                                            } else {
                                                if (wc2Var == null) {
                                                    wc2Var = new wc2(new w92[16]);
                                                }
                                                if (w92VarG != null) {
                                                    wc2Var.b(w92VarG);
                                                    w92VarG = null;
                                                }
                                                wc2Var.b(w92Var2);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                w92VarG = jg0.g(wc2Var);
                            }
                        }
                        if ((w92Var.e & 256) == 0) {
                            break;
                        } else {
                            w92Var = w92Var.g;
                        }
                    }
                }
            }
            du1Var.L = false;
            wc2 wc2VarU = du1Var.u();
            Object[] objArr = wc2VarU.a;
            int i2 = wc2VarU.c;
            for (int i3 = 0; i3 < i2; i3++) {
                j((du1) objArr[i3]);
            }
        }
    }

    @Override // defpackage.om3
    public void a() {
        b44 sliderListener = ((PanelHorizontalSmartisan) this.b).getSliderListener();
        if (sliderListener != null) {
            ((bo2) sliderListener).b((o44) this.c);
        }
    }

    @Override // defpackage.om3
    public void b(int i, boolean z) {
        o44 o44Var = (o44) this.c;
        b44 sliderListener = ((PanelHorizontalSmartisan) this.b).getSliderListener();
        if (sliderListener != null) {
            ((bo2) sliderListener).a(i, o44Var);
        }
        o44Var.getClass();
    }

    @Override // defpackage.tc3
    public Object c(ec3 ec3Var, Object obj) {
        return ((e91) this.b).invoke(ec3Var, obj);
    }

    @Override // defpackage.sz
    public void cancel() {
        if (((qm) this.c).compareAndSet(1, 1)) {
            return;
        }
        ((np) this.b).invoke();
    }

    @Override // defpackage.xu2
    public void d(Preference preference) {
        ((PreferenceGroup) this.b).S = Integer.MAX_VALUE;
        jv2 jv2Var = (jv2) this.c;
        Handler handler = jv2Var.h;
        cd cdVar = jv2Var.i;
        handler.removeCallbacks(cdVar);
        handler.post(cdVar);
    }

    @Override // defpackage.om3
    public void e() {
        b44 sliderListener = ((PanelHorizontalSmartisan) this.b).getSliderListener();
        if (sliderListener != null) {
            ((bo2) sliderListener).c((o44) this.c);
        }
    }

    @Override // defpackage.al2
    public List f(Integer num) {
        List listF = ((al2) this.b).f(null);
        rn3 rn3Var = (rn3) this.c;
        int i = rn3Var.v;
        return i < 0 ? listF : l50.X(cf1.i(rn3Var, num, i, Integer.valueOf(rn3Var.D(rn3Var.b, i))), listF);
    }

    public void g(Object obj, String str) {
        int length = str.length();
        String strValueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(pk4.q(new StringBuilder(length + 1 + strValueOf.length()), str, "=", strValueOf));
    }

    @Override // defpackage.zy2
    public Object get() {
        switch (this.a) {
            case 0:
                return new k92((Context) ((ml1) this.b).a, (s15) ((b93) this.c).get());
            default:
                p14 p14Var = new p14(3);
                k14 k14Var = new k14(2);
                Object obj = ((zy2) this.b).get();
                zy2 zy2Var = (zy2) this.c;
                return new qb3(p14Var, k14Var, go.f, (pd3) obj, zy2Var);
        }
    }

    public void h(nm2 nm2Var, boolean z) {
        nm2Var.getClass();
        ((CopyOnWriteArrayList) this.b).add(nm2Var);
        if (z) {
            nm2Var.a(new zo3(((AudioManager) this.c).getRingerMode()));
        }
    }

    public void i() {
        int[] iArr = (int[]) this.b;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        this.c = null;
    }

    public void k(int i) {
        int[] iArr = (int[]) this.b;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i, 10) + 1];
            this.b = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i >= iArr.length) {
            int length = iArr.length;
            while (length <= i) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.b = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = (int[]) this.b;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    public xo l(ta0 ta0Var) throws l11 {
        String string;
        JSONArray jSONArray = ta0Var.g;
        long j = ta0Var.f;
        HashSet hashSet = new HashSet();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String string2 = jSONObject.getString("rolloutId");
                JSONArray jSONArray2 = jSONObject.getJSONArray("affectedParameterKeys");
                if (jSONArray2.length() > 1) {
                    Log.w("FirebaseRemoteConfig", String.format("Rollout has multiple affected parameter keys.Only the first key will be included in RolloutsState. rolloutId: %s, affectedParameterKeys: %s", string2, jSONArray2));
                }
                String strOptString = jSONArray2.optString(0, "");
                ta0 ta0VarC = ((ra0) this.b).c();
                String string3 = null;
                if (ta0VarC == null) {
                    string = null;
                } else {
                    try {
                        string = ta0VarC.b.getString(strOptString);
                    } catch (JSONException unused) {
                        string = null;
                    }
                }
                if (string == null) {
                    ta0 ta0VarC2 = ((ra0) this.c).c();
                    if (ta0VarC2 != null) {
                        try {
                            string3 = ta0VarC2.b.getString(strOptString);
                        } catch (JSONException unused2) {
                        }
                    }
                    string = string3 != null ? string3 : "";
                }
                int i2 = j83.a;
                vo voVar = new vo();
                if (string2 == null) {
                    throw new NullPointerException("Null rolloutId");
                }
                voVar.a = string2;
                String string4 = jSONObject.getString("variantId");
                if (string4 == null) {
                    throw new NullPointerException("Null variantId");
                }
                voVar.b = string4;
                if (strOptString == null) {
                    throw new NullPointerException("Null parameterKey");
                }
                voVar.c = strOptString;
                voVar.d = string;
                voVar.e = j;
                voVar.f = (byte) (voVar.f | 1);
                hashSet.add(voVar.a());
            } catch (JSONException e) {
                throw new l11("Exception parsing rollouts metadata to create RolloutsState.", e);
            }
        }
        return new xo(hashSet);
    }

    public File m() {
        if (((File) this.b) == null) {
            synchronized (this) {
                try {
                    if (((File) this.b) == null) {
                        String str = "PersistedInstallation." + ((a11) this.c).c() + ".json";
                        a11 a11Var = (a11) this.c;
                        a11Var.a();
                        File file = new File(a11Var.a.getNoBackupFilesDir(), str);
                        this.b = file;
                        if (file.exists()) {
                            return (File) this.b;
                        }
                        a11 a11Var2 = (a11) this.c;
                        a11Var2.a();
                        File file2 = new File(a11Var2.a.getFilesDir(), str);
                        if (file2.exists() && !file2.renameTo((File) this.b)) {
                            Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                            return file2;
                        }
                    }
                } finally {
                }
            }
        }
        return (File) this.b;
    }

    public Long n(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.b;
        x83 x83VarB = x83.b(1, "SELECT long_value FROM Preference where `key`=?");
        x83VarB.g(1, str);
        workDatabase_Impl.b();
        Cursor cursorT = w22.t(workDatabase_Impl, x83VarB);
        try {
            Long lValueOf = null;
            if (cursorT.moveToFirst() && !cursorT.isNull(0)) {
                lValueOf = Long.valueOf(cursorT.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorT.close();
            x83VarB.c();
        }
    }

    public String o(String str) {
        String str2 = (String) this.c;
        Resources resources = (Resources) this.b;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    @Override // defpackage.cz
    public void onFailure(wy wyVar, IOException iOException) {
        try {
            ((bz) this.b).p((qh2) this.c, iOException);
        } catch (Throwable th) {
            qg0.N(th);
            th.printStackTrace();
        }
    }

    @Override // defpackage.cz
    public void onResponse(wy wyVar, a73 a73Var) {
        bz bzVar = (bz) this.b;
        qh2 qh2Var = (qh2) this.c;
        try {
            try {
                bzVar.m(qh2Var, qh2Var.e(a73Var));
            } catch (Throwable th) {
                qg0.N(th);
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            qg0.N(th2);
            try {
                bzVar.p(qh2Var, th2);
            } catch (Throwable th3) {
                qg0.N(th3);
                th3.printStackTrace();
            }
        }
    }

    public void p(uo uoVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", uoVar.a);
            jSONObject.put("Status", nm4.q(uoVar.b));
            jSONObject.put("AuthToken", uoVar.c);
            jSONObject.put("RefreshToken", uoVar.d);
            jSONObject.put("TokenCreationEpochInSecs", uoVar.f);
            jSONObject.put("ExpiresInSecs", uoVar.e);
            jSONObject.put("FisError", uoVar.g);
            a11 a11Var = (a11) this.c;
            a11Var.a();
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", a11Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (fileCreateTempFile.renameTo(m())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public void q(av2 av2Var) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.b;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            ((bo0) this.c).e(av2Var);
            workDatabase_Impl.q();
        } finally {
            workDatabase_Impl.h();
        }
    }

    public void r(int i, int i2) {
        int[] iArr = (int[]) this.b;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        k(i3);
        int[] iArr2 = (int[]) this.b;
        System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
        Arrays.fill((int[]) this.b, i, i3, -1);
        ArrayList arrayList = (ArrayList) this.c;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            kq3 kq3Var = (kq3) ((ArrayList) this.c).get(size);
            int i4 = kq3Var.a;
            if (i4 >= i) {
                kq3Var.a = i4 + i2;
            }
        }
    }

    public void s(int i, int i2) {
        int[] iArr = (int[]) this.b;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        k(i3);
        int[] iArr2 = (int[]) this.b;
        System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
        int[] iArr3 = (int[]) this.b;
        Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
        ArrayList arrayList = (ArrayList) this.c;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            kq3 kq3Var = (kq3) ((ArrayList) this.c).get(size);
            int i4 = kq3Var.a;
            if (i4 >= i) {
                if (i4 < i3) {
                    ((ArrayList) this.c).remove(size);
                } else {
                    kq3Var.a = i4 - i2;
                }
            }
        }
    }

    public void t(Bundle bundle) {
        pc3 pc3Var = (pc3) this.b;
        qc3 qc3Var = pc3Var.a;
        if (!pc3Var.e) {
            pc3Var.a();
        }
        if (((dw1) qc3Var.getLifecycle()).d.compareTo(sv1.d) >= 0) {
            ms1.o(((dw1) qc3Var.getLifecycle()).d, "performRestore cannot be called when owner is ");
            return;
        }
        if (pc3Var.g) {
            xw.p("SavedStateRegistry was already restored.");
            return;
        }
        Bundle bundleX = null;
        if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
            bundleX = ow.x("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
        }
        pc3Var.f = bundleX;
        pc3Var.g = true;
    }

    public String toString() {
        int i = 0;
        switch (this.a) {
            case 5:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.c.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i < size) {
                    sb.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb.append(", ");
                    }
                    i++;
                }
                sb.append('}');
                return sb.toString();
            case 18:
                String str = "[ ";
                if (((xo3) this.b) != null) {
                    while (i < 9) {
                        str = str + ((xo3) this.b).h[i] + " ";
                        i++;
                    }
                }
                return str + "] " + ((xo3) this.b);
            default:
                return super.toString();
        }
    }

    public void u(Bundle bundle) {
        pc3 pc3Var = (pc3) this.b;
        Bundle bundleF = a74.f((gm2[]) Arrays.copyOf(new gm2[0], 0));
        Bundle bundle2 = pc3Var.f;
        if (bundle2 != null) {
            bundleF.putAll(bundle2);
        }
        synchronized (pc3Var.c) {
            for (Map.Entry entry : pc3Var.d.entrySet()) {
                String str = (String) entry.getKey();
                Bundle bundleA = ((nc3) entry.getValue()).a();
                str.getClass();
                bundleF.putBundle(str, bundleA);
            }
        }
        if (bundleF.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundleF);
    }

    public uo v() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(m());
            while (true) {
                try {
                    int i = fileInputStream.read(bArr, 0, 16384);
                    if (i < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                } finally {
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String strOptString = jSONObject.optString("Fid", null);
        int iOptInt = jSONObject.optInt("Status", 0);
        String strOptString2 = jSONObject.optString("AuthToken", null);
        String strOptString3 = jSONObject.optString("RefreshToken", null);
        long jOptLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String strOptString4 = jSONObject.optString("FisError", null);
        int i2 = uo.h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i3 = nm4.u(5)[iOptInt];
        if (i3 == 0) {
            ki4.q("Null registrationStatus");
            return null;
        }
        byte b2 = (byte) (((byte) (b | 2)) | 1);
        if (b2 == 3 && i3 != 0) {
            return new uo(strOptString, i3, strOptString2, strOptString3, jOptLong2, jOptLong, strOptString4);
        }
        StringBuilder sb = new StringBuilder();
        if (i3 == 0) {
            sb.append(" registrationStatus");
        }
        if ((b2 & 1) == 0) {
            sb.append(" expiresInSecs");
        }
        if ((b2 & 2) == 0) {
            sb.append(" tokenCreationEpochInSecs");
        }
        xw.p(nm4.j("Missing required properties:", sb));
        return null;
    }

    public /* synthetic */ l92(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ l92(int i, Object obj, Object obj2, boolean z) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ l92(int i, boolean z) {
        this.a = i;
    }

    public /* synthetic */ l92(Object obj) {
        this.a = 5;
        this.c = obj;
        this.b = new ArrayList();
    }

    public /* synthetic */ l92(int i, Object obj) {
        this.a = i;
        this.c = obj;
    }

    public l92(pc3 pc3Var) {
        this.a = 23;
        this.b = pc3Var;
        this.c = new oc3(pc3Var);
    }

    public l92(WorkDatabase_Impl workDatabase_Impl) {
        this.a = 16;
        this.b = workDatabase_Impl;
        this.c = new bo0(workDatabase_Impl, 1);
    }

    public l92(np npVar) {
        this.a = 8;
        this.b = npVar;
        this.c = new qm(0);
    }

    public l92(az2 az2Var) {
        this.a = 14;
        this.c = Collections.synchronizedMap(new HashMap());
        this.b = az2Var;
    }

    public l92(PanelHorizontalSmartisan panelHorizontalSmartisan, o44 o44Var, WrapperHorizontalSmartisan wrapperHorizontalSmartisan) {
        this.a = 11;
        this.b = panelHorizontalSmartisan;
        this.c = o44Var;
    }

    public l92(lx lxVar, hx hxVar) {
        this.a = 26;
        jx jxVar = jx.a;
        kx kxVar = kx.a;
        this.b = lxVar;
        this.c = hxVar;
    }

    public l92(int i) {
        this.a = i;
        switch (i) {
            case 7:
                this.b = new wc2(new du1[16]);
                break;
            default:
                this.b = new lc2();
                this.c = new lc2();
                break;
        }
    }
}
