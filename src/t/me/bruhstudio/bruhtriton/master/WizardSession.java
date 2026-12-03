package t.me.bruhstudio.bruhtriton.master;

import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;

final class WizardSession {
   public static final String $_00 = "      ###  #######";
   public static final String $_01 = "        ###############";
   public static final String $_02 = "          ################";
   public static final String $_03 = "          ###################";
   public static final String $_04 = "            ###################         #####";
   public static final String $_05 = "            #####################      ###";
   public static final String $_06 = "           #######################     ####          #";
   public static final String $_07 = "               ##################       #########    ##";
   public static final String $_08 = "                  ##############   ### ################";
   public static final String $_09 = "                  ##############   ###################";
   public static final String $_10 = "                  ##############    ###############";
   public static final String $_11 = "                        ########      ############";
   public static final String $_12 = "                         ########################";
   public static final String $_13 = "                              #################";
   public static final String $_14 = "          ##                #############";
   public static final String $_15 = "     ######              #################";
   public static final String $_16 = "        #              ###################";
   public static final String $_17 = "                      #####  ##############";
   public static final String $_18 = "                     ###   ##################";
   public static final String $_19 = "                    ###   ##########      ############";
   public static final String $_20 = "  #             #######   ############      ##########";
   public static final String $_21 = "  ##            ######   ###################     #";
   public static final String $_22 = "   ###                  ######################";
   public static final String $_23 = "     ####           ##########################";
   public static final String $_24 = "        ###############      #######   #####";
   public static final String $_25 = "                            ######     ####";
   public static final String $_26 = "                            ######   #####";
   public static final String $_27 = "                           ######    ########";
   public static final String $_28 = "                         ########      ########";
   public static final String $_29 = "                    ##########            #####";
   public static final String $_30 = "                    #####";
   public static final String $_31 = "                     ###";
   public static final String $_32 = "                      #####";
   public static final String $_33 = "                       ####";
   private volatile int step;
   private final Map<String, String> values = new LinkedHashMap<>();
   private final boolean canClaimKeys;
   static final String[] TEXT_KEYS = new String[]{
      _str_3b0a64(0, 679504146),
      _str_3b0a64(1, -1229480546),
      _str_3b0a64(2, 351235598),
      _str_3b0a64(3, -232370915),
      _str_3b0a64(4, 1348363085),
      _str_3b0a64(5, 1066798667),
      _str_3b0a64(6, -1647495940)
   };
   static final int PRIVILEGE_STEP = 7;
   static final int REVIEW_STEP = 8;
   static final int CASE_STEP = 9;
   private static String[] _c_8d88e5 = new String[13];
   private static byte[][] _b_c1ad1 = new byte[13][];

   WizardSession(boolean var1) {
      this.canClaimKeys = var1;
   }

   int step() {
      return this._native_api_19();
   }

   boolean expectsText() {
      return this._native_api_20();
   }

   void acceptText(String var1) {
      this._native_api_21(var1);
   }

   void put(String var1, String var2) {
      this._native_api_22(var1, var2);
   }

   void skip() {
      this._native_api_23();
   }

   void next() {
      this._native_api_24();
   }

   void back() {
      this._native_api_25();
   }

   Map<String, String> values() {
      return this._native_api_26();
   }

   boolean canClaimKeys() {
      return this._native_api_27();
   }

   static {
      _str_chunk_0();
      _sec_2c372f();
   }

   private static void _sec_2c372f() {
   }

   private static String[] _f_9f31df() {
      return TEXT_KEYS;
   }

   private static String[] _f_21db40() {
      return TEXT_KEYS;
   }

   private static String[] _f_d1ad01() {
      return TEXT_KEYS;
   }

