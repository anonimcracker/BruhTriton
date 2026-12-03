package t.me.bruhstudio.bruhtriton.master;

import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.function.Consumer;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

final class ConfiguredCommands {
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
   private static final Pattern TOKEN = Pattern.compile(_str_c03cf8(3, -1681298347));
   private static String[] _c_b410 = new String[10];
   private static byte[][] _b_cb6d33 = new byte[10][];

   private ConfiguredCommands() {
   }

   static String render(String var0, Map<String, String> var1) {
      return _native_api_12(var0, var1);
   }

   static boolean execute(JavaPlugin var0, Player var1, String var2, Map<String, String> var3) {
      return _native_api_13(var0, var1, var2, var3);
   }

   static {
      _str_chunk_0();
      _sec_d672bb();
   }

   private static Consumer _lambda_bridge_5(Player var0) {
      return _jvm_bridge_15(var0);
   }

   private static void _sec_d672bb() {
   }

   private static Pattern _f_d115ef() {
      return TOKEN;
   }

   private static String _str_c03cf8(int var0, int var1) {
      String var2 = _c_b410[var0];
      switch (var2 != null ? 1234937988 : -771385013) {
         case -771385013:
            byte[] var3 = _b_cb6d33[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -23,
               34,
               -69,
               -52,
               -107,
               -127,
               112,
               -61,
               -101,
               34,
               9,
               -5,
               110,
               -4,
               -71,
               55,
               45,
               -58,
               -27,
               -118,
               71,
               -23,
               110,
               -62,
               52,
               35,
               -117,
               26,
               100,
               -59,
               -66,
               47
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1725390272 : 910173313) {
                  case 910173313:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_b410[var0] = var7;
                     return var7;
                  case 1725390272:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-72354571) {
                        case -72354571:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1234937988:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_cb6d33[0] = new byte[]{
         -114,
         98,
         27,
         23,
         4,
         28,
         -48,
         62,
         10,
         -79,
         -87,
         7,
         -1,
         107,
         25,
         -58,
         76,
         53,
         40,
         27,
         -77,
         -22,
         -50,
         49,
         -92,
         -117,
         43,
         -28,
         -11,
         88,
         30,
         -43,
         120,
         -68,
         27,
         56,
         4,
         31,
         -48,
         50,
         -32,
         33,
         95,
         -36,
         0
      };
      _b_cb6d33[1] = new byte[]{
         126,
         119,
         51,
         -114,
         -12,
         2,
         8,
         -51,
         -87,
         -60,
         -27,
         -12,
         111,
         26,
         90,
         56,
         34,
         33,
         60,
         -124,
         122,
         -1,
         -26,
         -81,
         84,
         -98,
         3,
         122,
         5,
         77,
         54,
         75,
         -120,
         -87,
         51,
         -85,
         -11,
         53,
         -7,
         -112,
         10,
         -60,
         -27,
         -12,
         106,
         26,
         88,
         57,
         29,
         33,
         63,
         -123,
         68,
         15,
         -114,
         -51,
         48,
         59,
         -13,
         21,
         74,
         34,
         102,
         32,
         -26,
         -60,
         81,
         -61,
         -111,
         102,
         -88,
         -51,
         -90,
         -59,
         -45,
         -12,
         106,
         -22,
         49,
         80,
         76,
         77,
         108,
         -41,
         38,
         106,
         -26,
         -82,
         84,
         -107,
         3,
         117,
         4,
         117,
         54,
         72,
         -119,
         -102,
         -61,
         53,
         66
      };
      _b_cb6d33[2] = new byte[]{55, -106};
      _b_cb6d33[3] = new byte[]{-32, 53, 41, 54, -19, -105, -8, 117, -108, 19, -101, 1, 22, -22, 49, -127, 34, -102, 1, 40, 77, -88, -6, 115, 28};
      _b_cb6d33[4] = new byte[]{36, -22, 111, -112, 27, 92, -81, -109, 25, -79, -48, -90, -7, 37};
      _b_cb6d33[5] = new byte[]{56, -76, -75, -13, 92, 19, 42, -4, 74, -95, 22, -54, -93, 98, -73, 24, -78, 87, -2, -75, -108, 107, 102, -15};
      _b_cb6d33[6] = new byte[]{-122, -62, -22, 77, -71, 115, 55, 64, -87};
      _b_cb6d33[7] = new byte[]{-42, 69, 52, -69, -27, -21, -4};
      _b_cb6d33[8] = new byte[]{73, 91, 13, 29, 33};
      _b_cb6d33[9] = new byte[]{124, 114, 83, 106, 0, -48};
   }

   private static String _native_api_12(String var0, Map<String, String> var1) {
      switch ((4222 * 4223 & 1) != 0 ? 238788972 : 242539231) {
         case 238788972:
            throw null;
         case 242539231:
            String var2 = var0.trim().replaceFirst(new String(new char[]{(char)('ꌀ' ^ 'ꍞ'), (char)('뺘' ^ '뺷'), (char)('캾' ^ '캕')}), "");
            Matcher var3 = _jvm_bridge_16().matcher(var2);
            StringBuilder var4 = new StringBuilder();

            while (true) {
               switch (var3.find() ? -255264713 : -1941451833) {
                  case -1941451833:
                     var3.appendTail(var4);
                     return var4.toString();
                  case -255264713:
                     String var5 = var3.group().substring(1178950538 ^ 1178950539, var3.group().length() - (-4076071 + 4076072));
                     switch (!var1.containsKey(var5) ? 122385414 : 1848266229) {
                        case 122385414:
                           String var7 = var3.group();
                           throw new IllegalArgumentException(
                              new String(
                                    new char[]{
                                       (char)(29428 ^ 30441),
                                       (char)(29821 ^ 28744),
                                       (char)('헓' ^ '헳'),
                                       (char)('麋' ^ '骼'),
                                       (char)(17648 ^ 16576),
                                       (char)('웚' ^ '싮'),
                                       (char)('镋' ^ '酻'),
                                       (char)(4464 ^ 5453),
                                       (char)('ꑬ' ^ 'ꑌ'),
                                       (char)('黄' ^ '髻'),
                                       (char)('쨑' ^ '측'),
                                       (char)(30235 ^ 29275),
                                       (char)(26681 ^ 27657),
                                       (char)(8283 ^ 9319),
                                       (char)('쁮' ^ '쑛'),
                                       (char)(8749 ^ 9839),
                                       (char)('썹' ^ '윹'),
                                       (char)('뱉' ^ '뱩')
                                    }
                                 )
                                 + var7
                           );
                        case 1848266229:
                           String var6 = (String)var1.get(var5);
                           switch (var6.indexOf(1369283366 ^ 1369283372) < 0 ? -617293628 : 150751652) {
                              case -617293628:
                                 switch (var6.indexOf(-237463862 + 237463875) < 0 ? -1732046228 : -83089651) {
                                    case -1732046228:
                                       switch (var6.indexOf(-1330849239 ^ -1330849239) >= 0 ? -389820519 : -2098800203) {
                                          case -2098800203:
                                             var3.appendReplacement(var4, Matcher.quoteReplacement(var6));
                                             switch (-1757293003) {
                                                case -1757293003:
                                                   continue;
                                                default:
                                                   throw null;
                                             }
                                          case -389820519:
                                             break;
                                          default:
                                             throw null;
                                       }
                                    case -83089651:
                                       break;
                                    default:
                                       throw null;
                                 }
                              case 150751652:
                                 throw new IllegalArgumentException(
                                    new String(
                                       new char[]{
                                          (char)(6251 ^ 7286),
                                          (char)('펽' ^ '히'),
                                          (char)('馠' ^ '鶔'),
                                          (char)('\udb62' ^ '\udf5c'),
                                          (char)(30424 ^ 29415),
                                          (char)(29003 ^ 29960),
                                          (char)('\ud803' ^ '\udc42'),
                                          (char)('赕' ^ '褗'),
                                          (char)('\udbf8' ^ '\udfc0'),
                                          (char)('蜿' ^ '范'),
                                          (char)('\udfed' ^ '\udba6'),
                                          (char)('躦' ^ '誟'),
                                          (char)('감' ^ '갰'),
                                          (char)(17811 ^ 16812),
                                          (char)('詿' ^ '蹊'),
                                          (char)('눡' ^ '뙡'),
                                          (char)(25929 ^ 24956),
                                          (char)(25602 ^ 24639),
                                          (char)('遜' ^ '鑢'),
                                          (char)(22536 ^ 23625),
                                          (char)('캲' ^ '캒'),
                                          (char)('엕' ^ '솔'),
                                          (char)(10036 ^ 9078),
                                          (char)('閟' ^ '釟'),
                                          (char)(8526 ^ 9584),
                                          (char)('놠' ^ '떚'),
                                          (char)('鯹' ^ '鿁')
                                       }
                                    )
                                 );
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
         default:
            throw null;
      }
   }

   private static boolean _native_api_13(JavaPlugin var0, Player var1, String var2, Map<String, String> var3) {
      if ((9482 * 9483 & 1) != 0) {
         throw null;
      } else if (var1.isOnline()
         && var1.hasPermission(
            new String(
               new char[]{
                  (char)('轁' ^ '輣'),
                  (char)('픞' ^ '핬'),
                  (char)(7068 ^ 7145),
                  (char)(4236 ^ 4324),
                  (char)(21357 ^ 21248),
                  (char)(24965 ^ 25060),
                  (char)('\ue15f' ^ '\ue12c'),
                  (char)(14188 ^ 14104),
                  (char)('閣' ^ '闆'),
                  (char)(13770 ^ 13752),
                  (char)(9620 ^ 9658),
                  (char)(20502 ^ 20599),
                  (char)(22222 ^ 22186),
                  (char)(30670 ^ 30627),
                  (char)(18935 ^ 18846),
                  (char)('쮆' ^ '쯨')
               }
            )
         )) {
         String var4 = var0.getConfig().getString(var2, "");
         if (var4.isBlank()) {
            var1.sendMessage(
               _jvm_bridge_17(
                  new String(
                        new char[]{
                           (char)(16511 ^ 16473),
                           (char)(28101 ^ 28070),
                           (char)('촺' ^ '줮'),
                           (char)(5003 ^ 6078),
                           (char)(20493 ^ 21556),
                           (char)('苷' ^ '蚶'),
                           (char)('香' ^ '鷛'),
                           (char)(15141 ^ 16151),
                           (char)(12482 ^ 13562),
                           (char)(23016 ^ 24029),
                           (char)('깰' ^ '깐'),
                           (char)(10288 ^ 11277),
                           (char)('酼' ^ '镉'),
                           (char)(9659 ^ 9627),
                           (char)('뇫' ^ '뗖'),
                           (char)(12907 ^ 13915),
                           (char)('콱' ^ '쬰'),
                           (char)(30582 ^ 29492),
                           (char)('꒮' ^ 'ꃮ'),
                           (char)('븲' ^ '먌'),
                           (char)('ꢃ' ^ '겶'),
                           (char)(29608 ^ 30613),
                           (char)(8735 ^ 9761),
                           (char)(11201 ^ 11259),
                           (char)(32292 ^ 32260),
                           (char)(21395 ^ 21429),
                           (char)('빼' ^ '븚')
                        }
                     )
                     + var2
               )
            );
            return (((137863592 ^ -137863592) + ((137863592 & -137863592) << 1)) != 0);
         } else {
            try {
               String var5 = _jvm_bridge_18(var4, var3);
               CommandSender var6 = Bukkit.createCommandSender(_jvm_bridge_19(var1));
               if (Bukkit.dispatchCommand(var6, var5)) {
                  return (((131971530 ^ -131971529) + ((131971530 & -131971529) << 1)) != 0);
               }

               var1.sendMessage(_jvm_bridge_20(_str_c03cf8(0, 1097868097) + var5));
            } catch (RuntimeException var9) {
               var1.sendMessage(_jvm_bridge_21(_str_c03cf8(1, -547866959) + var2));
               Logger var10000 = var0.getLogger();
               String var8 = var9.getMessage();
               var10000.warning(var2 + _str_c03cf8(2, 2097321188) + var8);
            }

            return ((-117316683 + 117316683) != 0);
         }
      } else {
         return (((193314965 ^ -193314965) + ((193314965 & -193314965) << 1)) != 0);
      }
   }

   private static void _native_api_14(Player var0, Component var1) {
      switch ((9780 * 9781 & 1) != 0 ? -88492958 : -1196130667) {
         case -1196130667:
            switch (var0.isOnline() ? -1201577801 : 1375816521) {
               case -1201577801:
                  var0.sendMessage(var1);
               case 1375816521:
                  Bukkit.getConsoleSender().sendMessage(var1);
                  return;
               default:
                  throw null;
            }
         case -88492958:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _jvm_bridge_15(Player var0) {
      return var1 -> _native_api_14(var0, var1);
   }

   private static Pattern _jvm_bridge_16() {
      return _f_d115ef();
   }

   private static String _jvm_bridge_17(String var0) {
      return MasterModule.color(var0);
   }

   private static String _jvm_bridge_18(String var0, Map var1) {
      return render(var0, var1);
   }

   private static Consumer _jvm_bridge_19(Player var0) {
      return _lambda_bridge_5(var0);
   }

   private static String _jvm_bridge_20(String var0) {
      return MasterModule.color(var0);
   }

   private static String _jvm_bridge_21(String var0) {
      return MasterModule.color(var0);
   }
}
