package t.me.bruhstudio.bruhtriton;

import java.nio.charset.StandardCharsets;
import java.util.function.Function;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class kolbasa9360428715 {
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
   private static final Pattern kolbasa8207491356 = Pattern.compile(_str_98e418(0, 862681472));
   private static String[] _c_888e0f = new String[7];
   private static byte[][] _b_edde47 = new byte[7][];

   private kolbasa9360428715() {
   }

   public static String kolbasa3108496572(String var0, Function<String, String> var1) {
      switch ((2584 * 2585 & 1) != 0 ? -416333513 : 91908744) {
         case -416333513:
            throw null;
         case 91908744:
            switch (var0 != null ? -965114876 : 674981658) {
               case -965114876:
                  switch (!var0.contains(
                        new String(
                           new char[]{
                              (char)('镸' ^ '镝'),
                              (char)('똁' ^ '뙵'),
                              (char)(15376 ^ 15458),
                              (char)('陞' ^ '阷'),
                              (char)('옑' ^ '왥'),
                              (char)('黂' ^ '麭'),
                              (char)(28780 ^ 28674),
                              (char)('鮸' ^ '鯧')
                           }
                        )
                     )
                     ? -1383794670
                     : 1553983867) {
                     case -1383794670:
                        break;
                     case 1553983867:
                        return _jvm_bridge_11().matcher(var0).replaceAll(_jvm_bridge_12(var1));
                     default:
                        throw null;
                  }
               case 674981658:
                  return var0;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static String kolbasa6439807215(Function var0, MatchResult var1) {
      switch ((2034 * 2035 & 1) != 0 ? -725932950 : 30151280) {
         case -725932950:
            throw null;
         case 30151280:
            String var2 = (String)var0.apply(var1.group(-226907086 + 226907087));

            return Matcher.quoteReplacement(switch (var2 == null ? 2050689242 : -1795390687) {
               case -1795390687 -> _jvm_bridge_13(var2);
               case 2050689242 -> {
                  yield var1.group();
                  switch (-158510731) {
                     case -158510731:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            });
         default:
            throw null;
      }
   }

   static {
      _str_chunk_0();
      _sec_3df13f();
   }

   private static Function _lambda_bridge_4(Function var0) {
      return _jvm_bridge_14(var0);
   }

   private static void _sec_3df13f() {
   }

   private static Pattern _f_6ba526() {
      return kolbasa8207491356;
   }

   private static String _str_98e418(int var0, int var1) {
      String var2 = _c_888e0f[var0];
      switch (var2 != null ? 299587593 : 1325567946) {
         case 299587593:
            return var2;
         case 1325567946:
            byte[] var3 = _b_edde47[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -18, -11, -64, -48, 55, 11, -24, -49, 40, 99, 14, 97, 2, -15, 42, 114, 100, 33, 19, -15, 65, 126, -101, -47, 122, 47, -49, 87, 82, -38, 54, -56
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -2146981836 : 1770991082) {
                  case -2146981836:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (2019088043) {
                        case 2019088043:
                           continue;
                        default:
                           throw null;
                     }
                  case 1770991082:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_888e0f[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_edde47[0] = new byte[]{75, -8, -39, -118, -61, 29, -19, -93, -128, 65, 59, 119, -34, -6, 29, 47, -71, 115, 81, -25};
      _b_edde47[1] = new byte[]{-44, 24, -7, 24, 78, -13, -38, 11, 93, -43, 58, -88, 98, 13};
      _b_edde47[2] = new byte[]{99, 84, -80, -74, -94, -82, -52, -87, -91, -41, 111, 9, -109, 88, 90, 4, -89, -121, 118, -105, -50, -53, -19, -69};
      _b_edde47[3] = new byte[]{-126, 94, 126, 76, 24, -78, 64, 81, 25};
      _b_edde47[4] = new byte[]{112, -86, 19, -2, -26, 89, 56};
      _b_edde47[5] = new byte[]{-31, -105, 35, -107, 44};
      _b_edde47[6] = new byte[]{-102, -10, -110, 62, 67, 9};
   }

   private static Pattern _jvm_bridge_11() {
      return _f_6ba526();
   }

   private static Function _jvm_bridge_12(Function var0) {
      return _lambda_bridge_4(var0);
   }

   private static String _jvm_bridge_13(String var0) {
      return ColorParser.parse(var0);
   }

   private static Function _jvm_bridge_14(Function var0) {
      return kolbasa9360428715::kolbasa6439807215;
   }
}