   private static String _str_3b0a64(int var0, int var1) {
      String var2 = _c_8d88e5[var0];
      switch (var2 != null ? 156245856 : -612688999) {
         case -612688999:
            byte[] var3 = _b_c1ad1[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               35,
               13,
               -84,
               41,
               98,
               -9,
               -90,
               95,
               -115,
               -10,
               -105,
               -37,
               56,
               6,
               -23,
               -42,
               58,
               7,
               -71,
               -50,
               -20,
               56,
               -30,
               -28,
               -115,
               -69,
               -18,
               10,
               -8,
               -58,
               126,
               -89
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 179232393 : 1605742669) {
                  case 179232393:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1093423576) {
                        case 1093423576:
                           continue;
                        default:
                           throw null;
                     }
                  case 1605742669:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_8d88e5[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 156245856:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_c1ad1[0] = new byte[]{95, 5, 65, 100};
      _b_c1ad1[1] = new byte[]{-54, -11, 121, -20, -107, 30, 116};
      _b_c1ad1[2] = new byte[]{89, 6, 47, 88, 11, -21, 40, 38};
      _b_c1ad1[3] = new byte[]{95, 36, -18, -87, 26, -55, -13};
      _b_c1ad1[4] = new byte[]{10, 7, -127, 26, 64, -26, -100};
      _b_c1ad1[5] = new byte[]{30, 104};
      _b_c1ad1[6] = new byte[]{-85, 92, 13, -47, -7, -79, 10, -81, 92, -80, 63, 49, -91, 64, 64};
      _b_c1ad1[7] = new byte[]{120, -54, -49, 55, 122, 37, -50, 77, -103, 106, -7, -60, 57, -48};
      _b_c1ad1[8] = new byte[]{73, 36, -28, -103, 16, -38, -70, -17, -25, -54, -50, 101, 78, 39, -95, 118, 30, 41, -28, 126, -124, 5, -84, 88};
      _b_c1ad1[9] = new byte[]{-23, 25, -83, -5, -21, -15, -79, -113, 26};
      _b_c1ad1[10] = new byte[]{127, 126, 99, 74, 113, -119, 106};
      _b_c1ad1[11] = new byte[]{61, 111, 44, -84, 104};
      _b_c1ad1[12] = new byte[]{-40, -13, -62, 3, -103, 8};
   }

   private int _native_api_19() {
      switch ((5932 * 5933 & 1) != 0 ? -539082143 : -869836949) {
         case -869836949:
            return this.step;
         case -539082143:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_20() {
      switch ((3568 * 3569 & 1) != 0 ? 976296925 : -1126750659) {
         case -1126750659:
            return ((switch (this.step < _jvm_bridge_28().length ? -1644712510 : 1325843749) {
               case -1644712510 -> {
                  yield -449355633 ^ -449355634;
                  switch (-514077914) {
                     case -514077914:
                     default:
                        throw null;
                  }
               }
               case 1325843749 -> -54518391 + 54518391;
               default -> throw null;
            }) != 0);
         case 976296925:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_21(String var1) {
      switch ((9076 * 9077 & 1) != 0 ? -701230431 : -396276465) {
         case -701230431:
            throw null;
         case -396276465:
            this.values.put(_jvm_bridge_29()[this.step], var1);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_22(String var1, String var2) {
      switch ((9547 * 9548 & 1) != 0 ? -1553671398 : 1163233037) {
         case -1553671398:
            throw null;
         case 1163233037:
            this.values.put(var1, var2);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_23() {
      switch ((545 * 546 & 1) != 0 ? -459745606 : 1124553784) {
         case -459745606:
            throw null;
         case 1124553784:
            this.values
               .putIfAbsent(
                  switch (_jvm_bridge_30(this) ? 1947782076 : 1763005635) {
                     case 1763005635 -> new String(
                     new char[]{
                        (char)(5359 ^ 5262),
                        (char)(7261 ^ 7225),
                        (char)('묝' ^ '뭰'),
                        (char)(6491 ^ 6450),
                        (char)(8051 ^ 7965),
                        (char)('ꌒ' ^ 'ꌿ'),
                        (char)(4176 ^ 4151),
                        (char)('왡' ^ '옓'),
                        (char)(17219 ^ 17196),
                        (char)(31761 ^ 31844),
                        (char)(20398 ^ 20446)
                     }
                  );
                     case 1947782076 -> {
                        yield _jvm_bridge_31()[this.step];
                        switch (-518607376) {
                           case -518607376:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  },
                  ""
               );
            return;
         default:
            throw null;
      }
   }

   private void _native_api_24() {
      switch ((563 * 564 & 1) != 0 ? -899489926 : 584635503) {
         case -899489926:
            throw null;
         case 584635503:
            switch (this.step < (213123101 ^ -213123092) + ((213123101 & -213123092) << 1) ? -1620082418 : -2017380688) {
               case -1620082418:
                  this.step += -1228897966 ^ -1228897965;
               case -2017380688:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_25() {
      switch ((5503 * 5504 & 1) != 0 ? 1400718133 : -196638725) {
         case -196638725:
            switch (this.step > 0 ? -1785151590 : -1710744867) {
               case -1785151590:
                  this.step -= -57357669 + 57357670;
               case -1710744867:
                  return;
               default:
                  throw null;
            }
         case 1400718133:
            throw null;
         default:
            throw null;
      }
   }

   private Map<String, String> _native_api_26() {
      switch ((7301 * 7302 & 1) != 0 ? 145175430 : 1946736986) {
         case 145175430:
            throw null;
         case 1946736986:
            return this.values;
         default:
            throw null;
      }
   }

   private boolean _native_api_27() {
      switch ((4348 * 4349 & 1) != 0 ? 299830929 : 1103418734) {
         case 299830929:
            throw null;
         case 1103418734:
            return this.canClaimKeys;
         default:
            throw null;
      }
   }

   private static String[] _jvm_bridge_28() {
      return _f_9f31df();
   }

   private static String[] _jvm_bridge_29() {
      return _f_21db40();
   }

   private static boolean _jvm_bridge_30(WizardSession var0) {
      return var0.expectsText();
   }

   private static String[] _jvm_bridge_31() {
      return _f_d1ad01();
   }
}
