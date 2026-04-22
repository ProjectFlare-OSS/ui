package defpackage;

import android.os.Build;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bo0 extends dk3 {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bo0(s83 s83Var, int i) {
        super(s83Var);
        this.d = i;
    }

    @Override // defpackage.dk3
    public final String b() {
        switch (this.d) {
            case 0:
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)";
            case 3:
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            case 4:
                return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
            case 5:
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r2v22, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.ObjectOutputStream] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x01ad -> B:150:0x01b0). Please report as a decompilation issue!!! */
    public final void d(l81 l81Var, Object obj) throws Throwable {
        int i;
        int i2;
        ?? byteArrayOutputStream;
        Throwable th;
        ?? r3;
        ?? r2;
        ObjectOutputStream objectOutputStream;
        int i3 = 1;
        switch (this.d) {
            case 0:
                xn0 xn0Var = (xn0) obj;
                String str = xn0Var.a;
                if (str == null) {
                    l81Var.G(1);
                } else {
                    l81Var.g(1, str);
                }
                String str2 = xn0Var.b;
                if (str2 == null) {
                    l81Var.G(2);
                    return;
                } else {
                    l81Var.g(2, str2);
                    return;
                }
            case 1:
                av2 av2Var = (av2) obj;
                String str3 = av2Var.a;
                if (str3 == null) {
                    l81Var.G(1);
                } else {
                    l81Var.g(1, str3);
                }
                Long l = av2Var.b;
                if (l == null) {
                    l81Var.G(2);
                    return;
                } else {
                    l81Var.a(2, l.longValue());
                    return;
                }
            case 2:
                String str4 = ((iw3) obj).a;
                if (str4 == null) {
                    l81Var.G(1);
                } else {
                    l81Var.g(1, str4);
                }
                l81Var.a(2, r0.b);
                return;
            case 3:
                kg4 kg4Var = (kg4) obj;
                kg4Var.getClass();
                l81Var.G(1);
                String str5 = kg4Var.a;
                if (str5 == null) {
                    l81Var.G(2);
                    return;
                } else {
                    l81Var.g(2, str5);
                    return;
                }
            case 4:
                throw s82.n(obj);
            case 5:
                og4 og4Var = (og4) obj;
                String str6 = og4Var.a;
                if (str6 == null) {
                    l81Var.G(1);
                } else {
                    l81Var.g(1, str6);
                }
                l81Var.a(2, vl5.G(og4Var.b));
                String str7 = og4Var.c;
                if (str7 == null) {
                    l81Var.G(3);
                } else {
                    l81Var.g(3, str7);
                }
                String str8 = og4Var.d;
                if (str8 == null) {
                    l81Var.G(4);
                } else {
                    l81Var.g(4, str8);
                }
                byte[] bArrB = ak0.b(og4Var.e);
                if (bArrB == null) {
                    l81Var.G(5);
                } else {
                    l81Var.v(5, bArrB);
                }
                byte[] bArrB2 = ak0.b(og4Var.f);
                if (bArrB2 == null) {
                    l81Var.G(6);
                } else {
                    l81Var.v(6, bArrB2);
                }
                l81Var.a(7, og4Var.g);
                l81Var.a(8, og4Var.h);
                l81Var.a(9, og4Var.i);
                l81Var.a(10, og4Var.k);
                int i4 = og4Var.l;
                int iQ = nm4.q(i4);
                String str9 = "null";
                if (iQ == 0) {
                    i = 0;
                } else {
                    if (iQ != 1) {
                        if (i4 == 1) {
                            str9 = "EXPONENTIAL";
                        } else if (i4 == 2) {
                            str9 = "LINEAR";
                        }
                        jd0.e(str9, " to int", "Could not convert ");
                        return;
                    }
                    i = 1;
                }
                l81Var.a(11, i);
                l81Var.a(12, og4Var.m);
                l81Var.a(13, og4Var.n);
                l81Var.a(14, og4Var.o);
                l81Var.a(15, og4Var.p);
                l81Var.a(16, og4Var.q ? 1L : 0L);
                int i5 = og4Var.r;
                int iQ2 = nm4.q(i5);
                if (iQ2 == 0) {
                    i2 = 0;
                } else {
                    if (iQ2 != 1) {
                        if (i5 == 1) {
                            str9 = "RUN_AS_NON_EXPEDITED_WORK_REQUEST";
                        } else if (i5 == 2) {
                            str9 = "DROP_WORK_REQUEST";
                        }
                        jd0.e(str9, " to int", "Could not convert ");
                        return;
                    }
                    i2 = 1;
                }
                l81Var.a(17, i2);
                cd0 cd0Var = og4Var.j;
                if (cd0Var == null) {
                    l81Var.G(18);
                    l81Var.G(19);
                    l81Var.G(20);
                    l81Var.G(21);
                    l81Var.G(22);
                    l81Var.G(23);
                    l81Var.G(24);
                    l81Var.G(25);
                    return;
                }
                int i6 = cd0Var.a;
                int iQ3 = nm4.q(i6);
                if (iQ3 == 0) {
                    i3 = 0;
                } else if (iQ3 != 1) {
                    if (iQ3 == 2) {
                        i3 = 2;
                    } else if (iQ3 == 3) {
                        i3 = 3;
                    } else if (iQ3 == 4) {
                        i3 = 4;
                    } else {
                        if (Build.VERSION.SDK_INT < 30 || i6 != 6) {
                            jd0.e(s82.z(i6), " to int", "Could not convert ");
                            return;
                        }
                        i3 = 5;
                    }
                }
                l81Var.a(18, i3);
                l81Var.a(19, cd0Var.b ? 1L : 0L);
                l81Var.a(20, cd0Var.c ? 1L : 0L);
                l81Var.a(21, cd0Var.d ? 1L : 0L);
                l81Var.a(22, cd0Var.e ? 1L : 0L);
                l81Var.a(23, cd0Var.f);
                l81Var.a(24, cd0Var.g);
                ae0 ae0Var = cd0Var.h;
                HashSet hashSet = ae0Var.a;
                HashSet<zd0> hashSet2 = ae0Var.a;
                byte[] byteArray = null;
                ObjectOutputStream objectOutputStream2 = null;
                byteArray = null;
                if (hashSet.size() != 0) {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        try {
                            try {
                                objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                            } catch (Throwable th2) {
                                th = th2;
                                r2 = byteArrayOutputStream;
                                r3 = byteArray;
                            }
                        } catch (IOException e) {
                            e = e;
                        }
                        try {
                            objectOutputStream.writeInt(hashSet2.size());
                            for (zd0 zd0Var : hashSet2) {
                                objectOutputStream.writeUTF(zd0Var.a.toString());
                                objectOutputStream.writeBoolean(zd0Var.b);
                                break;
                            }
                            objectOutputStream.close();
                        } catch (IOException e2) {
                            e = e2;
                            objectOutputStream2 = objectOutputStream;
                            e.printStackTrace();
                            if (objectOutputStream2 != null) {
                                objectOutputStream2.close();
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            r3 = objectOutputStream;
                            r2 = byteArrayOutputStream;
                            if (r3 != 0) {
                                try {
                                    r3.close();
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                            }
                            try {
                                r2.close();
                                throw th;
                            } catch (IOException e4) {
                                e4.printStackTrace();
                                throw th;
                            }
                        }
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                    byteArray = byteArrayOutputStream.toByteArray();
                    break;
                }
                if (byteArray == null) {
                    byteArrayOutputStream = 25;
                    l81Var.G(25);
                } else {
                    byteArrayOutputStream = 25;
                    l81Var.v(25, byteArray);
                }
                return;
            default:
                pg4 pg4Var = (pg4) obj;
                String str10 = pg4Var.a;
                if (str10 == null) {
                    l81Var.G(1);
                } else {
                    l81Var.g(1, str10);
                }
                String str11 = pg4Var.b;
                if (str11 == null) {
                    l81Var.G(2);
                    return;
                } else {
                    l81Var.g(2, str11);
                    return;
                }
        }
    }

    public final void e(Object obj) {
        l81 l81VarA = a();
        try {
            d(l81VarA, obj);
            l81VarA.b.executeInsert();
        } finally {
            c(l81VarA);
        }
    }
}
