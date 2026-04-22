package defpackage;

import android.util.JsonReader;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;
import com.tombayley.volumepanel.service.ui.panels.PanelCustom;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f33 {
    public List a;
    public int b;
    public int c;
    public Serializable d;
    public Serializable e;
    public Serializable f;
    public Object g;
    public Object h;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static f33 o(JsonReader jsonReader) throws IOException {
        int i;
        f33 f33Var = new f33();
        f33Var.b = 1;
        List list = Collections.EMPTY_LIST;
        f33Var.a = list;
        f33Var.g = list;
        f33Var.c = 1;
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            int i2 = 3;
            switch (strNextName.hashCode()) {
                case -2001388947:
                    if (strNextName.equals("consent_signal")) {
                        String strNextString = jsonReader.nextString();
                        switch (strNextString.hashCode()) {
                            case -2058725357:
                                if (!strNextString.equals("CONSENT_SIGNAL_COLLECT_CONSENT")) {
                                    zz0.j("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.ConsentSignalfrom: ".concat(strNextString));
                                } else {
                                    i2 = 5;
                                    f33Var.b = i2;
                                }
                                break;
                            case -1969035850:
                                if (!strNextString.equals("CONSENT_SIGNAL_ERROR")) {
                                    zz0.j("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.ConsentSignalfrom: ".concat(strNextString));
                                } else {
                                    i2 = 7;
                                    f33Var.b = i2;
                                }
                                break;
                            case -1263695752:
                                if (!strNextString.equals("CONSENT_SIGNAL_UNKNOWN")) {
                                    zz0.j("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.ConsentSignalfrom: ".concat(strNextString));
                                } else {
                                    i2 = 1;
                                    f33Var.b = i2;
                                }
                                break;
                            case -954325659:
                                if (!strNextString.equals("CONSENT_SIGNAL_NON_PERSONALIZED_ADS")) {
                                    zz0.j("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.ConsentSignalfrom: ".concat(strNextString));
                                }
                                f33Var.b = i2;
                                break;
                            case -918677260:
                                if (!strNextString.equals("CONSENT_SIGNAL_PUBLISHER_MISCONFIGURATION")) {
                                    zz0.j("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.ConsentSignalfrom: ".concat(strNextString));
                                } else {
                                    i2 = 8;
                                    f33Var.b = i2;
                                }
                                break;
                            case 429411856:
                                if (!strNextString.equals("CONSENT_SIGNAL_SUFFICIENT")) {
                                    zz0.j("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.ConsentSignalfrom: ".concat(strNextString));
                                } else {
                                    i2 = 4;
                                    f33Var.b = i2;
                                }
                                break;
                            case 467888915:
                                if (!strNextString.equals("CONSENT_SIGNAL_PERSONALIZED_ADS")) {
                                    zz0.j("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.ConsentSignalfrom: ".concat(strNextString));
                                } else {
                                    i2 = 2;
                                    f33Var.b = i2;
                                }
                                break;
                            case 1725474845:
                                if (!strNextString.equals("CONSENT_SIGNAL_NOT_REQUIRED")) {
                                    zz0.j("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.ConsentSignalfrom: ".concat(strNextString));
                                } else {
                                    i2 = 6;
                                    f33Var.b = i2;
                                }
                                break;
                            default:
                                zz0.j("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.ConsentSignalfrom: ".concat(strNextString));
                                break;
                        }
                    } else {
                        jsonReader.skipValue();
                        break;
                    }
                    break;
                case -1938755376:
                    if (!strNextName.equals("error_message")) {
                        jsonReader.skipValue();
                    } else {
                        f33Var.f = jsonReader.nextString();
                    }
                    break;
                case -1851537225:
                    if (!strNextName.equals("consent_form_base_url")) {
                        jsonReader.skipValue();
                    } else {
                        f33Var.e = jsonReader.nextString();
                    }
                    break;
                case -1734348803:
                    if (!strNextName.equals("client_side_pingback_url")) {
                        jsonReader.skipValue();
                    } else {
                        f33Var.h = jsonReader.nextString();
                    }
                    break;
                case -1324537865:
                    if (!strNextName.equals("privacy_options_required")) {
                        jsonReader.skipValue();
                    } else {
                        String strNextString2 = jsonReader.nextString();
                        int iHashCode = strNextString2.hashCode();
                        if (iHashCode == -1888946261) {
                            if (!strNextString2.equals("NOT_REQUIRED")) {
                                zz0.j("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.PrivacyOptionsRequirementStatusfrom: ".concat(strNextString2));
                            }
                            f33Var.c = i2;
                        } else if (iHashCode == 389487519) {
                            if (!strNextString2.equals("REQUIRED")) {
                                zz0.j("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.PrivacyOptionsRequirementStatusfrom: ".concat(strNextString2));
                            } else {
                                i2 = 2;
                                f33Var.c = i2;
                            }
                        } else if (iHashCode == 433141802 && strNextString2.equals("UNKNOWN")) {
                            i2 = 1;
                            f33Var.c = i2;
                        } else {
                            zz0.j("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.PrivacyOptionsRequirementStatusfrom: ".concat(strNextString2));
                        }
                    }
                    break;
                case -1161803523:
                    if (!strNextName.equals("actions")) {
                        jsonReader.skipValue();
                    } else {
                        f33Var.g = new ArrayList();
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            s75 s75Var = new s75();
                            s75Var.b = 1;
                            jsonReader.beginObject();
                            while (jsonReader.hasNext()) {
                                String strNextName2 = jsonReader.nextName();
                                int iHashCode2 = strNextName2.hashCode();
                                if (iHashCode2 != -2105551094) {
                                    if (iHashCode2 == 1583758243 && strNextName2.equals("action_type")) {
                                        String strNextString3 = jsonReader.nextString();
                                        int iHashCode3 = strNextString3.hashCode();
                                        if (iHashCode3 == 64208429) {
                                            if (!strNextString3.equals("CLEAR")) {
                                                zz0.j("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.Action.ActionTypefrom: ".concat(strNextString3));
                                            } else {
                                                i = 3;
                                                s75Var.b = i;
                                            }
                                        } else if (iHashCode3 == 82862015) {
                                            if (!strNextString3.equals("WRITE")) {
                                                zz0.j("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.Action.ActionTypefrom: ".concat(strNextString3));
                                            } else {
                                                i = 2;
                                                s75Var.b = i;
                                            }
                                        } else if (iHashCode3 == 1856333582 && strNextString3.equals("UNKNOWN_ACTION_TYPE")) {
                                            i = 1;
                                            s75Var.b = i;
                                        } else {
                                            zz0.j("Failed to parse contentads.contributor.direct.serving.appswitchboard.proto.ApplicationGdprResponse.Action.ActionTypefrom: ".concat(strNextString3));
                                        }
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                    break;
                                } else if (strNextName2.equals("args_json")) {
                                    s75Var.a = jsonReader.nextString();
                                } else {
                                    jsonReader.skipValue();
                                }
                            }
                            jsonReader.endObject();
                            ((List) f33Var.g).add(s75Var);
                        }
                        jsonReader.endArray();
                    }
                    break;
                case -986806987:
                    if (!strNextName.equals("request_info_keys")) {
                        jsonReader.skipValue();
                    } else {
                        f33Var.a = new ArrayList();
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            f33Var.a.add(jsonReader.nextString());
                        }
                        jsonReader.endArray();
                    }
                    break;
                case -790907624:
                    if (!strNextName.equals("consent_form_payload")) {
                        jsonReader.skipValue();
                    } else {
                        f33Var.d = jsonReader.nextString();
                    }
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
            return null;
        }
        jsonReader.endObject();
        return f33Var;
    }

    public void a(o33 o33Var, boolean z) {
        PanelCustom panelCustom;
        PanelCustom panelCustom2;
        RecyclerView.k(o33Var);
        View view = o33Var.a;
        RecyclerView recyclerView = (RecyclerView) this.h;
        q33 q33Var = recyclerView.p0;
        if (q33Var != null) {
            d3 d3VarJ = q33Var.j();
            s94.n(view, d3VarJ instanceof p33 ? (d3) ((p33) d3VarJ).e.remove(view) : null);
        }
        if (z) {
            g33 g33Var = recyclerView.o;
            ArrayList arrayList = recyclerView.p;
            if (g33Var != null && (o33Var instanceof la4) && (panelCustom2 = ((la4) o33Var).w) != null) {
                panelCustom2.w(false);
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((at3) ((g33) arrayList.get(i))).getClass();
                if ((o33Var instanceof la4) && (panelCustom = ((la4) o33Var).w) != null) {
                    panelCustom.w(false);
                }
            }
            p23 p23Var = recyclerView.m;
            if (p23Var != null) {
                p23Var.o(o33Var);
            }
            if (recyclerView.i0 != null) {
                recyclerView.g.r(o33Var);
            }
            if (RecyclerView.E0) {
                Log.d("RecyclerView", "dispatchViewRecycled: " + o33Var);
            }
        }
        o33Var.s = null;
        o33Var.r = null;
        e33 e33VarC = c();
        e33VarC.getClass();
        int i2 = o33Var.f;
        ArrayList arrayList2 = e33VarC.b(i2).a;
        if (((d33) e33VarC.a.get(i2)).b <= arrayList2.size()) {
            d55.h(view);
        } else if (RecyclerView.D0 && arrayList2.contains(o33Var)) {
            xw.l("this scrap item already exists");
        } else {
            o33Var.o();
            arrayList2.add(o33Var);
        }
    }

    public int b(int i) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        k33 k33Var = recyclerView.i0;
        if (i >= 0 && i < k33Var.b()) {
            return !k33Var.g ? i : recyclerView.e.t(i, 0);
        }
        StringBuilder sbR = pk4.r(i, "invalid position ", ". State item count is ");
        sbR.append(k33Var.b());
        sbR.append(recyclerView.B());
        throw new IndexOutOfBoundsException(sbR.toString());
    }

    public e33 c() {
        if (((e33) this.g) == null) {
            e33 e33Var = new e33();
            e33Var.a = new SparseArray();
            e33Var.b = 0;
            e33Var.c = Collections.newSetFromMap(new IdentityHashMap());
            this.g = e33Var;
            e();
        }
        return (e33) this.g;
    }

    public View d(int i) {
        return l(i, Long.MAX_VALUE).a;
    }

    public void e() {
        RecyclerView recyclerView;
        p23 p23Var;
        e33 e33Var = (e33) this.g;
        if (e33Var == null || (p23Var = (recyclerView = (RecyclerView) this.h).m) == null || !recyclerView.t) {
            return;
        }
        e33Var.c.add(p23Var);
    }

    public void f(p23 p23Var, boolean z) {
        e33 e33Var = (e33) this.g;
        if (e33Var != null) {
            SparseArray sparseArray = e33Var.a;
            Set set = e33Var.c;
            set.remove(p23Var);
            if (set.size() != 0 || z) {
                return;
            }
            for (int i = 0; i < sparseArray.size(); i++) {
                ArrayList arrayList = ((d33) sparseArray.get(sparseArray.keyAt(i))).a;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    d55.h(((o33) arrayList.get(i2)).a);
                }
            }
        }
    }

    public void g() {
        ArrayList arrayList = (ArrayList) this.f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            h(size);
        }
        arrayList.clear();
        if (RecyclerView.I0) {
            y40 y40Var = ((RecyclerView) this.h).h0;
            int[] iArr = (int[]) y40Var.e;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            y40Var.d = 0;
        }
    }

    public void h(int i) {
        ArrayList arrayList = (ArrayList) this.f;
        if (RecyclerView.E0) {
            Log.d("RecyclerView", "Recycling cached view at index " + i);
        }
        o33 o33Var = (o33) arrayList.get(i);
        if (RecyclerView.E0) {
            Log.d("RecyclerView", "CachedViewHolder to be recycled: " + o33Var);
        }
        a(o33Var, true);
        arrayList.remove(i);
    }

    public void i(View view) {
        RecyclerView recyclerView = (RecyclerView) this.h;
        o33 o33VarN = RecyclerView.N(view);
        if (o33VarN.l()) {
            recyclerView.removeDetachedView(view, false);
        }
        if (o33VarN.k()) {
            o33VarN.n.m(o33VarN);
        } else if (o33VarN.r()) {
            o33VarN.j &= -33;
        }
        j(o33VarN);
        if (recyclerView.N == null || o33VarN.i()) {
            return;
        }
        recyclerView.N.d(o33VarN);
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00e0, code lost:
    
        r7 = r7 - 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void j(defpackage.o33 r13) {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f33.j(o33):void");
    }

    public void k(View view) {
        v23 v23Var;
        RecyclerView recyclerView = (RecyclerView) this.h;
        o33 o33VarN = RecyclerView.N(view);
        if ((o33VarN.j & 12) == 0 && o33VarN.m() && (v23Var = recyclerView.N) != null) {
            hm0 hm0Var = (hm0) v23Var;
            if (o33VarN.e().isEmpty() && hm0Var.g && !o33VarN.h()) {
                if (((ArrayList) this.e) == null) {
                    this.e = new ArrayList();
                }
                o33VarN.n = this;
                o33VarN.o = true;
                ((ArrayList) this.e).add(o33VarN);
                return;
            }
        }
        if (o33VarN.h() && !o33VarN.j() && !recyclerView.m.b) {
            xw.l("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.B()));
            return;
        }
        o33VarN.n = this;
        o33VarN.o = false;
        ((ArrayList) this.d).add(o33VarN);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0684 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0688  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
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
    public defpackage.o33 l(int r30, long r31) {
        /*
            Method dump skipped, instruction units count: 1710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f33.l(int, long):o33");
    }

    public void m(o33 o33Var) {
        if (o33Var.o) {
            ((ArrayList) this.e).remove(o33Var);
        } else {
            ((ArrayList) this.d).remove(o33Var);
        }
        o33Var.n = null;
        o33Var.o = false;
        o33Var.j &= -33;
    }

    public void n() {
        ArrayList arrayList = (ArrayList) this.f;
        a aVar = ((RecyclerView) this.h).n;
        this.c = this.b + (aVar != null ? aVar.j : 0);
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.c; size--) {
            h(size);
        }
    }
}
