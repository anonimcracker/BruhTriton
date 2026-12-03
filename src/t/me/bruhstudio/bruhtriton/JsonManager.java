package t.me.bruhstudio.bruhtriton;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.logging.Logger;
import org.bukkit.plugin.java.JavaPlugin;

public final class JsonManager {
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
   private final JavaPlugin plugin;
   private final PlaceholderManager manager;
   private final Path file;
   private final Gson gson = new GsonBuilder().setLenient().setPrettyPrinting().disableHtmlEscaping().create();
   private static String[] _c_44bd1;
   private static byte[][] _b_b257e;

   public JsonManager(JavaPlugin var1, String var2, PlaceholderManager var3) {
      this.plugin = var1;
      this.manager = var3;
      this.file = var1.getDataFolder().toPath().resolve(var2);
      if (!Files.exists(this.file)) {
         var1.saveResource(var2, false);
      }
   }

   private JsonObject readRoot() throws IOException {
      return this._native_api_15();
   }

   public void loadConfig() {
      this._native_api_16();
   }

   public boolean updateValues(Map<String, String> var1) {
      return this._native_api_17(var1);
   }

   private void mergeBindings(JsonObject var1) throws IOException {
      this._native_api_18(var1);
   }

   private void refreshBindings(JsonObject var1) {
      this._native_api_19(var1);
   }

   private void writeRoot(JsonObject var1, String var2) throws IOException {
      this._native_api_20(var1, var2);
   }

   private static BiConsumer _lambda_bridge_7(PlaceholderManager var0) {
      return _jvm_bridge_21(var0);
   }

   private static void _sec_37d14b() {
   }

   static {
      _native_clinit_22();
   }

