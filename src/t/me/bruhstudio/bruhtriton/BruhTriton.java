package t.me.bruhstudio.bruhtriton;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.logging.Logger;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.OfflinePlayer;
import org.bukkit.Server;
import org.bukkit.command.PluginCommand;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;
import t.me.bruhstudio.bruhtriton.master.MasterModule;

public class BruhTriton extends JavaPlugin {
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
   private final ThreadLocal<Integer> placeholderDepth = ThreadLocal.withInitial(_lambda_bridge_10());
   private JsonManager jsonManager;
   private PlaceholderManager placeholderManager;
   private BruhTritonExpansion expansion;
   private MasterModule master;
   private static String[] _c_29e361;
   private static byte[][] _b_dd4cb5;

   public void onEnable() {
      t.me.bruhstudio.bruhtriton.config.ResourceBootstrap.init(this);
      this._native_api_18();
   }

   public void onDisable() {
      this._native_api_19();
   }

   public void reloadPlugin() {
      this._native_api_20();
   }

   public boolean updateSetupPlaceholders(Map<String, String> var1) {
      return this._native_api_21(var1);
   }

   public String setupPlaceholderValue(String var1) {
      return this._native_api_22(var1);
   }

   public String renderBranding(String var1) {
      return this._native_api_23(var1);
   }

   public String resolvePlaceholder(OfflinePlayer var1, String var2) {
      return this._native_api_24(var1, var2);
   }

   private static Supplier _lambda_bridge_10() {
      return _jvm_bridge_27();
   }

   private static Function _lambda_bridge_11(BruhTriton var0) {
      return _jvm_bridge_28(var0);
   }

   private static void _sec_9f7179() {
   }

   static {
      _native_clinit_29();
   }

