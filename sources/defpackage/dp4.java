package defpackage;

import ads_mobile_sdk.f73;
import ads_mobile_sdk.g73;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dp4 extends mo4 {
    public final /* synthetic */ int a;

    public /* synthetic */ dp4(int i) {
        this.a = i;
    }

    @Override // defpackage.mo4
    public final int a(String str, byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        char cCharAt;
        switch (this.a) {
            case 0:
                int length = str.length();
                int i5 = i + i2;
                int i6 = 0;
                while (i6 < length && (i4 = i6 + i) < i5 && (cCharAt = str.charAt(i6)) < 128) {
                    bArr[i4] = (byte) cCharAt;
                    i6++;
                }
                if (i6 == length) {
                    return i + length;
                }
                int i7 = i + i6;
                while (i6 < length) {
                    char cCharAt2 = str.charAt(i6);
                    if (cCharAt2 < 128 && i7 < i5) {
                        bArr[i7] = (byte) cCharAt2;
                        i7++;
                    } else if (cCharAt2 < 2048 && i7 <= i5 - 2) {
                        int i8 = i7 + 1;
                        bArr[i7] = (byte) ((cCharAt2 >>> 6) | 960);
                        i7 += 2;
                        bArr[i8] = (byte) ((cCharAt2 & '?') | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                    } else {
                        if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i7 > i5 - 3) {
                            if (i7 > i5 - 4) {
                                if (55296 > cCharAt2 || cCharAt2 > 57343 || ((i3 = i6 + 1) != str.length() && Character.isSurrogatePair(cCharAt2, str.charAt(i3)))) {
                                    throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
                                }
                                return mo4.c(str, bArr, i, i2);
                            }
                            i6++;
                            if (i6 != str.length()) {
                                char cCharAt3 = str.charAt(i6);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    bArr[i7] = (byte) ((codePoint >>> 18) | 240);
                                    bArr[i7 + 1] = (byte) (((codePoint >>> 12) & 63) | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                                    int i9 = i7 + 3;
                                    bArr[i7 + 2] = (byte) (((codePoint >>> 6) & 63) | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                                    i7 += 4;
                                    bArr[i9] = (byte) ((codePoint & 63) | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                                }
                            }
                            return mo4.c(str, bArr, i, i2);
                        }
                        bArr[i7] = (byte) ((cCharAt2 >>> '\f') | 480);
                        int i10 = i7 + 2;
                        bArr[i7 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                        i7 += 3;
                        bArr[i10] = (byte) ((cCharAt2 & '?') | UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                    }
                    i6++;
                }
                return i7;
            default:
                return mo4.c(str, bArr, i, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    @Override // defpackage.mo4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String b(byte[] r12, int r13, int r14) throws ads_mobile_sdk.sa1 {
        /*
            Method dump skipped, instruction units count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dp4.b(byte[], int, int):java.lang.String");
    }

    @Override // defpackage.mo4
    public final boolean d(byte[] bArr, int i, int i2) {
        int i3;
        long j;
        long j2;
        int i4 = i;
        byte b = -19;
        byte b2 = -16;
        switch (this.a) {
            case 0:
                break;
            default:
                if ((i4 | i2 | (bArr.length - i2)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i4), Integer.valueOf(i2)));
                }
                long j3 = i4;
                int i5 = i2 - i4;
                long j4 = 1;
                if (i5 < 16) {
                    j2 = j3;
                    j = 1;
                    i3 = 0;
                } else {
                    int i6 = 8 - (((int) j3) & 7);
                    long j5 = j3;
                    i3 = 0;
                    while (true) {
                        if (i3 < i6) {
                            long j6 = j5 + j4;
                            j = j4;
                            if (g73.c.b(bArr, g73.f + j5) < 0) {
                                j2 = j3;
                            } else {
                                i3++;
                                j4 = j;
                                j5 = j6;
                            }
                        } else {
                            j = j4;
                            while (true) {
                                int i7 = i3 + 8;
                                if (i7 <= i5) {
                                    if ((g73.c.f(bArr, g73.f + j5) & (-9187201950435737472L)) == 0) {
                                        j5 += 8;
                                        i3 = i7;
                                    }
                                }
                            }
                            while (true) {
                                if (i3 < i5) {
                                    long j7 = j5 + j;
                                    j2 = j3;
                                    if (g73.c.b(bArr, g73.f + j5) >= 0) {
                                        i3++;
                                        j5 = j7;
                                        j3 = j2;
                                    }
                                } else {
                                    j2 = j3;
                                    i3 = i5;
                                }
                            }
                        }
                    }
                }
                int i8 = i5 - i3;
                long j8 = j2 + ((long) i3);
                while (true) {
                    byte b3 = 0;
                    while (true) {
                        if (i8 > 0) {
                            long j9 = j8 + j;
                            byte b4 = g73.c.b(bArr, g73.f + j8);
                            if (b4 >= 0) {
                                i8--;
                                j8 = j9;
                                b3 = b4;
                            } else {
                                j8 = j9;
                                b3 = b4;
                            }
                        }
                    }
                    if (i8 == 0) {
                        return true;
                    }
                    int i9 = i8 - 1;
                    if (b3 < -32) {
                        if (i9 != 0) {
                            i8 -= 2;
                            if (b3 >= -62) {
                                long j10 = j8 + j;
                                if (g73.c.b(bArr, g73.f + j8) <= -65) {
                                    j8 = j10;
                                }
                            }
                        }
                    } else if (b3 < b2) {
                        if (i9 >= 2) {
                            i8 -= 3;
                            long j11 = j8 + j;
                            f73 f73Var = g73.c;
                            long j12 = g73.f;
                            byte b5 = f73Var.b(bArr, j12 + j8);
                            if (b5 <= -65 && ((b3 != -32 || b5 >= -96) && (b3 != b || b5 < -96))) {
                                j8 += 2;
                                if (f73Var.b(bArr, j12 + j11) > -65) {
                                }
                            }
                        }
                    } else if (i9 >= 3) {
                        i8 -= 4;
                        long j13 = j8 + j;
                        f73 f73Var2 = g73.c;
                        long j14 = g73.f;
                        byte b6 = f73Var2.b(bArr, j14 + j8);
                        if (b6 <= -65) {
                            if ((((b6 + 112) + (b3 << 28)) >> 30) == 0) {
                                long j15 = j8 + 2;
                                if (f73Var2.b(bArr, j14 + j13) <= -65) {
                                    j8 += 3;
                                    if (f73Var2.b(bArr, j14 + j15) <= -65) {
                                        b = -19;
                                        b2 = -16;
                                    }
                                }
                            }
                        }
                    }
                }
                return false;
        }
        while (i4 < i2 && bArr[i4] >= 0) {
            i4++;
        }
        if (i4 < i2) {
            while (i4 < i2) {
                int i10 = i4 + 1;
                byte b7 = bArr[i4];
                if (b7 < 0) {
                    if (b7 < -32) {
                        if (i10 < i2 && b7 >= -62) {
                            i4 += 2;
                            if (bArr[i10] > -65) {
                            }
                        }
                        return false;
                    }
                    if (b7 < -16) {
                        if (i10 < i2 - 1) {
                            int i11 = i4 + 2;
                            byte b8 = bArr[i10];
                            if (b8 <= -65 && ((b7 != -32 || b8 >= -96) && (b7 != -19 || b8 < -96))) {
                                i4 += 3;
                                if (bArr[i11] > -65) {
                                }
                            }
                        }
                        return false;
                    }
                    if (i10 < i2 - 2) {
                        int i12 = i4 + 2;
                        byte b9 = bArr[i10];
                        if (b9 <= -65) {
                            if ((((b9 + 112) + (b7 << 28)) >> 30) == 0) {
                                int i13 = i4 + 3;
                                if (bArr[i12] <= -65) {
                                    i4 += 4;
                                    if (bArr[i13] > -65) {
                                    }
                                }
                            }
                        }
                    }
                    return false;
                }
                i4 = i10;
            }
        }
        return true;
    }
}
