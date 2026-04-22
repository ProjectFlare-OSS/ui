package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ut5 implements lk5 {
    public static volatile ut5 K;
    public final HashMap B;
    public final HashMap C;
    public final HashMap D;
    public to5 F;
    public String G;
    public tr5 H;
    public long I;
    public final ph5 a;
    public final xf5 b;
    public s45 c;
    public r25 d;
    public ls5 e;
    public x25 f;
    public final xf5 g;
    public xf5 h;
    public br5 i;
    public bh5 k;
    public final ji5 l;
    public boolean n;
    public long o;
    public ArrayList p;
    public int r;
    public int s;
    public boolean t;
    public boolean u;
    public boolean v;
    public FileLock w;
    public FileChannel x;
    public ArrayList y;
    public ArrayList z;
    public final AtomicBoolean m = new AtomicBoolean(false);
    public final LinkedList q = new LinkedList();
    public final HashMap E = new HashMap();
    public final v15 J = new v15(this);
    public long A = -1;
    public final ct5 j = new ct5(this);

    public ut5(tu tuVar) {
        this.l = ji5.r(tuVar.a, null, null);
        xf5 xf5Var = new xf5(this, 2);
        xf5Var.r();
        this.g = xf5Var;
        xf5 xf5Var2 = new xf5(this, 0);
        xf5Var2.r();
        this.b = xf5Var2;
        ph5 ph5Var = new ph5(this);
        ph5Var.r();
        this.a = ph5Var;
        this.B = new HashMap();
        this.C = new HashMap();
        this.D = new HashMap();
        b().y(new wz4(this, tuVar));
    }

    public static ut5 C(Context context) {
        n95.j(context);
        n95.j(context.getApplicationContext());
        if (K == null) {
            synchronized (ut5.class) {
                try {
                    if (K == null) {
                        tu tuVar = new tu();
                        n95.j(context);
                        Context applicationContext = context.getApplicationContext();
                        n95.j(applicationContext);
                        tuVar.a = applicationContext;
                        K = new ut5(tuVar);
                    }
                } finally {
                }
            }
        }
        return K;
    }

    public static final void D(nh5 nh5Var, int i, String str) {
        List listI = nh5Var.i();
        for (int i2 = 0; i2 < listI.size(); i2++) {
            if ("_err".equals(((uh5) listI.get(i2)).p())) {
                return;
            }
        }
        th5 th5VarA = uh5.A();
        th5VarA.i("_err");
        th5VarA.k(i);
        uh5 uh5Var = (uh5) th5VarA.f();
        th5 th5VarA2 = uh5.A();
        th5VarA2.i("_ev");
        th5VarA2.j(str);
        uh5 uh5Var2 = (uh5) th5VarA2.f();
        nh5Var.l(uh5Var);
        nh5Var.l(uh5Var2);
    }

    public static final void E(nh5 nh5Var, String str) {
        List listI = nh5Var.i();
        for (int i = 0; i < listI.size(); i++) {
            if (str.equals(((uh5) listI.get(i)).p())) {
                nh5Var.n(i);
                return;
            }
        }
    }

    public static String M(String str, Map map) {
        if (map == null) {
            return null;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (str.equalsIgnoreCase((String) entry.getKey())) {
                if (((List) entry.getValue()).isEmpty()) {
                    return null;
                }
                return (String) ((List) entry.getValue()).get(0);
            }
        }
        return null;
    }

    public static final boolean S(aw5 aw5Var) {
        return !TextUtils.isEmpty(aw5Var.g);
    }

    public static final void T(ys5 ys5Var) {
        if (ys5Var == null) {
            xw.p("Upload Component not created");
        } else {
            if (ys5Var.d) {
                return;
            }
            xw.p("Component not initialized: ".concat(String.valueOf(ys5Var.getClass())));
        }
    }

    public static final Boolean U(aw5 aw5Var) {
        Boolean bool = aw5Var.u;
        String str = aw5Var.H;
        if (!TextUtils.isEmpty(str)) {
            int iOrdinal = ((ok5) la5.a(str).a).ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                return null;
            }
            if (iOrdinal == 2) {
                return Boolean.TRUE;
            }
            if (iOrdinal == 3) {
                return Boolean.FALSE;
            }
        }
        return bool;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x015a A[Catch: all -> 0x005f, TryCatch #1 {all -> 0x005f, blocks: (B:8:0x0030, B:18:0x004e, B:55:0x015d, B:26:0x006c, B:31:0x00c8, B:30:0x00b6, B:32:0x00cd, B:36:0x00de, B:40:0x00f4, B:42:0x010c, B:44:0x0127, B:46:0x0130, B:48:0x0136, B:49:0x013a, B:51:0x0143, B:53:0x0152, B:54:0x015a, B:43:0x0118, B:37:0x00e5, B:39:0x00ee), top: B:64:0x0030, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A(java.lang.String r10, int r11, java.lang.Throwable r12, byte[] r13, java.util.Map r14) {
        /*
            Method dump skipped, instruction units count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut5.A(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
    }

    public final void B() {
        b().p();
        k0();
        if (this.n) {
            return;
        }
        this.n = true;
        b().p();
        FileLock fileLock = this.w;
        ji5 ji5Var = this.l;
        if (fileLock == null || !fileLock.isValid()) {
            ((ji5) this.c.b).getClass();
            try {
                FileChannel channel = new RandomAccessFile(new File(new File(ji5Var.a.getFilesDir(), "google_app_measurement.db").getPath()), "rw").getChannel();
                this.x = channel;
                FileLock fileLockTryLock = channel.tryLock();
                this.w = fileLockTryLock;
                if (fileLockTryLock == null) {
                    a().g.b("Storage concurrent data access panic");
                    return;
                }
                a().o.b("Storage concurrent access okay");
            } catch (FileNotFoundException e) {
                a().g.c(e, "Failed to acquire storage lock");
                return;
            } catch (IOException e2) {
                a().g.c(e2, "Failed to access storage lock file");
                return;
            } catch (OverlappingFileLockException e3) {
                a().j.c(e3, "Storage lock already acquired");
                return;
            }
        } else {
            a().o.b("Storage concurrent access okay");
        }
        FileChannel fileChannel = this.x;
        b().p();
        int i = 0;
        if (fileChannel == null || !fileChannel.isOpen()) {
            a().g.b("Bad channel to read from");
        } else {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            try {
                fileChannel.position(0L);
                int i2 = fileChannel.read(byteBufferAllocate);
                if (i2 == 4) {
                    byteBufferAllocate.flip();
                    i = byteBufferAllocate.getInt();
                } else if (i2 != -1) {
                    a().j.c(Integer.valueOf(i2), "Unexpected data length. Bytes read");
                }
            } catch (IOException e4) {
                a().g.c(e4, "Failed to read from channel");
            }
        }
        le5 le5VarQ = ji5Var.q();
        le5VarQ.q();
        int i3 = le5VarQ.f;
        b().p();
        if (i > i3) {
            a().g.d(Integer.valueOf(i), Integer.valueOf(i3), "Panic: can't downgrade version. Previous, current version");
            return;
        }
        if (i < i3) {
            FileChannel fileChannel2 = this.x;
            b().p();
            if (fileChannel2 == null || !fileChannel2.isOpen()) {
                a().g.b("Bad channel to read from");
            } else {
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
                byteBufferAllocate2.putInt(i3);
                byteBufferAllocate2.flip();
                try {
                    fileChannel2.truncate(0L);
                    fileChannel2.write(byteBufferAllocate2);
                    fileChannel2.force(true);
                    if (fileChannel2.size() != 4) {
                        a().g.c(Long.valueOf(fileChannel2.size()), "Error writing to channel. Bytes written");
                    }
                    a().o.d(Integer.valueOf(i), Integer.valueOf(i3), "Storage version upgraded. Previous, current version");
                    return;
                } catch (IOException e5) {
                    a().g.c(e5, "Failed to write to channel");
                }
            }
            a().g.d(Integer.valueOf(i), Integer.valueOf(i3), "Storage version upgrade failed. Previous, current version");
        }
    }

    public final int F(String str, io2 io2Var) throws Throwable {
        ok5 ok5VarT;
        ph5 ph5Var = this.a;
        he5 he5VarK = ph5Var.K(str);
        sk5 sk5Var = sk5.e;
        if (he5VarK == null) {
            io2Var.w(sk5Var, x35.FAILSAFE);
            return 1;
        }
        s45 s45Var = this.c;
        T(s45Var);
        ag5 ag5VarR0 = s45Var.r0(str);
        if (ag5VarR0 == null || ((ok5) la5.a(ag5VarR0.s()).a) != ok5.c || (ok5VarT = ph5Var.t(str, sk5Var)) == ok5.b) {
            io2Var.w(sk5Var, x35.REMOTE_DEFAULT);
            if (ph5Var.J(str, sk5Var)) {
                return 0;
            }
        } else {
            io2Var.w(sk5Var, x35.REMOTE_ENFORCED_DEFAULT);
            if (ok5VarT == ok5.e) {
                return 0;
            }
        }
        return 1;
    }

    public final HashMap G(oh5 oh5Var) {
        Serializable serializableE;
        HashMap map = new HashMap();
        i0();
        HashMap map2 = new HashMap();
        for (uh5 uh5Var : oh5Var.o()) {
            if (uh5Var.p().startsWith("gad_") && (serializableE = xf5.E(uh5Var)) != null) {
                map2.put(uh5Var.p(), serializableE);
            }
        }
        for (Map.Entry entry : map2.entrySet()) {
            map.put((String) entry.getKey(), String.valueOf(entry.getValue()));
        }
        return map;
    }

    public final void H() {
        b().p();
        if (this.q.isEmpty()) {
            return;
        }
        int i = 2;
        if (this.H == null) {
            this.H = new tr5(this, this.l, i);
        }
        if (this.H.c != 0) {
            return;
        }
        f().getClass();
        long jMax = Math.max(0L, ((long) ((Integer) nd5.B0.a(null)).intValue()) - (SystemClock.elapsedRealtime() - this.I));
        a().o.c(Long.valueOf(jMax), "Scheduling notify next app runnable, delay in ms");
        if (this.H == null) {
            this.H = new tr5(this, this.l, i);
        }
        this.H.b(jMax);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(40:8|(3:9|10|(4:12|13|(4:15|(1:22)|25|471)(18:26|27|(2:35|(3:37|(1:44)(1:43)|45)(0))(1:34)|46|(2:48|(3:50|(4:53|(1:476)(2:59|473)|60|51)|472))|61|62|(4:64|65|(0)(1:71)|(7:117|(5:121|(2:123|487)(2:124|(2:126|486)(1:488))|127|118|119)|485|128|(2:131|(3:137|(1:139)(2:140|(3:142|(3:145|(1:147)(1:504)|143)|503))|148)(2:135|136))(1:130)|149|(2:151|(6:(2:156|(6:158|159|193|(9:195|(4:198|(2:211|(2:213|490)(1:492))(5:202|(5:205|(2:208|206)|494|209|203)|493|210|491)|214|196)|489|215|(4:218|(3:496|220|499)(1:498)|497|216)|495|221|(1:223)|500)(1:224)|225|470))|160|193|(0)(0)|225|470)(7:161|162|192|193|(0)(0)|225|470))(2:163|(8:165|(6:(2:170|(6:172|159|193|(0)(0)|225|470))|173|193|(0)(0)|225|470)|162|192|193|(0)(0)|225|470)(7:174|(2:185|(2:186|(2:188|(2:502|190)(1:191))(1:501)))(0)|192|193|(0)(0)|225|470)))(3:136|149|(0)(0)))(1:72)|70|(3:73|74|(3:76|(2:78|479)(2:79|(2:81|480)(2:82|478))|83)(1:477))|84|(1:87)|(1:89)|90|(1:92)(1:93)|94|(4:99|(4:102|(2:104|483)(2:105|(2:107|482)(1:484))|108|100)|481|(1:(1:114)(1:115))(1:(1:111)(2:112|(0)(0))))|(0)(0))|226)(1:469))|227|(3:229|(2:231|(2:233|507)(2:234|(1:508)(3:236|(1:238)(1:239)|(1:510)(2:243|506))))(0)|244)|505|245|(3:246|247|(1:511)(2:249|(2:512|251)(1:513)))|252|(1:254)(2:255|(1:257))|258|(1:260)(1:261)|262|(1:264)(1:265)|266|(6:269|(1:271)|272|(2:274|515)(1:516)|275|267)|514|276|(2:281|(1:285))(1:280)|286|(1:288)|289|(1:291)|292|(2:294|(1:300))|301|(8:303|(8:307|308|(4:310|(2:312|(1:314))|(1:331)(5:318|(1:322)|324|(1:329)(1:328)|330)|332)(3:334|(4:467|336|341|(6:343|(3:346|(3:521|348|(3:350|354|(1:356)(6:357|(1:361)|362|(1:364)(1:366)|365|(3:368|(1:376)|377)(4:378|(3:380|(1:382)|383)(4:384|(1:386)(1:387)|388|(3:390|(1:392)|393)(2:394|(1:396)))|397|518)))(2:351|(0)(0)))(1:352)|344)|520|353|354|(0)(0))(3:353|354|(0)(0)))(3:340|341|(0)(0))|398)|333|519|398|304|305)|517|399|(1:401)|402|(2:405|403)|522)(1:406)|407|(1:409)(13:411|(9:413|(1:415)(1:416)|417|(1:419)(1:420)|421|(1:423)(1:424)|425|(1:427)(1:428)|429)|430|(3:432|(2:438|(1:440)(1:441))(1:437)|442)|443|(3:(2:447|524)(1:525)|448|444)|523|449|(1:451)|452|465|453|457)|410|430|(0)|443|(1:444)|523|449|(0)|452|465|453|457) */
    /* JADX WARN: Code restructure failed: missing block: B:455:0x0f20, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:456:0x0f21, code lost:
    
        ((defpackage.ji5) r2.b).a().t().d(defpackage.if5.x(r1), r0, "Failed to remove unused event metadata. appId");
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03f6 A[Catch: all -> 0x0121, TryCatch #0 {all -> 0x0121, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x0076, B:15:0x00a4, B:17:0x00e1, B:20:0x00fa, B:22:0x0104, B:226:0x0712, B:26:0x0132, B:29:0x0144, B:31:0x014a, B:46:0x018e, B:48:0x01a0, B:51:0x01c7, B:53:0x01cd, B:55:0x01dd, B:57:0x01eb, B:59:0x01fb, B:60:0x0206, B:61:0x0209, B:64:0x0221, B:73:0x0252, B:76:0x025c, B:78:0x026a, B:83:0x02c6, B:79:0x028e, B:81:0x029e, B:87:0x02d5, B:89:0x02ff, B:90:0x0327, B:92:0x035c, B:94:0x0362, B:97:0x036e, B:99:0x03a3, B:100:0x03c0, B:102:0x03c6, B:104:0x03d4, B:108:0x03e8, B:105:0x03dc, B:111:0x03ef, B:114:0x03f6, B:115:0x0415, B:117:0x0430, B:118:0x043c, B:121:0x0446, B:127:0x0469, B:124:0x0458, B:149:0x04e3, B:151:0x04ef, B:154:0x0500, B:156:0x0511, B:158:0x051d, B:193:0x05e2, B:195:0x05e8, B:196:0x05f4, B:198:0x05fa, B:200:0x060a, B:202:0x0614, B:203:0x0627, B:205:0x062d, B:206:0x0646, B:208:0x064c, B:209:0x066a, B:210:0x0678, B:214:0x069f, B:211:0x067e, B:213:0x068a, B:215:0x06a6, B:216:0x06c3, B:218:0x06c9, B:220:0x06dc, B:221:0x06e9, B:223:0x06f0, B:225:0x06fe, B:163:0x0538, B:165:0x0546, B:168:0x0557, B:170:0x0568, B:172:0x0574, B:174:0x0583, B:176:0x0592, B:179:0x059e, B:181:0x05a8, B:183:0x05b2, B:186:0x05bd, B:188:0x05c3, B:190:0x05d3, B:191:0x05de, B:131:0x0471, B:133:0x047d, B:135:0x0489, B:148:0x04cd, B:140:0x04a5, B:143:0x04b7, B:145:0x04bd, B:147:0x04c7, B:35:0x0154, B:37:0x0161, B:39:0x016f, B:41:0x0175, B:45:0x0180, B:229:0x072b, B:231:0x073d, B:233:0x0746, B:244:0x0776, B:234:0x074e, B:236:0x0757, B:238:0x075d, B:241:0x0769, B:243:0x0771, B:245:0x0779, B:246:0x0785, B:249:0x078d, B:251:0x079f, B:252:0x07aa, B:254:0x07b2, B:258:0x07e1, B:260:0x07fd, B:262:0x0812, B:264:0x082e, B:266:0x0843, B:267:0x085f, B:269:0x0865, B:271:0x087d, B:272:0x088b, B:274:0x089b, B:275:0x08a9, B:276:0x08ac, B:278:0x08f6, B:280:0x08fc, B:286:0x0927, B:288:0x092f, B:289:0x094d, B:291:0x0953, B:292:0x0967, B:294:0x097e, B:296:0x098f, B:298:0x09a1, B:300:0x09ab, B:301:0x09ae, B:303:0x0a09, B:304:0x0a1c, B:307:0x0a24, B:310:0x0a43, B:312:0x0a5c, B:314:0x0a71, B:316:0x0a76, B:318:0x0a7a, B:320:0x0a7e, B:322:0x0a88, B:324:0x0a91, B:326:0x0a95, B:328:0x0a9b, B:330:0x0aa6, B:332:0x0ab4, B:398:0x0d1b, B:334:0x0abd, B:336:0x0adb, B:341:0x0af8, B:343:0x0b18, B:344:0x0b20, B:346:0x0b26, B:348:0x0b38, B:354:0x0b4e, B:356:0x0b64, B:357:0x0b87, B:359:0x0b93, B:361:0x0ba9, B:362:0x0be9, B:368:0x0c05, B:370:0x0c10, B:372:0x0c14, B:374:0x0c18, B:376:0x0c1c, B:377:0x0c28, B:378:0x0c2d, B:380:0x0c33, B:382:0x0c4b, B:383:0x0c50, B:397:0x0d18, B:384:0x0c8f, B:386:0x0c94, B:390:0x0ca8, B:392:0x0cc7, B:393:0x0cce, B:396:0x0d0c, B:387:0x0c99, B:339:0x0ae1, B:399:0x0d26, B:401:0x0d33, B:402:0x0d47, B:403:0x0d4f, B:405:0x0d55, B:407:0x0d6b, B:409:0x0d7d, B:430:0x0e2d, B:432:0x0e33, B:434:0x0e48, B:437:0x0e4f, B:442:0x0e92, B:438:0x0e5e, B:440:0x0e6c, B:441:0x0e79, B:443:0x0ea1, B:444:0x0eba, B:447:0x0ec2, B:448:0x0ec7, B:449:0x0ed7, B:451:0x0ef1, B:452:0x0f0e, B:453:0x0f16, B:457:0x0f36, B:456:0x0f21, B:411:0x0d99, B:413:0x0d9f, B:415:0x0daf, B:417:0x0db6, B:423:0x0dcc, B:425:0x0dd3, B:427:0x0e1e, B:429:0x0e25, B:428:0x0e22, B:424:0x0dd0, B:416:0x0db3, B:281:0x090c, B:283:0x0912, B:285:0x0918, B:265:0x0840, B:261:0x080f, B:255:0x07b8, B:257:0x07be, B:458:0x0f3f), top: B:464:0x0019, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0415 A[Catch: all -> 0x0121, TryCatch #0 {all -> 0x0121, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x0076, B:15:0x00a4, B:17:0x00e1, B:20:0x00fa, B:22:0x0104, B:226:0x0712, B:26:0x0132, B:29:0x0144, B:31:0x014a, B:46:0x018e, B:48:0x01a0, B:51:0x01c7, B:53:0x01cd, B:55:0x01dd, B:57:0x01eb, B:59:0x01fb, B:60:0x0206, B:61:0x0209, B:64:0x0221, B:73:0x0252, B:76:0x025c, B:78:0x026a, B:83:0x02c6, B:79:0x028e, B:81:0x029e, B:87:0x02d5, B:89:0x02ff, B:90:0x0327, B:92:0x035c, B:94:0x0362, B:97:0x036e, B:99:0x03a3, B:100:0x03c0, B:102:0x03c6, B:104:0x03d4, B:108:0x03e8, B:105:0x03dc, B:111:0x03ef, B:114:0x03f6, B:115:0x0415, B:117:0x0430, B:118:0x043c, B:121:0x0446, B:127:0x0469, B:124:0x0458, B:149:0x04e3, B:151:0x04ef, B:154:0x0500, B:156:0x0511, B:158:0x051d, B:193:0x05e2, B:195:0x05e8, B:196:0x05f4, B:198:0x05fa, B:200:0x060a, B:202:0x0614, B:203:0x0627, B:205:0x062d, B:206:0x0646, B:208:0x064c, B:209:0x066a, B:210:0x0678, B:214:0x069f, B:211:0x067e, B:213:0x068a, B:215:0x06a6, B:216:0x06c3, B:218:0x06c9, B:220:0x06dc, B:221:0x06e9, B:223:0x06f0, B:225:0x06fe, B:163:0x0538, B:165:0x0546, B:168:0x0557, B:170:0x0568, B:172:0x0574, B:174:0x0583, B:176:0x0592, B:179:0x059e, B:181:0x05a8, B:183:0x05b2, B:186:0x05bd, B:188:0x05c3, B:190:0x05d3, B:191:0x05de, B:131:0x0471, B:133:0x047d, B:135:0x0489, B:148:0x04cd, B:140:0x04a5, B:143:0x04b7, B:145:0x04bd, B:147:0x04c7, B:35:0x0154, B:37:0x0161, B:39:0x016f, B:41:0x0175, B:45:0x0180, B:229:0x072b, B:231:0x073d, B:233:0x0746, B:244:0x0776, B:234:0x074e, B:236:0x0757, B:238:0x075d, B:241:0x0769, B:243:0x0771, B:245:0x0779, B:246:0x0785, B:249:0x078d, B:251:0x079f, B:252:0x07aa, B:254:0x07b2, B:258:0x07e1, B:260:0x07fd, B:262:0x0812, B:264:0x082e, B:266:0x0843, B:267:0x085f, B:269:0x0865, B:271:0x087d, B:272:0x088b, B:274:0x089b, B:275:0x08a9, B:276:0x08ac, B:278:0x08f6, B:280:0x08fc, B:286:0x0927, B:288:0x092f, B:289:0x094d, B:291:0x0953, B:292:0x0967, B:294:0x097e, B:296:0x098f, B:298:0x09a1, B:300:0x09ab, B:301:0x09ae, B:303:0x0a09, B:304:0x0a1c, B:307:0x0a24, B:310:0x0a43, B:312:0x0a5c, B:314:0x0a71, B:316:0x0a76, B:318:0x0a7a, B:320:0x0a7e, B:322:0x0a88, B:324:0x0a91, B:326:0x0a95, B:328:0x0a9b, B:330:0x0aa6, B:332:0x0ab4, B:398:0x0d1b, B:334:0x0abd, B:336:0x0adb, B:341:0x0af8, B:343:0x0b18, B:344:0x0b20, B:346:0x0b26, B:348:0x0b38, B:354:0x0b4e, B:356:0x0b64, B:357:0x0b87, B:359:0x0b93, B:361:0x0ba9, B:362:0x0be9, B:368:0x0c05, B:370:0x0c10, B:372:0x0c14, B:374:0x0c18, B:376:0x0c1c, B:377:0x0c28, B:378:0x0c2d, B:380:0x0c33, B:382:0x0c4b, B:383:0x0c50, B:397:0x0d18, B:384:0x0c8f, B:386:0x0c94, B:390:0x0ca8, B:392:0x0cc7, B:393:0x0cce, B:396:0x0d0c, B:387:0x0c99, B:339:0x0ae1, B:399:0x0d26, B:401:0x0d33, B:402:0x0d47, B:403:0x0d4f, B:405:0x0d55, B:407:0x0d6b, B:409:0x0d7d, B:430:0x0e2d, B:432:0x0e33, B:434:0x0e48, B:437:0x0e4f, B:442:0x0e92, B:438:0x0e5e, B:440:0x0e6c, B:441:0x0e79, B:443:0x0ea1, B:444:0x0eba, B:447:0x0ec2, B:448:0x0ec7, B:449:0x0ed7, B:451:0x0ef1, B:452:0x0f0e, B:453:0x0f16, B:457:0x0f36, B:456:0x0f21, B:411:0x0d99, B:413:0x0d9f, B:415:0x0daf, B:417:0x0db6, B:423:0x0dcc, B:425:0x0dd3, B:427:0x0e1e, B:429:0x0e25, B:428:0x0e22, B:424:0x0dd0, B:416:0x0db3, B:281:0x090c, B:283:0x0912, B:285:0x0918, B:265:0x0840, B:261:0x080f, B:255:0x07b8, B:257:0x07be, B:458:0x0f3f), top: B:464:0x0019, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0430 A[Catch: all -> 0x0121, TryCatch #0 {all -> 0x0121, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x0076, B:15:0x00a4, B:17:0x00e1, B:20:0x00fa, B:22:0x0104, B:226:0x0712, B:26:0x0132, B:29:0x0144, B:31:0x014a, B:46:0x018e, B:48:0x01a0, B:51:0x01c7, B:53:0x01cd, B:55:0x01dd, B:57:0x01eb, B:59:0x01fb, B:60:0x0206, B:61:0x0209, B:64:0x0221, B:73:0x0252, B:76:0x025c, B:78:0x026a, B:83:0x02c6, B:79:0x028e, B:81:0x029e, B:87:0x02d5, B:89:0x02ff, B:90:0x0327, B:92:0x035c, B:94:0x0362, B:97:0x036e, B:99:0x03a3, B:100:0x03c0, B:102:0x03c6, B:104:0x03d4, B:108:0x03e8, B:105:0x03dc, B:111:0x03ef, B:114:0x03f6, B:115:0x0415, B:117:0x0430, B:118:0x043c, B:121:0x0446, B:127:0x0469, B:124:0x0458, B:149:0x04e3, B:151:0x04ef, B:154:0x0500, B:156:0x0511, B:158:0x051d, B:193:0x05e2, B:195:0x05e8, B:196:0x05f4, B:198:0x05fa, B:200:0x060a, B:202:0x0614, B:203:0x0627, B:205:0x062d, B:206:0x0646, B:208:0x064c, B:209:0x066a, B:210:0x0678, B:214:0x069f, B:211:0x067e, B:213:0x068a, B:215:0x06a6, B:216:0x06c3, B:218:0x06c9, B:220:0x06dc, B:221:0x06e9, B:223:0x06f0, B:225:0x06fe, B:163:0x0538, B:165:0x0546, B:168:0x0557, B:170:0x0568, B:172:0x0574, B:174:0x0583, B:176:0x0592, B:179:0x059e, B:181:0x05a8, B:183:0x05b2, B:186:0x05bd, B:188:0x05c3, B:190:0x05d3, B:191:0x05de, B:131:0x0471, B:133:0x047d, B:135:0x0489, B:148:0x04cd, B:140:0x04a5, B:143:0x04b7, B:145:0x04bd, B:147:0x04c7, B:35:0x0154, B:37:0x0161, B:39:0x016f, B:41:0x0175, B:45:0x0180, B:229:0x072b, B:231:0x073d, B:233:0x0746, B:244:0x0776, B:234:0x074e, B:236:0x0757, B:238:0x075d, B:241:0x0769, B:243:0x0771, B:245:0x0779, B:246:0x0785, B:249:0x078d, B:251:0x079f, B:252:0x07aa, B:254:0x07b2, B:258:0x07e1, B:260:0x07fd, B:262:0x0812, B:264:0x082e, B:266:0x0843, B:267:0x085f, B:269:0x0865, B:271:0x087d, B:272:0x088b, B:274:0x089b, B:275:0x08a9, B:276:0x08ac, B:278:0x08f6, B:280:0x08fc, B:286:0x0927, B:288:0x092f, B:289:0x094d, B:291:0x0953, B:292:0x0967, B:294:0x097e, B:296:0x098f, B:298:0x09a1, B:300:0x09ab, B:301:0x09ae, B:303:0x0a09, B:304:0x0a1c, B:307:0x0a24, B:310:0x0a43, B:312:0x0a5c, B:314:0x0a71, B:316:0x0a76, B:318:0x0a7a, B:320:0x0a7e, B:322:0x0a88, B:324:0x0a91, B:326:0x0a95, B:328:0x0a9b, B:330:0x0aa6, B:332:0x0ab4, B:398:0x0d1b, B:334:0x0abd, B:336:0x0adb, B:341:0x0af8, B:343:0x0b18, B:344:0x0b20, B:346:0x0b26, B:348:0x0b38, B:354:0x0b4e, B:356:0x0b64, B:357:0x0b87, B:359:0x0b93, B:361:0x0ba9, B:362:0x0be9, B:368:0x0c05, B:370:0x0c10, B:372:0x0c14, B:374:0x0c18, B:376:0x0c1c, B:377:0x0c28, B:378:0x0c2d, B:380:0x0c33, B:382:0x0c4b, B:383:0x0c50, B:397:0x0d18, B:384:0x0c8f, B:386:0x0c94, B:390:0x0ca8, B:392:0x0cc7, B:393:0x0cce, B:396:0x0d0c, B:387:0x0c99, B:339:0x0ae1, B:399:0x0d26, B:401:0x0d33, B:402:0x0d47, B:403:0x0d4f, B:405:0x0d55, B:407:0x0d6b, B:409:0x0d7d, B:430:0x0e2d, B:432:0x0e33, B:434:0x0e48, B:437:0x0e4f, B:442:0x0e92, B:438:0x0e5e, B:440:0x0e6c, B:441:0x0e79, B:443:0x0ea1, B:444:0x0eba, B:447:0x0ec2, B:448:0x0ec7, B:449:0x0ed7, B:451:0x0ef1, B:452:0x0f0e, B:453:0x0f16, B:457:0x0f36, B:456:0x0f21, B:411:0x0d99, B:413:0x0d9f, B:415:0x0daf, B:417:0x0db6, B:423:0x0dcc, B:425:0x0dd3, B:427:0x0e1e, B:429:0x0e25, B:428:0x0e22, B:424:0x0dd0, B:416:0x0db3, B:281:0x090c, B:283:0x0912, B:285:0x0918, B:265:0x0840, B:261:0x080f, B:255:0x07b8, B:257:0x07be, B:458:0x0f3f), top: B:464:0x0019, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x04ef A[Catch: all -> 0x0121, TryCatch #0 {all -> 0x0121, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x0076, B:15:0x00a4, B:17:0x00e1, B:20:0x00fa, B:22:0x0104, B:226:0x0712, B:26:0x0132, B:29:0x0144, B:31:0x014a, B:46:0x018e, B:48:0x01a0, B:51:0x01c7, B:53:0x01cd, B:55:0x01dd, B:57:0x01eb, B:59:0x01fb, B:60:0x0206, B:61:0x0209, B:64:0x0221, B:73:0x0252, B:76:0x025c, B:78:0x026a, B:83:0x02c6, B:79:0x028e, B:81:0x029e, B:87:0x02d5, B:89:0x02ff, B:90:0x0327, B:92:0x035c, B:94:0x0362, B:97:0x036e, B:99:0x03a3, B:100:0x03c0, B:102:0x03c6, B:104:0x03d4, B:108:0x03e8, B:105:0x03dc, B:111:0x03ef, B:114:0x03f6, B:115:0x0415, B:117:0x0430, B:118:0x043c, B:121:0x0446, B:127:0x0469, B:124:0x0458, B:149:0x04e3, B:151:0x04ef, B:154:0x0500, B:156:0x0511, B:158:0x051d, B:193:0x05e2, B:195:0x05e8, B:196:0x05f4, B:198:0x05fa, B:200:0x060a, B:202:0x0614, B:203:0x0627, B:205:0x062d, B:206:0x0646, B:208:0x064c, B:209:0x066a, B:210:0x0678, B:214:0x069f, B:211:0x067e, B:213:0x068a, B:215:0x06a6, B:216:0x06c3, B:218:0x06c9, B:220:0x06dc, B:221:0x06e9, B:223:0x06f0, B:225:0x06fe, B:163:0x0538, B:165:0x0546, B:168:0x0557, B:170:0x0568, B:172:0x0574, B:174:0x0583, B:176:0x0592, B:179:0x059e, B:181:0x05a8, B:183:0x05b2, B:186:0x05bd, B:188:0x05c3, B:190:0x05d3, B:191:0x05de, B:131:0x0471, B:133:0x047d, B:135:0x0489, B:148:0x04cd, B:140:0x04a5, B:143:0x04b7, B:145:0x04bd, B:147:0x04c7, B:35:0x0154, B:37:0x0161, B:39:0x016f, B:41:0x0175, B:45:0x0180, B:229:0x072b, B:231:0x073d, B:233:0x0746, B:244:0x0776, B:234:0x074e, B:236:0x0757, B:238:0x075d, B:241:0x0769, B:243:0x0771, B:245:0x0779, B:246:0x0785, B:249:0x078d, B:251:0x079f, B:252:0x07aa, B:254:0x07b2, B:258:0x07e1, B:260:0x07fd, B:262:0x0812, B:264:0x082e, B:266:0x0843, B:267:0x085f, B:269:0x0865, B:271:0x087d, B:272:0x088b, B:274:0x089b, B:275:0x08a9, B:276:0x08ac, B:278:0x08f6, B:280:0x08fc, B:286:0x0927, B:288:0x092f, B:289:0x094d, B:291:0x0953, B:292:0x0967, B:294:0x097e, B:296:0x098f, B:298:0x09a1, B:300:0x09ab, B:301:0x09ae, B:303:0x0a09, B:304:0x0a1c, B:307:0x0a24, B:310:0x0a43, B:312:0x0a5c, B:314:0x0a71, B:316:0x0a76, B:318:0x0a7a, B:320:0x0a7e, B:322:0x0a88, B:324:0x0a91, B:326:0x0a95, B:328:0x0a9b, B:330:0x0aa6, B:332:0x0ab4, B:398:0x0d1b, B:334:0x0abd, B:336:0x0adb, B:341:0x0af8, B:343:0x0b18, B:344:0x0b20, B:346:0x0b26, B:348:0x0b38, B:354:0x0b4e, B:356:0x0b64, B:357:0x0b87, B:359:0x0b93, B:361:0x0ba9, B:362:0x0be9, B:368:0x0c05, B:370:0x0c10, B:372:0x0c14, B:374:0x0c18, B:376:0x0c1c, B:377:0x0c28, B:378:0x0c2d, B:380:0x0c33, B:382:0x0c4b, B:383:0x0c50, B:397:0x0d18, B:384:0x0c8f, B:386:0x0c94, B:390:0x0ca8, B:392:0x0cc7, B:393:0x0cce, B:396:0x0d0c, B:387:0x0c99, B:339:0x0ae1, B:399:0x0d26, B:401:0x0d33, B:402:0x0d47, B:403:0x0d4f, B:405:0x0d55, B:407:0x0d6b, B:409:0x0d7d, B:430:0x0e2d, B:432:0x0e33, B:434:0x0e48, B:437:0x0e4f, B:442:0x0e92, B:438:0x0e5e, B:440:0x0e6c, B:441:0x0e79, B:443:0x0ea1, B:444:0x0eba, B:447:0x0ec2, B:448:0x0ec7, B:449:0x0ed7, B:451:0x0ef1, B:452:0x0f0e, B:453:0x0f16, B:457:0x0f36, B:456:0x0f21, B:411:0x0d99, B:413:0x0d9f, B:415:0x0daf, B:417:0x0db6, B:423:0x0dcc, B:425:0x0dd3, B:427:0x0e1e, B:429:0x0e25, B:428:0x0e22, B:424:0x0dd0, B:416:0x0db3, B:281:0x090c, B:283:0x0912, B:285:0x0918, B:265:0x0840, B:261:0x080f, B:255:0x07b8, B:257:0x07be, B:458:0x0f3f), top: B:464:0x0019, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0538 A[Catch: all -> 0x0121, TryCatch #0 {all -> 0x0121, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x0076, B:15:0x00a4, B:17:0x00e1, B:20:0x00fa, B:22:0x0104, B:226:0x0712, B:26:0x0132, B:29:0x0144, B:31:0x014a, B:46:0x018e, B:48:0x01a0, B:51:0x01c7, B:53:0x01cd, B:55:0x01dd, B:57:0x01eb, B:59:0x01fb, B:60:0x0206, B:61:0x0209, B:64:0x0221, B:73:0x0252, B:76:0x025c, B:78:0x026a, B:83:0x02c6, B:79:0x028e, B:81:0x029e, B:87:0x02d5, B:89:0x02ff, B:90:0x0327, B:92:0x035c, B:94:0x0362, B:97:0x036e, B:99:0x03a3, B:100:0x03c0, B:102:0x03c6, B:104:0x03d4, B:108:0x03e8, B:105:0x03dc, B:111:0x03ef, B:114:0x03f6, B:115:0x0415, B:117:0x0430, B:118:0x043c, B:121:0x0446, B:127:0x0469, B:124:0x0458, B:149:0x04e3, B:151:0x04ef, B:154:0x0500, B:156:0x0511, B:158:0x051d, B:193:0x05e2, B:195:0x05e8, B:196:0x05f4, B:198:0x05fa, B:200:0x060a, B:202:0x0614, B:203:0x0627, B:205:0x062d, B:206:0x0646, B:208:0x064c, B:209:0x066a, B:210:0x0678, B:214:0x069f, B:211:0x067e, B:213:0x068a, B:215:0x06a6, B:216:0x06c3, B:218:0x06c9, B:220:0x06dc, B:221:0x06e9, B:223:0x06f0, B:225:0x06fe, B:163:0x0538, B:165:0x0546, B:168:0x0557, B:170:0x0568, B:172:0x0574, B:174:0x0583, B:176:0x0592, B:179:0x059e, B:181:0x05a8, B:183:0x05b2, B:186:0x05bd, B:188:0x05c3, B:190:0x05d3, B:191:0x05de, B:131:0x0471, B:133:0x047d, B:135:0x0489, B:148:0x04cd, B:140:0x04a5, B:143:0x04b7, B:145:0x04bd, B:147:0x04c7, B:35:0x0154, B:37:0x0161, B:39:0x016f, B:41:0x0175, B:45:0x0180, B:229:0x072b, B:231:0x073d, B:233:0x0746, B:244:0x0776, B:234:0x074e, B:236:0x0757, B:238:0x075d, B:241:0x0769, B:243:0x0771, B:245:0x0779, B:246:0x0785, B:249:0x078d, B:251:0x079f, B:252:0x07aa, B:254:0x07b2, B:258:0x07e1, B:260:0x07fd, B:262:0x0812, B:264:0x082e, B:266:0x0843, B:267:0x085f, B:269:0x0865, B:271:0x087d, B:272:0x088b, B:274:0x089b, B:275:0x08a9, B:276:0x08ac, B:278:0x08f6, B:280:0x08fc, B:286:0x0927, B:288:0x092f, B:289:0x094d, B:291:0x0953, B:292:0x0967, B:294:0x097e, B:296:0x098f, B:298:0x09a1, B:300:0x09ab, B:301:0x09ae, B:303:0x0a09, B:304:0x0a1c, B:307:0x0a24, B:310:0x0a43, B:312:0x0a5c, B:314:0x0a71, B:316:0x0a76, B:318:0x0a7a, B:320:0x0a7e, B:322:0x0a88, B:324:0x0a91, B:326:0x0a95, B:328:0x0a9b, B:330:0x0aa6, B:332:0x0ab4, B:398:0x0d1b, B:334:0x0abd, B:336:0x0adb, B:341:0x0af8, B:343:0x0b18, B:344:0x0b20, B:346:0x0b26, B:348:0x0b38, B:354:0x0b4e, B:356:0x0b64, B:357:0x0b87, B:359:0x0b93, B:361:0x0ba9, B:362:0x0be9, B:368:0x0c05, B:370:0x0c10, B:372:0x0c14, B:374:0x0c18, B:376:0x0c1c, B:377:0x0c28, B:378:0x0c2d, B:380:0x0c33, B:382:0x0c4b, B:383:0x0c50, B:397:0x0d18, B:384:0x0c8f, B:386:0x0c94, B:390:0x0ca8, B:392:0x0cc7, B:393:0x0cce, B:396:0x0d0c, B:387:0x0c99, B:339:0x0ae1, B:399:0x0d26, B:401:0x0d33, B:402:0x0d47, B:403:0x0d4f, B:405:0x0d55, B:407:0x0d6b, B:409:0x0d7d, B:430:0x0e2d, B:432:0x0e33, B:434:0x0e48, B:437:0x0e4f, B:442:0x0e92, B:438:0x0e5e, B:440:0x0e6c, B:441:0x0e79, B:443:0x0ea1, B:444:0x0eba, B:447:0x0ec2, B:448:0x0ec7, B:449:0x0ed7, B:451:0x0ef1, B:452:0x0f0e, B:453:0x0f16, B:457:0x0f36, B:456:0x0f21, B:411:0x0d99, B:413:0x0d9f, B:415:0x0daf, B:417:0x0db6, B:423:0x0dcc, B:425:0x0dd3, B:427:0x0e1e, B:429:0x0e25, B:428:0x0e22, B:424:0x0dd0, B:416:0x0db3, B:281:0x090c, B:283:0x0912, B:285:0x0918, B:265:0x0840, B:261:0x080f, B:255:0x07b8, B:257:0x07be, B:458:0x0f3f), top: B:464:0x0019, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x05e8 A[Catch: all -> 0x0121, TryCatch #0 {all -> 0x0121, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x0076, B:15:0x00a4, B:17:0x00e1, B:20:0x00fa, B:22:0x0104, B:226:0x0712, B:26:0x0132, B:29:0x0144, B:31:0x014a, B:46:0x018e, B:48:0x01a0, B:51:0x01c7, B:53:0x01cd, B:55:0x01dd, B:57:0x01eb, B:59:0x01fb, B:60:0x0206, B:61:0x0209, B:64:0x0221, B:73:0x0252, B:76:0x025c, B:78:0x026a, B:83:0x02c6, B:79:0x028e, B:81:0x029e, B:87:0x02d5, B:89:0x02ff, B:90:0x0327, B:92:0x035c, B:94:0x0362, B:97:0x036e, B:99:0x03a3, B:100:0x03c0, B:102:0x03c6, B:104:0x03d4, B:108:0x03e8, B:105:0x03dc, B:111:0x03ef, B:114:0x03f6, B:115:0x0415, B:117:0x0430, B:118:0x043c, B:121:0x0446, B:127:0x0469, B:124:0x0458, B:149:0x04e3, B:151:0x04ef, B:154:0x0500, B:156:0x0511, B:158:0x051d, B:193:0x05e2, B:195:0x05e8, B:196:0x05f4, B:198:0x05fa, B:200:0x060a, B:202:0x0614, B:203:0x0627, B:205:0x062d, B:206:0x0646, B:208:0x064c, B:209:0x066a, B:210:0x0678, B:214:0x069f, B:211:0x067e, B:213:0x068a, B:215:0x06a6, B:216:0x06c3, B:218:0x06c9, B:220:0x06dc, B:221:0x06e9, B:223:0x06f0, B:225:0x06fe, B:163:0x0538, B:165:0x0546, B:168:0x0557, B:170:0x0568, B:172:0x0574, B:174:0x0583, B:176:0x0592, B:179:0x059e, B:181:0x05a8, B:183:0x05b2, B:186:0x05bd, B:188:0x05c3, B:190:0x05d3, B:191:0x05de, B:131:0x0471, B:133:0x047d, B:135:0x0489, B:148:0x04cd, B:140:0x04a5, B:143:0x04b7, B:145:0x04bd, B:147:0x04c7, B:35:0x0154, B:37:0x0161, B:39:0x016f, B:41:0x0175, B:45:0x0180, B:229:0x072b, B:231:0x073d, B:233:0x0746, B:244:0x0776, B:234:0x074e, B:236:0x0757, B:238:0x075d, B:241:0x0769, B:243:0x0771, B:245:0x0779, B:246:0x0785, B:249:0x078d, B:251:0x079f, B:252:0x07aa, B:254:0x07b2, B:258:0x07e1, B:260:0x07fd, B:262:0x0812, B:264:0x082e, B:266:0x0843, B:267:0x085f, B:269:0x0865, B:271:0x087d, B:272:0x088b, B:274:0x089b, B:275:0x08a9, B:276:0x08ac, B:278:0x08f6, B:280:0x08fc, B:286:0x0927, B:288:0x092f, B:289:0x094d, B:291:0x0953, B:292:0x0967, B:294:0x097e, B:296:0x098f, B:298:0x09a1, B:300:0x09ab, B:301:0x09ae, B:303:0x0a09, B:304:0x0a1c, B:307:0x0a24, B:310:0x0a43, B:312:0x0a5c, B:314:0x0a71, B:316:0x0a76, B:318:0x0a7a, B:320:0x0a7e, B:322:0x0a88, B:324:0x0a91, B:326:0x0a95, B:328:0x0a9b, B:330:0x0aa6, B:332:0x0ab4, B:398:0x0d1b, B:334:0x0abd, B:336:0x0adb, B:341:0x0af8, B:343:0x0b18, B:344:0x0b20, B:346:0x0b26, B:348:0x0b38, B:354:0x0b4e, B:356:0x0b64, B:357:0x0b87, B:359:0x0b93, B:361:0x0ba9, B:362:0x0be9, B:368:0x0c05, B:370:0x0c10, B:372:0x0c14, B:374:0x0c18, B:376:0x0c1c, B:377:0x0c28, B:378:0x0c2d, B:380:0x0c33, B:382:0x0c4b, B:383:0x0c50, B:397:0x0d18, B:384:0x0c8f, B:386:0x0c94, B:390:0x0ca8, B:392:0x0cc7, B:393:0x0cce, B:396:0x0d0c, B:387:0x0c99, B:339:0x0ae1, B:399:0x0d26, B:401:0x0d33, B:402:0x0d47, B:403:0x0d4f, B:405:0x0d55, B:407:0x0d6b, B:409:0x0d7d, B:430:0x0e2d, B:432:0x0e33, B:434:0x0e48, B:437:0x0e4f, B:442:0x0e92, B:438:0x0e5e, B:440:0x0e6c, B:441:0x0e79, B:443:0x0ea1, B:444:0x0eba, B:447:0x0ec2, B:448:0x0ec7, B:449:0x0ed7, B:451:0x0ef1, B:452:0x0f0e, B:453:0x0f16, B:457:0x0f36, B:456:0x0f21, B:411:0x0d99, B:413:0x0d9f, B:415:0x0daf, B:417:0x0db6, B:423:0x0dcc, B:425:0x0dd3, B:427:0x0e1e, B:429:0x0e25, B:428:0x0e22, B:424:0x0dd0, B:416:0x0db3, B:281:0x090c, B:283:0x0912, B:285:0x0918, B:265:0x0840, B:261:0x080f, B:255:0x07b8, B:257:0x07be, B:458:0x0f3f), top: B:464:0x0019, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x06fc  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x074e A[Catch: all -> 0x0121, TryCatch #0 {all -> 0x0121, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x0076, B:15:0x00a4, B:17:0x00e1, B:20:0x00fa, B:22:0x0104, B:226:0x0712, B:26:0x0132, B:29:0x0144, B:31:0x014a, B:46:0x018e, B:48:0x01a0, B:51:0x01c7, B:53:0x01cd, B:55:0x01dd, B:57:0x01eb, B:59:0x01fb, B:60:0x0206, B:61:0x0209, B:64:0x0221, B:73:0x0252, B:76:0x025c, B:78:0x026a, B:83:0x02c6, B:79:0x028e, B:81:0x029e, B:87:0x02d5, B:89:0x02ff, B:90:0x0327, B:92:0x035c, B:94:0x0362, B:97:0x036e, B:99:0x03a3, B:100:0x03c0, B:102:0x03c6, B:104:0x03d4, B:108:0x03e8, B:105:0x03dc, B:111:0x03ef, B:114:0x03f6, B:115:0x0415, B:117:0x0430, B:118:0x043c, B:121:0x0446, B:127:0x0469, B:124:0x0458, B:149:0x04e3, B:151:0x04ef, B:154:0x0500, B:156:0x0511, B:158:0x051d, B:193:0x05e2, B:195:0x05e8, B:196:0x05f4, B:198:0x05fa, B:200:0x060a, B:202:0x0614, B:203:0x0627, B:205:0x062d, B:206:0x0646, B:208:0x064c, B:209:0x066a, B:210:0x0678, B:214:0x069f, B:211:0x067e, B:213:0x068a, B:215:0x06a6, B:216:0x06c3, B:218:0x06c9, B:220:0x06dc, B:221:0x06e9, B:223:0x06f0, B:225:0x06fe, B:163:0x0538, B:165:0x0546, B:168:0x0557, B:170:0x0568, B:172:0x0574, B:174:0x0583, B:176:0x0592, B:179:0x059e, B:181:0x05a8, B:183:0x05b2, B:186:0x05bd, B:188:0x05c3, B:190:0x05d3, B:191:0x05de, B:131:0x0471, B:133:0x047d, B:135:0x0489, B:148:0x04cd, B:140:0x04a5, B:143:0x04b7, B:145:0x04bd, B:147:0x04c7, B:35:0x0154, B:37:0x0161, B:39:0x016f, B:41:0x0175, B:45:0x0180, B:229:0x072b, B:231:0x073d, B:233:0x0746, B:244:0x0776, B:234:0x074e, B:236:0x0757, B:238:0x075d, B:241:0x0769, B:243:0x0771, B:245:0x0779, B:246:0x0785, B:249:0x078d, B:251:0x079f, B:252:0x07aa, B:254:0x07b2, B:258:0x07e1, B:260:0x07fd, B:262:0x0812, B:264:0x082e, B:266:0x0843, B:267:0x085f, B:269:0x0865, B:271:0x087d, B:272:0x088b, B:274:0x089b, B:275:0x08a9, B:276:0x08ac, B:278:0x08f6, B:280:0x08fc, B:286:0x0927, B:288:0x092f, B:289:0x094d, B:291:0x0953, B:292:0x0967, B:294:0x097e, B:296:0x098f, B:298:0x09a1, B:300:0x09ab, B:301:0x09ae, B:303:0x0a09, B:304:0x0a1c, B:307:0x0a24, B:310:0x0a43, B:312:0x0a5c, B:314:0x0a71, B:316:0x0a76, B:318:0x0a7a, B:320:0x0a7e, B:322:0x0a88, B:324:0x0a91, B:326:0x0a95, B:328:0x0a9b, B:330:0x0aa6, B:332:0x0ab4, B:398:0x0d1b, B:334:0x0abd, B:336:0x0adb, B:341:0x0af8, B:343:0x0b18, B:344:0x0b20, B:346:0x0b26, B:348:0x0b38, B:354:0x0b4e, B:356:0x0b64, B:357:0x0b87, B:359:0x0b93, B:361:0x0ba9, B:362:0x0be9, B:368:0x0c05, B:370:0x0c10, B:372:0x0c14, B:374:0x0c18, B:376:0x0c1c, B:377:0x0c28, B:378:0x0c2d, B:380:0x0c33, B:382:0x0c4b, B:383:0x0c50, B:397:0x0d18, B:384:0x0c8f, B:386:0x0c94, B:390:0x0ca8, B:392:0x0cc7, B:393:0x0cce, B:396:0x0d0c, B:387:0x0c99, B:339:0x0ae1, B:399:0x0d26, B:401:0x0d33, B:402:0x0d47, B:403:0x0d4f, B:405:0x0d55, B:407:0x0d6b, B:409:0x0d7d, B:430:0x0e2d, B:432:0x0e33, B:434:0x0e48, B:437:0x0e4f, B:442:0x0e92, B:438:0x0e5e, B:440:0x0e6c, B:441:0x0e79, B:443:0x0ea1, B:444:0x0eba, B:447:0x0ec2, B:448:0x0ec7, B:449:0x0ed7, B:451:0x0ef1, B:452:0x0f0e, B:453:0x0f16, B:457:0x0f36, B:456:0x0f21, B:411:0x0d99, B:413:0x0d9f, B:415:0x0daf, B:417:0x0db6, B:423:0x0dcc, B:425:0x0dd3, B:427:0x0e1e, B:429:0x0e25, B:428:0x0e22, B:424:0x0dd0, B:416:0x0db3, B:281:0x090c, B:283:0x0912, B:285:0x0918, B:265:0x0840, B:261:0x080f, B:255:0x07b8, B:257:0x07be, B:458:0x0f3f), top: B:464:0x0019, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0b18 A[Catch: all -> 0x0121, TryCatch #0 {all -> 0x0121, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x0076, B:15:0x00a4, B:17:0x00e1, B:20:0x00fa, B:22:0x0104, B:226:0x0712, B:26:0x0132, B:29:0x0144, B:31:0x014a, B:46:0x018e, B:48:0x01a0, B:51:0x01c7, B:53:0x01cd, B:55:0x01dd, B:57:0x01eb, B:59:0x01fb, B:60:0x0206, B:61:0x0209, B:64:0x0221, B:73:0x0252, B:76:0x025c, B:78:0x026a, B:83:0x02c6, B:79:0x028e, B:81:0x029e, B:87:0x02d5, B:89:0x02ff, B:90:0x0327, B:92:0x035c, B:94:0x0362, B:97:0x036e, B:99:0x03a3, B:100:0x03c0, B:102:0x03c6, B:104:0x03d4, B:108:0x03e8, B:105:0x03dc, B:111:0x03ef, B:114:0x03f6, B:115:0x0415, B:117:0x0430, B:118:0x043c, B:121:0x0446, B:127:0x0469, B:124:0x0458, B:149:0x04e3, B:151:0x04ef, B:154:0x0500, B:156:0x0511, B:158:0x051d, B:193:0x05e2, B:195:0x05e8, B:196:0x05f4, B:198:0x05fa, B:200:0x060a, B:202:0x0614, B:203:0x0627, B:205:0x062d, B:206:0x0646, B:208:0x064c, B:209:0x066a, B:210:0x0678, B:214:0x069f, B:211:0x067e, B:213:0x068a, B:215:0x06a6, B:216:0x06c3, B:218:0x06c9, B:220:0x06dc, B:221:0x06e9, B:223:0x06f0, B:225:0x06fe, B:163:0x0538, B:165:0x0546, B:168:0x0557, B:170:0x0568, B:172:0x0574, B:174:0x0583, B:176:0x0592, B:179:0x059e, B:181:0x05a8, B:183:0x05b2, B:186:0x05bd, B:188:0x05c3, B:190:0x05d3, B:191:0x05de, B:131:0x0471, B:133:0x047d, B:135:0x0489, B:148:0x04cd, B:140:0x04a5, B:143:0x04b7, B:145:0x04bd, B:147:0x04c7, B:35:0x0154, B:37:0x0161, B:39:0x016f, B:41:0x0175, B:45:0x0180, B:229:0x072b, B:231:0x073d, B:233:0x0746, B:244:0x0776, B:234:0x074e, B:236:0x0757, B:238:0x075d, B:241:0x0769, B:243:0x0771, B:245:0x0779, B:246:0x0785, B:249:0x078d, B:251:0x079f, B:252:0x07aa, B:254:0x07b2, B:258:0x07e1, B:260:0x07fd, B:262:0x0812, B:264:0x082e, B:266:0x0843, B:267:0x085f, B:269:0x0865, B:271:0x087d, B:272:0x088b, B:274:0x089b, B:275:0x08a9, B:276:0x08ac, B:278:0x08f6, B:280:0x08fc, B:286:0x0927, B:288:0x092f, B:289:0x094d, B:291:0x0953, B:292:0x0967, B:294:0x097e, B:296:0x098f, B:298:0x09a1, B:300:0x09ab, B:301:0x09ae, B:303:0x0a09, B:304:0x0a1c, B:307:0x0a24, B:310:0x0a43, B:312:0x0a5c, B:314:0x0a71, B:316:0x0a76, B:318:0x0a7a, B:320:0x0a7e, B:322:0x0a88, B:324:0x0a91, B:326:0x0a95, B:328:0x0a9b, B:330:0x0aa6, B:332:0x0ab4, B:398:0x0d1b, B:334:0x0abd, B:336:0x0adb, B:341:0x0af8, B:343:0x0b18, B:344:0x0b20, B:346:0x0b26, B:348:0x0b38, B:354:0x0b4e, B:356:0x0b64, B:357:0x0b87, B:359:0x0b93, B:361:0x0ba9, B:362:0x0be9, B:368:0x0c05, B:370:0x0c10, B:372:0x0c14, B:374:0x0c18, B:376:0x0c1c, B:377:0x0c28, B:378:0x0c2d, B:380:0x0c33, B:382:0x0c4b, B:383:0x0c50, B:397:0x0d18, B:384:0x0c8f, B:386:0x0c94, B:390:0x0ca8, B:392:0x0cc7, B:393:0x0cce, B:396:0x0d0c, B:387:0x0c99, B:339:0x0ae1, B:399:0x0d26, B:401:0x0d33, B:402:0x0d47, B:403:0x0d4f, B:405:0x0d55, B:407:0x0d6b, B:409:0x0d7d, B:430:0x0e2d, B:432:0x0e33, B:434:0x0e48, B:437:0x0e4f, B:442:0x0e92, B:438:0x0e5e, B:440:0x0e6c, B:441:0x0e79, B:443:0x0ea1, B:444:0x0eba, B:447:0x0ec2, B:448:0x0ec7, B:449:0x0ed7, B:451:0x0ef1, B:452:0x0f0e, B:453:0x0f16, B:457:0x0f36, B:456:0x0f21, B:411:0x0d99, B:413:0x0d9f, B:415:0x0daf, B:417:0x0db6, B:423:0x0dcc, B:425:0x0dd3, B:427:0x0e1e, B:429:0x0e25, B:428:0x0e22, B:424:0x0dd0, B:416:0x0db3, B:281:0x090c, B:283:0x0912, B:285:0x0918, B:265:0x0840, B:261:0x080f, B:255:0x07b8, B:257:0x07be, B:458:0x0f3f), top: B:464:0x0019, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0b4c A[PHI: r2
      0x0b4c: PHI (r2v54 long) = (r2v53 long), (r2v77 long) binds: [B:342:0x0b16, B:520:0x0b4c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0b64 A[Catch: all -> 0x0121, TryCatch #0 {all -> 0x0121, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x0076, B:15:0x00a4, B:17:0x00e1, B:20:0x00fa, B:22:0x0104, B:226:0x0712, B:26:0x0132, B:29:0x0144, B:31:0x014a, B:46:0x018e, B:48:0x01a0, B:51:0x01c7, B:53:0x01cd, B:55:0x01dd, B:57:0x01eb, B:59:0x01fb, B:60:0x0206, B:61:0x0209, B:64:0x0221, B:73:0x0252, B:76:0x025c, B:78:0x026a, B:83:0x02c6, B:79:0x028e, B:81:0x029e, B:87:0x02d5, B:89:0x02ff, B:90:0x0327, B:92:0x035c, B:94:0x0362, B:97:0x036e, B:99:0x03a3, B:100:0x03c0, B:102:0x03c6, B:104:0x03d4, B:108:0x03e8, B:105:0x03dc, B:111:0x03ef, B:114:0x03f6, B:115:0x0415, B:117:0x0430, B:118:0x043c, B:121:0x0446, B:127:0x0469, B:124:0x0458, B:149:0x04e3, B:151:0x04ef, B:154:0x0500, B:156:0x0511, B:158:0x051d, B:193:0x05e2, B:195:0x05e8, B:196:0x05f4, B:198:0x05fa, B:200:0x060a, B:202:0x0614, B:203:0x0627, B:205:0x062d, B:206:0x0646, B:208:0x064c, B:209:0x066a, B:210:0x0678, B:214:0x069f, B:211:0x067e, B:213:0x068a, B:215:0x06a6, B:216:0x06c3, B:218:0x06c9, B:220:0x06dc, B:221:0x06e9, B:223:0x06f0, B:225:0x06fe, B:163:0x0538, B:165:0x0546, B:168:0x0557, B:170:0x0568, B:172:0x0574, B:174:0x0583, B:176:0x0592, B:179:0x059e, B:181:0x05a8, B:183:0x05b2, B:186:0x05bd, B:188:0x05c3, B:190:0x05d3, B:191:0x05de, B:131:0x0471, B:133:0x047d, B:135:0x0489, B:148:0x04cd, B:140:0x04a5, B:143:0x04b7, B:145:0x04bd, B:147:0x04c7, B:35:0x0154, B:37:0x0161, B:39:0x016f, B:41:0x0175, B:45:0x0180, B:229:0x072b, B:231:0x073d, B:233:0x0746, B:244:0x0776, B:234:0x074e, B:236:0x0757, B:238:0x075d, B:241:0x0769, B:243:0x0771, B:245:0x0779, B:246:0x0785, B:249:0x078d, B:251:0x079f, B:252:0x07aa, B:254:0x07b2, B:258:0x07e1, B:260:0x07fd, B:262:0x0812, B:264:0x082e, B:266:0x0843, B:267:0x085f, B:269:0x0865, B:271:0x087d, B:272:0x088b, B:274:0x089b, B:275:0x08a9, B:276:0x08ac, B:278:0x08f6, B:280:0x08fc, B:286:0x0927, B:288:0x092f, B:289:0x094d, B:291:0x0953, B:292:0x0967, B:294:0x097e, B:296:0x098f, B:298:0x09a1, B:300:0x09ab, B:301:0x09ae, B:303:0x0a09, B:304:0x0a1c, B:307:0x0a24, B:310:0x0a43, B:312:0x0a5c, B:314:0x0a71, B:316:0x0a76, B:318:0x0a7a, B:320:0x0a7e, B:322:0x0a88, B:324:0x0a91, B:326:0x0a95, B:328:0x0a9b, B:330:0x0aa6, B:332:0x0ab4, B:398:0x0d1b, B:334:0x0abd, B:336:0x0adb, B:341:0x0af8, B:343:0x0b18, B:344:0x0b20, B:346:0x0b26, B:348:0x0b38, B:354:0x0b4e, B:356:0x0b64, B:357:0x0b87, B:359:0x0b93, B:361:0x0ba9, B:362:0x0be9, B:368:0x0c05, B:370:0x0c10, B:372:0x0c14, B:374:0x0c18, B:376:0x0c1c, B:377:0x0c28, B:378:0x0c2d, B:380:0x0c33, B:382:0x0c4b, B:383:0x0c50, B:397:0x0d18, B:384:0x0c8f, B:386:0x0c94, B:390:0x0ca8, B:392:0x0cc7, B:393:0x0cce, B:396:0x0d0c, B:387:0x0c99, B:339:0x0ae1, B:399:0x0d26, B:401:0x0d33, B:402:0x0d47, B:403:0x0d4f, B:405:0x0d55, B:407:0x0d6b, B:409:0x0d7d, B:430:0x0e2d, B:432:0x0e33, B:434:0x0e48, B:437:0x0e4f, B:442:0x0e92, B:438:0x0e5e, B:440:0x0e6c, B:441:0x0e79, B:443:0x0ea1, B:444:0x0eba, B:447:0x0ec2, B:448:0x0ec7, B:449:0x0ed7, B:451:0x0ef1, B:452:0x0f0e, B:453:0x0f16, B:457:0x0f36, B:456:0x0f21, B:411:0x0d99, B:413:0x0d9f, B:415:0x0daf, B:417:0x0db6, B:423:0x0dcc, B:425:0x0dd3, B:427:0x0e1e, B:429:0x0e25, B:428:0x0e22, B:424:0x0dd0, B:416:0x0db3, B:281:0x090c, B:283:0x0912, B:285:0x0918, B:265:0x0840, B:261:0x080f, B:255:0x07b8, B:257:0x07be, B:458:0x0f3f), top: B:464:0x0019, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0b87 A[Catch: all -> 0x0121, TryCatch #0 {all -> 0x0121, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x0076, B:15:0x00a4, B:17:0x00e1, B:20:0x00fa, B:22:0x0104, B:226:0x0712, B:26:0x0132, B:29:0x0144, B:31:0x014a, B:46:0x018e, B:48:0x01a0, B:51:0x01c7, B:53:0x01cd, B:55:0x01dd, B:57:0x01eb, B:59:0x01fb, B:60:0x0206, B:61:0x0209, B:64:0x0221, B:73:0x0252, B:76:0x025c, B:78:0x026a, B:83:0x02c6, B:79:0x028e, B:81:0x029e, B:87:0x02d5, B:89:0x02ff, B:90:0x0327, B:92:0x035c, B:94:0x0362, B:97:0x036e, B:99:0x03a3, B:100:0x03c0, B:102:0x03c6, B:104:0x03d4, B:108:0x03e8, B:105:0x03dc, B:111:0x03ef, B:114:0x03f6, B:115:0x0415, B:117:0x0430, B:118:0x043c, B:121:0x0446, B:127:0x0469, B:124:0x0458, B:149:0x04e3, B:151:0x04ef, B:154:0x0500, B:156:0x0511, B:158:0x051d, B:193:0x05e2, B:195:0x05e8, B:196:0x05f4, B:198:0x05fa, B:200:0x060a, B:202:0x0614, B:203:0x0627, B:205:0x062d, B:206:0x0646, B:208:0x064c, B:209:0x066a, B:210:0x0678, B:214:0x069f, B:211:0x067e, B:213:0x068a, B:215:0x06a6, B:216:0x06c3, B:218:0x06c9, B:220:0x06dc, B:221:0x06e9, B:223:0x06f0, B:225:0x06fe, B:163:0x0538, B:165:0x0546, B:168:0x0557, B:170:0x0568, B:172:0x0574, B:174:0x0583, B:176:0x0592, B:179:0x059e, B:181:0x05a8, B:183:0x05b2, B:186:0x05bd, B:188:0x05c3, B:190:0x05d3, B:191:0x05de, B:131:0x0471, B:133:0x047d, B:135:0x0489, B:148:0x04cd, B:140:0x04a5, B:143:0x04b7, B:145:0x04bd, B:147:0x04c7, B:35:0x0154, B:37:0x0161, B:39:0x016f, B:41:0x0175, B:45:0x0180, B:229:0x072b, B:231:0x073d, B:233:0x0746, B:244:0x0776, B:234:0x074e, B:236:0x0757, B:238:0x075d, B:241:0x0769, B:243:0x0771, B:245:0x0779, B:246:0x0785, B:249:0x078d, B:251:0x079f, B:252:0x07aa, B:254:0x07b2, B:258:0x07e1, B:260:0x07fd, B:262:0x0812, B:264:0x082e, B:266:0x0843, B:267:0x085f, B:269:0x0865, B:271:0x087d, B:272:0x088b, B:274:0x089b, B:275:0x08a9, B:276:0x08ac, B:278:0x08f6, B:280:0x08fc, B:286:0x0927, B:288:0x092f, B:289:0x094d, B:291:0x0953, B:292:0x0967, B:294:0x097e, B:296:0x098f, B:298:0x09a1, B:300:0x09ab, B:301:0x09ae, B:303:0x0a09, B:304:0x0a1c, B:307:0x0a24, B:310:0x0a43, B:312:0x0a5c, B:314:0x0a71, B:316:0x0a76, B:318:0x0a7a, B:320:0x0a7e, B:322:0x0a88, B:324:0x0a91, B:326:0x0a95, B:328:0x0a9b, B:330:0x0aa6, B:332:0x0ab4, B:398:0x0d1b, B:334:0x0abd, B:336:0x0adb, B:341:0x0af8, B:343:0x0b18, B:344:0x0b20, B:346:0x0b26, B:348:0x0b38, B:354:0x0b4e, B:356:0x0b64, B:357:0x0b87, B:359:0x0b93, B:361:0x0ba9, B:362:0x0be9, B:368:0x0c05, B:370:0x0c10, B:372:0x0c14, B:374:0x0c18, B:376:0x0c1c, B:377:0x0c28, B:378:0x0c2d, B:380:0x0c33, B:382:0x0c4b, B:383:0x0c50, B:397:0x0d18, B:384:0x0c8f, B:386:0x0c94, B:390:0x0ca8, B:392:0x0cc7, B:393:0x0cce, B:396:0x0d0c, B:387:0x0c99, B:339:0x0ae1, B:399:0x0d26, B:401:0x0d33, B:402:0x0d47, B:403:0x0d4f, B:405:0x0d55, B:407:0x0d6b, B:409:0x0d7d, B:430:0x0e2d, B:432:0x0e33, B:434:0x0e48, B:437:0x0e4f, B:442:0x0e92, B:438:0x0e5e, B:440:0x0e6c, B:441:0x0e79, B:443:0x0ea1, B:444:0x0eba, B:447:0x0ec2, B:448:0x0ec7, B:449:0x0ed7, B:451:0x0ef1, B:452:0x0f0e, B:453:0x0f16, B:457:0x0f36, B:456:0x0f21, B:411:0x0d99, B:413:0x0d9f, B:415:0x0daf, B:417:0x0db6, B:423:0x0dcc, B:425:0x0dd3, B:427:0x0e1e, B:429:0x0e25, B:428:0x0e22, B:424:0x0dd0, B:416:0x0db3, B:281:0x090c, B:283:0x0912, B:285:0x0918, B:265:0x0840, B:261:0x080f, B:255:0x07b8, B:257:0x07be, B:458:0x0f3f), top: B:464:0x0019, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:432:0x0e33 A[Catch: all -> 0x0121, TryCatch #0 {all -> 0x0121, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x0076, B:15:0x00a4, B:17:0x00e1, B:20:0x00fa, B:22:0x0104, B:226:0x0712, B:26:0x0132, B:29:0x0144, B:31:0x014a, B:46:0x018e, B:48:0x01a0, B:51:0x01c7, B:53:0x01cd, B:55:0x01dd, B:57:0x01eb, B:59:0x01fb, B:60:0x0206, B:61:0x0209, B:64:0x0221, B:73:0x0252, B:76:0x025c, B:78:0x026a, B:83:0x02c6, B:79:0x028e, B:81:0x029e, B:87:0x02d5, B:89:0x02ff, B:90:0x0327, B:92:0x035c, B:94:0x0362, B:97:0x036e, B:99:0x03a3, B:100:0x03c0, B:102:0x03c6, B:104:0x03d4, B:108:0x03e8, B:105:0x03dc, B:111:0x03ef, B:114:0x03f6, B:115:0x0415, B:117:0x0430, B:118:0x043c, B:121:0x0446, B:127:0x0469, B:124:0x0458, B:149:0x04e3, B:151:0x04ef, B:154:0x0500, B:156:0x0511, B:158:0x051d, B:193:0x05e2, B:195:0x05e8, B:196:0x05f4, B:198:0x05fa, B:200:0x060a, B:202:0x0614, B:203:0x0627, B:205:0x062d, B:206:0x0646, B:208:0x064c, B:209:0x066a, B:210:0x0678, B:214:0x069f, B:211:0x067e, B:213:0x068a, B:215:0x06a6, B:216:0x06c3, B:218:0x06c9, B:220:0x06dc, B:221:0x06e9, B:223:0x06f0, B:225:0x06fe, B:163:0x0538, B:165:0x0546, B:168:0x0557, B:170:0x0568, B:172:0x0574, B:174:0x0583, B:176:0x0592, B:179:0x059e, B:181:0x05a8, B:183:0x05b2, B:186:0x05bd, B:188:0x05c3, B:190:0x05d3, B:191:0x05de, B:131:0x0471, B:133:0x047d, B:135:0x0489, B:148:0x04cd, B:140:0x04a5, B:143:0x04b7, B:145:0x04bd, B:147:0x04c7, B:35:0x0154, B:37:0x0161, B:39:0x016f, B:41:0x0175, B:45:0x0180, B:229:0x072b, B:231:0x073d, B:233:0x0746, B:244:0x0776, B:234:0x074e, B:236:0x0757, B:238:0x075d, B:241:0x0769, B:243:0x0771, B:245:0x0779, B:246:0x0785, B:249:0x078d, B:251:0x079f, B:252:0x07aa, B:254:0x07b2, B:258:0x07e1, B:260:0x07fd, B:262:0x0812, B:264:0x082e, B:266:0x0843, B:267:0x085f, B:269:0x0865, B:271:0x087d, B:272:0x088b, B:274:0x089b, B:275:0x08a9, B:276:0x08ac, B:278:0x08f6, B:280:0x08fc, B:286:0x0927, B:288:0x092f, B:289:0x094d, B:291:0x0953, B:292:0x0967, B:294:0x097e, B:296:0x098f, B:298:0x09a1, B:300:0x09ab, B:301:0x09ae, B:303:0x0a09, B:304:0x0a1c, B:307:0x0a24, B:310:0x0a43, B:312:0x0a5c, B:314:0x0a71, B:316:0x0a76, B:318:0x0a7a, B:320:0x0a7e, B:322:0x0a88, B:324:0x0a91, B:326:0x0a95, B:328:0x0a9b, B:330:0x0aa6, B:332:0x0ab4, B:398:0x0d1b, B:334:0x0abd, B:336:0x0adb, B:341:0x0af8, B:343:0x0b18, B:344:0x0b20, B:346:0x0b26, B:348:0x0b38, B:354:0x0b4e, B:356:0x0b64, B:357:0x0b87, B:359:0x0b93, B:361:0x0ba9, B:362:0x0be9, B:368:0x0c05, B:370:0x0c10, B:372:0x0c14, B:374:0x0c18, B:376:0x0c1c, B:377:0x0c28, B:378:0x0c2d, B:380:0x0c33, B:382:0x0c4b, B:383:0x0c50, B:397:0x0d18, B:384:0x0c8f, B:386:0x0c94, B:390:0x0ca8, B:392:0x0cc7, B:393:0x0cce, B:396:0x0d0c, B:387:0x0c99, B:339:0x0ae1, B:399:0x0d26, B:401:0x0d33, B:402:0x0d47, B:403:0x0d4f, B:405:0x0d55, B:407:0x0d6b, B:409:0x0d7d, B:430:0x0e2d, B:432:0x0e33, B:434:0x0e48, B:437:0x0e4f, B:442:0x0e92, B:438:0x0e5e, B:440:0x0e6c, B:441:0x0e79, B:443:0x0ea1, B:444:0x0eba, B:447:0x0ec2, B:448:0x0ec7, B:449:0x0ed7, B:451:0x0ef1, B:452:0x0f0e, B:453:0x0f16, B:457:0x0f36, B:456:0x0f21, B:411:0x0d99, B:413:0x0d9f, B:415:0x0daf, B:417:0x0db6, B:423:0x0dcc, B:425:0x0dd3, B:427:0x0e1e, B:429:0x0e25, B:428:0x0e22, B:424:0x0dd0, B:416:0x0db3, B:281:0x090c, B:283:0x0912, B:285:0x0918, B:265:0x0840, B:261:0x080f, B:255:0x07b8, B:257:0x07be, B:458:0x0f3f), top: B:464:0x0019, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0ec0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0ef1 A[Catch: all -> 0x0121, TryCatch #0 {all -> 0x0121, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x0076, B:15:0x00a4, B:17:0x00e1, B:20:0x00fa, B:22:0x0104, B:226:0x0712, B:26:0x0132, B:29:0x0144, B:31:0x014a, B:46:0x018e, B:48:0x01a0, B:51:0x01c7, B:53:0x01cd, B:55:0x01dd, B:57:0x01eb, B:59:0x01fb, B:60:0x0206, B:61:0x0209, B:64:0x0221, B:73:0x0252, B:76:0x025c, B:78:0x026a, B:83:0x02c6, B:79:0x028e, B:81:0x029e, B:87:0x02d5, B:89:0x02ff, B:90:0x0327, B:92:0x035c, B:94:0x0362, B:97:0x036e, B:99:0x03a3, B:100:0x03c0, B:102:0x03c6, B:104:0x03d4, B:108:0x03e8, B:105:0x03dc, B:111:0x03ef, B:114:0x03f6, B:115:0x0415, B:117:0x0430, B:118:0x043c, B:121:0x0446, B:127:0x0469, B:124:0x0458, B:149:0x04e3, B:151:0x04ef, B:154:0x0500, B:156:0x0511, B:158:0x051d, B:193:0x05e2, B:195:0x05e8, B:196:0x05f4, B:198:0x05fa, B:200:0x060a, B:202:0x0614, B:203:0x0627, B:205:0x062d, B:206:0x0646, B:208:0x064c, B:209:0x066a, B:210:0x0678, B:214:0x069f, B:211:0x067e, B:213:0x068a, B:215:0x06a6, B:216:0x06c3, B:218:0x06c9, B:220:0x06dc, B:221:0x06e9, B:223:0x06f0, B:225:0x06fe, B:163:0x0538, B:165:0x0546, B:168:0x0557, B:170:0x0568, B:172:0x0574, B:174:0x0583, B:176:0x0592, B:179:0x059e, B:181:0x05a8, B:183:0x05b2, B:186:0x05bd, B:188:0x05c3, B:190:0x05d3, B:191:0x05de, B:131:0x0471, B:133:0x047d, B:135:0x0489, B:148:0x04cd, B:140:0x04a5, B:143:0x04b7, B:145:0x04bd, B:147:0x04c7, B:35:0x0154, B:37:0x0161, B:39:0x016f, B:41:0x0175, B:45:0x0180, B:229:0x072b, B:231:0x073d, B:233:0x0746, B:244:0x0776, B:234:0x074e, B:236:0x0757, B:238:0x075d, B:241:0x0769, B:243:0x0771, B:245:0x0779, B:246:0x0785, B:249:0x078d, B:251:0x079f, B:252:0x07aa, B:254:0x07b2, B:258:0x07e1, B:260:0x07fd, B:262:0x0812, B:264:0x082e, B:266:0x0843, B:267:0x085f, B:269:0x0865, B:271:0x087d, B:272:0x088b, B:274:0x089b, B:275:0x08a9, B:276:0x08ac, B:278:0x08f6, B:280:0x08fc, B:286:0x0927, B:288:0x092f, B:289:0x094d, B:291:0x0953, B:292:0x0967, B:294:0x097e, B:296:0x098f, B:298:0x09a1, B:300:0x09ab, B:301:0x09ae, B:303:0x0a09, B:304:0x0a1c, B:307:0x0a24, B:310:0x0a43, B:312:0x0a5c, B:314:0x0a71, B:316:0x0a76, B:318:0x0a7a, B:320:0x0a7e, B:322:0x0a88, B:324:0x0a91, B:326:0x0a95, B:328:0x0a9b, B:330:0x0aa6, B:332:0x0ab4, B:398:0x0d1b, B:334:0x0abd, B:336:0x0adb, B:341:0x0af8, B:343:0x0b18, B:344:0x0b20, B:346:0x0b26, B:348:0x0b38, B:354:0x0b4e, B:356:0x0b64, B:357:0x0b87, B:359:0x0b93, B:361:0x0ba9, B:362:0x0be9, B:368:0x0c05, B:370:0x0c10, B:372:0x0c14, B:374:0x0c18, B:376:0x0c1c, B:377:0x0c28, B:378:0x0c2d, B:380:0x0c33, B:382:0x0c4b, B:383:0x0c50, B:397:0x0d18, B:384:0x0c8f, B:386:0x0c94, B:390:0x0ca8, B:392:0x0cc7, B:393:0x0cce, B:396:0x0d0c, B:387:0x0c99, B:339:0x0ae1, B:399:0x0d26, B:401:0x0d33, B:402:0x0d47, B:403:0x0d4f, B:405:0x0d55, B:407:0x0d6b, B:409:0x0d7d, B:430:0x0e2d, B:432:0x0e33, B:434:0x0e48, B:437:0x0e4f, B:442:0x0e92, B:438:0x0e5e, B:440:0x0e6c, B:441:0x0e79, B:443:0x0ea1, B:444:0x0eba, B:447:0x0ec2, B:448:0x0ec7, B:449:0x0ed7, B:451:0x0ef1, B:452:0x0f0e, B:453:0x0f16, B:457:0x0f36, B:456:0x0f21, B:411:0x0d99, B:413:0x0d9f, B:415:0x0daf, B:417:0x0db6, B:423:0x0dcc, B:425:0x0dd3, B:427:0x0e1e, B:429:0x0e25, B:428:0x0e22, B:424:0x0dd0, B:416:0x0db3, B:281:0x090c, B:283:0x0912, B:285:0x0918, B:265:0x0840, B:261:0x080f, B:255:0x07b8, B:257:0x07be, B:458:0x0f3f), top: B:464:0x0019, inners: #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean I(long r47, java.lang.String r49) {
        /*
            Method dump skipped, instruction units count: 3927
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut5.I(long, java.lang.String):boolean");
    }

    public final void J(hi5 hi5Var, long j, boolean z) throws Throwable {
        du5 du5Var;
        Object obj;
        String str = true != z ? "_lte" : "_se";
        s45 s45Var = this.c;
        T(s45Var);
        du5 du5VarJ0 = s45Var.j0(hi5Var.q(), str);
        if (du5VarJ0 == null || (obj = du5VarJ0.e) == null) {
            String strQ = hi5Var.q();
            f().getClass();
            du5Var = new du5(strQ, "auto", str, System.currentTimeMillis(), Long.valueOf(j));
        } else {
            String strQ2 = hi5Var.q();
            f().getClass();
            du5Var = new du5(strQ2, "auto", str, System.currentTimeMillis(), Long.valueOf(((Long) obj).longValue() + j));
        }
        kj5 kj5VarZ = lj5.z();
        kj5VarZ.c();
        ((lj5) kj5VarZ.b).B(str);
        f().getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        kj5VarZ.c();
        ((lj5) kj5VarZ.b).A(jCurrentTimeMillis);
        Object obj2 = du5Var.e;
        long jLongValue = ((Long) obj2).longValue();
        kj5VarZ.c();
        ((lj5) kj5VarZ.b).E(jLongValue);
        lj5 lj5Var = (lj5) kj5VarZ.f();
        int iD0 = xf5.d0(str, hi5Var);
        if (iD0 >= 0) {
            hi5Var.c();
            ((li5) hi5Var.b).b0(iD0, lj5Var);
        } else {
            hi5Var.c();
            ((li5) hi5Var.b).c0(lj5Var);
        }
        if (j > 0) {
            s45 s45Var2 = this.c;
            T(s45Var2);
            s45Var2.i0(du5Var);
            a().o.d(true != z ? "lifetime" : "session-scoped", obj2, "Updated engagement user property. scope, value");
        }
    }

    public final boolean K(nh5 nh5Var, nh5 nh5Var2) {
        n95.e("_e".equals(nh5Var.o()));
        i0();
        uh5 uh5VarX = xf5.x("_sc", (oh5) nh5Var.f());
        String strR = uh5VarX == null ? null : uh5VarX.r();
        i0();
        uh5 uh5VarX2 = xf5.x("_pc", (oh5) nh5Var2.f());
        String strR2 = uh5VarX2 != null ? uh5VarX2.r() : null;
        if (strR2 == null || !strR2.equals(strR)) {
            return false;
        }
        n95.e("_e".equals(nh5Var.o()));
        i0();
        uh5 uh5VarX3 = xf5.x("_et", (oh5) nh5Var.f());
        if (uh5VarX3 == null || !uh5VarX3.s() || uh5VarX3.t() <= 0) {
            return true;
        }
        long jT = uh5VarX3.t();
        i0();
        uh5 uh5VarX4 = xf5.x("_et", (oh5) nh5Var2.f());
        if (uh5VarX4 != null && uh5VarX4.t() > 0) {
            jT += uh5VarX4.t();
        }
        i0();
        xf5.v(nh5Var2, "_et", Long.valueOf(jT));
        i0();
        xf5.v(nh5Var, "_fr", 1L);
        return true;
    }

    public final boolean L() {
        b().p();
        k0();
        s45 s45Var = this.c;
        T(s45Var);
        if (s45Var.Z("select count(1) > 0 from raw_events", null) != 0) {
            return true;
        }
        s45 s45Var2 = this.c;
        T(s45Var2);
        return !TextUtils.isEmpty(s45Var2.x());
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x032a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void N() {
        /*
            Method dump skipped, instruction units count: 977
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut5.N():void");
    }

    public final void O() {
        b().p();
        if (this.t || this.u || this.v) {
            a().o.e("Not stopping services. fetch, network, upload", Boolean.valueOf(this.t), Boolean.valueOf(this.u), Boolean.valueOf(this.v));
            return;
        }
        a().o.b("Stopping uploading service(s)");
        ArrayList arrayList = this.p;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
        ArrayList arrayList2 = this.p;
        n95.j(arrayList2);
        arrayList2.clear();
    }

    public final Boolean P(ag5 ag5Var) {
        try {
            long jP = ag5Var.P();
            ji5 ji5Var = this.l;
            if (jP != -2147483648L) {
                if (ag5Var.P() == jh4.a(ji5Var.a).c(0, ag5Var.D()).versionCode) {
                    return Boolean.TRUE;
                }
            } else {
                String str = jh4.a(ji5Var.a).c(0, ag5Var.D()).versionName;
                String strN = ag5Var.N();
                if (strN != null && strN.equals(str)) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final aw5 Q(String str) {
        s45 s45Var = this.c;
        T(s45Var);
        ag5 ag5VarR0 = s45Var.r0(str);
        if (ag5VarR0 != null) {
            ji5 ji5Var = ag5VarR0.a;
            if (!TextUtils.isEmpty(ag5VarR0.N())) {
                Boolean boolP = P(ag5VarR0);
                if (boolP != null && !boolP.booleanValue()) {
                    a().g.c(if5.x(str), "App version does not match; dropping. appId");
                    return null;
                }
                String strG = ag5VarR0.G();
                String strN = ag5VarR0.N();
                long jP = ag5VarR0.P();
                ci5 ci5Var = ji5Var.g;
                ji5.l(ci5Var);
                ci5Var.p();
                String str2 = ag5VarR0.l;
                ci5 ci5Var2 = ji5Var.g;
                ji5.l(ci5Var2);
                ci5Var2.p();
                long j = ag5VarR0.m;
                ci5 ci5Var3 = ji5Var.g;
                ji5.l(ci5Var3);
                ci5Var3.p();
                long j2 = ag5VarR0.n;
                ci5 ci5Var4 = ji5Var.g;
                ji5.l(ci5Var4);
                ci5Var4.p();
                boolean z = ag5VarR0.o;
                String strJ = ag5VarR0.J();
                ci5 ci5Var5 = ji5Var.g;
                ji5.l(ci5Var5);
                ci5Var5.p();
                boolean z2 = ag5VarR0.p;
                Boolean boolW = ag5VarR0.w();
                long jB = ag5VarR0.b();
                ci5 ci5Var6 = ji5Var.g;
                ji5.l(ci5Var6);
                ci5Var6.p();
                ArrayList arrayList = ag5VarR0.s;
                String strG2 = d(str).g();
                boolean zY = ag5VarR0.y();
                ci5 ci5Var7 = ji5Var.g;
                ji5.l(ci5Var7);
                ci5Var7.p();
                long j3 = ag5VarR0.v;
                int i = d(str).b;
                String str3 = n0(str).b;
                ci5 ci5Var8 = ji5Var.g;
                ji5.l(ci5Var8);
                ci5Var8.p();
                int i2 = ag5VarR0.x;
                ci5 ci5Var9 = ji5Var.g;
                ji5.l(ci5Var9);
                ci5Var9.p();
                return new aw5(str, strG, strN, jP, str2, j, j2, (String) null, z, false, strJ, 0L, 0, z2, false, boolW, jB, (List) arrayList, strG2, "", (String) null, zY, j3, i, str3, i2, ag5VarR0.B, ag5VarR0.C(), ag5VarR0.s(), 0L, ag5VarR0.t());
            }
        }
        a().n.c(str, "No app data available; dropping");
        return null;
    }

    public final boolean R(String str, String str2) throws Throwable {
        s45 s45Var = this.c;
        T(s45Var);
        k55 k55VarN = s45Var.N("events", str, str2);
        return k55VarN == null || k55VarN.c < 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V(defpackage.bu5 r24, defpackage.aw5 r25) {
        /*
            Method dump skipped, instruction units count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut5.V(bu5, aw5):void");
    }

    public final void W(String str, aw5 aw5Var) {
        b().p();
        k0();
        boolean zS = S(aw5Var);
        String str2 = aw5Var.f;
        if (zS) {
            if (!aw5Var.m) {
                b0(aw5Var);
                return;
            }
            Boolean boolU = U(aw5Var);
            if ("_npa".equals(str) && boolU != null) {
                a().n.b("Falling back to manifest metadata value for ad personalization");
                f().getClass();
                V(new bu5(System.currentTimeMillis(), Long.valueOf(true != boolU.booleanValue() ? 0L : 1L), "_npa", "auto"), aw5Var);
                return;
            }
            sb0 sb0Var = a().n;
            ji5 ji5Var = this.l;
            sb0Var.c(ji5Var.j.c(str), "Removing user property");
            s45 s45Var = this.c;
            T(s45Var);
            s45Var.b0();
            try {
                b0(aw5Var);
                if ("_id".equals(str)) {
                    s45 s45Var2 = this.c;
                    T(s45Var2);
                    n95.j(str2);
                    s45Var2.h0(str2, "_lair");
                }
                s45 s45Var3 = this.c;
                T(s45Var3);
                n95.j(str2);
                s45Var3.h0(str2, str);
                s45 s45Var4 = this.c;
                T(s45Var4);
                s45Var4.c0();
                a().n.c(ji5Var.j.c(str), "User property removed");
                s45 s45Var5 = this.c;
                T(s45Var5);
                s45Var5.d0();
            } catch (Throwable th) {
                s45 s45Var6 = this.c;
                T(s45Var6);
                s45Var6.d0();
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0426 A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:24:0x00a4, B:26:0x00b4, B:34:0x00cb, B:38:0x00db, B:40:0x00ea, B:46:0x00ff, B:48:0x010c, B:50:0x0119, B:53:0x0122, B:56:0x0139, B:59:0x0152, B:62:0x0176, B:65:0x0183, B:67:0x019b, B:105:0x0274, B:107:0x029f, B:108:0x02a2, B:110:0x02c1, B:151:0x0383, B:152:0x0386, B:154:0x0393, B:155:0x03a3, B:166:0x0449, B:113:0x02d8, B:118:0x02f7, B:120:0x02ff, B:122:0x0305, B:126:0x0318, B:130:0x032a, B:134:0x0335, B:137:0x0348, B:142:0x0367, B:144:0x036c, B:146:0x0374, B:148:0x037a, B:140:0x0355, B:128:0x0323, B:116:0x02e5, B:69:0x01aa, B:71:0x01d4, B:72:0x01df, B:74:0x01e6, B:76:0x01ec, B:78:0x01f6, B:80:0x01fc, B:82:0x0202, B:84:0x0208, B:85:0x020d, B:87:0x021f, B:89:0x0225, B:95:0x0235, B:101:0x023f, B:102:0x0250, B:103:0x025c, B:104:0x0268, B:156:0x03bc, B:158:0x03f0, B:159:0x03f3, B:161:0x0400, B:162:0x040e, B:163:0x0426, B:165:0x042d, B:54:0x012d, B:49:0x0116, B:42:0x00f4, B:45:0x00fc), top: B:171:0x00a4, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010c A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:24:0x00a4, B:26:0x00b4, B:34:0x00cb, B:38:0x00db, B:40:0x00ea, B:46:0x00ff, B:48:0x010c, B:50:0x0119, B:53:0x0122, B:56:0x0139, B:59:0x0152, B:62:0x0176, B:65:0x0183, B:67:0x019b, B:105:0x0274, B:107:0x029f, B:108:0x02a2, B:110:0x02c1, B:151:0x0383, B:152:0x0386, B:154:0x0393, B:155:0x03a3, B:166:0x0449, B:113:0x02d8, B:118:0x02f7, B:120:0x02ff, B:122:0x0305, B:126:0x0318, B:130:0x032a, B:134:0x0335, B:137:0x0348, B:142:0x0367, B:144:0x036c, B:146:0x0374, B:148:0x037a, B:140:0x0355, B:128:0x0323, B:116:0x02e5, B:69:0x01aa, B:71:0x01d4, B:72:0x01df, B:74:0x01e6, B:76:0x01ec, B:78:0x01f6, B:80:0x01fc, B:82:0x0202, B:84:0x0208, B:85:0x020d, B:87:0x021f, B:89:0x0225, B:95:0x0235, B:101:0x023f, B:102:0x0250, B:103:0x025c, B:104:0x0268, B:156:0x03bc, B:158:0x03f0, B:159:0x03f3, B:161:0x0400, B:162:0x040e, B:163:0x0426, B:165:0x042d, B:54:0x012d, B:49:0x0116, B:42:0x00f4, B:45:0x00fc), top: B:171:0x00a4, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0116 A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:24:0x00a4, B:26:0x00b4, B:34:0x00cb, B:38:0x00db, B:40:0x00ea, B:46:0x00ff, B:48:0x010c, B:50:0x0119, B:53:0x0122, B:56:0x0139, B:59:0x0152, B:62:0x0176, B:65:0x0183, B:67:0x019b, B:105:0x0274, B:107:0x029f, B:108:0x02a2, B:110:0x02c1, B:151:0x0383, B:152:0x0386, B:154:0x0393, B:155:0x03a3, B:166:0x0449, B:113:0x02d8, B:118:0x02f7, B:120:0x02ff, B:122:0x0305, B:126:0x0318, B:130:0x032a, B:134:0x0335, B:137:0x0348, B:142:0x0367, B:144:0x036c, B:146:0x0374, B:148:0x037a, B:140:0x0355, B:128:0x0323, B:116:0x02e5, B:69:0x01aa, B:71:0x01d4, B:72:0x01df, B:74:0x01e6, B:76:0x01ec, B:78:0x01f6, B:80:0x01fc, B:82:0x0202, B:84:0x0208, B:85:0x020d, B:87:0x021f, B:89:0x0225, B:95:0x0235, B:101:0x023f, B:102:0x0250, B:103:0x025c, B:104:0x0268, B:156:0x03bc, B:158:0x03f0, B:159:0x03f3, B:161:0x0400, B:162:0x040e, B:163:0x0426, B:165:0x042d, B:54:0x012d, B:49:0x0116, B:42:0x00f4, B:45:0x00fc), top: B:171:0x00a4, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0122 A[Catch: all -> 0x00c4, TRY_ENTER, TryCatch #0 {all -> 0x00c4, blocks: (B:24:0x00a4, B:26:0x00b4, B:34:0x00cb, B:38:0x00db, B:40:0x00ea, B:46:0x00ff, B:48:0x010c, B:50:0x0119, B:53:0x0122, B:56:0x0139, B:59:0x0152, B:62:0x0176, B:65:0x0183, B:67:0x019b, B:105:0x0274, B:107:0x029f, B:108:0x02a2, B:110:0x02c1, B:151:0x0383, B:152:0x0386, B:154:0x0393, B:155:0x03a3, B:166:0x0449, B:113:0x02d8, B:118:0x02f7, B:120:0x02ff, B:122:0x0305, B:126:0x0318, B:130:0x032a, B:134:0x0335, B:137:0x0348, B:142:0x0367, B:144:0x036c, B:146:0x0374, B:148:0x037a, B:140:0x0355, B:128:0x0323, B:116:0x02e5, B:69:0x01aa, B:71:0x01d4, B:72:0x01df, B:74:0x01e6, B:76:0x01ec, B:78:0x01f6, B:80:0x01fc, B:82:0x0202, B:84:0x0208, B:85:0x020d, B:87:0x021f, B:89:0x0225, B:95:0x0235, B:101:0x023f, B:102:0x0250, B:103:0x025c, B:104:0x0268, B:156:0x03bc, B:158:0x03f0, B:159:0x03f3, B:161:0x0400, B:162:0x040e, B:163:0x0426, B:165:0x042d, B:54:0x012d, B:49:0x0116, B:42:0x00f4, B:45:0x00fc), top: B:171:0x00a4, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012d A[Catch: all -> 0x00c4, TryCatch #0 {all -> 0x00c4, blocks: (B:24:0x00a4, B:26:0x00b4, B:34:0x00cb, B:38:0x00db, B:40:0x00ea, B:46:0x00ff, B:48:0x010c, B:50:0x0119, B:53:0x0122, B:56:0x0139, B:59:0x0152, B:62:0x0176, B:65:0x0183, B:67:0x019b, B:105:0x0274, B:107:0x029f, B:108:0x02a2, B:110:0x02c1, B:151:0x0383, B:152:0x0386, B:154:0x0393, B:155:0x03a3, B:166:0x0449, B:113:0x02d8, B:118:0x02f7, B:120:0x02ff, B:122:0x0305, B:126:0x0318, B:130:0x032a, B:134:0x0335, B:137:0x0348, B:142:0x0367, B:144:0x036c, B:146:0x0374, B:148:0x037a, B:140:0x0355, B:128:0x0323, B:116:0x02e5, B:69:0x01aa, B:71:0x01d4, B:72:0x01df, B:74:0x01e6, B:76:0x01ec, B:78:0x01f6, B:80:0x01fc, B:82:0x0202, B:84:0x0208, B:85:0x020d, B:87:0x021f, B:89:0x0225, B:95:0x0235, B:101:0x023f, B:102:0x0250, B:103:0x025c, B:104:0x0268, B:156:0x03bc, B:158:0x03f0, B:159:0x03f3, B:161:0x0400, B:162:0x040e, B:163:0x0426, B:165:0x042d, B:54:0x012d, B:49:0x0116, B:42:0x00f4, B:45:0x00fc), top: B:171:0x00a4, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0139 A[Catch: all -> 0x00c4, TRY_LEAVE, TryCatch #0 {all -> 0x00c4, blocks: (B:24:0x00a4, B:26:0x00b4, B:34:0x00cb, B:38:0x00db, B:40:0x00ea, B:46:0x00ff, B:48:0x010c, B:50:0x0119, B:53:0x0122, B:56:0x0139, B:59:0x0152, B:62:0x0176, B:65:0x0183, B:67:0x019b, B:105:0x0274, B:107:0x029f, B:108:0x02a2, B:110:0x02c1, B:151:0x0383, B:152:0x0386, B:154:0x0393, B:155:0x03a3, B:166:0x0449, B:113:0x02d8, B:118:0x02f7, B:120:0x02ff, B:122:0x0305, B:126:0x0318, B:130:0x032a, B:134:0x0335, B:137:0x0348, B:142:0x0367, B:144:0x036c, B:146:0x0374, B:148:0x037a, B:140:0x0355, B:128:0x0323, B:116:0x02e5, B:69:0x01aa, B:71:0x01d4, B:72:0x01df, B:74:0x01e6, B:76:0x01ec, B:78:0x01f6, B:80:0x01fc, B:82:0x0202, B:84:0x0208, B:85:0x020d, B:87:0x021f, B:89:0x0225, B:95:0x0235, B:101:0x023f, B:102:0x0250, B:103:0x025c, B:104:0x0268, B:156:0x03bc, B:158:0x03f0, B:159:0x03f3, B:161:0x0400, B:162:0x040e, B:163:0x0426, B:165:0x042d, B:54:0x012d, B:49:0x0116, B:42:0x00f4, B:45:0x00fc), top: B:171:0x00a4, inners: #2, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X(defpackage.aw5 r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1123
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut5.X(aw5):void");
    }

    public final void Y(n35 n35Var, aw5 aw5Var) {
        p55 p55Var;
        n95.g(n35Var.f);
        n95.j(n35Var.g);
        n95.j(n35Var.h);
        n95.g(n35Var.h.g);
        b().p();
        k0();
        if (S(aw5Var)) {
            if (!aw5Var.m) {
                b0(aw5Var);
                return;
            }
            n35 n35Var2 = new n35(n35Var);
            boolean z = false;
            n35Var2.j = false;
            s45 s45Var = this.c;
            T(s45Var);
            s45Var.b0();
            try {
                s45 s45Var2 = this.c;
                T(s45Var2);
                String str = n35Var2.f;
                n95.j(str);
                n35 n35VarN0 = s45Var2.n0(str, n35Var2.h.g);
                ji5 ji5Var = this.l;
                if (n35VarN0 != null && !n35VarN0.g.equals(n35Var2.g)) {
                    a().j.e("Updating a conditional user property with different origin. name, origin, origin (from DB)", ji5Var.j.c(n35Var2.h.g), n35Var2.g, n35VarN0.g);
                }
                if (n35VarN0 != null && n35VarN0.j) {
                    n35Var2.g = n35VarN0.g;
                    n35Var2.i = n35VarN0.i;
                    n35Var2.m = n35VarN0.m;
                    n35Var2.k = n35VarN0.k;
                    n35Var2.n = n35VarN0.n;
                    n35Var2.j = true;
                    bu5 bu5Var = n35Var2.h;
                    n35Var2.h = new bu5(n35VarN0.h.h, bu5Var.f(), bu5Var.g, n35VarN0.h.k);
                } else if (TextUtils.isEmpty(n35Var2.k)) {
                    bu5 bu5Var2 = n35Var2.h;
                    n35Var2.h = new bu5(n35Var2.i, bu5Var2.f(), bu5Var2.g, n35Var2.h.k);
                    n35Var2.j = true;
                    z = true;
                }
                if (n35Var2.j) {
                    bu5 bu5Var3 = n35Var2.h;
                    String str2 = n35Var2.f;
                    n95.j(str2);
                    String str3 = n35Var2.g;
                    String str4 = bu5Var3.g;
                    long j = bu5Var3.h;
                    Object objF = bu5Var3.f();
                    n95.j(objF);
                    du5 du5Var = new du5(str2, str3, str4, j, objF);
                    Object obj = du5Var.e;
                    String str5 = du5Var.c;
                    s45 s45Var3 = this.c;
                    T(s45Var3);
                    if (s45Var3.i0(du5Var)) {
                        a().n.e("User property updated immediately", n35Var2.f, ji5Var.j.c(str5), obj);
                    } else {
                        a().g.e("(2)Too many active user properties, ignoring", if5.x(n35Var2.f), ji5Var.j.c(str5), obj);
                    }
                    if (z && (p55Var = n35Var2.n) != null) {
                        l(new p55(p55Var, n35Var2.i), aw5Var);
                    }
                }
                s45 s45Var4 = this.c;
                T(s45Var4);
                if (s45Var4.m0(n35Var2)) {
                    a().n.e("Conditional property added", n35Var2.f, ji5Var.j.c(n35Var2.h.g), n35Var2.h.f());
                } else {
                    a().g.e("Too many conditional properties, ignoring", if5.x(n35Var2.f), ji5Var.j.c(n35Var2.h.g), n35Var2.h.f());
                }
                s45 s45Var5 = this.c;
                T(s45Var5);
                s45Var5.c0();
                s45 s45Var6 = this.c;
                T(s45Var6);
                s45Var6.d0();
            } catch (Throwable th) {
                s45 s45Var7 = this.c;
                T(s45Var7);
                s45Var7.d0();
                throw th;
            }
        }
    }

    public final void Z(n35 n35Var, aw5 aw5Var) {
        n95.g(n35Var.f);
        n95.j(n35Var.h);
        n95.g(n35Var.h.g);
        b().p();
        k0();
        if (S(aw5Var)) {
            if (!aw5Var.m) {
                b0(aw5Var);
                return;
            }
            s45 s45Var = this.c;
            T(s45Var);
            s45Var.b0();
            try {
                b0(aw5Var);
                String str = n35Var.f;
                n95.j(str);
                s45 s45Var2 = this.c;
                T(s45Var2);
                n35 n35VarN0 = s45Var2.n0(str, n35Var.h.g);
                ji5 ji5Var = this.l;
                if (n35VarN0 != null) {
                    a().n.d(n35Var.f, ji5Var.j.c(n35Var.h.g), "Removing conditional user property");
                    s45 s45Var3 = this.c;
                    T(s45Var3);
                    s45Var3.o0(str, n35Var.h.g);
                    if (n35VarN0.j) {
                        s45 s45Var4 = this.c;
                        T(s45Var4);
                        s45Var4.h0(str, n35Var.h.g);
                    }
                    p55 p55Var = n35Var.p;
                    if (p55Var != null) {
                        n55 n55Var = p55Var.g;
                        p55 p55VarR = j0().R(p55Var.f, n55Var != null ? n55Var.G() : null, n35VarN0.g, p55Var.i, true);
                        n95.j(p55VarR);
                        l(p55VarR, aw5Var);
                    }
                } else {
                    a().j.d(if5.x(n35Var.f), ji5Var.j.c(n35Var.h.g), "Conditional user property doesn't exist");
                }
                s45 s45Var5 = this.c;
                T(s45Var5);
                s45Var5.c0();
                s45 s45Var6 = this.c;
                T(s45Var6);
                s45Var6.d0();
            } catch (Throwable th) {
                s45 s45Var7 = this.c;
                T(s45Var7);
                s45Var7.d0();
                throw th;
            }
        }
    }

    @Override // defpackage.lk5
    public final if5 a() {
        ji5 ji5Var = this.l;
        n95.j(ji5Var);
        if5 if5Var = ji5Var.f;
        ji5.l(if5Var);
        return if5Var;
    }

    public final void a0(aw5 aw5Var, long j) throws Throwable {
        s45 s45Var = this.c;
        T(s45Var);
        String str = aw5Var.f;
        n95.j(str);
        ag5 ag5VarR0 = s45Var.r0(str);
        if (ag5VarR0 != null) {
            j0();
            String str2 = aw5Var.g;
            String strG = ag5VarR0.G();
            boolean zIsEmpty = TextUtils.isEmpty(str2);
            boolean zIsEmpty2 = TextUtils.isEmpty(strG);
            if (!zIsEmpty && !zIsEmpty2) {
                n95.j(str2);
                if (!str2.equals(strG)) {
                    a().j.c(if5.x(ag5VarR0.D()), "New GMP App Id passed in. Removing cached database data. appId");
                    s45 s45Var2 = this.c;
                    T(s45Var2);
                    ji5 ji5Var = (ji5) s45Var2.b;
                    String strD = ag5VarR0.D();
                    s45Var2.q();
                    s45Var2.p();
                    n95.g(strD);
                    try {
                        SQLiteDatabase sQLiteDatabaseE0 = s45Var2.e0();
                        String[] strArr = {strD};
                        int iDelete = sQLiteDatabaseE0.delete("events", "app_id=?", strArr) + sQLiteDatabaseE0.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseE0.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseE0.delete("apps", "app_id=?", strArr) + sQLiteDatabaseE0.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseE0.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseE0.delete("event_filters", "app_id=?", strArr) + sQLiteDatabaseE0.delete("property_filters", "app_id=?", strArr) + sQLiteDatabaseE0.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseE0.delete("consent_settings", "app_id=?", strArr) + sQLiteDatabaseE0.delete("default_event_params", "app_id=?", strArr) + sQLiteDatabaseE0.delete("trigger_uris", "app_id=?", strArr);
                        if (ji5Var.d.z(null, nd5.h1)) {
                            iDelete += sQLiteDatabaseE0.delete("no_data_mode_events", "app_id=?", strArr);
                        }
                        if (iDelete > 0) {
                            if5 if5Var = ji5Var.f;
                            ji5.l(if5Var);
                            if5Var.o.d(strD, Integer.valueOf(iDelete), "Deleted application data. app, records");
                        }
                    } catch (SQLiteException e) {
                        if5 if5Var2 = ji5Var.f;
                        ji5.l(if5Var2);
                        if5Var2.g.d(if5.x(strD), e, "Error deleting application data. appId, error");
                    }
                    ag5VarR0 = null;
                }
            }
        }
        if (ag5VarR0 != null) {
            boolean z = (ag5VarR0.P() == -2147483648L || ag5VarR0.P() == aw5Var.o) ? false : true;
            String strN = ag5VarR0.N();
            if (z || ((ag5VarR0.P() != -2147483648L || strN == null || strN.equals(aw5Var.h)) ? false : true)) {
                Bundle bundle = new Bundle();
                bundle.putString("_pv", strN);
                p55 p55Var = new p55("_au", new n55(bundle), "auto", j);
                if (d0().z(null, nd5.c1)) {
                    i(p55Var, aw5Var);
                } else {
                    j(p55Var, aw5Var);
                }
            }
        }
    }

    @Override // defpackage.lk5
    public final ci5 b() {
        ji5 ji5Var = this.l;
        n95.j(ji5Var);
        ci5 ci5Var = ji5Var.g;
        ji5.l(ci5Var);
        return ci5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x028e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.ag5 b0(defpackage.aw5 r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut5.b0(aw5):ag5");
    }

    @Override // defpackage.lk5
    public final p14 c() {
        return this.l.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    public final List c0(Bundle bundle, aw5 aw5Var) {
        int[] iArr;
        b().p();
        ov5.a();
        u35 u35VarD0 = d0();
        String str = aw5Var.f;
        if (!u35VarD0.z(str, nd5.P0) || str == null) {
            return new ArrayList();
        }
        if (bundle != null) {
            int[] intArray = bundle.getIntArray("uriSources");
            long[] longArray = bundle.getLongArray("uriTimestamps");
            if (intArray != null) {
                if (longArray == null || longArray.length != intArray.length) {
                    a().g.b("Uri sources and timestamps do not match");
                } else {
                    int i = 0;
                    while (i < intArray.length) {
                        s45 s45Var = this.c;
                        T(s45Var);
                        ji5 ji5Var = (ji5) s45Var.b;
                        int i2 = intArray[i];
                        long j = longArray[i];
                        n95.g(str);
                        s45Var.p();
                        s45Var.q();
                        try {
                            iArr = intArray;
                        } catch (SQLiteException e) {
                            e = e;
                            iArr = intArray;
                        }
                        try {
                            int iDelete = s45Var.e0().delete("trigger_uris", "app_id=? and source=? and timestamp_millis<=?", new String[]{str, String.valueOf(i2), String.valueOf(j)});
                            if5 if5Var = ji5Var.f;
                            ji5.l(if5Var);
                            sb0 sb0Var = if5Var.o;
                            StringBuilder sb = new StringBuilder(String.valueOf(iDelete).length() + 46);
                            sb.append("Pruned ");
                            sb.append(iDelete);
                            sb.append(" trigger URIs. appId, source, timestamp");
                            sb0Var.e(sb.toString(), str, Integer.valueOf(i2), Long.valueOf(j));
                        } catch (SQLiteException e2) {
                            e = e2;
                            if5 if5Var2 = ji5Var.f;
                            ji5.l(if5Var2);
                            if5Var2.g.d(if5.x(str), e, "Error pruning trigger URIs. appId");
                        }
                        i++;
                        intArray = iArr;
                    }
                }
            }
        }
        s45 s45Var2 = this.c;
        T(s45Var2);
        String str2 = aw5Var.f;
        n95.g(str2);
        s45Var2.p();
        s45Var2.q();
        ?? arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = s45Var2.e0().query("trigger_uris", new String[]{"trigger_uri", "timestamp_millis", "source"}, "app_id=?", new String[]{str2}, null, null, "rowid", null);
                if (cursorQuery.moveToFirst()) {
                    do {
                        String string = cursorQuery.getString(0);
                        if (string == null) {
                            string = "";
                        }
                        arrayList.add(new is5(cursorQuery.getInt(2), cursorQuery.getLong(1), string));
                    } while (cursorQuery.moveToNext());
                }
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            if5 if5Var3 = ((ji5) s45Var2.b).f;
            ji5.l(if5Var3);
            if5Var3.g.d(if5.x(str2), e3, "Error querying trigger uris. appId");
            arrayList = Collections.EMPTY_LIST;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return arrayList;
    }

    public final tk5 d(String str) throws Throwable {
        tk5 tk5Var = tk5.c;
        b().p();
        k0();
        HashMap map = this.B;
        tk5 tk5VarI = (tk5) map.get(str);
        if (tk5VarI == null) {
            s45 s45Var = this.c;
            T(s45Var);
            tk5VarI = s45Var.I(str);
            if (tk5VarI == null) {
                tk5VarI = tk5.c;
            }
            b().p();
            k0();
            map.put(str, tk5VarI);
            s45 s45Var2 = this.c;
            T(s45Var2);
            s45Var2.K(str, tk5VarI);
        }
        return tk5VarI;
    }

    public final u35 d0() {
        ji5 ji5Var = this.l;
        n95.j(ji5Var);
        return ji5Var.d;
    }

    @Override // defpackage.lk5
    public final Context e() {
        return this.l.a;
    }

    public final ph5 e0() {
        ph5 ph5Var = this.a;
        T(ph5Var);
        return ph5Var;
    }

    @Override // defpackage.lk5
    public final ke1 f() {
        ji5 ji5Var = this.l;
        n95.j(ji5Var);
        return ji5Var.k;
    }

    public final s45 f0() {
        s45 s45Var = this.c;
        T(s45Var);
        return s45Var;
    }

    public final long g() {
        f().getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        br5 br5Var = this.i;
        br5Var.q();
        br5Var.p();
        mg5 mg5Var = br5Var.k;
        long jA = mg5Var.a();
        if (jA == 0) {
            iu5 iu5Var = ((ji5) br5Var.b).i;
            ji5.j(iu5Var);
            jA = ((long) iu5Var.m0().nextInt(86400000)) + 1;
            mg5Var.b(jA);
        }
        return ((((jCurrentTimeMillis + jA) / 1000) / 60) / 60) / 24;
    }

    public final r25 g0() {
        r25 r25Var = this.d;
        if (r25Var != null) {
            return r25Var;
        }
        xw.p("Network broadcast receiver not created");
        return null;
    }

    public final void h(String str, p55 p55Var) {
        s45 s45Var = this.c;
        T(s45Var);
        ag5 ag5VarR0 = s45Var.r0(str);
        if (ag5VarR0 != null) {
            ji5 ji5Var = ag5VarR0.a;
            if (!TextUtils.isEmpty(ag5VarR0.N())) {
                Boolean boolP = P(ag5VarR0);
                if (boolP == null) {
                    if (!"_ui".equals(p55Var.f)) {
                        a().j.c(if5.x(str), "Could not find package. appId");
                    }
                } else if (!boolP.booleanValue()) {
                    a().g.c(if5.x(str), "App version does not match; dropping event. appId");
                    return;
                }
                String strG = ag5VarR0.G();
                String strN = ag5VarR0.N();
                long jP = ag5VarR0.P();
                ci5 ci5Var = ji5Var.g;
                ji5.l(ci5Var);
                ci5Var.p();
                String str2 = ag5VarR0.l;
                ci5 ci5Var2 = ji5Var.g;
                ji5.l(ci5Var2);
                ci5Var2.p();
                long j = ag5VarR0.m;
                ci5 ci5Var3 = ji5Var.g;
                ji5.l(ci5Var3);
                ci5Var3.p();
                long j2 = ag5VarR0.n;
                ci5 ci5Var4 = ji5Var.g;
                ji5.l(ci5Var4);
                ci5Var4.p();
                boolean z = ag5VarR0.o;
                String strJ = ag5VarR0.J();
                ci5 ci5Var5 = ji5Var.g;
                ji5.l(ci5Var5);
                ci5Var5.p();
                boolean z2 = ag5VarR0.p;
                Boolean boolW = ag5VarR0.w();
                long jB = ag5VarR0.b();
                ci5 ci5Var6 = ji5Var.g;
                ji5.l(ci5Var6);
                ci5Var6.p();
                ArrayList arrayList = ag5VarR0.s;
                String strG2 = d(str).g();
                boolean zY = ag5VarR0.y();
                ci5 ci5Var7 = ji5Var.g;
                ji5.l(ci5Var7);
                ci5Var7.p();
                long j3 = ag5VarR0.v;
                int i = d(str).b;
                String str3 = n0(str).b;
                ci5 ci5Var8 = ji5Var.g;
                ji5.l(ci5Var8);
                ci5Var8.p();
                int i2 = ag5VarR0.x;
                ci5 ci5Var9 = ji5Var.g;
                ji5.l(ci5Var9);
                ci5Var9.p();
                i(p55Var, new aw5(str, strG, strN, jP, str2, j, j2, (String) null, z, false, strJ, 0L, 0, z2, false, boolW, jB, (List) arrayList, strG2, "", (String) null, zY, j3, i, str3, i2, ag5VarR0.B, ag5VarR0.C(), ag5VarR0.s(), 0L, ag5VarR0.t()));
                return;
            }
        }
        a().n.c(str, "No app data available; dropping event");
    }

    public final x25 h0() {
        x25 x25Var = this.f;
        T(x25Var);
        return x25Var;
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0080: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:129), block:B:18:0x0080 */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(defpackage.p55 r11, defpackage.aw5 r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut5.i(p55, aw5):void");
    }

    public final xf5 i0() {
        xf5 xf5Var = this.g;
        T(xf5Var);
        return xf5Var;
    }

    public final void j(p55 p55Var, aw5 aw5Var) {
        p55 p55Var2;
        List listQ0;
        ji5 ji5Var;
        List listQ02;
        List<n35> listQ03;
        String str;
        n95.j(aw5Var);
        String str2 = aw5Var.f;
        n95.g(str2);
        b().p();
        k0();
        long j = p55Var.i;
        pu0 pu0VarA = pu0.a(p55Var);
        b().p();
        iu5.g0((this.F == null || (str = this.G) == null || !str.equals(str2)) ? null : this.F, (Bundle) pu0VarA.e, false);
        p55 p55VarC = pu0VarA.c();
        i0();
        if (TextUtils.isEmpty(aw5Var.g)) {
            return;
        }
        if (!aw5Var.m) {
            b0(aw5Var);
            return;
        }
        List list = aw5Var.w;
        if (list != null) {
            String str3 = p55VarC.f;
            if (!list.contains(str3)) {
                a().n.e("Dropping non-safelisted event. appId, event name, origin", str2, p55VarC.f, p55VarC.h);
                return;
            } else {
                Bundle bundleG = p55VarC.g.G();
                bundleG.putLong("ga_safelisted", 1L);
                p55Var2 = new p55(str3, new n55(bundleG), p55VarC.h, p55VarC.i);
            }
        } else {
            p55Var2 = p55VarC;
        }
        s45 s45Var = this.c;
        T(s45Var);
        s45Var.b0();
        try {
            String str4 = p55Var2.f;
            if ("_s".equals(str4)) {
                s45 s45Var2 = this.c;
                T(s45Var2);
                if (!s45Var2.E(str2, "_s") && p55Var2.g.f.getLong("_sid") != 0) {
                    s45 s45Var3 = this.c;
                    T(s45Var3);
                    if (s45Var3.E(str2, "_f")) {
                        s45 s45Var4 = this.c;
                        T(s45Var4);
                        s45Var4.H(str2, null, "_sid", k(str2, p55Var2));
                    } else {
                        s45 s45Var5 = this.c;
                        T(s45Var5);
                        if (s45Var5.E(str2, "_v")) {
                            s45 s45Var42 = this.c;
                            T(s45Var42);
                            s45Var42.H(str2, null, "_sid", k(str2, p55Var2));
                        } else {
                            s45 s45Var6 = this.c;
                            T(s45Var6);
                            f().getClass();
                            s45Var6.H(str2, Long.valueOf(System.currentTimeMillis() - 15000), "_sid", k(str2, p55Var2));
                        }
                    }
                }
            }
            s45 s45Var7 = this.c;
            T(s45Var7);
            n95.g(str2);
            s45Var7.p();
            s45Var7.q();
            if (j < 0) {
                if5 if5Var = ((ji5) s45Var7.b).f;
                ji5.l(if5Var);
                if5Var.j.d(if5.x(str2), Long.valueOf(j), "Invalid time querying timed out conditional properties");
                listQ0 = Collections.EMPTY_LIST;
            } else {
                listQ0 = s45Var7.q0("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str2, String.valueOf(j)});
            }
            Iterator it = listQ0.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                ji5Var = this.l;
                if (!zHasNext) {
                    break;
                }
                n35 n35Var = (n35) it.next();
                if (n35Var != null) {
                    a().o.e("User property timed out", n35Var.f, ji5Var.j.c(n35Var.h.g), n35Var.h.f());
                    p55 p55Var3 = n35Var.l;
                    if (p55Var3 != null) {
                        l(new p55(p55Var3, j), aw5Var);
                    }
                    s45 s45Var8 = this.c;
                    T(s45Var8);
                    s45Var8.o0(str2, n35Var.h.g);
                }
            }
            s45 s45Var9 = this.c;
            T(s45Var9);
            n95.g(str2);
            s45Var9.p();
            s45Var9.q();
            if (j < 0) {
                if5 if5Var2 = ((ji5) s45Var9.b).f;
                ji5.l(if5Var2);
                if5Var2.j.d(if5.x(str2), Long.valueOf(j), "Invalid time querying expired conditional properties");
                listQ02 = Collections.EMPTY_LIST;
            } else {
                listQ02 = s45Var9.q0("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str2, String.valueOf(j)});
            }
            ArrayList arrayList = new ArrayList(listQ02.size());
            Iterator it2 = listQ02.iterator();
            while (it2.hasNext()) {
                n35 n35Var2 = (n35) it2.next();
                if (n35Var2 != null) {
                    Iterator it3 = it2;
                    a().o.e("User property expired", n35Var2.f, ji5Var.j.c(n35Var2.h.g), n35Var2.h.f());
                    s45 s45Var10 = this.c;
                    T(s45Var10);
                    s45Var10.h0(str2, n35Var2.h.g);
                    p55 p55Var4 = n35Var2.p;
                    if (p55Var4 != null) {
                        arrayList.add(p55Var4);
                    }
                    s45 s45Var11 = this.c;
                    T(s45Var11);
                    s45Var11.o0(str2, n35Var2.h.g);
                    it2 = it3;
                }
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                l(new p55((p55) obj, j), aw5Var);
            }
            s45 s45Var12 = this.c;
            T(s45Var12);
            n95.g(str2);
            n95.g(str4);
            s45Var12.p();
            s45Var12.q();
            if (j < 0) {
                ji5 ji5Var2 = (ji5) s45Var12.b;
                if5 if5Var3 = ji5Var2.f;
                ji5.l(if5Var3);
                if5Var3.j.e("Invalid time querying triggered conditional properties", if5.x(str2), ji5Var2.j.a(str4), Long.valueOf(j));
                listQ03 = Collections.EMPTY_LIST;
            } else {
                listQ03 = s45Var12.q0("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str2, str4, String.valueOf(j)});
            }
            ArrayList arrayList2 = new ArrayList(listQ03.size());
            for (n35 n35Var3 : listQ03) {
                if (n35Var3 != null) {
                    bu5 bu5Var = n35Var3.h;
                    String str5 = n35Var3.f;
                    n95.j(str5);
                    String str6 = n35Var3.g;
                    String str7 = bu5Var.g;
                    Object objF = bu5Var.f();
                    n95.j(objF);
                    du5 du5Var = new du5(str5, str6, str7, j, objF);
                    Object obj2 = du5Var.e;
                    String str8 = du5Var.c;
                    s45 s45Var13 = this.c;
                    T(s45Var13);
                    if (s45Var13.i0(du5Var)) {
                        a().o.e("User property triggered", n35Var3.f, ji5Var.j.c(str8), obj2);
                    } else {
                        a().g.e("Too many active user properties, ignoring", if5.x(n35Var3.f), ji5Var.j.c(str8), obj2);
                    }
                    p55 p55Var5 = n35Var3.n;
                    if (p55Var5 != null) {
                        arrayList2.add(p55Var5);
                    }
                    n35Var3.h = new bu5(du5Var);
                    n35Var3.j = true;
                    s45 s45Var14 = this.c;
                    T(s45Var14);
                    s45Var14.m0(n35Var3);
                }
            }
            l(p55Var2, aw5Var);
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj3 = arrayList2.get(i2);
                i2++;
                l(new p55((p55) obj3, j), aw5Var);
            }
            s45 s45Var15 = this.c;
            T(s45Var15);
            s45Var15.c0();
            s45 s45Var16 = this.c;
            T(s45Var16);
            s45Var16.d0();
        } catch (Throwable th) {
            s45 s45Var17 = this.c;
            T(s45Var17);
            s45Var17.d0();
            throw th;
        }
    }

    public final iu5 j0() {
        ji5 ji5Var = this.l;
        n95.j(ji5Var);
        iu5 iu5Var = ji5Var.i;
        ji5.j(iu5Var);
        return iu5Var;
    }

    public final Bundle k(String str, p55 p55Var) throws Throwable {
        Bundle bundle = new Bundle();
        bundle.putLong("_sid", p55Var.g.f.getLong("_sid"));
        s45 s45Var = this.c;
        T(s45Var);
        du5 du5VarJ0 = s45Var.j0(str, "_sno");
        if (du5VarJ0 != null) {
            Object obj = du5VarJ0.e;
            if (obj instanceof Long) {
                bundle.putLong("_sno", ((Long) obj).longValue());
            }
        }
        return bundle;
    }

    public final void k0() {
        if (this.m.get()) {
            return;
        }
        xw.p("UploadController is not initialized");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:74|(12:76|(0)(1:79)|80|87|(1:89)|91|(0)(0)|94|102|(0)(0)|157|158)|78|81|398|82|86|80|87|(0)(0)|91|(0)(0)|94|102|(0)(0)|157|158) */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x02fd, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x02fe, code lost:
    
        ((defpackage.ji5) r10.b).a().t().d(defpackage.if5.x(r13), r0, "Error pruning currencies. appId");
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x03e5 A[Catch: all -> 0x01eb, TryCatch #6 {all -> 0x01eb, blocks: (B:35:0x01cc, B:38:0x01d9, B:40:0x01e1, B:46:0x01ef, B:91:0x036c, B:102:0x03a9, B:104:0x03e5, B:106:0x03ea, B:107:0x0401, B:109:0x040c, B:111:0x0426, B:113:0x042c, B:114:0x0443, B:117:0x0462, B:121:0x0484, B:122:0x049b, B:123:0x04a4, B:126:0x04c1, B:127:0x04d5, B:129:0x04dd, B:131:0x04e7, B:133:0x04ed, B:134:0x04f4, B:136:0x0501, B:138:0x0509, B:140:0x0511, B:142:0x0519, B:143:0x0525, B:144:0x0532, B:150:0x057a, B:151:0x058f, B:153:0x05bc, B:156:0x05e6, B:160:0x0636, B:163:0x0664, B:165:0x0691, B:166:0x0694, B:168:0x069a, B:170:0x06a2, B:172:0x06a8, B:174:0x06b0, B:176:0x06b6, B:180:0x06c5, B:183:0x06d4, B:185:0x06dd, B:187:0x06e5, B:190:0x0716, B:192:0x071f, B:196:0x0734, B:201:0x0741, B:236:0x07bc, B:237:0x07c3, B:239:0x07e6, B:242:0x07ef, B:246:0x07fa, B:247:0x0814, B:249:0x081a, B:251:0x0834, B:253:0x0840, B:255:0x084d, B:262:0x0882, B:266:0x088c, B:267:0x088f, B:269:0x089c, B:270:0x089f, B:281:0x08e3, B:260:0x086e, B:240:0x07e9, B:204:0x074a, B:208:0x0757, B:212:0x0765, B:216:0x0773, B:220:0x0781, B:224:0x078f, B:228:0x079b, B:232:0x07a9, B:162:0x0657, B:147:0x055f, B:95:0x037e, B:96:0x038a, B:98:0x0390, B:100:0x039e, B:54:0x020f, B:57:0x021d, B:59:0x0232, B:65:0x024a, B:70:0x027a, B:72:0x0280, B:74:0x028e, B:76:0x029c, B:79:0x02a5, B:87:0x032e, B:89:0x0338, B:81:0x02d2, B:82:0x02eb, B:86:0x0313, B:85:0x02fe, B:68:0x0256, B:69:0x0274), top: B:393:0x01cc, inners: #1, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x07b6  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x088c A[Catch: all -> 0x01eb, TryCatch #6 {all -> 0x01eb, blocks: (B:35:0x01cc, B:38:0x01d9, B:40:0x01e1, B:46:0x01ef, B:91:0x036c, B:102:0x03a9, B:104:0x03e5, B:106:0x03ea, B:107:0x0401, B:109:0x040c, B:111:0x0426, B:113:0x042c, B:114:0x0443, B:117:0x0462, B:121:0x0484, B:122:0x049b, B:123:0x04a4, B:126:0x04c1, B:127:0x04d5, B:129:0x04dd, B:131:0x04e7, B:133:0x04ed, B:134:0x04f4, B:136:0x0501, B:138:0x0509, B:140:0x0511, B:142:0x0519, B:143:0x0525, B:144:0x0532, B:150:0x057a, B:151:0x058f, B:153:0x05bc, B:156:0x05e6, B:160:0x0636, B:163:0x0664, B:165:0x0691, B:166:0x0694, B:168:0x069a, B:170:0x06a2, B:172:0x06a8, B:174:0x06b0, B:176:0x06b6, B:180:0x06c5, B:183:0x06d4, B:185:0x06dd, B:187:0x06e5, B:190:0x0716, B:192:0x071f, B:196:0x0734, B:201:0x0741, B:236:0x07bc, B:237:0x07c3, B:239:0x07e6, B:242:0x07ef, B:246:0x07fa, B:247:0x0814, B:249:0x081a, B:251:0x0834, B:253:0x0840, B:255:0x084d, B:262:0x0882, B:266:0x088c, B:267:0x088f, B:269:0x089c, B:270:0x089f, B:281:0x08e3, B:260:0x086e, B:240:0x07e9, B:204:0x074a, B:208:0x0757, B:212:0x0765, B:216:0x0773, B:220:0x0781, B:224:0x078f, B:228:0x079b, B:232:0x07a9, B:162:0x0657, B:147:0x055f, B:95:0x037e, B:96:0x038a, B:98:0x0390, B:100:0x039e, B:54:0x020f, B:57:0x021d, B:59:0x0232, B:65:0x024a, B:70:0x027a, B:72:0x0280, B:74:0x028e, B:76:0x029c, B:79:0x02a5, B:87:0x032e, B:89:0x0338, B:81:0x02d2, B:82:0x02eb, B:86:0x0313, B:85:0x02fe, B:68:0x0256, B:69:0x0274), top: B:393:0x01cc, inners: #1, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x089c A[Catch: all -> 0x01eb, TryCatch #6 {all -> 0x01eb, blocks: (B:35:0x01cc, B:38:0x01d9, B:40:0x01e1, B:46:0x01ef, B:91:0x036c, B:102:0x03a9, B:104:0x03e5, B:106:0x03ea, B:107:0x0401, B:109:0x040c, B:111:0x0426, B:113:0x042c, B:114:0x0443, B:117:0x0462, B:121:0x0484, B:122:0x049b, B:123:0x04a4, B:126:0x04c1, B:127:0x04d5, B:129:0x04dd, B:131:0x04e7, B:133:0x04ed, B:134:0x04f4, B:136:0x0501, B:138:0x0509, B:140:0x0511, B:142:0x0519, B:143:0x0525, B:144:0x0532, B:150:0x057a, B:151:0x058f, B:153:0x05bc, B:156:0x05e6, B:160:0x0636, B:163:0x0664, B:165:0x0691, B:166:0x0694, B:168:0x069a, B:170:0x06a2, B:172:0x06a8, B:174:0x06b0, B:176:0x06b6, B:180:0x06c5, B:183:0x06d4, B:185:0x06dd, B:187:0x06e5, B:190:0x0716, B:192:0x071f, B:196:0x0734, B:201:0x0741, B:236:0x07bc, B:237:0x07c3, B:239:0x07e6, B:242:0x07ef, B:246:0x07fa, B:247:0x0814, B:249:0x081a, B:251:0x0834, B:253:0x0840, B:255:0x084d, B:262:0x0882, B:266:0x088c, B:267:0x088f, B:269:0x089c, B:270:0x089f, B:281:0x08e3, B:260:0x086e, B:240:0x07e9, B:204:0x074a, B:208:0x0757, B:212:0x0765, B:216:0x0773, B:220:0x0781, B:224:0x078f, B:228:0x079b, B:232:0x07a9, B:162:0x0657, B:147:0x055f, B:95:0x037e, B:96:0x038a, B:98:0x0390, B:100:0x039e, B:54:0x020f, B:57:0x021d, B:59:0x0232, B:65:0x024a, B:70:0x027a, B:72:0x0280, B:74:0x028e, B:76:0x029c, B:79:0x02a5, B:87:0x032e, B:89:0x0338, B:81:0x02d2, B:82:0x02eb, B:86:0x0313, B:85:0x02fe, B:68:0x0256, B:69:0x0274), top: B:393:0x01cc, inners: #1, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x096b  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x09b0 A[Catch: all -> 0x0944, TryCatch #2 {all -> 0x0944, blocks: (B:273:0x08b5, B:275:0x08c0, B:277:0x08ce, B:279:0x08d8, B:282:0x08ec, B:284:0x08f6, B:286:0x0902, B:288:0x090c, B:290:0x091a, B:292:0x0932, B:296:0x094b, B:298:0x0959, B:299:0x0962, B:301:0x096d, B:303:0x09b0, B:306:0x09bb, B:307:0x09c5, B:308:0x09c6, B:310:0x09d0, B:276:0x08c5), top: B:386:0x08b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x09d0 A[Catch: all -> 0x0944, TRY_LEAVE, TryCatch #2 {all -> 0x0944, blocks: (B:273:0x08b5, B:275:0x08c0, B:277:0x08ce, B:279:0x08d8, B:282:0x08ec, B:284:0x08f6, B:286:0x0902, B:288:0x090c, B:290:0x091a, B:292:0x0932, B:296:0x094b, B:298:0x0959, B:299:0x0962, B:301:0x096d, B:303:0x09b0, B:306:0x09bb, B:307:0x09c5, B:308:0x09c6, B:310:0x09d0, B:276:0x08c5), top: B:386:0x08b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0a36  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0a41 A[Catch: all -> 0x09fe, TryCatch #7 {all -> 0x09fe, blocks: (B:312:0x09d9, B:314:0x09f0, B:318:0x0a01, B:320:0x0a39, B:322:0x0a41, B:324:0x0a4b, B:325:0x0a55, B:327:0x0a5f, B:328:0x0a69, B:329:0x0a72, B:331:0x0a78, B:333:0x0ac2, B:335:0x0ad4, B:339:0x0af3, B:341:0x0b03, B:338:0x0ae3, B:345:0x0b16, B:346:0x0b58, B:347:0x0b63, B:348:0x0b76, B:350:0x0b7c, B:359:0x0bc3, B:360:0x0c0b, B:362:0x0c1c, B:376:0x0c83, B:367:0x0c36, B:368:0x0c39, B:353:0x0b8a, B:355:0x0bb0, B:373:0x0c54, B:374:0x0c6d, B:375:0x0c6e), top: B:394:0x09d9, inners: #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0a5f A[Catch: all -> 0x09fe, TryCatch #7 {all -> 0x09fe, blocks: (B:312:0x09d9, B:314:0x09f0, B:318:0x0a01, B:320:0x0a39, B:322:0x0a41, B:324:0x0a4b, B:325:0x0a55, B:327:0x0a5f, B:328:0x0a69, B:329:0x0a72, B:331:0x0a78, B:333:0x0ac2, B:335:0x0ad4, B:339:0x0af3, B:341:0x0b03, B:338:0x0ae3, B:345:0x0b16, B:346:0x0b58, B:347:0x0b63, B:348:0x0b76, B:350:0x0b7c, B:359:0x0bc3, B:360:0x0c0b, B:362:0x0c1c, B:376:0x0c83, B:367:0x0c36, B:368:0x0c39, B:353:0x0b8a, B:355:0x0bb0, B:373:0x0c54, B:374:0x0c6d, B:375:0x0c6e), top: B:394:0x09d9, inners: #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0a78 A[Catch: all -> 0x09fe, TryCatch #7 {all -> 0x09fe, blocks: (B:312:0x09d9, B:314:0x09f0, B:318:0x0a01, B:320:0x0a39, B:322:0x0a41, B:324:0x0a4b, B:325:0x0a55, B:327:0x0a5f, B:328:0x0a69, B:329:0x0a72, B:331:0x0a78, B:333:0x0ac2, B:335:0x0ad4, B:339:0x0af3, B:341:0x0b03, B:338:0x0ae3, B:345:0x0b16, B:346:0x0b58, B:347:0x0b63, B:348:0x0b76, B:350:0x0b7c, B:359:0x0bc3, B:360:0x0c0b, B:362:0x0c1c, B:376:0x0c83, B:367:0x0c36, B:368:0x0c39, B:353:0x0b8a, B:355:0x0bb0, B:373:0x0c54, B:374:0x0c6d, B:375:0x0c6e), top: B:394:0x09d9, inners: #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0b0e  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0b7c A[Catch: all -> 0x09fe, TryCatch #7 {all -> 0x09fe, blocks: (B:312:0x09d9, B:314:0x09f0, B:318:0x0a01, B:320:0x0a39, B:322:0x0a41, B:324:0x0a4b, B:325:0x0a55, B:327:0x0a5f, B:328:0x0a69, B:329:0x0a72, B:331:0x0a78, B:333:0x0ac2, B:335:0x0ad4, B:339:0x0af3, B:341:0x0b03, B:338:0x0ae3, B:345:0x0b16, B:346:0x0b58, B:347:0x0b63, B:348:0x0b76, B:350:0x0b7c, B:359:0x0bc3, B:360:0x0c0b, B:362:0x0c1c, B:376:0x0c83, B:367:0x0c36, B:368:0x0c39, B:353:0x0b8a, B:355:0x0bb0, B:373:0x0c54, B:374:0x0c6d, B:375:0x0c6e), top: B:394:0x09d9, inners: #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0c1c A[Catch: all -> 0x09fe, SQLiteException -> 0x0c32, TRY_LEAVE, TryCatch #5 {SQLiteException -> 0x0c32, blocks: (B:360:0x0c0b, B:362:0x0c1c), top: B:391:0x0c0b, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0c34  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0b8a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0338 A[Catch: all -> 0x01eb, TryCatch #6 {all -> 0x01eb, blocks: (B:35:0x01cc, B:38:0x01d9, B:40:0x01e1, B:46:0x01ef, B:91:0x036c, B:102:0x03a9, B:104:0x03e5, B:106:0x03ea, B:107:0x0401, B:109:0x040c, B:111:0x0426, B:113:0x042c, B:114:0x0443, B:117:0x0462, B:121:0x0484, B:122:0x049b, B:123:0x04a4, B:126:0x04c1, B:127:0x04d5, B:129:0x04dd, B:131:0x04e7, B:133:0x04ed, B:134:0x04f4, B:136:0x0501, B:138:0x0509, B:140:0x0511, B:142:0x0519, B:143:0x0525, B:144:0x0532, B:150:0x057a, B:151:0x058f, B:153:0x05bc, B:156:0x05e6, B:160:0x0636, B:163:0x0664, B:165:0x0691, B:166:0x0694, B:168:0x069a, B:170:0x06a2, B:172:0x06a8, B:174:0x06b0, B:176:0x06b6, B:180:0x06c5, B:183:0x06d4, B:185:0x06dd, B:187:0x06e5, B:190:0x0716, B:192:0x071f, B:196:0x0734, B:201:0x0741, B:236:0x07bc, B:237:0x07c3, B:239:0x07e6, B:242:0x07ef, B:246:0x07fa, B:247:0x0814, B:249:0x081a, B:251:0x0834, B:253:0x0840, B:255:0x084d, B:262:0x0882, B:266:0x088c, B:267:0x088f, B:269:0x089c, B:270:0x089f, B:281:0x08e3, B:260:0x086e, B:240:0x07e9, B:204:0x074a, B:208:0x0757, B:212:0x0765, B:216:0x0773, B:220:0x0781, B:224:0x078f, B:228:0x079b, B:232:0x07a9, B:162:0x0657, B:147:0x055f, B:95:0x037e, B:96:0x038a, B:98:0x0390, B:100:0x039e, B:54:0x020f, B:57:0x021d, B:59:0x0232, B:65:0x024a, B:70:0x027a, B:72:0x0280, B:74:0x028e, B:76:0x029c, B:79:0x02a5, B:87:0x032e, B:89:0x0338, B:81:0x02d2, B:82:0x02eb, B:86:0x0313, B:85:0x02fe, B:68:0x0256, B:69:0x0274), top: B:393:0x01cc, inners: #1, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x037e A[Catch: all -> 0x01eb, TryCatch #6 {all -> 0x01eb, blocks: (B:35:0x01cc, B:38:0x01d9, B:40:0x01e1, B:46:0x01ef, B:91:0x036c, B:102:0x03a9, B:104:0x03e5, B:106:0x03ea, B:107:0x0401, B:109:0x040c, B:111:0x0426, B:113:0x042c, B:114:0x0443, B:117:0x0462, B:121:0x0484, B:122:0x049b, B:123:0x04a4, B:126:0x04c1, B:127:0x04d5, B:129:0x04dd, B:131:0x04e7, B:133:0x04ed, B:134:0x04f4, B:136:0x0501, B:138:0x0509, B:140:0x0511, B:142:0x0519, B:143:0x0525, B:144:0x0532, B:150:0x057a, B:151:0x058f, B:153:0x05bc, B:156:0x05e6, B:160:0x0636, B:163:0x0664, B:165:0x0691, B:166:0x0694, B:168:0x069a, B:170:0x06a2, B:172:0x06a8, B:174:0x06b0, B:176:0x06b6, B:180:0x06c5, B:183:0x06d4, B:185:0x06dd, B:187:0x06e5, B:190:0x0716, B:192:0x071f, B:196:0x0734, B:201:0x0741, B:236:0x07bc, B:237:0x07c3, B:239:0x07e6, B:242:0x07ef, B:246:0x07fa, B:247:0x0814, B:249:0x081a, B:251:0x0834, B:253:0x0840, B:255:0x084d, B:262:0x0882, B:266:0x088c, B:267:0x088f, B:269:0x089c, B:270:0x089f, B:281:0x08e3, B:260:0x086e, B:240:0x07e9, B:204:0x074a, B:208:0x0757, B:212:0x0765, B:216:0x0773, B:220:0x0781, B:224:0x078f, B:228:0x079b, B:232:0x07a9, B:162:0x0657, B:147:0x055f, B:95:0x037e, B:96:0x038a, B:98:0x0390, B:100:0x039e, B:54:0x020f, B:57:0x021d, B:59:0x0232, B:65:0x024a, B:70:0x027a, B:72:0x0280, B:74:0x028e, B:76:0x029c, B:79:0x02a5, B:87:0x032e, B:89:0x0338, B:81:0x02d2, B:82:0x02eb, B:86:0x0313, B:85:0x02fe, B:68:0x0256, B:69:0x0274), top: B:393:0x01cc, inners: #1, #8, #9 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l(defpackage.p55 r60, defpackage.aw5 r61) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 3260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut5.l(p55, aw5):void");
    }

    public final void l0(aw5 aw5Var) throws Throwable {
        b().p();
        k0();
        String str = aw5Var.f;
        n95.g(str);
        tk5 tk5VarC = tk5.c(aw5Var.C, aw5Var.x);
        d(str);
        a().o.d(str, tk5VarC, "Setting storage consent for package");
        b().p();
        k0();
        this.B.put(str, tk5VarC);
        s45 s45Var = this.c;
        T(s45Var);
        s45Var.K(str, tk5VarC);
    }

    public final void m(ag5 ag5Var, hi5 hi5Var) throws Throwable {
        io2 io2Var;
        lj5 lj5Var;
        x35 x35Var;
        b().p();
        k0();
        String strA0 = ((li5) hi5Var.b).A0();
        EnumMap enumMap = new EnumMap(sk5.class);
        int length = strA0.length();
        int length2 = sk5.values().length;
        x35 x35Var2 = x35.UNSET;
        int i = 0;
        if (length < length2 || strA0.charAt(0) != '1') {
            io2Var = new io2(28);
        } else {
            sk5[] sk5VarArrValues = sk5.values();
            int length3 = sk5VarArrValues.length;
            int i2 = 0;
            int i3 = 1;
            while (i2 < length3) {
                sk5 sk5Var = sk5VarArrValues[i2];
                int i4 = i3 + 1;
                char cCharAt = strA0.charAt(i3);
                x35[] x35VarArrValues = x35.values();
                int length4 = x35VarArrValues.length;
                int i5 = i;
                while (true) {
                    if (i5 >= length4) {
                        x35Var = x35Var2;
                        break;
                    }
                    x35Var = x35VarArrValues[i5];
                    if (x35Var.a == cCharAt) {
                        break;
                    } else {
                        i5++;
                    }
                }
                enumMap.put(sk5Var, x35Var);
                i2++;
                i3 = i4;
                i = 0;
            }
            io2Var = new io2(enumMap);
        }
        String strD = ag5Var.D();
        b().p();
        k0();
        tk5 tk5VarD = d(strD);
        EnumMap enumMap2 = tk5VarD.a;
        sk5 sk5Var2 = sk5.b;
        ok5 ok5Var = (ok5) enumMap2.get(sk5Var2);
        ok5 ok5Var2 = ok5.b;
        if (ok5Var == null) {
            ok5Var = ok5Var2;
        }
        int i6 = tk5VarD.b;
        int iOrdinal = ok5Var.ordinal();
        x35 x35Var3 = x35.REMOTE_ENFORCED_DEFAULT;
        x35 x35Var4 = x35.FAILSAFE;
        if (iOrdinal == 1) {
            io2Var.w(sk5Var2, x35Var3);
        } else if (iOrdinal == 2 || iOrdinal == 3) {
            io2Var.v(sk5Var2, i6);
        } else {
            io2Var.w(sk5Var2, x35Var4);
        }
        sk5 sk5Var3 = sk5.c;
        ok5 ok5Var3 = (ok5) enumMap2.get(sk5Var3);
        if (ok5Var3 != null) {
            ok5Var2 = ok5Var3;
        }
        int iOrdinal2 = ok5Var2.ordinal();
        if (iOrdinal2 == 1) {
            io2Var.w(sk5Var3, x35Var3);
        } else if (iOrdinal2 == 2 || iOrdinal2 == 3) {
            io2Var.v(sk5Var3, i6);
        } else {
            io2Var.w(sk5Var3, x35Var4);
        }
        String strD2 = ag5Var.D();
        b().p();
        k0();
        y45 y45VarP0 = p0(strD2, n0(strD2), d(strD2), io2Var);
        String str = y45VarP0.d;
        Boolean bool = y45VarP0.c;
        n95.j(bool);
        boolean zBooleanValue = bool.booleanValue();
        hi5Var.c();
        ((li5) hi5Var.b).e1(zBooleanValue);
        if (!TextUtils.isEmpty(str)) {
            hi5Var.c();
            ((li5) hi5Var.b).f1(str);
        }
        b().p();
        k0();
        Iterator it = Collections.unmodifiableList(((li5) hi5Var.b).T1()).iterator();
        while (true) {
            if (it.hasNext()) {
                lj5Var = (lj5) it.next();
                if ("_npa".equals(lj5Var.q())) {
                    break;
                }
            } else {
                lj5Var = null;
                break;
            }
        }
        if (lj5Var != null) {
            EnumMap enumMap3 = (EnumMap) io2Var.b;
            sk5 sk5Var4 = sk5.e;
            x35 x35Var5 = (x35) enumMap3.get(sk5Var4);
            if (x35Var5 == null) {
                x35Var5 = x35Var2;
            }
            if (x35Var5 == x35Var2) {
                s45 s45Var = this.c;
                T(s45Var);
                du5 du5VarJ0 = s45Var.j0(ag5Var.D(), "_npa");
                x35 x35Var6 = x35.MANIFEST;
                x35 x35Var7 = x35.API;
                if (du5VarJ0 != null) {
                    String str2 = du5VarJ0.b;
                    if ("tcf".equals(str2)) {
                        io2Var.w(sk5Var4, x35.TCF);
                    } else if ("app".equals(str2)) {
                        io2Var.w(sk5Var4, x35Var7);
                    } else {
                        io2Var.w(sk5Var4, x35Var6);
                    }
                } else {
                    Boolean boolW = ag5Var.w();
                    if (boolW == null || ((boolW.booleanValue() && lj5Var.u() != 1) || !(boolW.booleanValue() || lj5Var.u() == 0))) {
                        io2Var.w(sk5Var4, x35Var7);
                    } else {
                        io2Var.w(sk5Var4, x35Var6);
                    }
                }
            }
        } else {
            int iF = F(ag5Var.D(), io2Var);
            kj5 kj5VarZ = lj5.z();
            kj5VarZ.c();
            ((lj5) kj5VarZ.b).B("_npa");
            f().getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            kj5VarZ.c();
            ((lj5) kj5VarZ.b).A(jCurrentTimeMillis);
            kj5VarZ.c();
            ((lj5) kj5VarZ.b).E(iF);
            lj5 lj5Var2 = (lj5) kj5VarZ.f();
            hi5Var.c();
            ((li5) hi5Var.b).c0(lj5Var2);
            a().o.d("non_personalized_ads(_npa)", Integer.valueOf(iF), "Setting user property");
        }
        String string = io2Var.toString();
        hi5Var.c();
        ((li5) hi5Var.b).d1(string);
        String strD3 = ag5Var.D();
        ph5 ph5Var = this.a;
        ph5Var.p();
        ph5Var.v(strD3);
        he5 he5VarK = ph5Var.K(strD3);
        boolean z = he5VarK == null || !he5VarK.r() || he5VarK.s();
        List listW = hi5Var.W();
        for (int i7 = 0; i7 < listW.size(); i7++) {
            if ("_tcf".equals(((oh5) listW.get(i7)).r())) {
                nh5 nh5Var = (nh5) ((oh5) listW.get(i7)).h();
                List listI = nh5Var.i();
                int i8 = 0;
                while (true) {
                    if (i8 >= listI.size()) {
                        break;
                    }
                    if ("_tcfd".equals(((uh5) listI.get(i8)).p())) {
                        String strR = ((uh5) listI.get(i8)).r();
                        if (z && strR.length() > 4) {
                            char[] charArray = strR.toCharArray();
                            int i9 = 1;
                            while (true) {
                                if (i9 >= 64) {
                                    i9 = 0;
                                    break;
                                } else if (charArray[4] == "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i9)) {
                                    break;
                                } else {
                                    i9++;
                                }
                            }
                            charArray[4] = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i9 | 1);
                            strR = String.valueOf(charArray);
                        }
                        th5 th5VarA = uh5.A();
                        th5VarA.i("_tcfd");
                        th5VarA.j(strR);
                        nh5Var.c();
                        ((oh5) nh5Var.b).z(i8, (uh5) th5VarA.f());
                    } else {
                        i8++;
                    }
                }
                hi5Var.Y(i7, nh5Var);
                return;
            }
        }
    }

    public final void m0(aw5 aw5Var) throws Throwable {
        b().p();
        k0();
        String str = aw5Var.f;
        n95.g(str);
        y45 y45VarB = y45.b(aw5Var.D);
        a().o.d(str, y45VarB, "Setting DMA consent for package");
        b().p();
        k0();
        ok5 ok5VarA = y45.c(100, o0(str)).a();
        this.C.put(str, y45VarB);
        s45 s45Var = this.c;
        T(s45Var);
        n95.j(str);
        n95.j(y45VarB);
        s45Var.p();
        s45Var.q();
        tk5 tk5VarI = s45Var.I(str);
        tk5 tk5Var = tk5.c;
        if (tk5VarI == tk5Var) {
            s45Var.K(str, tk5Var);
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("dma_consent_settings", y45VarB.b);
        s45Var.M(contentValues);
        ok5 ok5VarA2 = y45.c(100, o0(str)).a();
        b().p();
        k0();
        ok5 ok5Var = ok5.e;
        ok5 ok5Var2 = ok5.d;
        boolean z = ok5VarA == ok5Var2 && ok5VarA2 == ok5Var;
        boolean z2 = ok5VarA == ok5Var && ok5VarA2 == ok5Var2;
        if (z || z2) {
            a().o.c(str, "Generated _dcu event for");
            Bundle bundle = new Bundle();
            s45 s45Var2 = this.c;
            T(s45Var2);
            if (s45Var2.t0(g(), str, false, false, false, false).f < d0().x(str, nd5.m0)) {
                bundle.putLong("_r", 1L);
                s45 s45Var3 = this.c;
                T(s45Var3);
                a().o.d(str, Long.valueOf(s45Var3.t0(g(), str, false, false, true, false).f), "_dcu realtime event count");
            }
            this.J.a(str, "_dcu", bundle);
        }
    }

    public final void n(ag5 ag5Var, hi5 hi5Var) {
        Serializable serializableE;
        b().p();
        k0();
        pf5 pf5VarN = dg5.N();
        ji5 ji5Var = ag5Var.a;
        ci5 ci5Var = ji5Var.g;
        ji5.l(ci5Var);
        ci5Var.p();
        byte[] bArr = ag5Var.H;
        if (bArr != null) {
            try {
                pf5VarN = (pf5) xf5.c0(pf5VarN, bArr);
            } catch (dq5 unused) {
                a().j.c(if5.x(ag5Var.D()), "Failed to parse locally stored ad campaign info. appId");
            }
        }
        Iterator it = hi5Var.W().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            oh5 oh5Var = (oh5) it.next();
            if (oh5Var.r().equals("_cmp")) {
                uh5 uh5VarX = xf5.x("gclid", oh5Var);
                Serializable serializableE2 = uh5VarX == null ? null : xf5.E(uh5VarX);
                if (serializableE2 == null) {
                    serializableE2 = "";
                }
                String str = (String) serializableE2;
                uh5 uh5VarX2 = xf5.x("gbraid", oh5Var);
                Serializable serializableE3 = uh5VarX2 == null ? null : xf5.E(uh5VarX2);
                if (serializableE3 == null) {
                    serializableE3 = "";
                }
                String str2 = (String) serializableE3;
                uh5 uh5VarX3 = xf5.x("gad_source", oh5Var);
                Serializable serializableE4 = uh5VarX3 == null ? null : xf5.E(uh5VarX3);
                String str3 = (String) (serializableE4 != null ? serializableE4 : "");
                String[] strArrSplit = ((String) nd5.g1.a(null)).split(",");
                i0();
                HashMap map = new HashMap();
                for (uh5 uh5Var : oh5Var.o()) {
                    if (Arrays.asList(strArrSplit).contains(uh5Var.p()) && (serializableE = xf5.E(uh5Var)) != null) {
                        map.put(uh5Var.p(), serializableE);
                    }
                }
                if (!map.isEmpty()) {
                    uh5 uh5VarX4 = xf5.x("click_timestamp", oh5Var);
                    Serializable serializableE5 = uh5VarX4 == null ? null : xf5.E(uh5VarX4);
                    long jLongValue = ((Long) (serializableE5 != null ? serializableE5 : 0L)).longValue();
                    if (jLongValue <= 0) {
                        jLongValue = oh5Var.t();
                    }
                    uh5 uh5VarX5 = xf5.x("_cis", oh5Var);
                    if ("referrer API v2".equals(uh5VarX5 != null ? xf5.E(uh5VarX5) : null)) {
                        if (jLongValue > ((dg5) pf5VarN.b).M()) {
                            if (str.isEmpty()) {
                                pf5VarN.c();
                                ((dg5) pf5VarN.b).p();
                            } else {
                                pf5VarN.c();
                                ((dg5) pf5VarN.b).o(str);
                            }
                            if (str2.isEmpty()) {
                                pf5VarN.c();
                                ((dg5) pf5VarN.b).r();
                            } else {
                                pf5VarN.c();
                                ((dg5) pf5VarN.b).q(str2);
                            }
                            if (str3.isEmpty()) {
                                pf5VarN.c();
                                ((dg5) pf5VarN.b).t();
                            } else {
                                pf5VarN.c();
                                ((dg5) pf5VarN.b).s(str3);
                            }
                            pf5VarN.c();
                            ((dg5) pf5VarN.b).u(jLongValue);
                            pf5VarN.c();
                            ((dg5) pf5VarN.b).w().clear();
                            HashMap mapG = G(oh5Var);
                            pf5VarN.c();
                            ((dg5) pf5VarN.b).w().putAll(mapG);
                        }
                    } else if (jLongValue > ((dg5) pf5VarN.b).E()) {
                        if (str.isEmpty()) {
                            pf5VarN.c();
                            ((dg5) pf5VarN.b).Q();
                        } else {
                            pf5VarN.c();
                            ((dg5) pf5VarN.b).P(str);
                        }
                        if (str2.isEmpty()) {
                            pf5VarN.c();
                            ((dg5) pf5VarN.b).S();
                        } else {
                            pf5VarN.c();
                            ((dg5) pf5VarN.b).R(str2);
                        }
                        if (str3.isEmpty()) {
                            pf5VarN.c();
                            ((dg5) pf5VarN.b).U();
                        } else {
                            pf5VarN.c();
                            ((dg5) pf5VarN.b).T(str3);
                        }
                        pf5VarN.c();
                        ((dg5) pf5VarN.b).V(jLongValue);
                        pf5VarN.c();
                        ((dg5) pf5VarN.b).v().clear();
                        HashMap mapG2 = G(oh5Var);
                        pf5VarN.c();
                        ((dg5) pf5VarN.b).v().putAll(mapG2);
                    }
                }
            }
        }
        if (!((dg5) pf5VarN.f()).equals(dg5.O())) {
            dg5 dg5Var = (dg5) pf5VarN.f();
            hi5Var.c();
            ((li5) hi5Var.b).j1(dg5Var);
        }
        byte[] bArrA = ((dg5) pf5VarN.f()).a();
        ci5 ci5Var2 = ji5Var.g;
        ji5.l(ci5Var2);
        ci5Var2.p();
        ag5Var.Q |= ag5Var.H != bArrA;
        ag5Var.H = bArrA;
        if (ag5Var.o()) {
            s45 s45Var = this.c;
            T(s45Var);
            s45Var.s0(ag5Var, false);
        }
        if (d0().z(null, nd5.f1)) {
            s45 s45Var2 = this.c;
            T(s45Var2);
            s45Var2.h0(ag5Var.D(), "_lgclid");
        }
    }

    public final y45 n0(String str) {
        b().p();
        k0();
        HashMap map = this.C;
        y45 y45Var = (y45) map.get(str);
        if (y45Var != null) {
            return y45Var;
        }
        s45 s45Var = this.c;
        T(s45Var);
        n95.j(str);
        s45Var.p();
        s45Var.q();
        y45 y45VarB = y45.b(s45Var.L("select dma_consent_settings from consent_settings where app_id=? limit 1;", new String[]{str}));
        map.put(str, y45VarB);
        return y45VarB;
    }

    public final String o(tk5 tk5Var) {
        if (!tk5Var.i(sk5.c)) {
            return null;
        }
        byte[] bArr = new byte[16];
        j0().m0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    public final Bundle o0(String str) throws Throwable {
        b().p();
        k0();
        ph5 ph5Var = this.a;
        T(ph5Var);
        if (ph5Var.K(str) == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        tk5 tk5VarD = d(str);
        Bundle bundle2 = new Bundle();
        Iterator it = tk5VarD.a.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            int iOrdinal = ((ok5) entry.getValue()).ordinal();
            String str2 = iOrdinal != 2 ? iOrdinal != 3 ? null : "granted" : "denied";
            if (str2 != null) {
                bundle2.putString(((sk5) entry.getKey()).a, str2);
            }
        }
        bundle.putAll(bundle2);
        y45 y45VarP0 = p0(str, n0(str), tk5VarD, new io2(28));
        Bundle bundle3 = new Bundle();
        for (Map.Entry entry2 : y45VarP0.e.entrySet()) {
            int iOrdinal2 = ((ok5) entry2.getValue()).ordinal();
            String str3 = iOrdinal2 != 2 ? iOrdinal2 != 3 ? null : "granted" : "denied";
            if (str3 != null) {
                bundle3.putString(((sk5) entry2.getKey()).a, str3);
            }
        }
        Boolean bool = y45VarP0.c;
        if (bool != null) {
            bundle3.putString("is_dma_region", bool.toString());
        }
        String str4 = y45VarP0.d;
        if (str4 != null) {
            bundle3.putString("cps_display_str", str4);
        }
        bundle.putAll(bundle3);
        s45 s45Var = this.c;
        T(s45Var);
        du5 du5VarJ0 = s45Var.j0(str, "_npa");
        bundle.putString("ad_personalization", 1 != (du5VarJ0 != null ? du5VarJ0.e.equals(1L) : F(str, new io2(28))) ? "granted" : "denied");
        return bundle;
    }

    public final void p(ArrayList arrayList) {
        n95.e(!arrayList.isEmpty());
        if (this.y != null) {
            a().g.b("Set uploading progress before finishing the previous upload");
        } else {
            this.y = new ArrayList(arrayList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.y45 p0(java.lang.String r11, defpackage.y45 r12, defpackage.tk5 r13, defpackage.io2 r14) {
        /*
            Method dump skipped, instruction units count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut5.p0(java.lang.String, y45, tk5, io2):y45");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ab A[Catch: all -> 0x0028, TryCatch #4 {all -> 0x0028, blocks: (B:3:0x000e, B:5:0x001b, B:8:0x002b, B:10:0x0031, B:11:0x003e, B:13:0x0046, B:14:0x004b, B:16:0x0056, B:17:0x0063, B:19:0x006e, B:20:0x007e, B:22:0x00a8, B:24:0x00ae, B:25:0x00b1, B:27:0x00ca, B:28:0x00df, B:30:0x00f0, B:32:0x00f6, B:35:0x010b, B:45:0x012a, B:47:0x012f, B:48:0x0132, B:49:0x0133, B:50:0x0138, B:55:0x017d, B:71:0x01a5, B:73:0x01ab, B:75:0x01b6, B:79:0x01c1, B:80:0x01c4, B:33:0x00fb, B:37:0x010f, B:42:0x0117), top: B:91:0x000e, inners: #1 }] */
    /* JADX WARN: Type inference failed for: r11v0, types: [ut5] */
    /* JADX WARN: Type inference failed for: r1v12, types: [long] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v22, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v25, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q() {
        /*
            Method dump skipped, instruction units count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut5.q():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006f A[PHI: r0 r11 r22 r24
      0x006f: PHI (r0v114 java.util.List) = (r0v8 java.util.List), (r0v136 java.util.List) binds: [B:108:0x0225, B:16:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x006f: PHI (r11v47 android.database.Cursor) = (r11v5 android.database.Cursor), (r11v49 android.database.Cursor) binds: [B:108:0x0225, B:16:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x006f: PHI (r22v28 ??) = (r22v40 ??), (r22v41 ??) binds: [B:108:0x0225, B:16:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x006f: PHI (r24v7 long) = (r24v2 long), (r24v8 long) binds: [B:108:0x0225, B:16:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x07b9  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x080d  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x081b  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x084f  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x087f  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0897  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x08ad A[LOOP:7: B:345:0x08a7->B:347:0x08ad, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:350:0x08ed  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x08f0  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0905  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0a00  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0a03  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0a90  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0801 A[EDGE_INSN: B:447:0x0801->B:317:0x0801 BREAK  A[LOOP:4: B:263:0x0658->B:316:0x07f3], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:449:0x07f3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:457:0x0864 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:484:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:489:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v50 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r14v13, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v10 */
    /* JADX WARN: Type inference failed for: r22v18 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v27 */
    /* JADX WARN: Type inference failed for: r22v28 */
    /* JADX WARN: Type inference failed for: r22v30, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r22v31 */
    /* JADX WARN: Type inference failed for: r22v32 */
    /* JADX WARN: Type inference failed for: r22v33 */
    /* JADX WARN: Type inference failed for: r22v34 */
    /* JADX WARN: Type inference failed for: r22v35 */
    /* JADX WARN: Type inference failed for: r22v36 */
    /* JADX WARN: Type inference failed for: r22v37 */
    /* JADX WARN: Type inference failed for: r22v38 */
    /* JADX WARN: Type inference failed for: r22v39 */
    /* JADX WARN: Type inference failed for: r22v40 */
    /* JADX WARN: Type inference failed for: r22v41 */
    /* JADX WARN: Type inference failed for: r22v42 */
    /* JADX WARN: Type inference failed for: r22v43 */
    /* JADX WARN: Type inference failed for: r22v44 */
    /* JADX WARN: Type inference failed for: r22v45 */
    /* JADX WARN: Type inference failed for: r22v46 */
    /* JADX WARN: Type inference failed for: r22v47 */
    /* JADX WARN: Type inference failed for: r33v0, types: [ut5] */
    /* JADX WARN: Type inference failed for: r8v64, types: [os5] */
    /* JADX WARN: Type inference failed for: r8v65 */
    /* JADX WARN: Type inference failed for: r8v86 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r(long r34, java.lang.String r36) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2803
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut5.r(long, java.lang.String):void");
    }

    public final boolean s(String str, String str2) throws Throwable {
        s45 s45Var = this.c;
        T(s45Var);
        ag5 ag5VarR0 = s45Var.r0(str);
        HashMap map = this.E;
        if (ag5VarR0 != null && j0().P(str, ag5VarR0.C())) {
            map.remove(str2);
            return true;
        }
        st5 st5Var = (st5) map.get(str2);
        if (st5Var != null) {
            st5Var.a.f().getClass();
            if (System.currentTimeMillis() < st5Var.c) {
                return false;
            }
        }
        return true;
    }

    public final void t(String str) {
        b().p();
        k0();
        this.v = true;
        try {
            ji5 ji5Var = this.l;
            ji5Var.getClass();
            Boolean bool = ji5Var.o().f;
            if (bool == null) {
                a().j.b("Upload data called on the client side before use of service was decided");
            } else if (bool.booleanValue()) {
                a().g.b("Upload called in the client side when service should be used");
            } else if (this.o > 0) {
                N();
            } else {
                xf5 xf5Var = this.b;
                T(xf5Var);
                if (xf5Var.J()) {
                    s45 s45Var = this.c;
                    T(s45Var);
                    if (s45Var.v(str)) {
                        s45 s45Var2 = this.c;
                        T(s45Var2);
                        n95.g(str);
                        s45Var2.p();
                        s45Var2.q();
                        List listU = s45Var2.u(str, ts5.a(qo5.GOOGLE_SIGNAL), 1);
                        yt5 yt5Var = listU.isEmpty() ? null : (yt5) listU.get(0);
                        if (yt5Var != null) {
                            gi5 gi5Var = yt5Var.b;
                            a().o.e("[sgtm] Uploading data from upload queue. appId, type, url", str, yt5Var.e, yt5Var.c);
                            byte[] bArrA = gi5Var.a();
                            if (Log.isLoggable(a().z(), 2)) {
                                xf5 xf5Var2 = this.g;
                                T(xf5Var2);
                                a().o.e("[sgtm] Uploading data from upload queue. appId, uncompressed size, data", str, Integer.valueOf(bArrA.length), xf5Var2.S(gi5Var));
                            }
                            bt5 bt5Var = new bt5(yt5Var.c, yt5Var.d, yt5Var.e, null);
                            this.u = true;
                            xf5 xf5Var3 = this.b;
                            T(xf5Var3);
                            xf5Var3.N(str, bt5Var, gi5Var, new x24(this, str, (Object) yt5Var, 15));
                        }
                    } else {
                        a().o.c(str, "[sgtm] Upload queue has no batches for appId");
                    }
                } else {
                    a().o.b("Network not connected, ignoring upload request");
                    N();
                }
            }
            this.v = false;
            O();
        } catch (Throwable th) {
            this.v = false;
            O();
            throw th;
        }
    }

    public final void u(String str, boolean z, Long l, Long l2) throws Throwable {
        s45 s45Var = this.c;
        T(s45Var);
        ag5 ag5VarR0 = s45Var.r0(str);
        if (ag5VarR0 != null) {
            ji5 ji5Var = ag5VarR0.a;
            ci5 ci5Var = ji5Var.g;
            ji5.l(ci5Var);
            ci5Var.p();
            ag5VarR0.Q |= ag5VarR0.y != z;
            ag5VarR0.y = z;
            ci5 ci5Var2 = ji5Var.g;
            ji5.l(ci5Var2);
            ci5Var2.p();
            ag5VarR0.Q |= !Objects.equals(ag5VarR0.z, l);
            ag5VarR0.z = l;
            ci5 ci5Var3 = ji5Var.g;
            ji5.l(ci5Var3);
            ci5Var3.p();
            ag5VarR0.Q |= !Objects.equals(ag5VarR0.A, l2);
            ag5VarR0.A = l2;
            if (ag5VarR0.o()) {
                s45 s45Var2 = this.c;
                T(s45Var2);
                s45Var2.s0(ag5VarR0, false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v(java.lang.String r9, defpackage.hi5 r10) {
        /*
            Method dump skipped, instruction units count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut5.v(java.lang.String, hi5):void");
    }

    public final void w(hi5 hi5Var, pg5 pg5Var) {
        String strH0;
        String strH02;
        for (int i = 0; i < hi5Var.X(); i++) {
            nh5 nh5Var = (nh5) ((li5) hi5Var.b).S1(i).h();
            Iterator it = nh5Var.i().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if ("_c".equals(((uh5) it.next()).p())) {
                    if (((li5) pg5Var.b).F0() >= d0().x(((li5) pg5Var.b).o(), nd5.l0)) {
                        int iX = d0().x(((li5) pg5Var.b).o(), nd5.y0);
                        LinkedList linkedList = this.q;
                        xf5 xf5Var = this.g;
                        if (iX > 0) {
                            s45 s45Var = this.c;
                            T(s45Var);
                            if (s45Var.t0(g(), ((li5) pg5Var.b).o(), false, false, false, true).g > iX) {
                                th5 th5VarA = uh5.A();
                                th5VarA.i("_tnr");
                                th5VarA.k(1L);
                                nh5Var.l((uh5) th5VarA.f());
                            } else {
                                if (d0().z(((li5) pg5Var.b).o(), nd5.R0)) {
                                    strH02 = j0().h0();
                                    th5 th5VarA2 = uh5.A();
                                    th5VarA2.i("_tu");
                                    th5VarA2.j(strH02);
                                    nh5Var.l((uh5) th5VarA2.f());
                                } else {
                                    strH02 = null;
                                }
                                th5 th5VarA3 = uh5.A();
                                th5VarA3.i("_tr");
                                th5VarA3.k(1L);
                                nh5Var.l((uh5) th5VarA3.f());
                                T(xf5Var);
                                is5 is5VarQ = xf5Var.Q(((li5) pg5Var.b).o(), hi5Var, nh5Var, strH02);
                                if (is5VarQ != null) {
                                    a().o.d(((li5) pg5Var.b).o(), is5VarQ.f, "Generated trigger URI. appId, uri");
                                    s45 s45Var2 = this.c;
                                    T(s45Var2);
                                    s45Var2.J(((li5) pg5Var.b).o(), is5VarQ);
                                    if (!linkedList.contains(((li5) pg5Var.b).o())) {
                                        linkedList.add(((li5) pg5Var.b).o());
                                    }
                                }
                            }
                        } else {
                            if (d0().z(((li5) pg5Var.b).o(), nd5.R0)) {
                                strH0 = j0().h0();
                                th5 th5VarA4 = uh5.A();
                                th5VarA4.i("_tu");
                                th5VarA4.j(strH0);
                                nh5Var.l((uh5) th5VarA4.f());
                            } else {
                                strH0 = null;
                            }
                            th5 th5VarA5 = uh5.A();
                            th5VarA5.i("_tr");
                            th5VarA5.k(1L);
                            nh5Var.l((uh5) th5VarA5.f());
                            T(xf5Var);
                            is5 is5VarQ2 = xf5Var.Q(((li5) pg5Var.b).o(), hi5Var, nh5Var, strH0);
                            if (is5VarQ2 != null) {
                                a().o.d(((li5) pg5Var.b).o(), is5VarQ2.f, "Generated trigger URI. appId, uri");
                                s45 s45Var3 = this.c;
                                T(s45Var3);
                                s45Var3.J(((li5) pg5Var.b).o(), is5VarQ2);
                                if (!linkedList.contains(((li5) pg5Var.b).o())) {
                                    linkedList.add(((li5) pg5Var.b).o());
                                }
                            }
                        }
                    }
                    oh5 oh5Var = (oh5) nh5Var.f();
                    hi5Var.c();
                    ((li5) hi5Var.b).W(i, oh5Var);
                }
            }
        }
    }

    public final void x(String str, th5 th5Var, Bundle bundle, String str2) {
        int iMax;
        List listUnmodifiableList = Collections.unmodifiableList(Arrays.asList("_o", "_sn", "_sc", "_si"));
        if (iu5.N(((uh5) th5Var.b).p()) || iu5.N(str)) {
            u35 u35VarD0 = d0();
            u35VarD0.getClass();
            iMax = Math.max(Math.max(Math.min(u35VarD0.x(str2, nd5.h0), 500), 100), 256);
        } else {
            u35 u35VarD02 = d0();
            u35VarD02.getClass();
            iMax = Math.max(Math.min(u35VarD02.x(str2, nd5.h0), 500), 100);
        }
        long j = iMax;
        long jCodePointCount = ((uh5) th5Var.b).r().codePointCount(0, ((uh5) th5Var.b).r().length());
        j0();
        String strP = ((uh5) th5Var.b).p();
        d0();
        String strU = iu5.u(40, strP, true);
        if (jCodePointCount <= j || listUnmodifiableList.contains(((uh5) th5Var.b).p())) {
            return;
        }
        if ("_ev".equals(((uh5) th5Var.b).p())) {
            j0();
            String strR = ((uh5) th5Var.b).r();
            u35 u35VarD03 = d0();
            u35VarD03.getClass();
            bundle.putString("_ev", iu5.u(Math.max(Math.max(Math.min(u35VarD03.x(str2, nd5.h0), 500), 100), 256), strR, true));
            return;
        }
        a().l.d(strU, Long.valueOf(jCodePointCount), "Param value is too long; discarded. Name, value length");
        if (bundle.getLong("_err") == 0) {
            bundle.putLong("_err", 4L);
            if (bundle.getString("_ev") == null) {
                bundle.putString("_ev", strU);
                bundle.putLong("_el", jCodePointCount);
            }
        }
        bundle.remove(((uh5) th5Var.b).p());
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0153 A[EDGE_INSN: B:105:0x0153->B:52:0x0153 BREAK  A[LOOP:0: B:33:0x00f5->B:107:0x00f5], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0070 A[Catch: all -> 0x0018, TryCatch #3 {all -> 0x0018, blocks: (B:4:0x0015, B:8:0x001d, B:16:0x0032, B:21:0x0082, B:20:0x0070, B:22:0x008f, B:24:0x00a4, B:27:0x00ba, B:29:0x00c8, B:31:0x00e4, B:80:0x021d, B:82:0x0230, B:84:0x023b, B:92:0x025a, B:86:0x0241, B:88:0x024a, B:90:0x0250, B:91:0x0254, B:93:0x025d, B:94:0x0265, B:30:0x00d9, B:95:0x0266), top: B:104:0x0015, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008f A[Catch: all -> 0x0018, PHI: r0
      0x008f: PHI (r0v2 int) = (r0v0 int), (r0v36 int) binds: [B:9:0x0025, B:15:0x0030] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {all -> 0x0018, blocks: (B:4:0x0015, B:8:0x001d, B:16:0x0032, B:21:0x0082, B:20:0x0070, B:22:0x008f, B:24:0x00a4, B:27:0x00ba, B:29:0x00c8, B:31:0x00e4, B:80:0x021d, B:82:0x0230, B:84:0x023b, B:92:0x025a, B:86:0x0241, B:88:0x024a, B:90:0x0250, B:91:0x0254, B:93:0x025d, B:94:0x0265, B:30:0x00d9, B:95:0x0266), top: B:104:0x0015, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c8 A[Catch: all -> 0x0018, SQLiteException -> 0x00b7, TryCatch #2 {SQLiteException -> 0x00b7, blocks: (B:24:0x00a4, B:27:0x00ba, B:29:0x00c8, B:31:0x00e4, B:80:0x021d, B:82:0x0230, B:84:0x023b, B:92:0x025a, B:86:0x0241, B:88:0x024a, B:90:0x0250, B:91:0x0254, B:93:0x025d, B:94:0x0265, B:30:0x00d9), top: B:103:0x00a4, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d9 A[Catch: all -> 0x0018, SQLiteException -> 0x00b7, TryCatch #2 {SQLiteException -> 0x00b7, blocks: (B:24:0x00a4, B:27:0x00ba, B:29:0x00c8, B:31:0x00e4, B:80:0x021d, B:82:0x0230, B:84:0x023b, B:92:0x025a, B:86:0x0241, B:88:0x024a, B:90:0x0250, B:91:0x0254, B:93:0x025d, B:94:0x0265, B:30:0x00d9), top: B:103:0x00a4, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ff A[Catch: all -> 0x0150, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0150, blocks: (B:32:0x00ec, B:33:0x00f5, B:36:0x00ff, B:39:0x0113, B:41:0x011f, B:42:0x0121, B:46:0x0138, B:48:0x0142, B:52:0x0153, B:53:0x0158, B:55:0x015e, B:57:0x0171, B:59:0x0188, B:60:0x018a, B:62:0x019c, B:64:0x01b8, B:66:0x01dc, B:67:0x01eb, B:69:0x01f2, B:70:0x01fa, B:73:0x0209, B:75:0x020d, B:78:0x0214, B:79:0x0215), top: B:102:0x00ec, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x015e A[Catch: all -> 0x0150, TryCatch #1 {all -> 0x0150, blocks: (B:32:0x00ec, B:33:0x00f5, B:36:0x00ff, B:39:0x0113, B:41:0x011f, B:42:0x0121, B:46:0x0138, B:48:0x0142, B:52:0x0153, B:53:0x0158, B:55:0x015e, B:57:0x0171, B:59:0x0188, B:60:0x018a, B:62:0x019c, B:64:0x01b8, B:66:0x01dc, B:67:0x01eb, B:69:0x01f2, B:70:0x01fa, B:73:0x0209, B:75:0x020d, B:78:0x0214, B:79:0x0215), top: B:102:0x00ec, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01b8 A[Catch: all -> 0x0150, TryCatch #1 {all -> 0x0150, blocks: (B:32:0x00ec, B:33:0x00f5, B:36:0x00ff, B:39:0x0113, B:41:0x011f, B:42:0x0121, B:46:0x0138, B:48:0x0142, B:52:0x0153, B:53:0x0158, B:55:0x015e, B:57:0x0171, B:59:0x0188, B:60:0x018a, B:62:0x019c, B:64:0x01b8, B:66:0x01dc, B:67:0x01eb, B:69:0x01f2, B:70:0x01fa, B:73:0x0209, B:75:0x020d, B:78:0x0214, B:79:0x0215), top: B:102:0x00ec, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01f2 A[Catch: all -> 0x0150, TRY_LEAVE, TryCatch #1 {all -> 0x0150, blocks: (B:32:0x00ec, B:33:0x00f5, B:36:0x00ff, B:39:0x0113, B:41:0x011f, B:42:0x0121, B:46:0x0138, B:48:0x0142, B:52:0x0153, B:53:0x0158, B:55:0x015e, B:57:0x0171, B:59:0x0188, B:60:0x018a, B:62:0x019c, B:64:0x01b8, B:66:0x01dc, B:67:0x01eb, B:69:0x01f2, B:70:0x01fa, B:73:0x0209, B:75:0x020d, B:78:0x0214, B:79:0x0215), top: B:102:0x00ec, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0230 A[Catch: all -> 0x0018, SQLiteException -> 0x00b7, TryCatch #2 {SQLiteException -> 0x00b7, blocks: (B:24:0x00a4, B:27:0x00ba, B:29:0x00c8, B:31:0x00e4, B:80:0x021d, B:82:0x0230, B:84:0x023b, B:92:0x025a, B:86:0x0241, B:88:0x024a, B:90:0x0250, B:91:0x0254, B:93:0x025d, B:94:0x0265, B:30:0x00d9), top: B:103:0x00a4, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0241 A[Catch: all -> 0x0018, SQLiteException -> 0x00b7, TryCatch #2 {SQLiteException -> 0x00b7, blocks: (B:24:0x00a4, B:27:0x00ba, B:29:0x00c8, B:31:0x00e4, B:80:0x021d, B:82:0x0230, B:84:0x023b, B:92:0x025a, B:86:0x0241, B:88:0x024a, B:90:0x0250, B:91:0x0254, B:93:0x025d, B:94:0x0265, B:30:0x00d9), top: B:103:0x00a4, outer: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void y(boolean r18, int r19, java.lang.Throwable r20, byte[] r21, java.lang.String r22, java.util.List r23) {
        /*
            Method dump skipped, instruction units count: 667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut5.y(boolean, int, java.lang.Throwable, byte[], java.lang.String, java.util.List):void");
    }

    public final void z(ag5 ag5Var) {
        xl xlVar;
        xl xlVar2;
        b().p();
        if (TextUtils.isEmpty(ag5Var.G())) {
            String strD = ag5Var.D();
            n95.j(strD);
            A(strD, 204, null, null, null);
            return;
        }
        String strD2 = ag5Var.D();
        n95.j(strD2);
        a().o.c(strD2, "Fetching remote configuration");
        ph5 ph5Var = this.a;
        T(ph5Var);
        se5 se5VarB = ph5Var.B(strD2);
        T(ph5Var);
        ph5Var.p();
        String str = (String) ph5Var.n.get(strD2);
        if (se5VarB != null) {
            if (TextUtils.isEmpty(str)) {
                xlVar2 = null;
            } else {
                xlVar2 = new xl(0);
                xlVar2.put("If-Modified-Since", str);
            }
            T(ph5Var);
            ph5Var.p();
            String str2 = (String) ph5Var.o.get(strD2);
            if (!TextUtils.isEmpty(str2)) {
                if (xlVar2 == null) {
                    xlVar2 = new xl(0);
                }
                xlVar2.put("If-None-Match", str2);
            }
            xlVar = xlVar2;
        } else {
            xlVar = null;
        }
        this.t = true;
        xf5 xf5Var = this.b;
        T(xf5Var);
        tc4 tc4Var = new tc4(11, this);
        ji5 ji5Var = (ji5) xf5Var.b;
        xf5Var.p();
        xf5Var.q();
        ct5 ct5Var = xf5Var.c.j;
        Uri.Builder builder = new Uri.Builder();
        Uri.Builder builderAppendQueryParameter = builder.scheme((String) nd5.f.a(null)).encodedAuthority((String) nd5.g.a(null)).path("config/app/".concat(String.valueOf(ag5Var.G()))).appendQueryParameter("platform", "android");
        ((ji5) ct5Var.b).d.u();
        builderAppendQueryParameter.appendQueryParameter("gmp_version", String.valueOf(133005L)).appendQueryParameter("runtime_version", "0");
        String string = builder.build().toString();
        try {
            URL url = new URI(string).toURL();
            ci5 ci5Var = ji5Var.g;
            ji5.l(ci5Var);
            ci5Var.B(new tf5(xf5Var, ag5Var.D(), url, (byte[]) null, xlVar, tc4Var));
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.g.d(if5.x(ag5Var.D()), string, "Failed to parse config URL. Not fetching. appId");
        }
    }
}