   private static String _str_8b5a56(int var0, int var1) {
      String var2 = _c_44bd1[var0];
      switch (var2 != null ? -1838524576 : 346694669) {
         case -1838524576:
            return var2;
         case 346694669:
            byte[] var3 = _b_b257e[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               28,
               -37,
               78,
               81,
               99,
               97,
               45,
               -17,
               109,
               89,
               126,
               83,
               -12,
               -112,
               -47,
               103,
               78,
               71,
               -127,
               -124,
               70,
               109,
               -88,
               81,
               -51,
               -82,
               36,
               18,
               65,
               -88,
               103,
               20
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1718351404 : 1802538348) {
                  case 1718351404:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1296785626) {
                        case -1296785626:
                           continue;
                        default:
                           throw null;
                     }
                  case 1802538348:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_44bd1[var0] = var7;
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
      _b_b257e[0] = new byte[]{-123, -112, 21, 106, -69, 58, 118, -97, -72, 2, 33, 96, 39, -108, -115, 83, -105, 10, -42, -73, -106, 55, -72, 110, 27, -20};
      _b_b257e[1] = new byte[]{-98, -7, 33, -1, -5};
      _b_b257e[2] = new byte[]{-6, -58, 99};
      _b_b257e[3] = new byte[]{21, 91, -69, -79, 115, -31, -47, 13, 123};
      _b_b257e[4] = new byte[]{-83, -112, -16, 38, -11};
      _b_b257e[5] = new byte[]{
         -28,
         -14,
         -73,
         -109,
         -101,
         110,
         -43,
         20,
         -107,
         84,
         -122,
         -87,
         -4,
         -9,
         70,
         -4,
         -26,
         32,
         17,
         -18,
         -65,
         93,
         81,
         -103,
         53,
         -84,
         -36,
         -27,
         -71,
         -89,
         -97,
         -26,
         20
      };
      _b_b257e[6] = new byte[]{-105, 46};
      _b_b257e[7] = new byte[]{110, 91, -125, 42, 18, -87, -28, -115, 13, -33, -94, 53, -102, 25, 12, 12, 61, -47, 22, -3, 34, -22, 98, 54, -72, 46};
      _b_b257e[8] = new byte[]{91, -29, -89, -106, 102, 71, -49, 33, 53, 97, -115, -102};
      _b_b257e[9] = new byte[]{
         -112, -8, -12, -10, -20, 10, -109, 81, -13, 124, -43, -23, 100, -70, 123, -48, -61, 114, 97, 34, -36, 71, 3, -28, 64, -119, -121
      };
      _b_b257e[10] = new byte[]{-28, 32, 56, 73, -39, -121, 80, -16, -100, -84, 20, 65, 13};
      _b_b257e[11] = new byte[]{38, 122, 116, -90, 24, -48, 23, 83, 10, -1, 85, -73, -112, 125, -20, -105, 49};
      _b_b257e[12] = new byte[]{
         -5,
         84,
         59,
         -45,
         116,
         -94,
         11,
         8,
         -18,
         -101,
         107,
         -76,
         120,
         82,
         -54,
         -127,
         -8,
         -124,
         -88,
         -109,
         -95,
         -63,
         -35,
         -41,
         42,
         1,
         81,
         -101,
         -90,
         8,
         18,
         -101,
         -6,
         75,
         58,
         -22,
         116,
         3,
         -28,
         -71,
         57,
         46,
         -77,
         11,
         -81,
         -26,
         17,
         34,
         10,
         123,
         78,
         -64,
         30,
         17,
         55,
         70
      };
      _b_b257e[13] = new byte[]{-51, 97, -59, 97, -15, -50, -83, -45, -13, -72, -8, 98, 127, 59};
      _b_b257e[14] = new byte[]{92, 69, 15, -62, 59, -5, 56, 124, 45, -46, 46, -50, -88, 6, -112, -28, 64, -34, -43, 23, 4, -25, -17, -50};
   }

   private static void _str_chunk_1() {
      _b_b257e[15] = new byte[]{34, -116, 66, 60, 30, 36, 55, -128, 14};
      _b_b257e[16] = new byte[]{-99, -53, 97, -118, -83, 124, 1};
      _b_b257e[17] = new byte[]{65, 63, -65, -20, 42};
      _b_b257e[18] = new byte[]{79, -117, -26, 123, 48, 48};
   }

   private JsonObject _native_api_15() {
      if ((6820 * 6821 & 1) != 0) {
         throw null;
      } else {
         JsonObject var3;
         try (BufferedReader var1 = Files.newBufferedReader(this.file, StandardCharsets.UTF_8)) {
            JsonObject var2 = (JsonObject)_jvm_bridge_23(this.gson, var1, JsonObject.class);
            if (var2 == null
               || !_jvm_bridge_24(
                  var2, new String(new char[]{(char)('耘' ^ '聱'), (char)('ꃿ' ^ 'ꂋ'), (char)(25006 ^ 25035), (char)('얧' ^ '엊'), (char)('둫' ^ '되')})
               )
               || !_jvm_bridge_26(
                  _jvm_bridge_25(
                     var2,
                     new String(new char[]{(char)(18957 ^ 19044), (char)('쉻' ^ '숏'), (char)('\ueeec' ^ '\uee89'), (char)(11585 ^ 11564), (char)(21146 ^ 21225)})
                  )
               )) {
               throw new IOException(
                  new String(
                     new char[]{
                        (char)(5850 ^ 4804),
                        (char)('髳' ^ '黅'),
                        (char)(20742 ^ 21822),
                        (char)(31493 ^ 32561),
                        (char)(21802 ^ 20762),
                        (char)('觀' ^ '践'),
                        (char)(18259 ^ 17169),
                        (char)(7847 ^ 6886),
                        (char)('꺀' ^ '\uaacf'),
                        (char)('\ue6f9' ^ '\ue6d9'),
                        (char)('녯' ^ '넥'),
                        (char)('\uda96' ^ '\udac5'),
                        (char)('ꮊ' ^ 'ꯅ'),
                        (char)(21176 ^ 21238),
                        (char)(27771 ^ 27734),
                        (char)(18159 ^ 17105),
                        (char)(13001 ^ 14072),
                        (char)(26796 ^ 27878),
                        (char)(5913 ^ 4908),
                        (char)(25360 ^ 26410),
                        (char)('遥' ^ '鐧'),
                        (char)(15771 ^ 15803),
                        (char)(11063 ^ 12150),
                        (char)(24680 ^ 24648),
                        (char)(14224 ^ 13228),
                        (char)('苳' ^ '蛃'),
                        (char)(9573 ^ 8484),
                        (char)(15050 ^ 16011),
                        (char)('셵' ^ '앍'),
                        (char)(26229 ^ 25159),
                        (char)('맰' ^ '뷎'),
                        (char)(21961 ^ 20981),
                        (char)('鄃' ^ '鄣'),
                        (char)(23596 ^ 23621),
                        (char)('쩧' ^ '쨓'),
                        (char)('\ued1c' ^ '\ued79'),
                        (char)(26130 ^ 26239),
                        (char)(22497 ^ 22418)
                     }
                  )
               );
            }

            var3 = var2;
         }

         return var3;
      }
   }

   private void _native_api_16() {
      if ((3676 * 3677 & 1) != 0) {
         throw null;
      } else {
         try {
            JsonObject var1 = _jvm_bridge_27(this);
            JsonObject var2 = _jvm_bridge_28(var1);
            _jvm_bridge_29(this, var1);
            _jvm_bridge_30(this, var1);
            if (!_jvm_bridge_31(var2, var1)) {
               _jvm_bridge_32(this, var1, _str_8b5a56(0, 1564354999));
            }

            LinkedHashMap var3 = new LinkedHashMap();
            Iterator var4 = _jvm_bridge_34(_jvm_bridge_33(var1, _str_8b5a56(1, -1022732565)));

            while (var4.hasNext()) {
               JsonElement var5 = (JsonElement)var4.next();
               JsonObject var6 = _jvm_bridge_35(var5);
               if (_jvm_bridge_36(var6, _str_8b5a56(2, 1632925837)) && _jvm_bridge_37(var6, _str_8b5a56(3, -2019827355))) {
                  JsonObject var7 = _jvm_bridge_38(var6, _str_8b5a56(3, -2019827355));
                  if (_jvm_bridge_39(var7, _str_8b5a56(4, 635518659))) {
                     var3.put(_jvm_bridge_41(_jvm_bridge_40(var6, _str_8b5a56(2, 1632925837))), _jvm_bridge_43(_jvm_bridge_42(var7, _str_8b5a56(4, 635518659))));
                  }
               }
            }

            PlaceholderManager var11 = new PlaceholderManager();
            Objects.requireNonNull(var11);
            var3.forEach(_jvm_bridge_44(var11));
            _jvm_bridge_45(var11);
            _jvm_bridge_46(this.manager, var11);
         } catch (RuntimeException | IOException var10) {
            Logger var10000 = this.plugin.getLogger();
            String var10001 = String.valueOf(this.file.getFileName());
            String var9 = var10.getMessage();
            String var8 = var10001;
            var10000.severe(_str_8b5a56(5, 1244182312) + var8 + _str_8b5a56(6, -395192911) + var9);
         }
      }
   }

   private boolean _native_api_17(Map<String, String> var1) {
      if ((4125 * 4126 & 1) != 0) {
         throw null;
      } else if (var1.isEmpty()) {
         return ((-1270852944 ^ -1270852943) != 0);
      } else {
         try {
            JsonObject var2 = _jvm_bridge_47(this);
            JsonObject var3 = _jvm_bridge_48(var2);
            _jvm_bridge_49(this, var2);
            _jvm_bridge_50(
               var2,
               var1,
               this.plugin
                  .getConfig()
                  .getString(
                     new String(
                        new char[]{
                           (char)(12959 ^ 13036),
                           (char)('\uee75' ^ '\uee10'),
                           (char)('鰷' ^ '鱃'),
                           (char)('鮹' ^ '鯌'),
                           (char)(23146 ^ 23066),
                           (char)(5539 ^ 5518),
                           (char)(18455 ^ 18535),
                           (char)('\ue551' ^ '\ue53d'),
                           (char)(10400 ^ 10433),
                           (char)('폰' ^ '펓'),
                           (char)(25199 ^ 25098),
                           (char)('봷' ^ '뵟'),
                           (char)('\uef55' ^ '\uef3a'),
                           (char)(9156 ^ 9128),
                           (char)(8536 ^ 8508),
                           (char)(16198 ^ 16163),
                           (char)(7981 ^ 8031),
                           (char)('\udd88' ^ '\uddfb'),
                           (char)('ꗑ' ^ 'ꗿ'),
                           (char)(12507 ^ 12469),
                           (char)('蓛' ^ '蒺'),
                           (char)('Ꙕ' ^ '\ua639'),
                           (char)(7948 ^ 8041)
                        }
                     ),
                     new String(
                        new char[]{
                           (char)('ꅾ' ^ 'ꄜ'),
                           (char)(20374 ^ 20452),
                           (char)(11010 ^ 11107),
                           (char)('돯' ^ '뎁'),
                           (char)(9151 ^ 9179),
                           (char)(10057 ^ 10087),
                           (char)(17602 ^ 17580),
                           (char)('냇' ^ '낦'),
                           (char)(24989 ^ 25072),
                           (char)(27053 ^ 27080)
                        }
                     )
                  ),
               this.plugin.getConfig().getString(_str_8b5a56(7, 247063809), _str_8b5a56(8, -1400418005)),
               this.plugin.getConfig().getString(_str_8b5a56(9, -758233345), _str_8b5a56(10, 1930990228))
            );
            _jvm_bridge_51(this, var2);
            if (_jvm_bridge_52(var3, var2)) {
               _jvm_bridge_53(this);
               return ((-108668126 ^ -108668125) != 0);
            } else {
               _jvm_bridge_54(this, var2, _str_8b5a56(11, -1855995116));
               _jvm_bridge_55(this);
               return (((81571389 ^ -81571388) + ((81571389 & -81571388) << 1)) != 0);
            }
         } catch (RuntimeException | IOException var5) {
            Logger var10000 = this.plugin.getLogger();
            String var4 = var5.getMessage();
            var10000.severe(_str_8b5a56(12, 933564983) + var4);
            return ((708461993 ^ 708461993) != 0);
         }
      }
   }

   private void _native_api_18(JsonObject var1) {
      if ((1195 * 1196 & 1) != 0) {
         throw null;
      } else {
         try (InputStream var2 = this.plugin
               .getResource(
                  new String(
                     new char[]{
                        (char)(6809 ^ 6889),
                        (char)(29097 ^ 29125),
                        (char)('뵋' ^ '봪'),
                        (char)('웍' ^ '욮'),
                        (char)('빜' ^ '븹'),
                        (char)(31862 ^ 31774),
                        (char)(16329 ^ 16294),
                        (char)('\ue345' ^ '\ue329'),
                        (char)('꺂' ^ '껦'),
                        (char)('\udc6e' ^ '\udc0b'),
                        (char)('螽' ^ '蟏'),
                        (char)(9331 ^ 9216),
                        (char)(17341 ^ 17299),
                        (char)('騿' ^ '驕'),
                        (char)(22116 ^ 22039),
                        (char)(9503 ^ 9584),
                        (char)(10138 ^ 10228)
                     }
                  )
               )) {
            if (var2 == null) {
               throw new IOException(
                  new String(
                     new char[]{
                        (char)(22194 ^ 21167),
                        (char)('\ue43c' ^ '\ue009'),
                        (char)(19471 ^ 19503),
                        (char)(24656 ^ 25709),
                        (char)(20469 ^ 19397),
                        (char)('좷' ^ '첎'),
                        (char)('螥' ^ '莑'),
                        (char)('褺' ^ '贏'),
                        (char)(5950 ^ 4867),
                        (char)('섗' ^ '섷'),
                        (char)('ꀖ' ^ 'ꐤ'),
                        (char)('퀴' ^ '푵'),
                        (char)('\ue888' ^ '\uecca'),
                        (char)('鞶' ^ '鏶'),
                        (char)(28829 ^ 29859),
                        (char)('莨' ^ '螝'),
                        (char)('앬' ^ '셑'),
                        (char)(20475 ^ 19398),
                        (char)(10716 ^ 11671),
                        (char)(24779 ^ 25842),
                        (char)('莘' ^ '莸'),
                        (char)(30461 ^ 29372),
                        (char)(21515 ^ 20528),
                        (char)(25747 ^ 24749),
                        (char)('\ueaab' ^ '\uee99'),
                        (char)('艮' ^ '虞'),
                        (char)('\uef1b' ^ '\ueb5b'),
                        (char)('蜤' ^ '荨'),
                        (char)(11172 ^ 11140),
                        (char)(14520 ^ 14536),
                        (char)('苢' ^ '芎'),
                        (char)(10499 ^ 10594),
                        (char)(6583 ^ 6612),
                        (char)(24192 ^ 24293),
                        (char)(22356 ^ 22332),
                        (char)(18697 ^ 18790),
                        (char)(5144 ^ 5236),
                        (char)(10935 ^ 10963),
                        (char)('읱' ^ '윔'),
                        (char)('쌡' ^ '썓'),
                        (char)(11883 ^ 11800),
                        (char)(15139 ^ 15117),
                        (char)('샅' ^ '삯'),
                        (char)(18398 ^ 18349),
                        (char)('胼' ^ '肓'),
                        (char)('黓' ^ '麽')
                     }
                  )
               );
            }

            try (InputStreamReader var3 = new InputStreamReader(var2, StandardCharsets.UTF_8)) {
               _jvm_bridge_57(var1, (JsonObject)_jvm_bridge_56(this.gson, var3, JsonObject.class));
            }
         }
      }
   }

   private void _native_api_19(JsonObject var1) {
      switch ((445 * 446 & 1) != 0 ? -1442278443 : -398471946) {
         case -1442278443:
            throw null;
         case -398471946:
            _jvm_bridge_58(
               var1,
               this.plugin
                  .getConfig()
                  .getString(
                     new String(
                        new char[]{
                           (char)('餧' ^ '饔'),
                           (char)(19821 ^ 19720),
                           (char)(25056 ^ 24980),
                           (char)(17439 ^ 17514),
                           (char)(30093 ^ 30205),
                           (char)('衦' ^ '衋'),
                           (char)(12955 ^ 13035),
                           (char)('\ue3f0' ^ '\ue39c'),
                           (char)(5991 ^ 5894),
                           (char)(13103 ^ 13132),
                           (char)(30369 ^ 30404),
                           (char)('꣏' ^ 'ꢧ'),
                           (char)(16595 ^ 16572),
                           (char)('釈' ^ '醤'),
                           (char)(29619 ^ 29655),
                           (char)(5470 ^ 5435),
                           (char)(11760 ^ 11650),
                           (char)('횴' ^ '훇'),
                           (char)(10092 ^ 10050),
                           (char)('賿' ^ '貑'),
                           (char)('舢' ^ '艃'),
                           (char)('\ue431' ^ '\ue45c'),
                           (char)('몋' ^ '뫮')
                        }
                     ),
                     new String(
                        new char[]{
                           (char)(22813 ^ 22911),
                           (char)(18311 ^ 18421),
                           (char)(17150 ^ 17055),
                           (char)('꼫' ^ '꽅'),
                           (char)(20799 ^ 20827),
                           (char)('驓' ^ '驽'),
                           (char)('톪' ^ '퇄'),
                           (char)(22568 ^ 22601),
                           (char)('\udca8' ^ '\udcc5'),
                           (char)('늘' ^ '닽')
                        }
                     )
                  ),
               this.plugin
                  .getConfig()
                  .getString(
                     new String(
                        new char[]{
                           (char)('늟' ^ '달'),
                           (char)(28969 ^ 29004),
                           (char)(12019 ^ 11911),
                           (char)(27020 ^ 27129),
                           (char)('둘' ^ '됨'),
                           (char)('\ue8b7' ^ '\ue89a'),
                           (char)('끳' ^ '뀃'),
                           (char)(8114 ^ 8158),
                           (char)(8944 ^ 8849),
                           (char)(24694 ^ 24597),
                           (char)('鞡' ^ '韄'),
                           (char)(17599 ^ 17623),
                           (char)(26548 ^ 26587),
                           (char)(26627 ^ 26735),
                           (char)('\ue40a' ^ '\ue46e'),
                           (char)('\ue373' ^ '\ue316'),
                           (char)(25004 ^ 25054),
                           (char)('슢' ^ '싑'),
                           (char)(12068 ^ 12042),
                           (char)('썸' ^ '쌏'),
                           (char)(22910 ^ 22811),
                           (char)('뉗' ^ '눵'),
                           (char)('ꑀ' ^ 'ꐳ'),
                           (char)('\uda3b' ^ '\uda52'),
                           (char)('둒' ^ '됦'),
                           (char)('괳' ^ '굖')
                        }
                     ),
                     _str_8b5a56(8, -1400418005)
                  ),
               this.plugin.getConfig().getString(_str_8b5a56(9, -758233345), _str_8b5a56(10, 1930990228))
            );
            return;
         default:
            throw null;
      }
   }

   private void _native_api_20(JsonObject var1, String var2) {
      if ((1679 * 1680 & 1) != 0) {
         throw null;
      } else {
         Path var10000 = this.file;
         String var7 = String.valueOf(this.file.getFileName());
         Path var3 = var10000.resolveSibling(
            var7 + new String(new char[]{(char)(21913 ^ 21943), (char)(26510 ^ 26618), (char)('곏' ^ '겢'), (char)(20368 ^ 20448)})
         );

         try {
            var10000 = this.file;
            var7 = String.valueOf(this.file.getFileName());
            Path var4 = var10000.resolveSibling(var7 + var2);
            if (!Files.exists(var4)) {
               Files.copy(this.file, var4);
            }

            Files.writeString(var3, _jvm_bridge_59(this.gson, var1), StandardCharsets.UTF_8);

            try {
               Path var15 = this.file;
               CopyOption[] var16 = new CopyOption[-260034870 + 260034872];
               var16[(150273232 ^ -150273232) + ((150273232 & -150273232) << 1)] = StandardCopyOption.ATOMIC_MOVE;
               var16[-66515441 + 66515442] = StandardCopyOption.REPLACE_EXISTING;
               Files.move(var3, var15, var16);
            } catch (AtomicMoveNotSupportedException var11) {
               Path var10001 = this.file;
               CopyOption[] var10002 = new CopyOption[(114545580 ^ -114545579) + ((114545580 & -114545579) << 1)];
               var10002[-250658221 + 250658221] = StandardCopyOption.REPLACE_EXISTING;
               Files.move(var3, var10001, var10002);
            }
         } finally {
            Files.deleteIfExists(var3);
         }
      }
   }

   private static BiConsumer _jvm_bridge_21(PlaceholderManager var0) {
      return var0::addPlaceholder;
   }

   private static void _native_clinit_22() {
      _c_44bd1 = new String[19];
      _b_b257e = new byte[19][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_37d14b();
   }

   private static Object _jvm_bridge_23(Gson var0, Reader var1, Class var2) {
      return var0.fromJson(var1, var2);
   }

   private static boolean _jvm_bridge_24(JsonObject var0, String var1) {
      return var0.has(var1);
   }

   private static JsonElement _jvm_bridge_25(JsonObject var0, String var1) {
      return var0.get(var1);
   }

   private static boolean _jvm_bridge_26(JsonElement var0) {
      return var0.isJsonArray();
   }

   private static JsonObject _jvm_bridge_27(JsonManager var0) {
      return var0.readRoot();
   }

   private static JsonObject _jvm_bridge_28(JsonObject var0) {
      return var0.deepCopy();
   }

   private static void _jvm_bridge_29(JsonManager var0, JsonObject var1) {
      var0.mergeBindings(var1);
   }

   private static void _jvm_bridge_30(JsonManager var0, JsonObject var1) {
      var0.refreshBindings(var1);
   }

   private static boolean _jvm_bridge_31(JsonObject var0, Object var1) {
      return var0.equals(var1);
   }

   private static void _jvm_bridge_32(JsonManager var0, JsonObject var1, String var2) {
      var0.writeRoot(var1, var2);
   }

   private static JsonArray _jvm_bridge_33(JsonObject var0, String var1) {
      return var0.getAsJsonArray(var1);
   }

   private static Iterator _jvm_bridge_34(JsonArray var0) {
      return var0.iterator();
   }

   private static JsonObject _jvm_bridge_35(JsonElement var0) {
      return var0.getAsJsonObject();
   }

   private static boolean _jvm_bridge_36(JsonObject var0, String var1) {
      return var0.has(var1);
   }

   private static boolean _jvm_bridge_37(JsonObject var0, String var1) {
      return var0.has(var1);
   }

   private static JsonObject _jvm_bridge_38(JsonObject var0, String var1) {
      return var0.getAsJsonObject(var1);
   }

   private static boolean _jvm_bridge_39(JsonObject var0, String var1) {
      return var0.has(var1);
   }

   private static JsonElement _jvm_bridge_40(JsonObject var0, String var1) {
      return var0.get(var1);
   }

   private static String _jvm_bridge_41(JsonElement var0) {
      return var0.getAsString();
   }

   private static JsonElement _jvm_bridge_42(JsonObject var0, String var1) {
      return var0.get(var1);
   }

   private static String _jvm_bridge_43(JsonElement var0) {
      return var0.getAsString();
   }

   private static BiConsumer _jvm_bridge_44(PlaceholderManager var0) {
      return _lambda_bridge_7(var0);
   }

   private static void _jvm_bridge_45(PlaceholderManager var0) {
      var0.resolveTags();
   }

   private static void _jvm_bridge_46(PlaceholderManager var0, PlaceholderManager var1) {
      var0.replaceWith(var1);
   }

   private static JsonObject _jvm_bridge_47(JsonManager var0) {
      return var0.readRoot();
   }

   private static JsonObject _jvm_bridge_48(JsonObject var0) {
      return var0.deepCopy();
   }

   private static void _jvm_bridge_49(JsonManager var0, JsonObject var1) {
      var0.mergeBindings(var1);
   }

   private static void _jvm_bridge_50(JsonObject var0, Map var1, String var2, String var3, String var4) {
      SetupPlaceholders.apply(var0, var1, var2, var3, var4);
   }

   private static void _jvm_bridge_51(JsonManager var0, JsonObject var1) {
      var0.refreshBindings(var1);
   }

   private static boolean _jvm_bridge_52(JsonObject var0, Object var1) {
      return var0.equals(var1);
   }

   private static void _jvm_bridge_53(JsonManager var0) {
      var0.loadConfig();
   }

   private static void _jvm_bridge_54(JsonManager var0, JsonObject var1, String var2) {
      var0.writeRoot(var1, var2);
   }

   private static void _jvm_bridge_55(JsonManager var0) {
      var0.loadConfig();
   }

   private static Object _jvm_bridge_56(Gson var0, Reader var1, Class var2) {
      return var0.fromJson(var1, var2);
   }

   private static void _jvm_bridge_57(JsonObject var0, JsonObject var1) {
      BrandBindings.mergeDefaults(var0, var1);
   }

   private static void _jvm_bridge_58(JsonObject var0, String var1, String var2, String var3) {
      BrandBindings.refresh(var0, var1, var2, var3);
   }

   private static String _jvm_bridge_59(Gson var0, JsonElement var1) {
      return var0.toJson(var1);
   }
}