   private static String _str_134793(int var0, int var1) {
      String var2 = _c_29e361[var0];
      switch (var2 != null ? 738587806 : 2095815933) {
         case 738587806:
            return var2;
         case 2095815933:
            byte[] var3 = _b_dd4cb5[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -61,
               15,
               -116,
               -79,
               -116,
               43,
               75,
               -115,
               -101,
               47,
               25,
               -113,
               -92,
               127,
               120,
               -95,
               27,
               65,
               81,
               72,
               -36,
               -32,
               -77,
               -99,
               -5,
               22,
               77,
               -81,
               -13,
               -100,
               77,
               60
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1620901242 : -1097758879) {
                  case -1620901242:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (252557347) {
                        case 252557347:
                           continue;
                        default:
                           throw null;
                     }
                  case -1097758879:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_29e361[var0] = var7;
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
      _b_dd4cb5[0] = new byte[]{
         -25,
         -27,
         30,
         -19,
         -99,
         -59,
         -41,
         -34,
         -117,
         -52,
         -104,
         -15,
         -128,
         -80,
         -85,
         78,
         -46,
         23,
         23,
         87,
         120,
         -37,
         -112,
         18,
         95,
         41,
         110,
         36,
         87,
         -81,
         110,
         -66,
         -106,
         -87,
         -81,
         17,
         40,
         22,
         104,
         2,
         63,
         26,
         58,
         8,
         0,
         68,
         -85,
         78,
         -46,
         23,
         23,
         87,
         121,
         -25,
         -112,
         30,
         95,
         46,
         110,
         38,
         87,
         -81,
         111,
         -127,
         -105,
         89,
         -51,
         95,
         115,
         125,
         10,
         98,
         81,
         121,
         94,
         96,
         104,
         40,
         9,
         79,
         -29,
         -25,
         114,
         -56,
         120,
         -35,
         -112,
         23,
         95,
         41,
         111,
         17,
         86,
         -97,
         110,
         -67,
         103,
         50,
         -81,
         58,
         40,
         24,
         105,
         50,
         62,
         34,
         -60
      };
      _b_dd4cb5[1] = new byte[]{80, 99, 60, 120, 9, 71, -25, 88, 5, 95};
      _b_dd4cb5[2] = new byte[]{61, -11, 103, -38, 125, -62, -90, -6, 98, -43};
      _b_dd4cb5[3] = new byte[]{14, 7, -76, 61, 78};
      _b_dd4cb5[4] = new byte[]{61, 125, -60, -109, 49, 76, 8, -93, 42, 6, 92, -84, 0, 28};
      _b_dd4cb5[5] = new byte[]{-77, 5, 30, -16, -28, 37, -115, -52, -21, 48, -102, -64, -56, 125, -22, -16, 37, 76, -42, 9, -82, -2, 39, -48};
      _b_dd4cb5[6] = new byte[]{26, 37, 62, 78, 22, 19, -17, 112, 31};
      _b_dd4cb5[7] = new byte[]{35, -65, -97, -72, 35, -106, 91};
      _b_dd4cb5[8] = new byte[]{-112, -115, -89, 30, -53};
      _b_dd4cb5[9] = new byte[]{-21, -1, -8, 105, -92, -38};
   }

   private void _native_api_18() {
      switch ((9354 * 9355 & 1) != 0 ? 301195501 : -1573037745) {
         case -1573037745:
            _jvm_bridge_31(_jvm_bridge_30(this).toPath());
            _jvm_bridge_32(this);
            this.placeholderManager = new PlaceholderManager();
            this.jsonManager = new JsonManager(
               this,
               new String(
                  new char[]{
                     (char)(20316 ^ 20268),
                     (char)(5365 ^ 5273),
                     (char)(20860 ^ 20765),
                     (char)(31925 ^ 31958),
                     (char)(11088 ^ 11061),
                     (char)('잊' ^ '쟢'),
                     (char)('趴' ^ '跛'),
                     (char)('렏' ^ '롣'),
                     (char)('譊' ^ '謮'),
                     (char)('삸' ^ '생'),
                     (char)('\udfde' ^ '\udfac'),
                     (char)('\ued77' ^ '\ued04'),
                     (char)('ꕃ' ^ 'ꕭ'),
                     (char)(13312 ^ 13418),
                     (char)(22894 ^ 22813),
                     (char)('\ue22f' ^ '\ue240'),
                     (char)(6271 ^ 6161)
                  }
               ),
               this.placeholderManager
            );
            _jvm_bridge_33(this.jsonManager);
            _jvm_bridge_34(this).getPluginManager().registerEvents(new BrandingListener(this), this);
            label38:
            switch (_jvm_bridge_35(this)
                     .getPluginManager()
                     .getPlugin(
                        new String(
                           new char[]{
                              (char)(8594 ^ 8642),
                              (char)(18259 ^ 18239),
                              (char)(8509 ^ 8540),
                              (char)(14949 ^ 14854),
                              (char)('\ue9c5' ^ '\ue9a0'),
                              (char)(10053 ^ 10029),
                              (char)('鞕' ^ '韺'),
                              (char)('赡' ^ '贍'),
                              (char)(20234 ^ 20334),
                              (char)(14825 ^ 14732),
                              (char)('꾧' ^ '꿕'),
                              (char)('밋' ^ '뱊'),
                              (char)(25259 ^ 25339),
                              (char)(4898 ^ 4971)
                           }
                        )
                     )
                  != null
               ? 2067435050
               : -1556679142) {
               case -1556679142:
                  _jvm_bridge_37(this).warning(_str_134793(0, 1072924276));
                  break;
               case 2067435050:
                  this.expansion = new BruhTritonExpansion(this, this.placeholderManager);
                  _jvm_bridge_36(this.expansion);
                  switch (-1076471585) {
                     case -1076471585:
                        break label38;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }

            this.master = new MasterModule(this);
            _jvm_bridge_38(this.master);
            String[] var10000 = new String[(10772731 ^ -10772728) + ((10772731 & -10772728) << 1)];
            var10000[1606382703 ^ 1606382703] = _str_134793(1, -1580917007);
            var10000[-231051152 + 231051153] = _str_134793(2, 60721308);
            var10000[-154012013 + 154012015] = _str_134793(3, -447386452);
            String[] var1 = var10000;
            int var2 = var1.length;
            int var3 = -78982282 + 78982282;

            while (true) {
               switch (var3 < var2 ? -866521335 : -546306363) {
                  case -866521335:
                     String var4 = var1[var3];
                     PluginCommand var5 = Objects.requireNonNull(_jvm_bridge_39(this, var4));
                     var5.setExecutor(this.master);
                     var5.setTabCompleter(this.master);
                     var3++;
                     switch (337261669) {
                        case 337261669:
                           continue;
                        default:
                           throw null;
                     }
                  case -546306363:
                     return;
                  default:
                     throw null;
               }
            }
         case 301195501:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_19() {
      switch ((8296 * 8297 & 1) != 0 ? 1212478034 : 900508843) {
         case 900508843:
            switch (this.master != null ? 1690892281 : 1914959709) {
               case 1690892281:
                  _jvm_bridge_40(this.master);
               case 1914959709:
                  switch (this.expansion != null ? -1325105172 : -1759482431) {
                     case -1325105172:
                        _jvm_bridge_41(this.expansion);
                     case -1759482431:
                        switch (this.placeholderManager != null ? 1706687199 : 136318966) {
                           case 1706687199:
                              _jvm_bridge_42(this.placeholderManager);
                           case 136318966:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 1212478034:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_20() {
      switch ((2353 * 2354 & 1) != 0 ? -6305910 : 1533921486) {
         case -6305910:
            throw null;
         case 1533921486:
            switch (this.master != null ? 399407144 : 1279781093) {
               case 399407144:
                  _jvm_bridge_43(this.master);
               case 1279781093:
                  _jvm_bridge_44(this.jsonManager);
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private boolean _native_api_21(Map<String, String> var1) {
      switch ((8320 * 8321 & 1) != 0 ? -1616835511 : 1923704411) {
         case -1616835511:
            throw null;
         case 1923704411:
            return _jvm_bridge_45(this.jsonManager, var1);
         default:
            throw null;
      }
   }

   private String _native_api_22(String var1) {
      switch ((475 * 476 & 1) != 0 ? -1998776219 : -1097691519) {
         case -1998776219:
            throw null;
         case -1097691519:
            String var2 = _jvm_bridge_46(this)
               .getString(
                  new String(
                        new char[]{
                           (char)('릵' ^ '맆'),
                           (char)(9937 ^ 9908),
                           (char)('곶' ^ '겂'),
                           (char)('譖' ^ '謣'),
                           (char)(7202 ^ 7250),
                           (char)('좡' ^ '좌'),
                           (char)(23520 ^ 23440),
                           (char)(20857 ^ 20757),
                           (char)(31249 ^ 31344),
                           (char)('\ue59b' ^ '\ue5f8'),
                           (char)('\ue0ce' ^ '\ue0ab'),
                           (char)(8986 ^ 9074),
                           (char)('쎷' ^ '쏘'),
                           (char)(7486 ^ 7506),
                           (char)(6110 ^ 6074),
                           (char)('镙' ^ '锼'),
                           (char)(4517 ^ 4567),
                           (char)(12779 ^ 12696),
                           (char)('븆' ^ '븨')
                        }
                     )
                     + var1,
                  ""
               );
            return _jvm_bridge_47(this.placeholderManager, var2);
         default:
            throw null;
      }
   }

   private String _native_api_23(String var1) {
      switch ((8858 * 8859 & 1) != 0 ? -1467846449 : -123695118) {
         case -1467846449:
            throw null;
         case -123695118:
            return _jvm_bridge_49(var1, _jvm_bridge_48(this));
         default:
            throw null;
      }
   }

   private String _native_api_24(OfflinePlayer var1, String var2) {
      if ((9304 * 9305 & 1) != 0) {
         throw null;
      } else {
         String var3 = _jvm_bridge_50(this.placeholderManager, var2);
         if (var3 == null) {
            return null;
         } else {
            int var4 = this.placeholderDepth.get();

            String var5;
            try {
               this.placeholderDepth.set(var4 + (189843791 ^ -189843790) + ((189843791 & -189843790) << 1));
               if (var4 < (-1985768205 ^ -1985768197)
                  && var3.contains(new String(new char[]{(char)(18171 ^ 18142)}))
                  && _jvm_bridge_51(this)
                     .getPluginManager()
                     .isPluginEnabled(
                        new String(
                           new char[]{
                              (char)(21461 ^ 21381),
                              (char)(30780 ^ 30800),
                              (char)('\ue981' ^ '\ue9e0'),
                              (char)(25790 ^ 25821),
                              (char)('됰' ^ '둕'),
                              (char)(29218 ^ 29258),
                              (char)('\udf53' ^ '\udf3c'),
                              (char)('蛣' ^ '蚏'),
                              (char)('ꝛ' ^ 'ꜿ'),
                              (char)(24338 ^ 24439),
                              (char)('삟' ^ '샭'),
                              (char)('\ue61a' ^ '\ue65b'),
                              (char)(24467 ^ 24515),
                              (char)(18215 ^ 18286)
                           }
                        )
                     )) {
                  var3 = _jvm_bridge_52(var1, var3);
               }

               var5 = _jvm_bridge_53(var3);
            } finally {
               if (var4 == 0) {
                  this.placeholderDepth.set(0);
               } else {
                  this.placeholderDepth.set(var4);
               }
            }

            return var5;
         }
      }
   }

   private String _native_api_25(String var1) {
      switch ((7826 * 7827 & 1) != 0 ? -239184988 : -104587142) {
         case -239184988:
            throw null;
         case -104587142:
            return _jvm_bridge_54(this, null, var1);
         default:
            throw null;
      }
   }

   private static Integer _native_api_26() {
      switch ((5539 * 5540 & 1) != 0 ? -834997456 : -2045442471) {
         case -2045442471:
            return -143010962 + 143010962;
         case -834997456:
            throw null;
         default:
            throw null;
      }
   }

   private static Supplier _jvm_bridge_27() {
      return () -> _native_api_26();
   }

   private static Function _jvm_bridge_28(BruhTriton var0) {
      return var1 -> this._native_api_25(var1);
   }

   private static void _native_clinit_29() {
      _c_29e361 = new String[10];
      _b_dd4cb5 = new byte[10][];
      _str_chunk_0();
      _sec_9f7179();
   }

   private static File _jvm_bridge_30(BruhTriton var0) {
      return var0.getDataFolder();
   }

   private static void _jvm_bridge_31(Path var0) {
      MasterModule.migrateLegacyFiles(var0);
   }

   private static void _jvm_bridge_32(BruhTriton var0) {
      var0.saveDefaultConfig();
   }

   private static void _jvm_bridge_33(JsonManager var0) {
      var0.loadConfig();
   }

   private static Server _jvm_bridge_34(BruhTriton var0) {
      return var0.getServer();
   }

   private static Server _jvm_bridge_35(BruhTriton var0) {
      return var0.getServer();
   }

   private static boolean _jvm_bridge_36(BruhTritonExpansion var0) {
      return var0.register();
   }

   private static Logger _jvm_bridge_37(BruhTriton var0) {
      return var0.getLogger();
   }

   private static void _jvm_bridge_38(MasterModule var0) {
      var0.enable();
   }

   private static PluginCommand _jvm_bridge_39(BruhTriton var0, String var1) {
      return var0.getCommand(var1);
   }

   private static void _jvm_bridge_40(MasterModule var0) {
      var0.disable();
   }

   private static boolean _jvm_bridge_41(BruhTritonExpansion var0) {
      return var0.unregister();
   }

   private static void _jvm_bridge_42(PlaceholderManager var0) {
      var0.clear();
   }

   private static void _jvm_bridge_43(MasterModule var0) {
      var0.reload();
   }

   private static void _jvm_bridge_44(JsonManager var0) {
      var0.loadConfig();
   }

   private static boolean _jvm_bridge_45(JsonManager var0, Map var1) {
      return var0.updateValues(var1);
   }

   private static FileConfiguration _jvm_bridge_46(BruhTriton var0) {
      return var0.getConfig();
   }

   private static String _jvm_bridge_47(PlaceholderManager var0, String var1) {
      return var0.getPlaceholder(var1);
   }

   private static Function _jvm_bridge_48(BruhTriton var0) {
      return _lambda_bridge_11(var0);
   }

   private static String _jvm_bridge_49(String var0, Function var1) {
      return kolbasa9360428715.kolbasa3108496572(var0, var1);
   }

   private static String _jvm_bridge_50(PlaceholderManager var0, String var1) {
      return var0.getPlaceholder(var1);
   }

   private static Server _jvm_bridge_51(BruhTriton var0) {
      return var0.getServer();
   }

   private static String _jvm_bridge_52(OfflinePlayer var0, String var1) {
      return PlaceholderAPI.setPlaceholders(var0, var1);
   }

   private static String _jvm_bridge_53(String var0) {
      return ColorParser.parse(var0);
   }

   private static String _jvm_bridge_54(BruhTriton var0, OfflinePlayer var1, String var2) {
      return var0.resolvePlaceholder(var1, var2);
   }
}
