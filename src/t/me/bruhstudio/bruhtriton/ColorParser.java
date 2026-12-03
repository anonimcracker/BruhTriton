package t.me.bruhstudio.bruhtriton;

import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.md_5.bungee.api.ChatColor;

public class ColorParser {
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
   private static final Pattern HEX_PATTERN = Pattern.compile(_str_43e71f(0, 1732239941));
   private static final java.util.concurrent.ConcurrentHashMap<String, String> CACHE = new java.util.concurrent.ConcurrentHashMap<>();
   private static String[] _c_468480 = new String[7];
   private static byte[][] _b_7a4d64 = new byte[7][];

   public static String parse(String var0) {
      if (var0 == null || var0.isEmpty()) return "";
      if (var0.indexOf('#') < 0 && var0.indexOf('&') < 0) return var0;
      String cached = CACHE.get(var0);
      if (cached != null) return cached;
      String res = _native_api_9(var0);
      if (var0.length() <= 512) {
         if (CACHE.size() >= 2048) CACHE.clear();
         CACHE.putIfAbsent(var0, res);
      }
      return res;
   }

   static {
      _str_chunk_0();
      _sec_d6c75d();
   }

   private static void _sec_d6c75d() {
   }

   private static Pattern _f_fd8481() {
      return HEX_PATTERN;
   }

   private static String _str_43e71f(int var0, int var1) {
      String var2 = _c_468480[var0];
      switch (var2 != null ? -1183797197 : 934625042) {
         case -1183797197:
            return var2;
         case 934625042:
            byte[] var3 = _b_7a4d64[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               30,
               -124,
               95,
               -6,
               -107,
               -17,
               42,
               52,
               -15,
               115,
               3,
               -103,
               -116,
               -30,
               -100,
               -41,
               -56,
               29,
               19,
               25,
               82,
               28,
               -50,
               60,
               -49,
               -34,
               -33,
               59,
               -17,
               79,
               -10,
               15
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -563977979 : -1628653863) {
                  case -1628653863:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_468480[var0] = var7;
                     return var7;
                  case -563977979:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-222254290) {
                        case -222254290:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_7a4d64[0] = new byte[]{125, 69, 72, -58, -111, 32, 83, 50, -103, -9, 12, -45, -16, 93, -40, -122, -16, -42};
      _b_7a4d64[1] = new byte[]{-34, -50, 49, 102, 22, -80, 79, -92, 126, 98, 96, 4, 22, -71};
      _b_7a4d64[2] = new byte[]{51, 124, 122, -56, -96, 19, 91, 6, -36, -98, 55, -91, -67, 18, -71, -11, -85, -30, 35, 43, 125, -16, -19, 2};
      _b_7a4d64[3] = new byte[]{-115, -70, -73, 50, 69, -61, -44, -2, 63};
      _b_7a4d64[4] = new byte[]{119, -46, -40, -128, -77, -76, -82};
      _b_7a4d64[5] = new byte[]{15, 10, 22, -21, -112};
      _b_7a4d64[6] = new byte[]{-5, 106, 88, 64, 112, 0};
   }

   private static String _native_api_9(String var0) {
      switch ((8033 * 8034 & 1) != 0 ? -647649174 : 2013611509) {
         case -647649174:
            throw null;
         case 2013611509:
            switch (var0 != null ? -2067979774 : 470387541) {
               case -2067979774:
                  switch (var0.isEmpty() ? -1840881512 : 2041099684) {
                     case -1840881512:
                        break;
                     case 2041099684:
                        Matcher var1 = _jvm_bridge_10().matcher(var0);
                        StringBuffer var2 = new StringBuffer(var0.length() + -141731136 + 141731168);

                        while (true) {
                           switch (var1.find() ? 1088621284 : 1197589425) {
                              case 1088621284:
                                 String var3 = var1.group(-1452397140 ^ -1452397139);
                                 var1.appendReplacement(var2, _jvm_bridge_12(_jvm_bridge_11(new String(new char[]{(char)(26705 ^ 26738)}) + var3)));
                                 switch (-865102483) {
                                    case -865102483:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              case 1197589425:
                                 return _jvm_bridge_13((char)(-193752604 + 193752642), var1.appendTail(var2).toString());
                              default:
                                 throw null;
                           }
                        }
                     default:
                        throw null;
                  }
               case 470387541:
                  return "";
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static Pattern _jvm_bridge_10() {
      return _f_fd8481();
   }

   private static ChatColor _jvm_bridge_11(String var0) {
      return ChatColor.of(var0);
   }

   private static String _jvm_bridge_12(ChatColor var0) {
      return var0.toString();
   }

   private static String _jvm_bridge_13(char var0, String var1) {
      return ChatColor.translateAlternateColorCodes(var0, var1);
   }
}
