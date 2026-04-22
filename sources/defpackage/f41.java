package defpackage;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f41 extends dv3 implements e91 {
    public final /* synthetic */ int t = 2;
    public int u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f41(mk3 mk3Var, i31 i31Var, qc2 qc2Var, Object obj, ee0 ee0Var) {
        super(2, ee0Var);
        this.y = mk3Var;
        this.v = i31Var;
        this.w = qc2Var;
        this.x = obj;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        int i = this.t;
        Object obj2 = this.w;
        Object obj3 = this.v;
        Object obj4 = this.y;
        switch (i) {
            case 0:
                f41 f41Var = new f41((i31) obj3, (qc2) obj2, obj4, ee0Var);
                f41Var.x = obj;
                return f41Var;
            case 1:
                return new f41((mk3) obj4, (i31) obj3, (qc2) obj2, this.x, ee0Var);
            case 2:
                return new f41((h53) this.x, (Map) obj4, (i5) obj3, (rk0) obj2, ee0Var);
            default:
                f41 f41Var2 = new f41((s83) obj4, (rz) obj3, (i5) obj2, ee0Var);
                f41Var2.x = obj;
                return f41Var2;
        }
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        int i = this.t;
        y44 y44Var = y44.a;
        switch (i) {
        }
        return ((f41) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        ee0 ee0Var;
        Object objP0;
        int i = this.t;
        Object obj2 = y44.a;
        Object obj3 = this.w;
        Object obj4 = this.v;
        Object obj5 = this.y;
        Object obj6 = lf0.a;
        ee0 ee0Var2 = null;
        switch (i) {
            case 0:
                qc2 qc2Var = (qc2) obj3;
                int i2 = this.u;
                if (i2 == 0) {
                    wx4.L(obj);
                    int iOrdinal = ((kk3) this.x).ordinal();
                    if (iOrdinal == 0) {
                        this.u = 1;
                        return ((i31) obj4).collect(qc2Var, this) == obj6 ? obj6 : obj2;
                    }
                    if (iOrdinal == 1) {
                        return obj2;
                    }
                    if (iOrdinal == 2) {
                        if (obj5 == vl5.c) {
                            qc2Var.c();
                            return obj2;
                        }
                        qc2Var.d(obj5);
                        return obj2;
                    }
                    ki4.a();
                } else {
                    if (i2 == 1) {
                        wx4.L(obj);
                        return obj2;
                    }
                    xw.p("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
            case 1:
                i31 i31Var = (i31) obj4;
                qc2 qc2Var2 = (qc2) obj3;
                int i3 = this.u;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            wx4.L(obj);
                        } else if (i3 != 3 && i3 != 4) {
                            xw.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    wx4.L(obj);
                    return obj2;
                }
                wx4.L(obj);
                mk3 mk3Var = (mk3) obj5;
                if (mk3Var == lk3.a) {
                    this.u = 1;
                    if (i31Var.collect(qc2Var2, this) != obj6) {
                        return obj2;
                    }
                } else if (mk3Var == lk3.b) {
                    cu3 cu3VarH = ((q2) qc2Var2).h();
                    e41 e41Var = new e41(2, null);
                    this.u = 2;
                    if (ow.q(cu3VarH, e41Var, this) != obj6) {
                    }
                } else {
                    i31 i31VarN = ow.n(mk3Var.a(((q2) qc2Var2).h()));
                    f41 f41Var = new f41(i31Var, qc2Var2, this.x, (ee0) null);
                    this.u = 4;
                    int i4 = y31.a;
                    Object objCollect = ow.e(new s10(new x31(f41Var, ee0Var2, 0), i31VarN, zv0.a, -2, gx.a), 0).collect(fg2.a, this);
                    if (objCollect != obj6) {
                        objCollect = obj2;
                    }
                    if (objCollect != obj6) {
                        objCollect = obj2;
                    }
                    if (objCollect != obj6) {
                        return obj2;
                    }
                }
                return obj6;
                this.u = 3;
                if (i31Var.collect(qc2Var2, this) != obj6) {
                    return obj2;
                }
                return obj6;
            case 2:
                rk0 rk0Var = (rk0) obj3;
                int i5 = this.u;
                try {
                } catch (Exception e) {
                    String message = e.getMessage();
                    if (message == null) {
                        message = e.toString();
                    }
                    this.u = 3;
                    rk0Var.invoke(message, this);
                    if (obj2 != obj6) {
                        return obj2;
                    }
                }
                if (i5 != 0) {
                    if (i5 == 1 || i5 == 2) {
                        wx4.L(obj);
                        return obj2;
                    }
                    if (i5 == 3) {
                        wx4.L(obj);
                        return obj2;
                    }
                    xw.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wx4.L(obj);
                URLConnection uRLConnectionOpenConnection = h53.a((h53) this.x).openConnection();
                uRLConnectionOpenConnection.getClass();
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                httpsURLConnection.setRequestMethod("GET");
                httpsURLConnection.setRequestProperty("Accept", "application/json");
                for (Map.Entry entry : ((Map) obj5).entrySet()) {
                    httpsURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                int responseCode = httpsURLConnection.getResponseCode();
                if (responseCode == 200) {
                    InputStream inputStream = httpsURLConnection.getInputStream();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            sb.append(line);
                        } else {
                            bufferedReader.close();
                            inputStream.close();
                            JSONObject jSONObject = new JSONObject(sb.toString());
                            this.u = 1;
                            if (((i5) obj4).invoke(jSONObject, this) != obj6) {
                                return obj2;
                            }
                        }
                    }
                } else {
                    this.u = 2;
                    rk0Var.invoke("Bad response code: " + responseCode, this);
                    if (obj2 != obj6) {
                        return obj2;
                    }
                }
                return obj6;
            default:
                int i6 = this.u;
                if (i6 == 0) {
                    wx4.L(obj);
                    we0 we0Var = ((kf0) this.x).j().get(ju0.f);
                    we0Var.getClass();
                    bf0 bf0Var = (bf0) we0Var;
                    ye0 ye0VarPlus = bf0Var.plus(new q14(bf0Var));
                    ye0 ye0VarPlus2 = ye0VarPlus.plus(new iz3(ye0VarPlus, ((s83) obj5).h));
                    ee0Var = (rz) obj4;
                    this.x = ee0Var;
                    this.u = 1;
                    objP0 = mk5.p0(ye0VarPlus2, (i5) obj3, this);
                    if (objP0 == obj6) {
                        return obj6;
                    }
                } else {
                    if (i6 != 1) {
                        xw.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ee0 ee0Var3 = (ee0) this.x;
                    wx4.L(obj);
                    ee0Var = ee0Var3;
                    objP0 = obj;
                }
                ee0Var.resumeWith(objP0);
                return obj2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f41(h53 h53Var, Map map, i5 i5Var, rk0 rk0Var, ee0 ee0Var) {
        super(2, ee0Var);
        this.x = h53Var;
        this.y = map;
        this.v = i5Var;
        this.w = rk0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f41(s83 s83Var, rz rzVar, i5 i5Var, ee0 ee0Var) {
        super(2, ee0Var);
        this.y = s83Var;
        this.v = rzVar;
        this.w = i5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f41(i31 i31Var, qc2 qc2Var, Object obj, ee0 ee0Var) {
        super(2, ee0Var);
        this.v = i31Var;
        this.w = qc2Var;
        this.y = obj;
    }
}
