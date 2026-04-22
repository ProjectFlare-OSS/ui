package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ar extends dr {
    public final char[] g;

    public ar(zq zqVar) {
        super(zqVar, (Character) null);
        this.g = new char[512];
        char[] cArr = zqVar.b;
        mk5.o(cArr.length == 16);
        for (int i = 0; i < 256; i++) {
            char[] cArr2 = this.g;
            cArr2[i] = cArr[i >>> 4];
            cArr2[i | 256] = cArr[i & 15];
        }
    }

    @Override // defpackage.dr
    public final int b(byte[] bArr, CharSequence charSequence) throws cr {
        if (charSequence.length() % 2 == 1) {
            throw new cr("Invalid input length " + charSequence.length());
        }
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            char cCharAt = charSequence.charAt(i);
            zq zqVar = this.a;
            bArr[i2] = (byte) ((zqVar.a(cCharAt) << 4) | zqVar.a(charSequence.charAt(i + 1)));
            i += 2;
            i2++;
        }
        return i2;
    }

    @Override // defpackage.dr
    public final void e(StringBuilder sb, byte[] bArr, int i) {
        mk5.s(0, i, bArr.length);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = bArr[i2] & 255;
            char[] cArr = this.g;
            sb.append(cArr[i3]);
            sb.append(cArr[i3 | 256]);
        }
    }

    @Override // defpackage.dr
    public final dr g(zq zqVar, Character ch) {
        return new ar(zqVar);
    }
}
