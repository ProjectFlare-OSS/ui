package defpackage;

import android.app.Application;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Handler;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.crashlytics.internal.CrashlyticsRemoteConfigListener;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsTasks;
import com.tombayley.preferences.IconPreference;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.VolumeApp;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements xu2, ig0, ki2, fe0, zv3, yo1, im, si2, ob3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ j(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // defpackage.im
    public void a(View view) {
        pw2 pw2Var = (pw2) this.b;
        yy3 yy3Var = (yy3) this.c;
        Iterator it = (Iterator) this.d;
        view.getClass();
        vo2 vo2Var = (vo2) view;
        LinkedHashMap linkedHashMap = pw2Var.j;
        ut3 ut3Var = yy3Var.a;
        if (!linkedHashMap.containsKey(ut3Var)) {
            linkedHashMap.put(ut3Var, vo2Var);
            vo2Var.e();
            pw2Var.u(vo2Var, ut3Var);
        }
        pw2.t(it, pw2Var);
    }

    /* JADX WARN: Finally extract failed */
    @Override // defpackage.ob3
    public Object apply(Object obj) {
        qb3 qb3Var;
        String str;
        long jInsert;
        a02 a02Var;
        int i = this.a;
        String str2 = "bytes";
        int i2 = 6;
        int i3 = 5;
        int i4 = 4;
        int i5 = 3;
        a02 a02Var2 = a02.CACHE_FULL;
        int i6 = 2;
        Object obj2 = this.d;
        Object obj3 = this.c;
        int i7 = 0;
        qb3 qb3Var2 = (qb3) this.b;
        switch (i) {
            case 14:
                ArrayList arrayList = (ArrayList) obj3;
                cp cpVar = (cp) obj2;
                Cursor cursor = (Cursor) obj;
                while (cursor.moveToNext()) {
                    int i8 = 0;
                    long j = cursor.getLong(0);
                    boolean z = cursor.getInt(7) != 0;
                    eo eoVar = new eo(i8);
                    eoVar.i = new HashMap();
                    String string = cursor.getString(1);
                    if (string == null) {
                        ki4.q("Null transportName");
                        return null;
                    }
                    eoVar.b = string;
                    eoVar.g = Long.valueOf(cursor.getLong(i6));
                    eoVar.h = Long.valueOf(cursor.getLong(3));
                    if (z) {
                        String string2 = cursor.getString(4);
                        eoVar.f = new hw0(string2 == null ? qb3.f : new kw0(string2), cursor.getBlob(5));
                        qb3Var = qb3Var2;
                        str = str2;
                    } else {
                        String string3 = cursor.getString(4);
                        kw0 kw0Var = string3 == null ? qb3.f : new kw0(string3);
                        Cursor cursorQuery = qb3Var2.b().query("event_payloads", new String[]{str2}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
                        try {
                            ArrayList arrayList2 = new ArrayList();
                            int length = 0;
                            while (cursorQuery.moveToNext()) {
                                byte[] blob = cursorQuery.getBlob(0);
                                arrayList2.add(blob);
                                length += blob.length;
                                break;
                            }
                            byte[] bArr = new byte[length];
                            int i9 = 0;
                            int length2 = 0;
                            while (i9 < arrayList2.size()) {
                                byte[] bArr2 = (byte[]) arrayList2.get(i9);
                                qb3 qb3Var3 = qb3Var2;
                                String str3 = str2;
                                System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
                                length2 += bArr2.length;
                                i9++;
                                qb3Var2 = qb3Var3;
                                str2 = str3;
                            }
                            qb3Var = qb3Var2;
                            str = str2;
                            cursorQuery.close();
                            eoVar.f = new hw0(kw0Var, bArr);
                        } catch (Throwable th) {
                            cursorQuery.close();
                            throw th;
                        }
                    }
                    if (!cursor.isNull(6)) {
                        eoVar.d = Integer.valueOf(cursor.getInt(6));
                    }
                    if (!cursor.isNull(8)) {
                        eoVar.e = Integer.valueOf(cursor.getInt(8));
                    }
                    if (!cursor.isNull(9)) {
                        eoVar.c = cursor.getString(9);
                    }
                    if (!cursor.isNull(10)) {
                        eoVar.j = cursor.getBlob(10);
                    }
                    if (!cursor.isNull(11)) {
                        eoVar.k = cursor.getBlob(11);
                    }
                    arrayList.add(new so(j, cpVar, eoVar.c()));
                    qb3Var2 = qb3Var;
                    str2 = str;
                    i6 = 2;
                }
                return null;
            case 15:
                fo foVar = (fo) obj3;
                hw0 hw0Var = foVar.c;
                String str4 = foVar.a;
                cp cpVar2 = (cp) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long jSimpleQueryForLong = qb3Var2.b().compileStatement("PRAGMA page_size").simpleQueryForLong() * qb3Var2.b().compileStatement("PRAGMA page_count").simpleQueryForLong();
                go goVar = qb3Var2.d;
                if (jSimpleQueryForLong >= goVar.a) {
                    qb3Var2.h(1L, a02Var2, str4);
                    return -1L;
                }
                Long lC = qb3.c(sQLiteDatabase, cpVar2);
                if (lC != null) {
                    jInsert = lC.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", cpVar2.a);
                    contentValues.put("priority", Integer.valueOf(fx2.a(cpVar2.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr3 = cpVar2.b;
                    if (bArr3 != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr3, 0));
                    }
                    jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i10 = goVar.e;
                byte[] bArr4 = hw0Var.b;
                boolean z2 = bArr4.length <= i10;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(jInsert));
                contentValues2.put("transport_name", str4);
                contentValues2.put("timestamp_ms", Long.valueOf(foVar.d));
                contentValues2.put("uptime_ms", Long.valueOf(foVar.e));
                contentValues2.put("payload_encoding", hw0Var.a.a);
                contentValues2.put("code", foVar.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z2));
                contentValues2.put("payload", z2 ? bArr4 : new byte[0]);
                contentValues2.put("product_id", foVar.g);
                contentValues2.put("pseudonymous_id", foVar.h);
                contentValues2.put("experiment_ids_clear_blob", foVar.i);
                contentValues2.put("experiment_ids_encrypted_blob", foVar.j);
                long jInsert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z2) {
                    int iCeil = (int) Math.ceil(((double) bArr4.length) / ((double) i10));
                    for (int i11 = 1; i11 <= iCeil; i11++) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr4, (i11 - 1) * i10, Math.min(i11 * i10, bArr4.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(jInsert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i11));
                        contentValues3.put("bytes", bArrCopyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(foVar.f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(jInsert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(jInsert2);
            default:
                HashMap map = (HashMap) obj3;
                o14 o14Var = (o14) obj2;
                ArrayList arrayList3 = (ArrayList) o14Var.c;
                Cursor cursor2 = (Cursor) obj;
                qb3Var2.getClass();
                while (cursor2.moveToNext()) {
                    String string4 = cursor2.getString(i7);
                    int i12 = cursor2.getInt(1);
                    a02 a02Var3 = a02.REASON_UNKNOWN;
                    if (i12 != 0) {
                        if (i12 == 1) {
                            a02Var3 = a02.MESSAGE_TOO_OLD;
                        } else if (i12 == 2) {
                            a02Var = a02Var2;
                        } else if (i12 == i5) {
                            a02Var3 = a02.PAYLOAD_TOO_BIG;
                        } else if (i12 == i4) {
                            a02Var3 = a02.MAX_RETRIES_REACHED;
                        } else if (i12 == i3) {
                            a02Var3 = a02.INVALID_PAYLOD;
                        } else if (i12 == i2) {
                            a02Var3 = a02.SERVER_ERROR;
                        } else {
                            wx4.w("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i12));
                        }
                        a02Var = a02Var3;
                    } else {
                        a02Var = a02Var3;
                    }
                    long j2 = cursor2.getLong(2);
                    if (!map.containsKey(string4)) {
                        map.put(string4, new ArrayList());
                    }
                    ((List) map.get(string4)).add(new b02(j2, a02Var));
                    i2 = 6;
                    i3 = 5;
                    i4 = 4;
                    i5 = 3;
                    i7 = 0;
                }
                for (Map.Entry entry2 : map.entrySet()) {
                    int i13 = d02.c;
                    new ArrayList();
                    arrayList3.add(new d02((String) entry2.getKey(), Collections.unmodifiableList((List) entry2.getValue())));
                }
                long jB = qb3Var2.b.b();
                SQLiteDatabase sQLiteDatabaseB = qb3Var2.b();
                sQLiteDatabaseB.beginTransaction();
                try {
                    Cursor cursorRawQuery = sQLiteDatabaseB.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        cursorRawQuery.moveToNext();
                        f04 f04Var = new f04(cursorRawQuery.getLong(0), jB);
                        cursorRawQuery.close();
                        sQLiteDatabaseB.setTransactionSuccessful();
                        sQLiteDatabaseB.endTransaction();
                        o14Var.b = f04Var;
                        o14Var.d = new ab1(new rr3(qb3Var2.b().compileStatement("PRAGMA page_size").simpleQueryForLong() * qb3Var2.b().compileStatement("PRAGMA page_count").simpleQueryForLong(), go.f.a));
                        o14Var.e = (String) qb3Var2.e.get();
                        return new f40((f04) o14Var.b, Collections.unmodifiableList(arrayList3), (ab1) o14Var.d, (String) o14Var.e);
                    } catch (Throwable th2) {
                        cursorRawQuery.close();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    sQLiteDatabaseB.endTransaction();
                    throw th3;
                }
        }
    }

    @Override // defpackage.fe0
    public Object b(gx3 gx3Var) {
        URL url;
        ta0 ta0Var;
        int i = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 4:
                cb0 cb0Var = (cb0) obj3;
                gx3 gx3Var2 = (gx3) obj2;
                gx3 gx3Var3 = (gx3) obj;
                if (!gx3Var2.i()) {
                    return wx4.z(new l11("Firebase Installations failed to get installation auth token for config update listener connection.", gx3Var2.f()));
                }
                try {
                    if (!gx3Var3.i()) {
                        return wx4.z(new l11("Firebase Installations failed to get installation ID for config update listener connection.", gx3Var3.f()));
                    }
                    try {
                        url = new URL(cb0Var.c(cb0Var.n));
                        break;
                    } catch (MalformedURLException unused) {
                        Log.e("FirebaseRemoteConfig", "URL is malformed");
                        url = null;
                    }
                    HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                    cb0Var.i(httpURLConnection, (String) gx3Var3.g(), ((mo) gx3Var2.g()).a);
                    return wx4.A(httpURLConnection);
                } catch (IOException e) {
                    return wx4.z(new l11("Failed to open HTTP stream connection", e));
                }
            case 5:
                return CrashlyticsTasks.lambda$race$0((hx3) obj3, (AtomicBoolean) obj2, (vz) obj, gx3Var);
            default:
                k11 k11Var = (k11) obj3;
                gx3 gx3Var4 = (gx3) obj2;
                gx3 gx3Var5 = (gx3) obj;
                if (!gx3Var4.i() || gx3Var4.g() == null) {
                    return wx4.A(Boolean.FALSE);
                }
                ta0 ta0Var2 = (ta0) gx3Var4.g();
                return (gx3Var5.i() && (ta0Var = (ta0) gx3Var5.g()) != null && ta0Var2.c.equals(ta0Var.c)) ? wx4.A(Boolean.FALSE) : k11Var.d.d(ta0Var2).d(k11Var.b, new j11(k11Var));
        }
    }

    @Override // defpackage.zv3
    public Object c() {
        om0 om0Var = (om0) this.b;
        cp cpVar = (cp) this.c;
        fo foVar = (fo) this.d;
        qb3 qb3Var = om0Var.d;
        qb3Var.getClass();
        dx2 dx2Var = cpVar.c;
        String str = foVar.a;
        String str2 = cpVar.a;
        String strE = wx4.E("SQLiteEventStore");
        if (Log.isLoggable(strE, 3)) {
            Log.d(strE, "Storing event with priority=" + dx2Var + ", name=" + str + " for destination " + str2);
        }
        ((Long) qb3Var.d(new j(qb3Var, foVar, cpVar, 15))).getClass();
        om0Var.a.y(cpVar, 1, false);
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.xu2
    public void d(Preference preference) throws Exception {
        Locale locale;
        final int i = 2;
        final int i2 = 1;
        switch (this.a) {
            case 0:
                Preference preference2 = (Preference) this.b;
                final r rVar = (r) this.c;
                Context context = (Context) this.d;
                String str = preference2.k;
                if (str != null) {
                    final int i3 = 0;
                    switch (str.hashCode()) {
                        case -1840641639:
                            if (str.equals("translators")) {
                                d42 d42Var = new d42(context);
                                d42Var.y(R.string.translators);
                                ((wa) d42Var.c).f = "Español\n    Andrés Ulloa\n\nItaliano\n    Sergio Rosanova\n\nPolski\n    Lambada10\n\nPortuguês do Brasil\n    Chrys\n\nРу́сский\n    Игорь Иринин\n\nTürk\n    Türker Pektaş, Denizhan Yazıcı\n\nTiếng Việt\n    chumeo_di_hia";
                                d42Var.v(R.string.help_translate, new n(i3, context));
                                d42Var.t(android.R.string.cancel, null);
                                d42Var.o();
                                break;
                            }
                            break;
                        case -1816715338:
                            if (str.equals("app_language")) {
                                z61 z61VarV = rVar.V();
                                RecyclerView recyclerView = new RecyclerView(z61VarV);
                                int iO = d55.o(z61VarV, 8);
                                recyclerView.h(new fp3(iO, 0, iO));
                                recyclerView.setLayoutManager(new LinearLayoutManager(false));
                                d42 d42Var2 = new d42(z61VarV);
                                d42Var2.y(R.string.app_language);
                                ((wa) d42Var2.c).t = recyclerView;
                                d42Var2.t(android.R.string.cancel, new k(0));
                                d42Var2.u(R.string.app_theme_system, new l(i3, z61VarV, rVar));
                                ab abVarD = d42Var2.d();
                                ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList(bs3.e0("it,fr,hu,hi,cs,th,pl,zh-HK,tr,ja,en,de,ru,es,ko,zh-CN,vi,ar,in,pt,fa,pt-BR,uk,ro,nl,zh-TW", new char[]{','}));
                                int size = arrayList2.size();
                                int i4 = 0;
                                while (i4 < size) {
                                    Object obj = arrayList2.get(i4);
                                    i4++;
                                    String str2 = (String) obj;
                                    str2.getClass();
                                    char c = '-';
                                    if (bs3.O(str2, '-')) {
                                        char[] cArr = new char[i2];
                                        cArr[0] = '-';
                                        List listE0 = bs3.e0(str2, cArr);
                                        locale = new Locale((String) listE0.get(0), (String) listE0.get(i2));
                                    } else {
                                        locale = new Locale(str2);
                                    }
                                    String displayLanguage = locale.getDisplayLanguage(locale);
                                    displayLanguage.getClass();
                                    Locale locale2 = Locale.ROOT;
                                    locale2.getClass();
                                    if (displayLanguage.length() > 0) {
                                        char cCharAt = displayLanguage.charAt(0);
                                        if (Character.isLowerCase(cCharAt)) {
                                            StringBuilder sb = new StringBuilder();
                                            char titleCase = Character.toTitleCase(cCharAt);
                                            if (titleCase != Character.toUpperCase(cCharAt)) {
                                                sb.append(titleCase);
                                                i2 = 1;
                                            } else {
                                                i2 = 1;
                                                String upperCase = displayLanguage.substring(0, 1).toUpperCase(locale2);
                                                upperCase.getClass();
                                                sb.append(upperCase);
                                            }
                                            sb.append(displayLanguage.substring(i2));
                                            displayLanguage = sb.toString();
                                            c = '-';
                                        }
                                    }
                                    if (bs3.O(str2, c)) {
                                        displayLanguage = displayLanguage + " (" + str2 + ")";
                                    }
                                    arrayList.add(new lk(new mk(str2, displayLanguage)));
                                }
                                recyclerView.setAdapter(new nk(arrayList, new s15(z61VarV, rVar, abVarD, 3)));
                                abVarD.show();
                                break;
                            }
                            break;
                        case -1360467711:
                            if (str.equals("telegram")) {
                                q74.J(context, "https://t.me/joinchat/Kcx0ChlfocHjvUuzI1w0ZA");
                                break;
                            }
                            break;
                        case -1326167441:
                            if (str.equals("donate")) {
                                View viewInflate = rVar.r().inflate(R.layout.donate_dialog, (ViewGroup) null, false);
                                int i5 = R.id.donate1;
                                TextView textView = (TextView) jg0.l(viewInflate, R.id.donate1);
                                if (textView != null) {
                                    i5 = R.id.donate2;
                                    TextView textView2 = (TextView) jg0.l(viewInflate, R.id.donate2);
                                    if (textView2 != null) {
                                        i5 = R.id.donate3;
                                        TextView textView3 = (TextView) jg0.l(viewInflate, R.id.donate3);
                                        if (textView3 != null) {
                                            q70 q70Var = VolumeApp.b;
                                            Application application = rVar.V().getApplication();
                                            application.getClass();
                                            jc4 jc4VarN = ei4.n(application);
                                            textView.setText(rVar.g0(R.string.donate_small, k85.j("donate_small", jc4VarN)));
                                            textView2.setText(rVar.g0(R.string.donate_medium, k85.j("donate_medium", jc4VarN)));
                                            textView3.setText(rVar.g0(R.string.donate_large, k85.j("donate_large", jc4VarN)));
                                            d42 d42Var3 = new d42(context);
                                            ((wa) d42Var3.c).t = (LinearLayout) viewInflate;
                                            final ab abVarO = d42Var3.o();
                                            textView.setOnClickListener(new View.OnClickListener() { // from class: m
                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    int i6 = i3;
                                                    ab abVar = abVarO;
                                                    r rVar2 = rVar;
                                                    switch (i6) {
                                                        case 0:
                                                            ((MainActivity) rVar2.V()).Q.a("donate_small");
                                                            abVar.dismiss();
                                                            break;
                                                        case 1:
                                                            ((MainActivity) rVar2.V()).Q.a("donate_medium");
                                                            abVar.dismiss();
                                                            break;
                                                        default:
                                                            ((MainActivity) rVar2.V()).Q.a("donate_large");
                                                            abVar.dismiss();
                                                            break;
                                                    }
                                                }
                                            });
                                            textView2.setOnClickListener(new View.OnClickListener() { // from class: m
                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    int i6 = i2;
                                                    ab abVar = abVarO;
                                                    r rVar2 = rVar;
                                                    switch (i6) {
                                                        case 0:
                                                            ((MainActivity) rVar2.V()).Q.a("donate_small");
                                                            abVar.dismiss();
                                                            break;
                                                        case 1:
                                                            ((MainActivity) rVar2.V()).Q.a("donate_medium");
                                                            abVar.dismiss();
                                                            break;
                                                        default:
                                                            ((MainActivity) rVar2.V()).Q.a("donate_large");
                                                            abVar.dismiss();
                                                            break;
                                                    }
                                                }
                                            });
                                            textView3.setOnClickListener(new View.OnClickListener() { // from class: m
                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    int i6 = i;
                                                    ab abVar = abVarO;
                                                    r rVar2 = rVar;
                                                    switch (i6) {
                                                        case 0:
                                                            ((MainActivity) rVar2.V()).Q.a("donate_small");
                                                            abVar.dismiss();
                                                            break;
                                                        case 1:
                                                            ((MainActivity) rVar2.V()).Q.a("donate_medium");
                                                            abVar.dismiss();
                                                            break;
                                                        default:
                                                            ((MainActivity) rVar2.V()).Q.a("donate_large");
                                                            abVar.dismiss();
                                                            break;
                                                    }
                                                }
                                            });
                                        }
                                    }
                                }
                                ki4.q("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i5)));
                                break;
                            }
                            break;
                        case -934348968:
                            if (str.equals("review")) {
                                q74.I(context, "com.tombayley.volumepanel");
                                break;
                            }
                            break;
                        case 101142:
                            if (str.equals("faq")) {
                                q74.J(context, "https://tombayley.dev/apps/volume-styles/faq/");
                                break;
                            }
                            break;
                        case 96619420:
                            if (str.equals("email")) {
                                String string = context.getString(R.string.app_name);
                                string.getClass();
                                Intent intentPutExtra = new Intent("android.intent.action.SENDTO").setData(Uri.parse("mailto:")).putExtra("android.intent.extra.EMAIL", new String[]{"support@tombayley.dev"}).putExtra("android.intent.extra.SUBJECT", string).putExtra("android.intent.extra.TEXT", ll0.v(context).concat("\n\n"));
                                intentPutExtra.getClass();
                                if (intentPutExtra.resolveActivity(context.getPackageManager()) != null) {
                                    context.startActivity(intentPutExtra);
                                }
                                break;
                            }
                            break;
                        case 617438672:
                            if (str.equals("help_translate")) {
                                q74.J(context, "https://tombayley.dev/translate/");
                                break;
                            }
                            break;
                        case 874513490:
                            if (str.equals("licenses")) {
                                jg2 jg2Var = new jg2();
                                ArrayList arrayList3 = jg2Var.a;
                                arrayList3.add(new ig2("Elastic slider (Rubber Picker)", "https://github.com/Chrisvin/RubberPicker", "Jem", new dh(1)));
                                arrayList3.add(new ig2("Wave slider (MultiWaveHeader)", "https://github.com/scwang90/MultiWaveHeader", "scwang90", new dh(0)));
                                arrayList3.add(new ig2("Emoji Slider", "https://github.com/bernaferrari/EmojiSlider", "Bernardo Ferrari", new dh(0)));
                                arrayList3.add(new ig2("Volume knob (Croller)", "https://github.com/harjot-oberai/Croller", "Harjot Singh Oberai", new dh(1)));
                                try {
                                    nv1 nv1Var = new nv1(context);
                                    nv1Var.f = jg2Var;
                                    nv1Var.b().a();
                                } catch (Resources.NotFoundException e) {
                                    Log.e("VolumeStyles", "", e);
                                    FirebaseCrashlytics.getInstance().recordException(e);
                                    return;
                                }
                                break;
                            }
                            break;
                        case 926873033:
                            if (str.equals("privacy_policy")) {
                                q74.J(context, "https://tombayley.dev/apps/volume-styles/privacy-policy/");
                                break;
                            }
                            break;
                        case 1239328866:
                            if (!str.equals("add_suggestion")) {
                            }
                            break;
                        case 1812862236:
                            if (str.equals("more_apps")) {
                                q74.J(context, "https://play.google.com/store/apps/dev?id=6764162556629491345");
                                break;
                            }
                            break;
                        case 1843099179:
                            if (str.equals("app_theme")) {
                                z61 z61VarV2 = rVar.V();
                                int iOrdinal = z51.w(z61VarV2).ordinal();
                                if (iOrdinal == 0) {
                                    i = 0;
                                } else if (iOrdinal == 1) {
                                    i = 1;
                                } else if (iOrdinal != 2) {
                                    ki4.a();
                                }
                                String[] strArr = {z61VarV2.getString(R.string.app_theme_light), z61VarV2.getString(R.string.app_theme_dark), z61VarV2.getString(R.string.app_theme_system)};
                                d42 d42Var4 = new d42(z61VarV2);
                                String string2 = z61VarV2.getString(R.string.app_theme);
                                wa waVar = (wa) d42Var4.c;
                                waVar.d = string2;
                                waVar.m = true;
                                d42Var4.x(strArr, i, new n(9, z61VarV2));
                                d42Var4.t(android.R.string.cancel, new k(14));
                                d42Var4.o();
                                break;
                            }
                            break;
                        case 1931692265:
                            if (!str.equals("report_bug")) {
                            }
                            break;
                    }
                    q74.J(context, "https://feedback.tombayley.dev/volume-styles");
                }
                break;
            case 6:
                StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) this.b;
                yi1.w(styleCreatorActivity, new s15((String[]) this.c, styleCreatorActivity, (fj0) this.d, 18), 2, null);
                break;
            case 7:
                StyleCreatorActivity styleCreatorActivity2 = (StyleCreatorActivity) this.b;
                IconPreference iconPreference = (IconPreference) this.c;
                yi1.w(styleCreatorActivity2, new s15(styleCreatorActivity2, (fj0) this.d, iconPreference, 19), 1, iconPreference.k);
                break;
            default:
                MainActivity mainActivity = (MainActivity) this.b;
                n95.D(mainActivity, new jo2((SharedPreferences) this.c, mainActivity, (ut3) this.d, 27));
                break;
        }
    }

    @Override // defpackage.ki2
    public void onComplete(gx3 gx3Var) {
        SharedPreferences sharedPreferences = (SharedPreferences) this.b;
        tq tqVar = (tq) this.c;
        ps3 ps3Var = (ps3) this.d;
        gx3Var.getClass();
        if (gx3Var.i()) {
            sharedPreferences.edit().putLong("last_in_app_review_show_time", System.currentTimeMillis()).apply();
            gc5 gc5Var = FirebaseAnalytics.getInstance(tqVar).a;
            gc5Var.getClass();
            gc5Var.c(new kb5(gc5Var, null, null, "in_app_review_shown", null, false, true));
            x73 x73Var = (x73) gx3Var.g();
            if (((h25) x73Var).b) {
                wx4.A(null);
                return;
            }
            Intent intent = new Intent(tqVar, (Class<?>) PlayCoreDialogWrapperActivity.class);
            intent.putExtra("confirmation_intent", ((h25) x73Var).a);
            intent.putExtra("window_flags", tqVar.getWindow().getDecorView().getWindowSystemUiVisibility());
            intent.putExtra("result_receiver", new r65((Handler) ps3Var.c, new hx3()));
            tqVar.startActivity(intent);
        }
    }

    @Override // defpackage.si2
    public void onSuccess(Object obj) {
        o14 o14Var = (o14) this.b;
        gx3 gx3Var = (gx3) this.c;
        CrashlyticsRemoteConfigListener crashlyticsRemoteConfigListener = (CrashlyticsRemoteConfigListener) this.d;
        try {
            ta0 ta0Var = (ta0) gx3Var.g();
            if (ta0Var != null) {
                ((Executor) o14Var.d).execute(new l83(crashlyticsRemoteConfigListener, ((l92) o14Var.c).l(ta0Var), 0));
            }
        } catch (m11 e) {
            Log.w("FirebaseRemoteConfig", "Exception publishing RolloutsState to subscriber. Continuing to listen for changes.", e);
        }
    }

    @Override // defpackage.yo1
    /* JADX INFO: renamed from: run */
    public void mo20run() {
        int i = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        uo1 uo1Var = (uo1) this.b;
        switch (i) {
            case 10:
                uo1Var.a.onRedirectReceived(uo1Var.d, (x64) obj2, (String) obj);
                break;
            default:
                UrlResponseInfo urlResponseInfo = (UrlResponseInfo) obj2;
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                xo1 xo1Var = uo1Var.d;
                if (xo1Var.f.compareAndSet(5, 4)) {
                    uo1Var.a.onReadCompleted(xo1Var, urlResponseInfo, byteBuffer);
                }
                break;
        }
    }

    @Override // defpackage.ig0
    public Object run() {
        int i = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        tf tfVar = (tf) this.b;
        android.net.http.UrlResponseInfo urlResponseInfo = (android.net.http.UrlResponseInfo) obj2;
        switch (i) {
            case 1:
                xf xfVarB = xf.b(urlResponseInfo);
                tfVar.a.onReadCompleted(tfVar.b, xfVarB, (ByteBuffer) obj);
                break;
            default:
                xf xfVarB2 = xf.b(urlResponseInfo);
                tfVar.a.onRedirectReceived(tfVar.b, xfVarB2, (String) obj);
                break;
        }
        return null;
    }
}
