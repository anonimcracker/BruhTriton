package t.me.bruhstudio.bruhtriton;

import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PlaceholderManager {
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
   private volatile Map<String, String> placeholders = new ConcurrentHashMap<>();
   private final Pattern LANG_PATTERN = Pattern.compile(
      new String(
         new char[]{
            (char)('鉐' ^ '鈌'),
            (char)('멽' ^ '먦'),
            (char)(27353 ^ 27317),
            (char)('귆' ^ '궧'),
            (char)(25488 ^ 25598),
            (char)('鯎' ^ '鮩'),
            (char)('더' ^ '댈'),
            (char)('윕' ^ '읈'),
            (char)(29920 ^ 29896),
            (char)(31926 ^ 31896),
            (char)(15150 ^ 15108),
            (char)('늠' ^ '늟'),
            (char)('菗' ^ '菾'),
            (char)(12069 ^ 12153),
            (char)(16797 ^ 16838),
            (char)('ꢺ' ^ 'ꢕ'),
            (char)(15430 ^ 15402),
            (char)(12640 ^ 12545),
            (char)('쀙' ^ '쁷'),
            (char)('ꊗ' ^ 'ꋰ'),
            (char)('闖' ^ '閊'),
            (char)(26038 ^ 26091)
         }
      )
   );
   private static String[] _c_55d331;
   private static byte[][] _b_45cd31;

   public void addPlaceholder(String var1, String var2) {
      this._native_api_10(var1, var2);
   }

   public String getPlaceholder(String var1) {
      return this._native_api_11(var1);
   }

   public void clear() {
      this._native_api_12();
   }

   public void replaceWith(PlaceholderManager var1) {
      this._native_api_13(var1);
   }

   public void resolveTags() {
      this._native_api_14();
   }

   private static void _sec_5f510c() {
   }

   static {
      _native_clinit_15();
   }

   private static String _str_196540(int var0, int var1) {
      String var2 = _c_55d331[var0];
      switch (var2 != null ? 1745793927 : 247706670) {
         case 247706670:
            byte[] var3 = _b_45cd31[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -79,
               5,
               -12,
               -27,
               -61,
               112,
               -87,
               76,
               -57,
               73,
               43,
               127,
               36,
               69,
               -122,
               30,
               -126,
               17,
               -83,
               -94,
               -20,
               -102,
               77,
               -102,
               57,
               10,
               110,
               46,
               -24,
               -69,
               -49,
               40
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1119507920 : -797281224) {
                  case -797281224:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_55d331[var0] = var7;
                     return var7;
                  case 1119507920:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1479337140) {
                        case -1479337140:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1745793927:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_45cd31[0] = new byte[]{9, -11, 122, -31, 56, -107, 44, 68, 48, -30, -88, 122, -58, -92};
      _b_45cd31[1] = new byte[]{-74, -107, 95, 115, -36, -28, 86, -38, -64, -52, -111, -25, 63, -35, 45, -104, -53, -122, 19, 52, -23, 30, -32, 0};
      _b_45cd31[2] = new byte[]{53, 53, 0, -51, 4, 82, 75, 102, 30};
      _b_45cd31[3] = new byte[]{90, -122, -34, 59, 103, -2, -128};
      _b_45cd31[4] = new byte[]{93, -55, -94, -99, 59};
      _b_45cd31[5] = new byte[]{-116, 70, 126, -5, -2, 50};
   }

   private void _native_api_10(String var1, String var2) {
      switch ((8506 * 8507 & 1) != 0 ? -13076822 : -63589771) {
         case -63589771:
            this.placeholders.put(var1, var2);
            return;
         case -13076822:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_11(String var1) {
      switch ((2161 * 2162 & 1) != 0 ? 1062807630 : -699589928) {
         case -699589928:
            return this.placeholders.get(var1);
         case 1062807630:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_12() {
      switch ((3750 * 3751 & 1) != 0 ? 65393241 : 808452925) {
         case 65393241:
            throw null;
         case 808452925:
            this.placeholders.clear();
            return;
         default:
            throw null;
      }
   }

   private void _native_api_13(PlaceholderManager var1) {
      switch ((9779 * 9780 & 1) != 0 ? -977572697 : -1471922108) {
         case -1471922108:
            this.placeholders = new ConcurrentHashMap<>(var1.placeholders);
            return;
         case -977572697:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_14() {
      switch ((1490 * 1491 & 1) != 0 ? -186872986 : 1341712893) {
         case -186872986:
            throw null;
         case 1341712893:
            int var1 = -1176603727 ^ -1176603728;
            int var2 = (124731432 ^ -124731422) + ((124731432 & -124731422) << 1);

            label79:
            while (true) {
               switch (var1 != 0 ? -1094622861 : 1202238665) {
                  case -1094622861:
                     switch (var2 > 0 ? 643437649 : -577554916) {
                        case -577554916:
                           break;
                        case 643437649:
                           var1 = (78325436 ^ -78325436) + ((78325436 & -78325436) << 1);
                           Iterator var3 = this.placeholders.entrySet().iterator();

                           label71:
                           while (true) {
                              switch (var3.hasNext() ? -1291419686 : -913055436) {
                                 case -1291419686:
                                    Entry var4 = (Entry)var3.next();
                                    String var5 = (String)var4.getValue();
                                    Matcher var6 = this.LANG_PATTERN.matcher(var5);
                                    StringBuffer var7 = new StringBuffer();

                                    while (true) {
                                       switch (var6.find() ? 2056199942 : 1983418263) {
                                          case 1983418263:
                                             var6.appendTail(var7);
                                             this.placeholders.put((String)var4.getKey(), var7.toString());
                                             switch (491740445) {
                                                case 491740445:
                                                   continue label71;
                                                default:
                                                   throw null;
                                             }
                                          case 2056199942:
                                             String var8 = var6.group((130371900 ^ -130371899) + ((130371900 & -130371899) << 1));
                                             String var9 = this.placeholders.getOrDefault(var8, var6.group(1363600442 ^ 1363600442));
                                             var6.appendReplacement(var7, Matcher.quoteReplacement(var9));
                                             switch (!var9.equals(var6.group(-481489857 ^ -481489857)) ? -622721520 : -885606250) {
                                                case -622721520:
                                                   var1 = -253233777 + 253233778;
                                                case -885606250:
                                                   switch (856251486) {
                                                      case 856251486:
                                                         continue;
                                                      default:
                                                         throw null;
                                                   }
                                                default:
                                                   throw null;
                                             }
                                          default:
                                             throw null;
                                       }
                                    }
                                 case -913055436:
                                    var2--;
                                    switch (802057972) {
                                       case 802057972:
                                          continue label79;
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
                  case 1202238665:
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _native_clinit_15() {
      _c_55d331 = new String[6];
      _b_45cd31 = new byte[6][];
      _str_chunk_0();
      _sec_5f510c();
   }
}
