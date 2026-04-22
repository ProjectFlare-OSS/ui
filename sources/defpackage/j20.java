package defpackage;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.chip.ChipGroup;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j20 {
    public final /* synthetic */ int a;
    public boolean b;
    public boolean c;
    public final Serializable d;
    public final Serializable e;
    public Object f;

    public j20(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = true;
                this.d = "    ";
                this.e = "type";
                this.c = true;
                this.f = t30.a;
                break;
            default:
                this.d = new HashMap();
                this.e = new HashSet();
                break;
        }
    }

    public boolean a(e52 e52Var) {
        int id = e52Var.getId();
        HashSet hashSet = (HashSet) this.e;
        if (hashSet.contains(Integer.valueOf(id))) {
            return false;
        }
        e52 e52Var2 = (e52) ((HashMap) this.d).get(Integer.valueOf(c()));
        if (e52Var2 != null) {
            e(e52Var2, false);
        }
        boolean zAdd = hashSet.add(Integer.valueOf(id));
        if (!e52Var.isChecked()) {
            e52Var.setChecked(true);
        }
        return zAdd;
    }

    public ArrayList b(ViewGroup viewGroup) {
        HashSet hashSet = new HashSet((HashSet) this.e);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof e52) && hashSet.contains(Integer.valueOf(childAt.getId()))) {
                arrayList.add(Integer.valueOf(childAt.getId()));
            }
        }
        return arrayList;
    }

    public int c() {
        HashSet hashSet = (HashSet) this.e;
        if (!this.b || hashSet.isEmpty()) {
            return -1;
        }
        return ((Integer) hashSet.iterator().next()).intValue();
    }

    public void d() {
        te2 te2Var = (te2) this.f;
        if (te2Var != null) {
            new HashSet((HashSet) this.e);
            ChipGroup chipGroup = (ChipGroup) te2Var.b;
            d30 d30Var = chipGroup.g;
            if (d30Var != null) {
                chipGroup.h.b(chipGroup);
                ChipGroup chipGroup2 = (ChipGroup) ((ye2) d30Var).b;
                if (chipGroup2.h.b) {
                    chipGroup2.getCheckedChipId();
                    throw null;
                }
            }
        }
    }

    public boolean e(e52 e52Var, boolean z) {
        int id = e52Var.getId();
        HashSet hashSet = (HashSet) this.e;
        if (!hashSet.contains(Integer.valueOf(id))) {
            return false;
        }
        if (z && hashSet.size() == 1 && hashSet.contains(Integer.valueOf(id))) {
            e52Var.setChecked(true);
            return false;
        }
        boolean zRemove = hashSet.remove(Integer.valueOf(id));
        if (e52Var.isChecked()) {
            e52Var.setChecked(false);
        }
        return zRemove;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=" + this.b + ", prettyPrintIndent='" + ((String) this.d) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.e) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=" + this.c + ", namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((t30) this.f) + ')';
            default:
                return super.toString();
        }
    }
}
