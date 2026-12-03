package t.me.bruhstudio.bruhtriton;

import java.nio.charset.StandardCharsets;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.OfflinePlayer;
import org.bukkit.plugin.PluginDescriptionFile;
import org.jetbrains.annotations.NotNull;

public class BruhTritonExpansion extends PlaceholderExpansion {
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
   private final BruhTriton plugin;
   private final PlaceholderManager placeholderManager;
   private static String[] _c_b7261d;
   private static byte[][] _b_17db5e;

   public BruhTritonExpansion(BruhTriton var1, PlaceholderManager var2) {
      this.plugin = var1;
      this.placeholderManager = var2;
   }

   @NotNull
   public String getIdentifier() {
      return this._native_api_12();
   }

   @NotNull
   public String getAuthor() {
      return this._native_api_13();
   }

   @NotNull
   public String getVersion() {
      return this._native_api_14();
   }

   public boolean persist() {
      return this._native_api_15();
   }

   public String onRequest(OfflinePlayer var1, @NotNull String var2) {
      return this._native_api_16(var1, var2);
   }

   private static void _sec_290874() {
   }

   static {
      _native_clinit_17();
   }

   private static String _str_f6faba(int var0, int var1) {
      String var2 = _c_b7261d[var0];
      switch (var2 != null ? 435849899 : -1847773386) {
         case -1847773386:
            byte[] var3 = _b_17db5e[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               101,
               16,
               94,
               81,
               64,
               -100,
               -119,
               -63,
               24,
               -72,
               13,
               -124,
               -60,
               -109,
               -76,
               49,
               -104,
               90,
               79,
               -47,
               55,
               -87,
               90,
               -117,
               105,
               -49,
               -20,
               -100,
               28,
               42,
               -47,
               26
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -461663820 : -411193665) {
                  case -461663820:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1156446003) {
                        case 1156446003:
                           continue;
                        default:
                           throw null;
                     }
                  case -411193665:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_b7261d[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 435849899:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_17db5e[0] = new byte[]{80, -71, -41, 72, 54, 32, 11, -44, 98, 74, -119, -100, -85, 43};
      _b_17db5e[1] = new byte[]{29, -37, -16, -38, 32, 83, 115, 74, 96, 102, -78, 1, -96, 80, 26, -86, -82, -106, -12, 90, 77, 118, -14, 12};
      _b_17db5e[2] = new byte[]{-15, 84, -83, 100, -105, -54, 108, -10, -47};
      _b_17db5e[3] = new byte[]{-121, -12, 115, -110, -19, 117, -89};
      _b_17db5e[4] = new byte[]{-1, 66, 9, 52, -50};
      _b_17db5e[5] = new byte[]{112, 111, -42, 82, 85, -30};
   }

   private String _native_api_12() {
      switch ((8394 * 8395 & 1) != 0 ? 1011271839 : 1706453916) {
         case 1011271839:
            throw null;
         case 1706453916:
            return new String(
               new char[]{(char)(27282 ^ 27366), (char)(29971 ^ 30049), (char)(23256 ^ 23217), (char)(30429 ^ 30377), (char)('鸡' ^ '鹎'), (char)('關' ^ '閲')}
            );
         default:
            throw null;
      }
   }

   private String _native_api_13() {
      switch ((4885 * 4886 & 1) != 0 ? 1437309030 : -2138946389) {
         case -2138946389:
            return new String(
               new char[]{(char)('郧' ^ '邫'), (char)('\ue80e' ^ '\ue86f'), (char)(14676 ^ 14628), (char)(25110 ^ 25189), (char)('逆' ^ '遮'), (char)('읂' ^ '윣')}
            );
         case 1437309030:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_14() {
      switch ((6393 * 6394 & 1) != 0 ? 2141266903 : -185450295) {
         case -185450295:
            return _jvm_bridge_18(this.plugin).getVersion();
         case 2141266903:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_15() {
      switch ((9594 * 9595 & 1) != 0 ? 837303529 : 406700915) {
         case 406700915:
            return ((-208536179 + 208536180) != 0);
         case 837303529:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_16(OfflinePlayer var1, String var2) {
      switch ((1934 * 1935 & 1) != 0 ? -710547036 : -1156938025) {
         case -1156938025:
            return _jvm_bridge_19(this.plugin, var1, var2);
         case -710547036:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_17() {
      _c_b7261d = new String[6];
      _b_17db5e = new byte[6][];
      _str_chunk_0();
      _sec_290874();
   }

   private static PluginDescriptionFile _jvm_bridge_18(BruhTriton var0) {
      return var0.getDescription();
   }

   private static String _jvm_bridge_19(BruhTriton var0, OfflinePlayer var1, String var2) {
      return var0.resolvePlaceholder(var1, var2);
   }
}
