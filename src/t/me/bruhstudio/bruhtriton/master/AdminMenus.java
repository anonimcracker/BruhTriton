package t.me.bruhstudio.bruhtriton.master;

import io.papermc.paper.event.player.AsyncChatEvent;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.IntPredicate;
import java.util.function.Predicate;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import net.kyori.adventure.util.RGBLike;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.AbstractArrow;
import org.bukkit.entity.Entity;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

final class AdminMenus implements Listener {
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
   private static final int[] CONTENT = new int[]{10, 11, 12, 13, 14, 15, 16, 19, 20, 21, 22, 23, 24, 25, 28, 29, 30, 31, 32, 33, 34};
   private static final LegacyComponentSerializer COLORS = LegacyComponentSerializer.legacyAmpersand();
   private static final Component BRAND = gradientBrand();
   private final MasterModule module;
   private final JavaPlugin plugin;
   private final Map<UUID, AdminMenus.InputRequest> inputs = new ConcurrentHashMap<>();
   private static String[] _c_96677c = new String[207];
   private static byte[][] _b_caaf73 = new byte[207][];

   AdminMenus(MasterModule var1) {
      this.module = var1;
      this.plugin = var1.host();
   }

   void openMain(Player var1) {
      this._native_api_84(var1);
   }

   private void openStorage(Player var1) {
      this._native_api_85(var1);
   }

   private List<String> groups() {
      return this._native_api_86();
   }

   private List<String> kits() {
      return this._native_api_87();
   }

   private void openList(Player var1, String var2, int var3) {
      this._native_api_88(var1, var2, var3);
   }

   private void openServer(Player var1) {
      this._native_api_89(var1);
   }

   private ConfigurationSection eventSource() {
      return this._native_api_90();
   }

   private List<String> eventIds() {
      return this._native_api_91();
   }

   private void openEvents(Player var1, int var2) {
      this._native_api_92(var1, var2);
   }

   private void openConfirm(Player var1, String var2) {
      this._native_api_93(var1, var2);
   }

   @EventHandler(
      priority = EventPriority.HIGHEST,
      ignoreCancelled = false
   )
   public void onClick(InventoryClickEvent var1) {
      this._native_api_94(var1);
   }

   @EventHandler(
      priority = EventPriority.HIGHEST,
      ignoreCancelled = false
   )
   public void onDrag(InventoryDragEvent var1) {
      this._native_api_95(var1);
   }

   private void route(Player var1, String var2, boolean var3, AdminMenus.MenuHolder var4) {
      this._native_api_96(var1, var2, var3, var4);
   }

   private void dynamic(Player var1, String var2, boolean var3, AdminMenus.MenuHolder var4) {
      this._native_api_97(var1, var2, var3, var4);
   }

   private void requestInput(Player var1, String var2, String var3) {
      this._native_api_98(var1, var2, var3);
   }

   @EventHandler
   public void onChat(AsyncChatEvent var1) {
      this._native_api_99(var1);
   }

   private void retry(Player var1, AdminMenus.InputRequest var2, String var3) {
      this._native_api_100(var1, var2, var3);
   }

   @EventHandler
   public void onQuit(PlayerQuitEvent var1) {
      this._native_api_101(var1);
   }

   void cancelInput(Player var1) {
      this._native_api_102(var1);
   }

   boolean hasInput(Player var1) {
      return this._native_api_103(var1);
   }

   boolean isOpen(Player var1) {
      return this._native_api_104(var1);
   }

   void closeAll() {
      this._native_api_105();
   }

   private boolean canUse(Player var1) {
      return this._native_api_106(var1);
   }

   private double radius() {
      return this._native_api_107();
   }

   private void clearEntities(Player var1) {
      this._native_api_108(var1);
   }

   private static boolean validId(String var0) {
      return _native_api_109(var0);
   }

   private static int clampPage(int var0, int var1) {
      return _native_api_110(var0, var1);
   }

   private void pagination(Inventory var1, String var2, int var3, int var4) {
      this._native_api_111(var1, var2, var3, var4);
   }

   private Inventory menu(String var1, String var2) {
      return this._native_api_112(var1, var2);
   }

   private void header(Inventory var1, String var2, String... var3) {
      this._native_api_113(var1, var2, var3);
   }

   private void back(Inventory var1, String var2) {
      this._native_api_114(var1, var2);
   }

   private static Component text(String var0) {
      return _native_api_115(var0);
   }

   private static Component gradientBrand() {
      return _native_api_116();
   }

   private ItemStack item(Material var1, String var2, String var3, String... var4) {
      return this._native_api_117(var1, var2, var3, var4);
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _str_chunk_4();
      _str_chunk_5();
      _str_chunk_6();
      _str_chunk_7();
      _str_chunk_8();
      _str_chunk_9();
      _str_chunk_10();
      _str_chunk_11();
      _str_chunk_12();
      _str_chunk_13();
      _str_chunk_14();
      _str_chunk_15();
      _str_chunk_16();
      _str_chunk_17();
      _str_chunk_18();
      _str_chunk_19();
      _sec_5894c3();
   }

   private static Predicate _lambda_bridge_38() {
      return _jvm_bridge_120();
   }

   private static Predicate _lambda_bridge_39() {
      return _jvm_bridge_121();
   }

   private static Predicate _lambda_bridge_40() {
      return _jvm_bridge_122();
   }

   private static Runnable _lambda_bridge_41(AdminMenus var0, AdminMenus.MenuHolder var1, Player var2, Inventory var3, String var4, boolean var5) {
      switch ((2226 * 2227 & 1) != 0 ? -17782877 : -1939634582) {
         case -1939634582:
            return _jvm_bridge_123(var0, var1, var2, var3, var4, var5);
         case -17782877:
            throw null;
         default:
            throw null;
      }
   }

   private static Runnable _lambda_bridge_42(AdminMenus var0, UUID var1, AdminMenus.InputRequest var2, AsyncChatEvent var3, String var4) {
      switch ((8378 * 8379 & 1) != 0 ? 1961859756 : -900071198) {
         case -900071198:
            return _jvm_bridge_124(var0, var1, var2, var3, var4);
         case 1961859756:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_43() {
      return _jvm_bridge_125();
   }

   private static IntPredicate _lambda_bridge_44() {
      return _jvm_bridge_126();
   }

   private static void _sec_5894c3() {
   }

   private static Component _f_53d542() {
      return BRAND;
   }

   private static int[] _f_2da19d() {
      return CONTENT;
   }

   private static int[] _f_7deff0() {
      return CONTENT;
   }

   private static int[] _f_a56d70() {
      return CONTENT;
   }

   private static int[] _f_b556d4() {
      return CONTENT;
   }

   private static int[] _f_8525b5() {
      return CONTENT;
   }

   private static int[] _f_8d94a8() {
      return CONTENT;
   }

   private static int[] _f_e7eb6f() {
      return CONTENT;
   }

   private static int[] _f_1c5579() {
      return CONTENT;
   }

   private static int[] _f_6d951a() {
      return CONTENT;
   }

   private static int[] _f_aad2b9() {
      return CONTENT;
   }

   private static int[] _f_306040() {
      return CONTENT;
   }

   private static int[] _f_b9e8f7() {
      return CONTENT;
   }

   private static Component _f_938303() {
      return BRAND;
   }

   private static LegacyComponentSerializer _f_a88a6f() {
      return COLORS;
   }

   private static String _str_4431fb(int var0, int var1) {
      String var2 = _c_96677c[var0];
      switch (var2 != null ? 1229073229 : 670595746) {
         case 670595746:
            byte[] var3 = _b_caaf73[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -87,
               -89,
               -65,
               -35,
               99,
               41,
               65,
               -108,
               118,
               -83,
               -15,
               -43,
               96,
               -84,
               24,
               -45,
               -81,
               -74,
               -109,
               97,
               93,
               -127,
               -6,
               116,
               21,
               67,
               37,
               9,
               -93,
               51,
               20,
               104
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -2018109989 : 545187543) {
                  case -2018109989:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1118873962) {
                        case -1118873962:
                           continue;
                        default:
                           throw null;
                     }
                  case 545187543:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_96677c[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 1229073229:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_caaf73[0] = new byte[]{
         -88,
         104,
         127,
         86,
         98,
         -60,
         -127,
         26,
         119,
         70,
         48,
         98,
         -111,
         44,
         -72,
         56,
         -54,
         54,
         63,
         -118,
         52,
         1,
         87,
         -97,
         124,
         -62,
         -76,
         -29,
         -16,
         -78,
         -124,
         -125,
         -56,
         38,
         45,
         54,
         12,
         -88,
         -47,
         127,
         23
      };
      _b_caaf73[1] = new byte[]{-5, -21, -17, 22};
      _b_caaf73[2] = new byte[]{
         42,
         117,
         14,
         72,
         23,
         77,
         -15,
         2,
         -13,
         -103,
         19,
         2,
         122,
         -104,
         -7,
         4,
         -70,
         -125,
         64,
         -74,
         67,
         -76,
         46,
         -93,
         13,
         118,
         -4,
         -34,
         -77,
         -10,
         -92,
         -18,
         -36,
         -9,
         15,
         90,
         22,
         126,
         -16,
         38,
         2,
         -56,
         64,
         108,
         21,
         -11,
         89,
         4,
         -72,
         115,
         34,
         -40,
         40,
         -48,
         75,
         -50,
         96,
         24,
         -108,
         -78,
         38,
         6,
         -55,
         -65,
         -71,
         -109,
         95,
         11,
         68,
         28,
         -107
      };
      _b_caaf73[3] = new byte[]{-25, 29, -58, -127, -37, 66, 57, -12, -49, -12, -119, -76, -40, -55, 97, -121, 23, -48};
      _b_caaf73[4] = new byte[]{
         -109,
         -53,
         -68,
         32,
         -81,
         -106,
         66,
         111,
         -70,
         16,
         -14,
         38,
         -84,
         16,
         26,
         18,
         -109,
         111,
         -3,
         -14,
         -15,
         89,
         -88,
         -26,
         -117,
         -101,
         118,
         -102,
         1,
         -22,
         126,
         -5,
         15,
         126,
         -44
      };
      _b_caaf73[5] = new byte[]{7, -119, 116, 109, 59, -128, -117, 57, 47, 54, 58, 76, 57, 53, 57, -33};
      _b_caaf73[6] = new byte[]{18, -94, 44, -63, 47, -111, -46, -82, 59, 46, 99, -36, 45, 47, 123, -115, -113, 85, 96, 63, 115, 99, 57, 42, 56, -96, -46};
      _b_caaf73[7] = new byte[]{115, -113, 92, -57, -85, 18, -88};
      _b_caaf73[8] = new byte[]{
         -51,
         -28,
         -37,
         -120,
         -16,
         -35,
         37,
         -26,
         -28,
         107,
         -107,
         -89,
         -14,
         99,
         124,
         -84,
         61,
         113,
         -9,
         19,
         -49,
         77,
         98,
         -98,
         -121,
         -117,
         65,
         125,
         49,
         -6,
         112,
         23,
         58,
         81,
         -38,
         -100,
         13,
         125,
         36,
         -34,
         -28,
         97,
         -107,
         -92,
         -14,
         96,
         124,
         -93,
         61,
         122
      };
   }

   private static void _str_chunk_1() {
      _b_caaf73[9] = new byte[]{
         12, 111, -109, -47, -64, 6, 5, -16, 70, -125, -115, -79, 93, -125, 86, -74, -89, -103, -38, -11, 14, -61, -42, 112, 70, 13, 9, 3, -15, 76, 57, 87
      };
      _b_caaf73[10] = new byte[]{
         -101,
         108,
         74,
         86,
         -90,
         5,
         -76,
         59,
         -77,
         -125,
         5,
         75,
         -91,
         -128,
         -20,
         74,
         -101,
         -55,
         51,
         -91,
         -55,
         -1,
         111,
         -79,
         -68,
         61,
         -72,
         -52,
         12,
         77,
         -119,
         -84,
         52,
         -39,
         47,
         -24,
         -107,
         1,
         -10
      };
      _b_caaf73[11] = new byte[]{
         68,
         -91,
         1,
         -73,
         120,
         -7,
         -2,
         -30,
         108,
         79,
         78,
         -94,
         123,
         114,
         -90,
         -99,
         -76,
         108,
         45,
         46,
         -74,
         48,
         21,
         83,
         107,
         -14,
         -53,
         46,
         -38,
         -125,
         -49,
         78,
         -30,
         23,
         97
      };
      _b_caaf73[12] = new byte[]{-56, -78, 90, -6, 20, 43};
      _b_caaf73[13] = new byte[]{
         -18,
         117,
         -79,
         124,
         -46,
         124,
         79,
         30,
         -58,
         -54,
         -1,
         93,
         -47,
         -15,
         23,
         97,
         31,
         -47,
         97,
         114,
         -20,
         -38,
         -11,
         -64,
         -92,
         30,
         42,
         -69,
         19,
         84,
         26,
         -31,
         24,
         -14,
         65,
         62,
         -70,
         -20,
         78,
         38,
         -57,
         -10,
         -2,
         103,
         -48,
         -53,
         22,
         94,
         31,
         -36,
         -99,
         -17,
         -20,
         -36,
         -12,
         -14
      };
      _b_caaf73[14] = new byte[]{
         126,
         -32,
         104,
         -34,
         66,
         -20,
         -105,
         -120,
         87,
         104,
         38,
         -2,
         65,
         108,
         -49,
         -16,
         -113,
         69,
         69,
         124,
         124,
         75,
         -35,
         56,
         92,
         19,
         -14,
         42,
         -126,
         -10,
         -62,
         116,
         -120,
         98,
         104,
         -10,
         66,
         -23,
         -106,
         -69,
         86,
         93,
         39,
         -54,
         65,
         107,
         -49,
         -11,
         -114,
         118
      };
      _b_caaf73[15] = new byte[]{
         26,
         18,
         63,
         61,
         39,
         124,
         -63,
         80,
         50,
         -6,
         112,
         32,
         36,
         -7,
         -103,
         33,
         26,
         -79,
         126,
         -49,
         120,
         -121,
         43,
         -37,
         2,
         69,
         -11,
         -89,
         -120,
         52,
         -3,
         -58,
         -122,
         -96,
         87,
         -125,
         20,
         120,
         -125
      };
      _b_caaf73[16] = new byte[]{-118, -119, 22, -102, -73, -29, -24, -12, -93, 85, 88, -75, -75, 93, -79, -66, 122, 79, 58, 1, -120, 115};
      _b_caaf73[17] = new byte[]{-19, 65, 119, 19};
   }

   private static void _str_chunk_2() {
      _b_caaf73[18] = new byte[]{
         89,
         -97,
         -123,
         102,
         100,
         -90,
         123,
         5,
         113,
         38,
         -53,
         73,
         102,
         25,
         35,
         118,
         -88,
         50,
         89,
         -107,
         51,
         -82,
         -64,
         -24,
         19,
         -15,
         30,
         -87,
         -91,
         -126,
         47,
         -52,
         -81,
         20,
         -123,
         73,
         100,
         -96,
         123,
         8,
         113,
         45,
         59,
         33,
         8,
         -125,
         34,
         68,
         -88,
         57,
         -88,
         -58,
         91,
         49,
         -64,
         -17,
         19,
         -4,
         30,
         -88
      };
      _b_caaf73[19] = new byte[]{
         -113,
         0,
         125,
         -64,
         -77,
         4,
         -126,
         -109,
         -90,
         -120,
         51,
         -29,
         -79,
         -68,
         -38,
         -26,
         126,
         -96,
         81,
         92,
         -116,
         -98,
         -56,
         32,
         -108,
         -13,
         123,
         -7,
         -64,
         -56,
         86,
         -120,
         -37,
         90,
         -34
      };
      _b_caaf73[20] = new byte[]{
         -115,
         66,
         53,
         36,
         -80,
         42,
         -53,
         73,
         -91,
         -84,
         122,
         57,
         -77,
         -81,
         -109,
         56,
         -115,
         -26,
         73,
         -42,
         -22,
         -48,
         20,
         -61,
         -89,
         18,
         -59,
         -65,
         35,
         98,
         -16,
         -34,
         43,
         6,
         7,
         60,
         -13
      };
      _b_caaf73[21] = new byte[]{126, -24, -21, -124, 66, -73, 21, -32, 87, 60, -92, -106, 64, 11};
      _b_caaf73[22] = new byte[]{82, 63, 17, 16, -119, -76};
      _b_caaf73[23] = new byte[]{
         -54,
         -113,
         -102,
         66,
         -9,
         -67,
         100,
         40,
         -29,
         7,
         -43,
         88,
         -11,
         11,
         60,
         92,
         58,
         28,
         70,
         -68,
         -94,
         78,
         -79,
         -87,
         -19,
         -116,
         106,
         -43,
         102,
         -4,
         84,
         -76,
         110,
         104,
         -9,
         0,
         -104,
         -26,
         1,
         -71,
         -30,
         51,
         -44,
         102,
         -12,
         50,
         60,
         92,
         59,
         38,
         -74,
         -37,
         -56,
         46,
         -33,
         -60,
         -128,
         -28,
         0,
         -79
      };
      _b_caaf73[24] = new byte[]{
         73,
         -107,
         82,
         -92,
         117,
         -100,
         -84,
         -59,
         97,
         43,
         29,
         -70,
         118,
         19,
         9,
         29,
         -71,
         13,
         127,
         14,
         74,
         6,
         23,
         42,
         3,
         -5,
         -56,
         89,
         -75,
         -124,
         -7,
         60,
         -65,
         18,
         -94,
         -29,
         29,
         12,
         -84,
         -62,
         96,
         21,
         29,
         -65,
         118,
         23,
         -12,
         -67,
         -71,
         15,
         126,
         63,
         74,
         2,
         23,
         34,
         2,
         -55
      };
   }

   private static void _str_chunk_3() {
      _b_caaf73[25] = new byte[]{
         -10,
         -108,
         10,
         54,
         -54,
         -58,
         -11,
         92,
         -33,
         77,
         68,
         47,
         -55,
         71,
         -84,
         20,
         7,
         100,
         39,
         -91,
         4,
         1,
         39,
         -20,
         -34,
         -61,
         -11,
         -111,
         103,
         -78,
         -13,
         -16,
         96,
         39,
         102,
         69,
         -94,
         89,
         -58,
         90,
         -99
      };
      _b_caaf73[26] = new byte[]{
         110,
         58,
         -62,
         107,
         82,
         101,
         61,
         63,
         70,
         -45,
         -116,
         74,
         80,
         -48,
         -107,
         41,
         -13,
         -102,
         -114,
         -102,
         61,
         -84,
         -43,
         -113,
         116,
         111,
         54,
         -13,
         -5,
         31,
         3,
         -110,
         -16
      };
      _b_caaf73[27] = new byte[]{53, -127, 19, 40, -6, 2};
      _b_caaf73[28] = new byte[]{
         -62,
         -103,
         112,
         53,
         -2,
         -112,
         -114,
         86,
         -21,
         22,
         62,
         16,
         -3,
         24,
         -41,
         30,
         50,
         10,
         -96,
         52,
         -63,
         9,
         53,
         -79,
         -120,
         -13,
         -21,
         -2,
         -62,
         26,
         95,
         120,
         -120,
         -53,
         -57,
         -38,
         79,
         77
      };
      _b_caaf73[29] = new byte[]{
         -117,
         82,
         40,
         -78,
         71,
         59,
         -71,
         -109,
         -57,
         -66,
         54,
         -46,
         -42,
         -66,
         -31,
         -44,
         22,
         -92,
         100,
         103,
         -34,
         -109,
         13,
         115,
         -86,
         80,
         -18,
         14,
         26,
         33,
         -29,
         110,
         34,
         69,
         40,
         -73,
         -73,
         91,
         -41,
         -62,
         -93,
         -19,
         103,
         -126,
         -76,
         -48,
         -113,
         -67,
         123,
         -50,
         4,
         6,
         121,
         -110,
         60,
         115,
         -96,
         81,
         -36,
         15,
         39,
         33,
         -23,
         111,
         21
      };
      _b_caaf73[30] = new byte[]{
         37,
         -30,
         -1,
         -15,
         25,
         -67,
         0,
         -94,
         12,
         57,
         -80,
         -26,
         27,
         4,
         -88,
         -78,
         -72,
         66,
         -77,
         1,
         118,
         116,
         -24,
         20,
         63,
         -73,
         11,
         104,
         -80,
         -57,
         62,
         8,
         -128,
         -93,
         -51,
         -22,
         91
      };
      _b_caaf73[31] = new byte[]{
         -62, 91, -41, 78, 8, -64, 40, 58, 29, 76, -104, 125, 11, 77, 112, 73, -60, 90, 10, -94, 84, 9, -56, -73, 26, -54, 44, -53, -97, -70, 21
      };
      _b_caaf73[32] = new byte[]{
         -88, -38, 120, 76, -108, -16, 112, -62, -127, 114, -64, -72, -105, 64, 41, -66, -88, 45, -17, 76, -22, 26, -120, 89, -110, -40, 84, 36, 16
      };
   }

   private static void _str_chunk_4() {
      _b_caaf73[33] = new byte[]{
         -110,
         -30,
         69,
         30,
         -82,
         -21,
         -69,
         121,
         -70,
         95,
         11,
         59,
         -83,
         106,
         -29,
         6,
         -110,
         20,
         11,
         -18,
         -53,
         35,
         100,
         -6,
         -72,
         -32,
         -127,
         -122,
         60,
         -112,
         -65,
         -25,
         59,
         -11,
         69,
         49,
         -82,
         -21,
         -69,
         118,
         81,
         -1,
         -3,
         -19
      };
      _b_caaf73[34] = new byte[]{88, -79, 61, 122, 101, -37, -61, 20, 113, 109, 115, 85, 103, 101, -102, 94, -88, 119, 17, -31, 91, 124};
      _b_caaf73[35] = new byte[]{-85, -41, 75, 50, 118, 88};
      _b_caaf73[36] = new byte[]{
         110,
         -94,
         -84,
         75,
         83,
         -112,
         82,
         33,
         70,
         31,
         -30,
         97,
         80,
         28,
         10,
         91,
         110,
         84,
         -29,
         -76,
         60,
         98,
         -70,
         -96,
         75,
         -95,
         89,
         -36,
         -63,
         33,
         -101,
         25,
         43,
         -2,
         44,
         -68,
         -16,
         118,
         -15
      };
      _b_caaf73[37] = new byte[]{103, -16, 99, -86, 90, -111, -99, -64, 79, 30, 45, -128, 89, 29, -59, -70, 103, 103, 25, 22};
      _b_caaf73[38] = new byte[]{122, -91, 91, 6, 70, -93, -91, 110, 83, 44, 20, 16, 68, 19};
      _b_caaf73[39] = new byte[]{43, -93, -77, -119, -4, 121, 80, -38, -13, -94, -12};
      _b_caaf73[40] = new byte[]{
         25,
         125,
         -53,
         -52,
         37,
         118,
         53,
         -94,
         48,
         -12,
         -123,
         -18,
         39,
         -61,
         108,
         -27,
         25,
         -117,
         -115,
         50,
         117,
         -68,
         -27,
         39,
         59,
         127,
         6,
         90,
         -128,
         15,
         49,
         58,
         -67,
         -102,
         -87,
         -114,
         75,
         -28,
         53,
         -91,
         -64,
         -111,
         -46,
         -122,
         70,
         -112,
         62
      };
      _b_caaf73[41] = new byte[]{
         -3, -70, -127, 34, -64, -119, 127, 77, -44, 54, -50, 58, -61, 11, -42, 111, 92, 77, -56, -36, -98, 122, -95, 57, -123, -18, 89
      };
      _b_caaf73[42] = new byte[]{49, -60, 120, -77, 13, -112, -122, -31, 24, 20, 54, -95, 14, 21};
      _b_caaf73[43] = new byte[]{-75, -80, -112, 0, 98, 106, 108, 85, 111, -67, -59, 14};
      _b_caaf73[44] = new byte[]{-61, -40, -25, 69, -2, -65, 25, 42, -22, 0, -88, 93, -3, 61, -80, 8, 98, 123, -82, -69, -96, 76, -57, 94, -69, -40, 63};
   }

   private static void _str_chunk_5() {
      _b_caaf73[45] = new byte[]{62, -103, -65, -79, 2, -59, 64, -32, 23, 76, -15, -109, 1, 77, 24, -98, 62, 57, -2, 69, 92, 14, -101, 80, 26, -51, 117};
      _b_caaf73[46] = new byte[]{-1, 25, 51, -8};
      _b_caaf73[47] = new byte[]{
         -93,
         106,
         79,
         120,
         -98,
         88,
         -79,
         18,
         -117,
         -41,
         1,
         82,
         -99,
         -44,
         -23,
         104,
         -93,
         -100,
         14,
         -122,
         -63,
         -85,
         107,
         -109,
         -121,
         104,
         -123,
         30,
         -51,
         -69,
         65,
         55,
         -50,
         52,
         -21,
         -103
      };
      _b_caaf73[48] = new byte[]{-58, 97, 6, -34, -5, 5, -8, -76, -18, -118, 72, -12, -8, -119, -96, -50, -58, -13, 124, 98};
      _b_caaf73[49] = new byte[]{
         -127,
         84,
         -3,
         27,
         75,
         -50,
         3,
         87,
         94,
         68,
         -78,
         36,
         72,
         65,
         91,
         32,
         119,
         53,
         -66,
         -61,
         37,
         2,
         -48,
         -41,
         95,
         -64,
         15,
         -86,
         -32,
         -80,
         51,
         -53,
         -30,
         36,
         -107,
         126,
         34
      };
      _b_caaf73[50] = new byte[]{-67, 27, -75, -77, 118, -115, 75, -9, 98, 59, -6, -125, 116, 61, -30, -34, -42, 66, -7, 108, 40, 117, -98, 120, 81, -74, 116};
      _b_caaf73[51] = new byte[]{
         127,
         68,
         109,
         -24,
         -75,
         -20,
         -110,
         -102,
         -95,
         91,
         34,
         -37,
         70,
         13,
         -92,
         -68,
         41,
         23,
         40,
         15,
         -23,
         32,
         65,
         26,
         -88,
         -30,
         -109,
         103,
         22,
         -110,
         -81,
         6,
         22
      };
      _b_caaf73[52] = new byte[]{-89, -32, -43, -87, -101, -107, -35, 44, -114, 22, 109, 95, -104, 23, -124, 80, 87, 0, 15, -22, -91, 58, 102, -12};
      _b_caaf73[53] = new byte[]{95, 15, -19, 75, 99, 37, -27, -59, 118, -89, 85, -65, 96, -107, -68, -71};
      _b_caaf73[54] = new byte[]{
         42,
         -19,
         -45,
         34,
         22,
         -50,
         45,
         108,
         -23,
         -16,
         -99,
         14,
         20,
         81,
         116,
         2,
         -37,
         79,
         -1,
         -67,
         40,
         70,
         -105,
         -111,
         -112,
         30,
         -65,
         85,
         -28,
         -50,
         10,
         44,
         44,
         -4,
         52,
         105,
         89,
         -124,
         103,
         32,
         79,
         -22,
         109,
         97,
         125,
         1,
         25,
         102,
         -114,
         27,
         -111,
         -44,
         120,
         44,
         -6,
         -64,
         0,
         -17,
         31,
         -67,
         -66,
         -97,
         39
      };
   }

   private static void _str_chunk_6() {
      _b_caaf73[55] = new byte[]{
         25,
         -19,
         -118,
         -122,
         37,
         -28,
         116,
         -28,
         48,
         108,
         -60,
         -85,
         39,
         83,
         45,
         -96,
         21,
         -21,
         -89,
         32,
         26,
         126,
         -49,
         12,
         83,
         -113,
         17,
         68,
         21,
         -98,
         67,
         127,
         -76,
         10,
         -18,
         -53,
         69,
         -123,
         38,
         -125,
         108,
         -16,
         -59,
         -110,
         38,
         100,
         45,
         -92,
         -23,
         126
      };
      _b_caaf73[56] = new byte[]{37, -64, -8, 12, -10, 80, 10, 84, -17, -53, -15};
      _b_caaf73[57] = new byte[]{-71, -81, -128, -81, 45, 41, 118, -20};
      _b_caaf73[58] = new byte[]{70, 6};
      _b_caaf73[59] = new byte[]{-41, -66, 17, -28, 66};
      _b_caaf73[60] = new byte[]{15, -7, -37, -55};
      _b_caaf73[61] = new byte[]{-88, 89, -24, 32, 117, -97};
      _b_caaf73[62] = new byte[]{-64, -65, -105, -13, 22, 38, 6, -104};
      _b_caaf73[63] = new byte[]{54, 101, 100, 108, -76, -14, -112};
      _b_caaf73[64] = new byte[]{115, -69, -67, -34, 73, 88, 36, -14, -52, -36, -105, -77, -38, -35, 119};
      _b_caaf73[65] = new byte[]{-14, -92, 117, 85, -49, -99, -117, 54, -38, 29, 59, 122, -51, 34, -45, 69, -24, -94, -81, 16};
      _b_caaf73[66] = new byte[]{1, -94, 44, -77, 61, -91, -46, -34, 41, 28, 99, -93, 62, 46, -118, -96, -15, 49, 0, 43, 2, 63, -125, -91, -67, 23};
      _b_caaf73[67] = new byte[]{
         -34,
         0,
         -28,
         21,
         -30,
         112,
         26,
         91,
         29,
         78,
         -86,
         62,
         -31,
         -40,
         67,
         60,
         46,
         -64,
         -56,
         -113,
         -36,
         -6,
         -96,
         -91,
         -107,
         12,
         -114,
         124,
         -54,
         -116,
         -65,
         29,
         -100,
         -76,
         -85,
         94,
         -88,
         58,
         86,
         -3,
         7,
         -66,
         -62,
         86,
         -116,
         -66,
         23,
         80,
         64,
         -92,
         -104,
         -30,
         -80,
         -110,
         -63,
         -10,
         -62,
         80,
         22,
         -117,
         125
      };
      _b_caaf73[68] = new byte[]{-14, 92, -36, 114, -49, 56, 34, 29, -37, -121, -109, 106, -52, -70, -117, 12, 84, -66};
      _b_caaf73[69] = new byte[]{19, 94, -109, -29, 47, 12, 109, -77, 59, -74, -35, -12, 44, -116, -60, -100, -116, -3, -20, 47, 64, -54, -124};
   }

   private static void _str_chunk_7() {
      _b_caaf73[70] = new byte[]{35, 72, -12, -64};
      _b_caaf73[71] = new byte[]{92, -75, -69, 113, -113, 37, 73, 41, -106, -66};
      _b_caaf73[72] = new byte[]{
         5, 108, -6, 6, 56, 85, 4, 110, 44, -29, -76, 36, 59, -48, 92, 27, -12, -56, -42, -112, -9, -84, -17, -32, 47, 111, 7, -99, -99, 31, 52, -4, -104, 123
      };
      _b_caaf73[73] = new byte[]{-68, 74, -46, -37, 53, 123, -16, -44, 42, -9, 0, -118, 56, -3};
      _b_caaf73[74] = new byte[]{
         -103,
         60,
         104,
         -22,
         82,
         -82,
         -105,
         -111,
         71,
         43,
         38,
         -20,
         80,
         19,
         -49,
         -18,
         -97,
         8,
         -76,
         55,
         60,
         87,
         72,
         34,
         117,
         -107,
         -112,
         94,
         -10,
         -28,
         -109,
         63,
         -7
      };
      _b_caaf73[75] = new byte[]{-74, -111, -55, -48, -118, -36, -63, 96, -97, 89, 113, 38, -119, 109, -104, 18};
      _b_caaf73[76] = new byte[]{-61, -56, 23, -122, -1, -62, -24, -41, -22, 75, 89, -84, -4, 76, 90, 48, -59, -120};
      _b_caaf73[77] = new byte[]{50};
      _b_caaf73[78] = new byte[]{-123, 2, 103, -76};
      _b_caaf73[79] = new byte[]{43, -55, -7, 101, -108, 74, 115, 90, -76};
      _b_caaf73[80] = new byte[]{-83, 106, 53, 37, -111, 63, -53, 101, -123, -113, 122, 24, -109, -111, -110, 36};
      _b_caaf73[81] = new byte[]{-123, 109, -19, 91, -72, 11, 19, 26, -84, -65, -94, 111, -69, -126, 74, 82, 117, -94};
      _b_caaf73[82] = new byte[]{-62, 3, -92, -39, -2, 91, 90, -69, -22, -19, -22, -8, -3, -42, 2, -60, 51, -10, 98, -41};
      _b_caaf73[83] = new byte[]{-124, 117, 34, -39, 92, -1, -36, -105, 88};
      _b_caaf73[84] = new byte[]{
         121,
         -105,
         82,
         -111,
         69,
         -98,
         -84,
         -13,
         80,
         22,
         28,
         -68,
         71,
         41,
         -11,
         -73,
         121,
         97,
         26,
         96,
         16,
         87,
         72,
         -123,
         51,
         -5,
         -56,
         109,
         -124,
         -76,
         -7,
         12,
         -113,
         26,
         82,
         -73,
         68,
         -96,
         -83,
         -62,
         80,
         31,
         28,
         -71,
         70,
         19,
         -12,
         -115
      };
   }

   private static void _str_chunk_8() {
      _b_caaf73[85] = new byte[]{
         -35,
         27,
         11,
         -16,
         -32,
         119,
         -11,
         -97,
         -11,
         -11,
         68,
         -28,
         -30,
         -51,
         -83,
         -30,
         44,
         -29,
         -41,
         2,
         -80,
         -119,
         30,
         23,
         -14,
         74,
         -11,
         106,
         77,
         58,
         -59,
         10,
         121,
         -81,
         80
      };
      _b_caaf73[86] = new byte[]{34, 22, 119, -95, -7};
      _b_caaf73[87] = new byte[]{
         -56,
         87,
         -70,
         -67,
         -11,
         110,
         68,
         -34,
         -31,
         -34,
         -12,
         -106,
         -9,
         -34,
         28,
         -82,
         57,
         -6,
         102,
         78,
         -94,
         102,
         -2,
         10,
         -125,
         6,
         33,
         118,
         52,
         65,
         17,
         44,
         63,
         -21,
         74,
         -14,
         -106,
         -50,
         69,
         -21,
         -31,
         -38,
         -12,
         -98,
         -9,
         -45,
         28,
         -81,
         57,
         -16,
         -106,
         43
      };
      _b_caaf73[88] = new byte[]{-71, 17, -106, 85, -30, 105, -28, 28, -8, -19, 85, 93, -18, -20, -76, -85, 79, -104, 92, -69, 77, -63, 86, -4, -107, 2, -70};
      _b_caaf73[89] = new byte[]{
         40,
         94,
         41,
         120,
         20,
         83,
         -42,
         46,
         1,
         -41,
         103,
         88,
         23,
         -45,
         -114,
         86,
         -39,
         -6,
         4,
         -38,
         42,
         -12,
         -100,
         -97,
         51,
         92,
         -42,
         -30,
         -124,
         44,
         -32,
         -126,
         -69,
         -71,
         121,
         55,
         116
      };
      _b_caaf73[90] = new byte[]{87, -2, 94, 31, -105, 109, -93, 10, -103, -2, 13, 5, -100, -24, -29};
      _b_caaf73[91] = new byte[]{
         -23,
         -58,
         -41,
         69,
         -44,
         -3,
         41,
         40,
         -63,
         123,
         -104,
         88,
         -41,
         120,
         113,
         89,
         -23,
         48,
         -108,
         -73,
         -123,
         7,
         -10,
         -93,
         -15,
         -59,
         47,
         -33,
         112,
         -76,
         44,
         -66,
         121,
         33,
         -77,
         11,
         -80,
         -81,
         68,
         66,
         -88,
         43,
         -4,
         -13,
         -42,
         69,
         112,
         96,
         24,
         96,
         -5,
         -46,
         -21,
         96,
         -110,
         -62,
         -93,
         -86,
         76,
         -116,
         20,
         -28,
         124,
         -44,
         31,
         65
      };
      _b_caaf73[92] = new byte[]{101, 38, 43, 73, -75, -93, -58, 7, -25, 62, 120, 69, -70, 101, -101, 92, 125, 63, 18, -17, -122};
      _b_caaf73[93] = new byte[]{-102, -47, 70, 14, -90, -116, -72, 108, -77, 7};
      _b_caaf73[94] = new byte[]{
         40, -92, 61, 108, 20, -94, -61, 14, 1, 41, -125, 38, 122, 71, -1, -48, -40, 48, 17, -14, 43, 59, 121, -43, 99, -8, -89, -108, -44, -67, -106, -10
      };
   }

   private static void _str_chunk_9() {
      _b_caaf73[95] = new byte[]{-112, 84, 75, 54, 80, -57, -74, 35, 91, 88, 27, 61};
      _b_caaf73[96] = new byte[]{
         -91,
         -28,
         -83,
         40,
         -103,
         -29,
         83,
         71,
         -116,
         105,
         -29,
         7,
         -102,
         108,
         10,
         12,
         -65,
         -30,
         34,
         107,
         3,
         -127,
         81,
         117,
         88,
         68,
         -55,
         17,
         -32,
         55,
         -77,
         42,
         -32,
         -68,
         16,
         -33,
         40,
         51,
         -25
      };
      _b_caaf73[97] = new byte[]{
         -67,
         29,
         101,
         -73,
         -128,
         112,
         -101,
         -23,
         -108,
         -59,
         42,
         -98,
         -126,
         -64,
         -61,
         -103,
         76,
         -18,
         72,
         38,
         79,
         -120,
         79,
         108,
         -103,
         74,
         -101,
         16,
         19,
         58,
         -84,
         112,
         46,
         -81,
         53,
         -59,
         -25,
         32,
         -1,
         -116,
         -15,
         -92,
         70,
         -51,
         -22,
         -91,
         -89
      };
      _b_caaf73[98] = new byte[]{
         112, 66, 92, -42, 76, 24, -93, -66, 89, -109, 19, -2, 79, -108, -6, -5, -127, -70, -128, 27, 30, -47, 121, 15, 107, 18, -108, 115, -23, 98, -89
      };
      _b_caaf73[99] = new byte[]{82, 117, -83, -81, -110, -26, 80, -70, -100, 117, -2, -92, -116};
      _b_caaf73[100] = new byte[]{
         68,
         75,
         -53,
         -117,
         120,
         66,
         53,
         -43,
         108,
         -10,
         -123,
         -106,
         122,
         -1,
         108,
         -99,
         -75,
         -17,
         -26,
         27,
         -74,
         -118,
         -31,
         82,
         107,
         73,
         1,
         47,
         -38,
         56,
         14,
         78,
         -33,
         -84,
         -85,
         -6,
         47,
         34,
         85,
         -78,
         6,
         -89,
         -39,
         -13,
         22,
         -90,
         63,
         -12,
         -22,
         77,
         -25,
         42,
         70,
         -22,
         -113,
         3,
         15,
         26,
         80,
         127,
         -72,
         86,
         96,
         39,
         -78,
         -58,
         -54,
         -88,
         -120,
         35,
         100,
         -78,
         0,
         -90,
         -21,
         -13,
         25,
         -89,
         12
      };
      _b_caaf73[101] = new byte[]{
         -1,
         61,
         -125,
         44,
         -61,
         111,
         124,
         69,
         -41,
         -41,
         -51,
         59,
         -63,
         -37,
         36,
         62,
         15,
         -10,
         -81,
         -124,
         13,
         -88,
         -105,
         -12,
         -48,
         106,
         73,
         -119,
         97,
         27,
         77,
         -23,
         89,
         -113,
         -29
      };
      _b_caaf73[102] = new byte[]{-70, 26, -53, -104, 118, -109};
      _b_caaf73[103] = new byte[]{117, 52, 49, -36, 73, 56, -50, -121, 93, -120, 127, -2, 75, -121, 124, 96, 115, 116};
   }

   private static void _str_chunk_10() {
      _b_caaf73[104] = new byte[]{
         119, -33, -24, 63, 75, -115, 22, 83, 94, 7, -90, 31, 72, 6, 78, 44, -122, 32, 52, -52, 23, -69, -84, -114, 61, -23, 115, -10, 123, -53, 21, -121
      };
      _b_caaf73[105] = new byte[]{
         -36,
         -14,
         -96,
         -99,
         -32,
         -88,
         95,
         -53,
         -11,
         44,
         -18,
         -67,
         -29,
         40,
         7,
         -65,
         45,
         2,
         -115,
         61,
         -34,
         2,
         -27,
         19,
         -105,
         -11,
         59,
         90,
         -48,
         69,
         -87,
         -62,
         -110,
         -57,
         2,
         107,
         68,
         114,
         -32
      };
      _b_caaf73[106] = new byte[]{-32, 106, 43, 11, 57, -27};
      _b_caaf73[107] = new byte[]{
         75,
         6,
         79,
         90,
         119,
         15,
         -80,
         15,
         99,
         -71,
         0,
         79,
         116,
         -124,
         -24,
         112,
         -69,
         -102,
         99,
         -61,
         -71,
         -57,
         102,
         -66,
         100,
         5,
         -72,
         -62,
         -23,
         -123,
         -28,
         -54,
         77,
         -31,
         32,
         23,
         28,
         111,
         -44,
         94,
         11,
         -22,
         80,
         30,
         33,
         -22,
         -122,
         25,
         -48,
         -16,
         7,
         -85,
         44,
         -58,
         90,
         -65,
         90
      };
      _b_caaf73[108] = new byte[]{
         66,
         36,
         7,
         -58,
         126,
         126,
         -8,
         -112,
         107,
         -6,
         72,
         -42,
         125,
         -10,
         -95,
         -43,
         -78,
         -28,
         42,
         103,
         65,
         -17,
         -78,
         33,
         92,
         113,
         -3,
         93,
         -41,
         1,
         -57,
         61,
         -17,
         101,
         53,
         -33,
         60
      };
      _b_caaf73[109] = new byte[]{
         77,
         40,
         -2,
         4,
         -122,
         -123,
         0,
         66,
         -110,
         51,
         -80,
         8,
         -124,
         53,
         89,
         8,
         75,
         34,
         -46,
         -78,
         73,
         125,
         -45,
         -62,
         -109,
         -65,
         1,
         -65,
         42,
         -50,
         7,
         -34,
         45,
         91,
         -110,
         107,
         -17
      };
      _b_caaf73[110] = new byte[]{-45, -73, 67, 113, -17, -5, 75, -54, -6, 127, -5, -73, -20, 112, 18, -124, 35, 85, -103, 60, -47, 106, -16, 27};
      _b_caaf73[111] = new byte[]{
         -82,
         -61,
         109,
         -18,
         -109,
         -15,
         -109,
         -124,
         -121,
         75,
         34,
         -12,
         -111,
         71,
         -53,
         -16,
         94,
         80,
         -79,
         16,
         -60,
         2,
         74,
         5,
         -127,
         -64,
         -102,
         121,
         0,
         64,
         -58,
         125,
         88,
         79,
         108,
         -13,
         98,
         -86,
         -12,
         -27,
         -25,
         46,
         76,
         -91,
         -62,
         46,
         -101,
         -94,
         52,
         53,
         33
      };
      _b_caaf73[112] = new byte[]{-121, 86, -73, -84, 30, -120, 89, -64, 59, 18, -34, -72, 28, 22};
   }

   private static void _str_chunk_11() {
      _b_caaf73[113] = new byte[]{-113, 112, -83, 93, 14};
      _b_caaf73[114] = new byte[]{51, -92, 102, -4, -24, 47, -45};
      _b_caaf73[115] = new byte[]{96, 63, 58, -128, -31, -82, -52, -36, -3};
      _b_caaf73[116] = new byte[]{-1, -6, -64, 18, 36, 114, 62, 85, 57, -21, -109, 28, 59, -3, 97};
      _b_caaf73[117] = new byte[]{-27, 24};
      _b_caaf73[118] = new byte[]{-54, 52, 71, 101, 17, -31, -81, 54, 17, 58, 24, 57};
      _b_caaf73[119] = new byte[]{76, 106, -87, -11, 112, 97, 87, -111, 101, -22, -26, -25, -103, 118, -8, 5};
      _b_caaf73[120] = new byte[]{
         49,
         126,
         96,
         91,
         13,
         33,
         -98,
         58,
         25,
         -106,
         47,
         69,
         15,
         -106,
         -57,
         122,
         -64,
         -116,
         77,
         -4,
         -61,
         -24,
         120,
         -76,
         41,
         43,
         -108,
         56,
         -52,
         10,
         -53,
         -57,
         -58,
         -98,
         97,
         78,
         12,
         30,
         -98,
         50,
         24,
         -91,
         46,
         121,
         14,
         -84,
         -57,
         119,
         49,
         -20,
         26,
         -30
      };
      _b_caaf73[121] = new byte[]{
         -44,
         107,
         88,
         -74,
         -24,
         52,
         -90,
         -46,
         -3,
         -65,
         23,
         -92,
         -22,
         -120,
         15,
         -16,
         73,
         -55,
         17,
         -78,
         -42,
         -109,
         29,
         55,
         -97,
         109,
         -61,
         120,
         41,
         28,
         -13,
         37,
         34,
         -67,
         88,
         -109,
         -23,
         13
      };
      _b_caaf73[122] = new byte[]{
         4,
         -111,
         -17,
         31,
         57,
         -88,
         17,
         119,
         45,
         30,
         -95,
         61,
         58,
         45,
         73,
         2,
         -11,
         53,
         -61,
         -119,
         -10,
         80,
         -64,
         -7,
         32,
         -110,
         24,
         -123,
         -84,
         -30,
         44,
         -27,
         -111,
         119,
         -68,
         81,
         104,
         -8,
         113,
         24,
         123,
         124,
         -55,
         89,
         101,
         -115,
         -38,
         -4,
         81,
         -33,
         65,
         107,
         -109,
         -10,
         31,
         71,
         -22,
         49
      };
      _b_caaf73[123] = new byte[]{73, 50, -57, 124, 116, 94, 56, 41, 96, -21, -119, 87, 118, -28, 96, 94, -71, -8, -22, -36, 74, -5};
      _b_caaf73[124] = new byte[]{-87, 52, 11, 42, 114, -10, -29, 121, 124, 56};
   }

   private static void _str_chunk_12() {
      _b_caaf73[125] = new byte[]{
         6,
         122,
         118,
         57,
         59,
         66,
         -119,
         108,
         47,
         -9,
         56,
         18,
         57,
         -8,
         -47,
         27,
         -10,
         -28,
         91,
         -103,
         5,
         -25,
         -61,
         -34,
         44,
         121,
         -122,
         -94,
         -88,
         9,
         -75,
         -62,
         -110,
         -99,
         27,
         119,
         84,
         19,
         -19,
         -50,
         46,
         -58,
         56,
         17,
         56,
         -57,
         -48,
         43,
         -9,
         -45,
         90,
         -84,
         4,
         -37,
         51,
         -77,
         76,
         17,
         -20,
         -58
      };
      _b_caaf73[126] = new byte[]{39, -88, 45, -95, 27, -2, -46, -12, 14, 121, 98, -79, 24, 122, -118, -121, -42, 90, 1, 61, 36, 100};
      _b_caaf73[127] = new byte[]{-9, -32, 81, -11, 44, 34, -93, -68, 43, -13};
      _b_caaf73[128] = new byte[]{
         -105,
         11,
         -36,
         98,
         -85,
         12,
         34,
         14,
         -66,
         -122,
         -110,
         66,
         -88,
         -121,
         122,
         113,
         102,
         -95,
         0,
         -111,
         -5,
         -53,
         -53,
         -124,
         -65,
         8,
         35,
         -8,
         57,
         -120,
         119,
         -9,
         97,
         -121,
         -36,
         77,
         -85,
         1,
         34,
         12,
         -66,
         -117,
         -110,
         69,
         88,
         -25,
         25,
         -45,
         102,
         -86,
         -16,
         -15,
         -108,
         -104
      };
      _b_caaf73[129] = new byte[]{
         30,
         -14,
         -109,
         -64,
         34,
         -85,
         108,
         -106,
         55,
         47,
         -35,
         -32,
         33,
         43,
         52,
         -30,
         -17,
         1,
         -66,
         96,
         28,
         1,
         -42,
         78,
         85,
         -10,
         8,
         7,
         18,
         -44,
         80,
         58,
         -118,
         64,
         -10,
         -113,
         79,
         -49,
         63,
         -57,
         108
      };
      _b_caaf73[130] = new byte[]{7, 31, -2, -48, -36, -35, 23, -110, -47, 12, -76, -46};
      _b_caaf73[131] = new byte[]{
         -34,
         -13,
         2,
         -113,
         -30,
         -1,
         -3,
         -39,
         -9,
         123,
         77,
         -97,
         -31,
         119,
         -92,
         -100,
         46,
         101,
         47,
         46,
         -35,
         110,
         -73,
         105,
         -2,
         -16,
         -10,
         20,
         79,
         -127,
         -3,
         117,
         64,
         20,
         97,
         -63,
         -79,
         -101,
         -84,
         -119,
         -105,
         31,
         26,
         -56,
         -119,
         30,
         -5,
         62,
         -68,
         -89,
         -117,
         -60,
         94,
         -75,
         -46,
         -49,
         33,
         78,
         60,
         -73
      };
      _b_caaf73[132] = new byte[]{22, 47, 89, 6, -49, -74, -96};
      _b_caaf73[133] = new byte[]{0, -51, 17, -79};
      _b_caaf73[134] = new byte[]{-113, -125, -53, 82, 67};
   }

   private static void _str_chunk_13() {
      _b_caaf73[135] = new byte[]{
         -93,
         30,
         32,
         55,
         105,
         -69,
         -33,
         66,
         124,
         57,
         110,
         52,
         107,
         10,
         -121,
         49,
         -91,
         36,
         12,
         -128,
         87,
         26,
         101,
         -104,
         31,
         -48,
         74,
         -115,
         -51,
         -59,
         -18,
         -20,
         -54,
         80,
         113,
         88,
         59,
         -33,
         -68,
         16,
         20,
         90,
         49
      };
      _b_caaf73[136] = new byte[]{89, 20, -90, -115, -103, -121, 91};
      _b_caaf73[137] = new byte[]{
         64,
         34,
         -81,
         -8,
         -117,
         -77,
         81,
         -79,
         -97,
         0,
         -31,
         -11,
         -119,
         9,
         9,
         -64,
         71,
         45,
         -126,
         115,
         -76,
         35,
         -21,
         102,
         -3,
         -43,
         -59,
         72,
         27,
         -7,
         97,
         41,
         16,
         109,
         -51,
         -99,
         -17,
         -30,
         1
      };
      _b_caaf73[138] = new byte[]{
         31, -123, -122, 36, -43, 38, 121, 88, -64, -90, -55, 26, -42, -92, 33, 35, 24, -118, 91, -61, -119, -31, -94, -42, -54, 35, 114
      };
      _b_caaf73[139] = new byte[]{
         -91,
         55,
         126,
         -65,
         110,
         -104,
         -128,
         -7,
         123,
         29,
         48,
         -66,
         109,
         31,
         -40,
         -116,
         83,
         87,
         62,
         98,
         49,
         97,
         106,
         118,
         75,
         -94,
         -127,
         11,
         -1,
         34,
         -43,
         6,
         -91,
         38,
         127,
         -113,
         110,
         -102,
         -127,
         -57,
         122,
         34,
         48,
         -65,
         108,
         39,
         -39,
         -72
      };
      _b_caaf73[140] = new byte[]{
         -28, -109, -61, 12, -40, -31, -53, -73, -51, 110, 123, -54, -37, 105, -110, -5, 20, 65, 25, 74, -26, 66, 112, 92, -82, -119, -81, 44, 24, -15
      };
      _b_caaf73[141] = new byte[]{
         55,
         118,
         -18,
         93,
         11,
         113,
         16,
         63,
         31,
         -55,
         -96,
         120,
         8,
         -1,
         72,
         76,
         -57,
         -26,
         -62,
         -54,
         53,
         -46,
         -85,
         -42,
         125,
         29,
         116,
         -93,
         59,
         5,
         33,
         -89,
         -92,
         -111,
         -121,
         19,
         90,
         30,
         66,
         91,
         124,
         -101,
         -56,
         27,
         90,
         -102,
         44,
         28,
         -84,
         -127,
         -98,
         -82,
         88,
         -73,
         -59,
         75,
         -98,
         -107,
         -124,
         -57,
         -102,
         5,
         32,
         -89,
         -85,
         -112,
         -67,
         18,
         102,
         31,
         116
      };
      _b_caaf73[142] = new byte[]{-70, -61, -92, -69, -122, -110, 90, -39, -110, 42, -22, -98, -123, 28, 2, -86, 74, 7, -120, 32, -71, 6, -32, 1};
      _b_caaf73[143] = new byte[]{-99, -54, 46, -27, 71, 72, -48, -11};
      _b_caaf73[144] = new byte[]{-92, 77};
   }

   private static void _str_chunk_14() {
      _b_caaf73[145] = new byte[]{
         -43,
         -101,
         11,
         -17,
         -23,
         -61,
         -11,
         -117,
         -3,
         115,
         68,
         -15,
         -22,
         65,
         -84,
         -51,
         37,
         92,
         -41,
         23,
         -74,
         15,
         29,
         2,
         -5,
         -52,
         -12,
         126,
         123,
         76,
         -96,
         124,
         34,
         115,
         11,
         -60,
         -23,
         -56,
         -11,
         -119,
         -4,
         79,
         69,
         -58,
         -22,
         78,
         -84,
         -53,
         -43,
         56,
         118,
         22,
         -121,
         14,
         46,
         2,
         -8,
         -51,
         -62
      };
      _b_caaf73[146] = new byte[]{44, -46, -62, 67, 17, -67, 60, 40, 5, 14, -116, 104, 19, 10};
      _b_caaf73[147] = new byte[]{
         71,
         103,
         -70,
         -83,
         123,
         107,
         69,
         -10,
         110,
         -25,
         -11,
         -76,
         121,
         -39,
         28,
         -67,
         -74,
         -64,
         -105,
         12,
         -75,
         -90,
         -107,
         -74,
         13,
         9,
         32,
         91,
         -70,
         69,
         16,
         8,
         -80,
         -48,
         -70,
         -127,
         123,
         103,
         68,
         -52,
         110,
         -22,
         -12,
         -117
      };
      _b_caaf73[148] = new byte[]{-10, 32, -51, -19, 58};
      _b_caaf73[149] = new byte[]{17, -69, -116, -104, -44, 38, 116, -51, -55, -79, -105, -117, -33, -74, 43, -114};
      _b_caaf73[150] = new byte[]{102, 59, -31, -13, 90, 98, 30, -101, 79, -31, -81, -17, 88, -46, -84, 124, 96, 46};
      _b_caaf73[151] = new byte[]{-53};
      _b_caaf73[152] = new byte[]{34, 123, 120, 106, -24, -11, -36, 11, -115, 4, 52, 62, -19, 48};
      _b_caaf73[153] = new byte[]{
         -106,
         -98,
         70,
         -12,
         -86,
         -63,
         -71,
         -95,
         -66,
         119,
         9,
         -31,
         -87,
         74,
         -31,
         -34,
         102,
         84,
         106,
         109,
         100,
         9,
         107,
         -32,
         -36,
         -92,
         -36,
         6,
         106,
         -34,
         -19,
         101,
         97,
         126,
         71,
         -20,
         -86,
         -49,
         -72,
         -101,
         -65,
         65,
         8,
         -44,
         -88,
         116,
         -32,
         -20,
         -106,
         62,
         5,
         5,
         -15,
         8,
         83,
         16,
         -71,
         -53,
         -69,
         109,
         10,
         -69,
         -114,
         13,
         48,
         46,
         21,
         -71,
         -52,
         -95,
         -35,
         -16,
         -46,
         36,
         83,
         79
      };
      _b_caaf73[154] = new byte[]{14, 47, -119, -82, -114};
      _b_caaf73[155] = new byte[]{-75};
      _b_caaf73[156] = new byte[]{-114, 116, 9, -22, 74, -26, -30, -78, 81, 127, 93, -12, 0, 97, -88, -24, -105, 98, 61, 86, 116, 89, 21, 65, 50, -120, -126};
      _b_caaf73[157] = new byte[]{-23, 77, -44, -105, 54, -35};
      _b_caaf73[158] = new byte[]{-35, 112, -29, 53, 0};
   }

   private static void _str_chunk_15() {
      _b_caaf73[159] = new byte[]{3, 95, -80, -57, -57, -51, 91, -97, -36, 84, -28, -39, -115, 81, 10, -40, 65, 71, -127, 104, -5};
      _b_caaf73[160] = new byte[]{-102, -107, 111};
      _b_caaf73[161] = new byte[]{-127, 30, 39, 3, 69, -116, -52, 91, 94, 21, 115, 29, 15, 11, -122, 1, -104, 8, 19, -65, 123, 51, 59, -90, 58, -14, -90};
      _b_caaf73[162] = new byte[]{22, 28, -49, -97, -59, -104};
      _b_caaf73[163] = new byte[]{-24, 123, -110, 46, 63, -95};
      _b_caaf73[164] = new byte[]{110, 121, 87, -40, -80};
      _b_caaf73[165] = new byte[]{-116, 12, 29, 118, 95, -104};
      _b_caaf73[166] = new byte[]{-19, 76, 60, 16, 123, -59, -101, 91, 115, 88, 107, 24, 100, 80};
      _b_caaf73[167] = new byte[]{-47, -121, -117, -75, 21, 21, 96, -19, 14, -116, -33, -85, 95, -121, 46, -69, -48, -116, -2, 31, 56, -82, -56, 13};
      _b_caaf73[168] = new byte[]{-26, 23, -78, 92, 61};
      _b_caaf73[169] = new byte[]{12, 122, 74, -6, -41, -72};
      _b_caaf73[170] = new byte[]{60, -76, 9, -122};
      _b_caaf73[171] = new byte[]{98, 67, -40, 38};
      _b_caaf73[172] = new byte[]{-35, -7, -127, -50, 25, 107, 106, -106, 2, -14, -43, -48, 83, -7, 36, -64, -36, -14, -12};
      _b_caaf73[173] = new byte[]{-20, -4, -94, 107, 44, 111, 95, 126};
   }

   private static void _str_chunk_16() {
      _b_caaf73[174] = new byte[]{
         -92,
         -119,
         -45,
         -3,
         -103,
         -28,
         45,
         -109,
         -115,
         92,
         -100,
         -24,
         107,
         49,
         27,
         -79,
         58,
         43,
         -101,
         2,
         -12,
         28,
         -12,
         22,
         -117,
         -33,
         25,
         107,
         62,
         -82,
         28,
         10,
         55,
         58,
         -66,
         -65,
         -16,
         -75,
         114,
         6,
         -115,
         88,
         -100,
         -26,
         -102,
         99,
         116,
         -44,
         84,
         65,
         -1,
         104,
         -90,
         114,
         104
      };
      _b_caaf73[175] = new byte[]{
         8,
         -23,
         -117,
         93,
         52,
         -74,
         116,
         9,
         32,
         0,
         -59,
         124,
         54,
         3,
         -36,
         30,
         -87,
         73,
         -58,
         -84,
         90,
         126,
         -96,
         -71,
         26,
         -68,
         116,
         -59,
         -103,
         50,
         -48,
         91,
         76,
         -6,
         46,
         -87,
         -112,
         116,
         -52,
         -4,
         -98,
         -20,
         53,
         -70,
         -126,
         -9,
         -119,
         -65
      };
      _b_caaf73[176] = new byte[]{
         -12,
         -115,
         66,
         -67,
         -56,
         -43,
         76,
         -72,
         -114,
         52,
         104,
         -8,
         -85,
         53,
         -114,
         -2,
         106,
         46,
         63,
         77,
         -86,
         -24,
         6,
         8,
         -66,
         -76,
         -39,
         113,
         9,
         -6,
         -23,
         37,
         2,
         83,
         66,
         -104,
         -55,
         -30,
         -67,
         -27,
         45,
         -105,
         -71,
         92,
         110,
         -107,
         27,
         87,
         -71,
         -109,
         -112
      };
      _b_caaf73[177] = new byte[]{87, -100, -98, -10, -121, 25, 115, -72, -43, -127, -63, -7, -103, -109, 63, -8, 15, -117, -87, 83, -67, -66, -63, 79};
      _b_caaf73[178] = new byte[]{
         -125,
         15,
         -14,
         118,
         -65,
         87,
         12,
         24,
         -86,
         -43,
         -68,
         84,
         -67,
         -30,
         85,
         95,
         -125,
         -86,
         -79,
         -119,
         -47,
         -99,
         -46,
         -100,
         -99,
         95,
         0,
         -32,
         21,
         46,
         8,
         113,
         117,
         -33,
         -14,
         95,
         -66,
         106,
         -4,
         -117,
         28
      };
      _b_caaf73[179] = new byte[]{
         124, 74, 78, 110, 71, 100, 87, -67, 83, -45, -26, -52, 69, -41, -2, -103, -35, -83, -32, 43, 40, -102, -119, 63, 87, -88, -59, -69, 120
      };
      _b_caaf73[180] = new byte[]{106, 107, 97, 103, -96, -28, -97, 37, -76, 95};
      _b_caaf73[181] = new byte[]{-52, -120, 88, -125, 7, 61, -90, -54, 18, -72, 22, -115, 4, -79};
   }

   private static void _str_chunk_17() {
      _b_caaf73[182] = new byte[]{
         -85,
         -31,
         -17,
         15,
         -105,
         -65,
         17,
         97,
         -126,
         61,
         -95,
         45,
         -107,
         10,
         72,
         38,
         -85,
         66,
         -87,
         -15,
         -57,
         117,
         -63,
         -28,
         -119,
         -74,
         34,
         -103,
         50,
         -58,
         21,
         -7,
         15,
         83,
         -115,
         77,
         -7,
         45
      };
      _b_caaf73[183] = new byte[]{35};
      _b_caaf73[184] = new byte[]{
         29,
         32,
         -66,
         -59,
         33,
         34,
         65,
         -105,
         -60,
         -51,
         -110,
         -120,
         121,
         -51,
         76,
         -113,
         -125,
         -42,
         -10,
         61,
         127,
         17,
         -5,
         69,
         87,
         67,
         36,
         58,
         -31,
         59,
         20,
         108,
         -21,
         -81,
         -65,
         -45,
         33,
         44,
         -80,
         62,
         -126,
         -51,
         -98,
         -120,
         112,
         -52,
         117,
         -113,
         -120,
         -42,
         -1,
         61,
         127,
         23,
         28,
         -42
      };
      _b_caaf73[185] = new byte[]{
         -112,
         6,
         118,
         47,
         -83,
         106,
         -120,
         76,
         -71,
         -38,
         57,
         51,
         -81,
         -37,
         -48,
         61,
         97,
         -4,
         90,
         -68,
         -109,
         -51,
         -61,
         -56,
         -117,
         81,
         -66,
         -75,
         60,
         32,
         -67,
         -43,
         11,
         -76,
         30,
         97,
         -6,
         58,
         -24
      };
      _b_caaf73[186] = new byte[]{
         -70,
         15,
         46,
         -77,
         -122,
         88,
         -48,
         -18,
         -109,
         -45,
         97,
         -103,
         -124,
         -24,
         -120,
         -107,
         74,
         -52,
         3,
         33,
         72,
         -102,
         58,
         106,
         -94,
         88,
         -28,
         22,
         38,
         41,
         -24,
         119,
         36,
         -68,
         120,
         -62,
         -26
      };
      _b_caaf73[187] = new byte[]{-59, 40, -27, -43, -8, 19, 26, -67, -20, -91, -85, -63, -6, -84, 67, -4, 53, -66, 57, -18, 113};
      _b_caaf73[188] = new byte[]{123, -91, 59, -7, -79, 43, -108};
      _b_caaf73[189] = new byte[]{
         -7, 120, -108, -70, -59, 116, 107, -31, -48, -8, -37, -93, -57, -58, 50, -86, 8, -33, -71, 27, 11, -71, -77, -95, -77, 19, 14, 79, 4, 91, 62, 30
      };
      _b_caaf73[190] = new byte[]{123, 85, 74, 9, -79, -39, -75, 119, -92, 92, 5, 51};
      _b_caaf73[191] = new byte[]{31, 11, -67, -114, -45, -120};
      _b_caaf73[192] = new byte[]{
         125,
         103,
         -5,
         -36,
         64,
         10,
         4,
         -123,
         84,
         -79,
         -75,
         -8,
         66,
         -65,
         -84,
         -112,
         -34,
         -59,
         -77,
         35,
         31,
         -14,
         -43,
         54,
         82,
         48,
         12,
         75,
         -31,
         -80,
         80,
         66,
         -117,
         -77,
         11,
         -97,
         43,
         90,
         107,
         -42,
         57,
         -33,
         -31,
         -105,
         42,
         -33,
         63,
         -111,
         -19,
         59
      };
   }

   private static void _str_chunk_18() {
      _b_caaf73[193] = new byte[]{
         111,
         -56,
         -77,
         33,
         -91,
         108,
         77,
         108,
         -80,
         -27,
         -4,
         19,
         -89,
         -35,
         -27,
         127,
         13,
         -106,
         -16,
         -51,
         -16,
         -95,
         -111,
         -40,
         -74,
         99,
         69,
         85,
         100,
         66,
         25,
         -86,
         111,
         -29,
         -78,
         20,
         -92,
         89,
         76,
         94,
         -80,
         -19,
         -3,
         43,
         -89,
         -48,
         -27,
         -98,
         91,
         -58,
         -35,
         44,
         121,
         73,
         7,
         -39,
         -126,
         99,
         64,
         -91,
         9,
         19,
         123,
         -60,
         1,
         -121,
         -39,
         113,
         -53,
         9,
         46,
         -56,
         -80,
         -20,
         -4,
         28,
         -90,
         -21,
         -27,
         127,
         3,
         -106,
         -2,
         -51,
         -7,
         -96,
         -84,
         -39,
         -124,
         99,
         77,
         -91,
         15,
         -17,
         -23,
         -60,
         1,
         -121,
         -45,
         112,
         -11,
         9,
         44,
         57,
         -30,
         -115,
         -111,
         121,
         -56,
         -116,
         118,
         127,
         7,
         102,
         -97,
         -100,
         -101,
         -54,
         -9,
         -67,
         -46,
         59,
         40,
         -59,
         -107,
         19,
         113,
         52,
         111,
         -24,
         -78,
         20,
         -92,
         89,
         76,
         93,
         -80,
         -32,
         -4,
         23,
         -89,
         -35,
         21,
         17,
         105,
         -12,
         110,
         -52,
         -54,
         -96,
         -91,
         -39,
         -125,
         99,
         70,
         -91,
         15,
         -19
      };
      _b_caaf73[194] = new byte[]{
         -53, -89, -51, 101, 15, 53, 38, 61, 20, -84, -103, 123, 69, -78, 108, 103, -46, -79, -7, -39, 49, -118, -47, -39, 108, 72, 69, -67, -48
      };
      _b_caaf73[195] = new byte[]{-22};
      _b_caaf73[196] = new byte[]{
         -34,
         -15,
         24,
         118,
         20,
         88,
         -26,
         57,
         1,
         -47,
         87,
         78,
         23,
         -35,
         79,
         27,
         -114,
         -94,
         81,
         -88,
         65,
         -107,
         51,
         -67,
         7,
         -89,
         -125,
         -105,
         -44,
         79,
         -78,
         -16,
         -34,
         -40,
         24,
         122,
         -28,
         61,
         -114,
         93,
         106,
         -71,
         62,
         -20,
         5,
         -61,
         -65,
         116,
         -39,
         -16,
         52,
         -60,
         42,
         -16,
         93,
         -48,
         98,
         55,
         -112,
         -85,
         42
      };
   }

   private static void _str_chunk_19() {
      _b_caaf73[197] = new byte[]{
         -87,
         57,
         -82,
         -91,
         99,
         -86,
         81,
         -45,
         118,
         34,
         17,
         -2,
         4,
         67,
         102,
         -8,
         -60,
         89,
         -27,
         74,
         48,
         110,
         -118,
         -81,
         21,
         -51,
         52,
         121,
         -94,
         -114,
         5,
         31,
         89,
         72,
         -63,
         -9,
         49,
         54,
         -80,
         79,
         118,
         38,
         -31,
         -112,
         -112,
         -94,
         -8,
         24,
         79,
         -71,
         115,
         -86,
         -67,
         -114,
         26,
         -65,
         -11,
         76,
         -59,
         -62,
         67,
         60,
         -6
      };
      _b_caaf73[198] = new byte[]{-93, 98, 35, -35, 103, -16, -56, -123, 124, 105, 119, -61, 45};
      _b_caaf73[199] = new byte[]{-115, 27, -58, 109, 15};
      _b_caaf73[200] = new byte[]{-81, 29, -120, 8, 106, -118};
      _b_caaf73[201] = new byte[]{-110, -66, 89, -70, 27, 37, -84, -1, 2, -17, 26, -77, 1, -92};
      _b_caaf73[202] = new byte[]{10, 75, 1, 88, -40, -63, -85, 17, -43, 84, 94, 94, -33, 72, -90, 70, 66, 93, 56, -28, -4, 121, 66, -3};
      _b_caaf73[203] = new byte[]{-118, 103, 63, -26, 3, -5, -41, -83, 8};
      _b_caaf73[204] = new byte[]{-80, 2, -32, -105, 53, -127, 29};
      _b_caaf73[205] = new byte[]{-117, -105, -72, 53, 85};
      _b_caaf73[206] = new byte[]{-112, -16, 102, -34, 90, 127};
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void _native_api_84(Player var1) {
      switch ((259 * 260 & 1) != 0 ? -423901661 : 658521604) {
         case -423901661:
            throw null;
         case 658521604:
            switch (!_jvm_bridge_127(this, var1) ? -561756037 : -1890877702) {
               case -1890877702:
                  _jvm_bridge_128(this.module, var1);
                  _jvm_bridge_129(this, var1);
                  Inventory var2 = _jvm_bridge_130(this, _str_4431fb(0, 990925009), _str_4431fb(1, -1522979521));
                  <unknown> var10003;
                  ((Object[])var10003_1)[-1956629124 ^ -1956629124] = (<unknown>)_str_4431fb(2, 123856293);
                  ((Object[])var10003_1)[807433701 ^ 807433700] = (<unknown>)"";

                  String[] var29 = new String[(154040219 ^ -154040216) + ((154040219 & -154040216) << 1)];
                  int var10005 = (225552282 ^ -225552280) + ((225552282 & -225552280) << 1);
                  String var5 = switch (_jvm_bridge_131(this.module) ? 2031544176 : -45566177) {
                     case -45566177 -> _str_4431fb(4, 1137903900);
                     case 2031544176 -> {
                        yield _str_4431fb(3, -508961944);
                        switch (-442359282) {
                           case -442359282:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  };
                  var29[var10005] = _str_4431fb(5, 739973512) + var5;
                  _jvm_bridge_132(this, var2, "", var29);
                  ItemStack var3 = var2.getItem(73744315 ^ 73744319);
                  ItemMeta var4 = var3.getItemMeta();
                  var4.displayName(_jvm_bridge_133());
                  var3.setItemMeta(var4);
                  int var10001 = (178400915 ^ -178400895) + ((178400915 & -178400895) << 1);
                  Material var10 = Material.ENDER_CHEST;
                  String var10004 = _str_4431fb(6, -1908198499);
                  String var19 = _str_4431fb(7, 1754029225);
                  String[] var24 = new String[-1295774045 ^ -1295774041];
                  var24[(184582191 ^ -184582191) + ((184582191 & -184582191) << 1)] = _str_4431fb(8, -894143422);
                  var24[-223527619 + 223527620] = _str_4431fb(9, -1258487933);
                  var24[(92817196 ^ -92817194) + ((92817196 & -92817194) << 1)] = "";
                  var24[(24872596 ^ -24872593) + ((24872596 & -24872593) << 1)] = _str_4431fb(10, 354790932);
                  var2.setItem(var10001, _jvm_bridge_134(this, var10, var10004, var19, var24));
                  var10001 = (47150186 ^ -47150164) + ((47150186 & -47150164) << 1);
                  Material var11 = Material.COMPARATOR;
                  var10004 = _str_4431fb(11, -143761205);
                  String var20 = _str_4431fb(12, 1368879122);
                  var24 = new String[(214678320 ^ -214678316) + ((214678320 & -214678316) << 1)];
                  var24[-656835253 ^ -656835253] = _str_4431fb(13, 870245729);
                  var24[(116810337 ^ -116810336) + ((116810337 & -116810336) << 1)] = _str_4431fb(14, -1677233935);
                  var24[(94755171 ^ -94755169) + ((94755171 & -94755169) << 1)] = "";
                  var24[(221923388 ^ -221923385) + ((221923388 & -221923385) << 1)] = _str_4431fb(15, 2119227285);
                  var2.setItem(var10001, _jvm_bridge_135(this, var11, var10004, var20, var24));
                  var10001 = (191606388 ^ -191606364) + ((191606388 & -191606364) << 1);
                  Material var12 = Material.ENCHANTED_BOOK;
                  var10004 = _str_4431fb(16, -663139835);
                  String var21 = _str_4431fb(17, -1163820511);
                  var24 = new String[-153874172 + 153874176];
                  var24[-33991080 + 33991080] = _str_4431fb(18, 619319254);
                  var24[-5160108 + 5160109] = _str_4431fb(19, -2062381056);
                  var24[(187399495 ^ -187399493) + ((187399495 & -187399493) << 1)] = "";
                  var24[-155401581 + 155401584] = _str_4431fb(20, 1733984514);
                  var2.setItem(var10001, _jvm_bridge_136(this, var12, var10004, var21, var24));
                  var10001 = (106837956 ^ -106837926) + ((106837956 & -106837926) << 1);
                  Material var13 = Material.FIREWORK_ROCKET;
                  var10004 = _str_4431fb(21, -1048302351);
                  String var22 = _str_4431fb(22, -1546916194);
                  var24 = new String[-168980812 + 168980816];
                  var24[(92863668 ^ -92863668) + ((92863668 & -92863668) << 1)] = _str_4431fb(23, 234168133);
                  var24[-169368005 + 169368006] = _str_4431fb(24, -297990714);
                  var24[-253561758 + 253561760] = "";
                  var24[(81608198 ^ -81608195) + ((81608198 & -81608195) << 1)] = _str_4431fb(25, 1214599289);
                  var2.setItem(var10001, _jvm_bridge_137(this, var13, var10004, var22, var24));
                  var10001 = 25606823 ^ 25606791;
                  Material var14 = Material.WRITABLE_BOOK;
                  var10004 = _str_4431fb(26, 716045537);
                  String var23 = _str_4431fb(27, -1797894165);
                  var24 = new String[-10881508 + 10881512];
                  var24[-66099084 + 66099084] = _str_4431fb(28, 1964968269);
                  var24[(223584567 ^ -223584566) + ((223584567 & -223584566) << 1)] = _str_4431fb(29, -683163132);
                  var24[-119476965 + 119476967] = "";
                  var24[1311797074 ^ 1311797073] = _str_4431fb(30, -1315953494);
                  var2.setItem(var10001, _jvm_bridge_138(this, var14, var10004, var23, var24));
                  var1.openInventory(var2);
                  return;
               case -561756037:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_85(Player var1) {
      switch ((8494 * 8495 & 1) != 0 ? -1979166402 : 1756178476) {
         case -1979166402:
            throw null;
         case 1756178476:
            Inventory var2 = _jvm_bridge_139(this, _str_4431fb(31, 330914235), _str_4431fb(7, 1754029225));
            String var10002 = _str_4431fb(32, -35566809);
            String[] var10003 = new String[-47193146 + 47193147];
            int var10005 = (8591711 ^ -8591711) + ((8591711 & -8591711) << 1);
            String var3 = var1.getName();
            var10003[var10005] = _str_4431fb(33, 1579840029) + var3;
            _jvm_bridge_140(this, var2, var10002, var10003);
            int var10001 = -268116862 + 268116882;
            Material var7 = Material.NAME_TAG;
            String var10004 = _str_4431fb(34, 944927447);
            String var14 = _str_4431fb(35, -1701117339);
            String[] var10006 = new String[-39462753 + 39462756];
            var10006[231440684 ^ 231440684] = _str_4431fb(36, 79901409);
            var10006[(194911467 ^ -194911466) + ((194911467 & -194911466) << 1)] = "";
            var10006[-39130099 + 39130101] = _str_4431fb(37, -452185112);
            var2.setItem(var10001, _jvm_bridge_141(this, var7, var10004, var14, var10006));
            var10001 = -932867631 ^ -932867641;
            Material var8 = Material.SUNFLOWER;
            var10004 = _str_4431fb(38, 1194603765);
            String var15 = _str_4431fb(39, 561801963);
            var10006 = new String[-34681156 + 34681159];
            var10006[-1608746341 ^ -1608746341] = _str_4431fb(40, -2086343274);
            var10006[(201956603 ^ -201956602) + ((201956603 & -201956602) << 1)] = "";
            var10006[(132849715 ^ -132849713) + ((132849715 & -132849713) << 1)] = _str_4431fb(41, 1844325234);
            var2.setItem(var10001, _jvm_bridge_142(this, var8, var10004, var15, var10006));
            var10001 = 1328526433 ^ 1328526457;
            Material var9 = Material.AMETHYST_SHARD;
            var10004 = _str_4431fb(42, -837353026);
            String var16 = _str_4431fb(43, -1470137995);
            var10006 = new String[-1409153955 ^ -1409153954];
            var10006[821341697 ^ 821341697] = _str_4431fb(40, -2086343274);
            var10006[(265921544 ^ -265921543) + ((265921544 & -265921543) << 1)] = "";
            var10006[2084355167 ^ 2084355165] = _str_4431fb(44, 176692556);
            var2.setItem(var10001, _jvm_bridge_143(this, var9, var10004, var16, var10006));
            var10001 = -162237548 + 162237579;
            Material var10 = Material.CHEST;
            var10004 = _str_4431fb(45, -187670607);
            String var17 = _str_4431fb(46, 1459148605);
            var10006 = new String[-1548748033 ^ -1548748036];
            var10006[(246034167 ^ -246034167) + ((246034167 & -246034167) << 1)] = _str_4431fb(47, 924908076);
            var10006[-105892658 + 105892659] = "";
            var10006[-87421877 + 87421879] = _str_4431fb(48, -1855346871);
            var2.setItem(var10001, _jvm_bridge_144(this, var10, var10004, var17, var10006));
            _jvm_bridge_145(this, var2, _str_4431fb(1, -1522979521));
            var1.openInventory(var2);
            return;
         default:
            throw null;
      }
   }

   private List<String> _native_api_86() {
      switch ((4288 * 4289 & 1) != 0 ? 437248383 : 1640528089) {
         case 437248383:
            throw null;
         case 1640528089:
            ConfigurationSection var1 = this.plugin
               .getConfig()
               .getConfigurationSection(
                  new String(
                     new char[]{
                        (char)('띕' ^ '뜥'),
                        (char)(10517 ^ 10599),
                        (char)('턿' ^ '텖'),
                        (char)(6757 ^ 6675),
                        (char)('뜣' ^ '띊'),
                        (char)('\ue2de' ^ '\ue2b2'),
                        (char)(22904 ^ 22813),
                        (char)('\udb8d' ^ '\udbea'),
                        (char)(21092 ^ 20993),
                        (char)('\ue110' ^ '\ue163')
                     }
                  )
               );

            return switch (var1 == null ? 2051164345 : 271645262) {
               case 271645262 -> var1.getKeys((((186566102 ^ -186566102) + ((186566102 & -186566102) << 1)) != 0))
               .stream()
               .filter(_jvm_bridge_146())
               .toList();
               case 2051164345 -> {
                  yield List.of();
                  switch (1588146898) {
                     case 1588146898:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private List<String> _native_api_87() {
      switch ((8099 * 8100 & 1) != 0 ? 2050021283 : -1741569473) {
         case -1741569473:
            return this.plugin
               .getConfig()
               .getStringList(new String(new char[]{(char)('즏' ^ '짤'), (char)('阑' ^ '陸'), (char)('룒' ^ '뢦'), (char)(8363 ^ 8408)}))
               .stream()
               .filter(_jvm_bridge_147())
               .distinct()
               .toList();
         case 2050021283:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_88(Player var1, String var2, int var3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.struct.gen.VarType.isSuperset(org.jetbrains.java.decompiler.struct.gen.VarType)" because "t1" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:666)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:597)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:597)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:597)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:597)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:597)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:597)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:597)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:597)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:597)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.mergeVars(VarDefinitionHelper.java:546)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.setVarDefinitions(VarDefinitionHelper.java:245)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarProcessor.setVarDefinitions(VarProcessor.java:53)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:422)
      //
      // Bytecode:
      // 000: ldc_w 6242
      // 003: ldc_w 6243
      // 006: imul
      // 007: ldc_w 1
      // 00a: iand
      // 00b: ifeq 014
      // 00e: ldc_w -1029696575
      // 011: goto 017
      // 014: ldc_w -1595169271
      // 017: lookupswitch 25 2 -1595169271 29 -1029696575 27
      // 030: aconst_null
      // 031: athrow
      // 032: aconst_null
      // 033: athrow
      // 034: aload 2
      // 035: ldc_w 46
      // 038: ldc_w 1459148605
      // 03b: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 03e: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 041: ifeq 04a
      // 044: ldc_w -1915614754
      // 047: goto 04d
      // 04a: ldc_w -253457186
      // 04d: lookupswitch 27 2 -1915614754 29 -253457186 57
      // 068: aconst_null
      // 069: athrow
      // 06a: aload 0
      // 06b: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._jvm_bridge_148 (Lt/me/bruhstudio/bruhtriton/master/AdminMenus;)Ljava/util/List;
      // 06e: ldc_w -1903831528
      // 071: lookupswitch 19 1 -1903831528 25
      // 084: aconst_null
      // 085: athrow
      // 086: aload 0
      // 087: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._jvm_bridge_149 (Lt/me/bruhstudio/bruhtriton/master/AdminMenus;)Ljava/util/List;
      // 08a: astore 4
      // 08c: iload 3
      // 08d: aload 4
      // 08f: invokeinterface java/util/List.size ()I 1
      // 094: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._jvm_bridge_150 (II)I
      // 097: istore 5
      // 099: aload 2
      // 09a: ldc_w 17
      // 09d: ldc_w -1163820511
      // 0a0: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 0a3: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0a6: istore 6
      // 0a8: aload 0
      // 0a9: iload 6
      // 0ab: ifeq 0b4
      // 0ae: ldc_w 1368483912
      // 0b1: goto 0b7
      // 0b4: ldc_w -1951369858
      // 0b7: lookupswitch 25 2 -1951369858 59 1368483912 27
      // 0d0: aconst_null
      // 0d1: athrow
      // 0d2: ldc_w 49
      // 0d5: ldc_w 1938969592
      // 0d8: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 0db: ldc_w 1168062916
      // 0de: lookupswitch 18 1 1168062916 113
      // 0f0: aconst_null
      // 0f1: athrow
      // 0f2: aload 2
      // 0f3: ldc_w 46
      // 0f6: ldc_w 1459148605
      // 0f9: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 0fc: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0ff: ifeq 108
      // 102: ldc_w 1228690710
      // 105: goto 10b
      // 108: ldc_w -1528344910
      // 10b: lookupswitch 25 2 -1528344910 59 1228690710 27
      // 124: aconst_null
      // 125: athrow
      // 126: ldc_w 50
      // 129: ldc_w -572906300
      // 12c: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 12f: ldc_w 275220753
      // 132: lookupswitch 18 1 275220753 29
      // 144: aconst_null
      // 145: athrow
      // 146: ldc_w 51
      // 149: ldc_w -1107070714
      // 14c: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 14f: aload 2
      // 150: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._jvm_bridge_151 (Lt/me/bruhstudio/bruhtriton/master/AdminMenus;Ljava/lang/String;Ljava/lang/String;)Lorg/bukkit/inventory/Inventory;
      // 153: astore 7
      // 155: aload 0
      // 156: aload 7
      // 158: iload 6
      // 15a: ifeq 163
      // 15d: ldc_w -96930002
      // 160: goto 166
      // 163: ldc_w -2001395265
      // 166: lookupswitch 26 2 -2001395265 60 -96930002 28
      // 180: aconst_null
      // 181: athrow
      // 182: ldc_w 52
      // 185: ldc_w 407642920
      // 188: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 18b: ldc_w -213072218
      // 18e: lookupswitch 18 1 -213072218 29
      // 1a0: aconst_null
      // 1a1: athrow
      // 1a2: ldc_w 53
      // 1a5: ldc_w -93020464
      // 1a8: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 1ab: ldc_w 168842931
      // 1ae: ldc_w 168842930
      // 1b1: ixor
      // 1b2: anewarray 337
      // 1b5: dup
      // 1b6: ldc_w 497845780
      // 1b9: ldc_w 497845780
      // 1bc: ixor
      // 1bd: iload 6
      // 1bf: ifeq 1c8
      // 1c2: ldc_w 1759886514
      // 1c5: goto 1cb
      // 1c8: ldc_w -704559894
      // 1cb: lookupswitch 25 2 -704559894 59 1759886514 27
      // 1e4: aconst_null
      // 1e5: athrow
      // 1e6: ldc_w 54
      // 1e9: ldc_w 1690074533
      // 1ec: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 1ef: ldc_w 541053279
      // 1f2: lookupswitch 18 1 541053279 29
      // 204: aconst_null
      // 205: athrow
      // 206: ldc_w 55
      // 209: ldc_w -958038634
      // 20c: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 20f: aastore
      // 210: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._jvm_bridge_152 (Lt/me/bruhstudio/bruhtriton/master/AdminMenus;Lorg/bukkit/inventory/Inventory;Ljava/lang/String;[Ljava/lang/String;)V
      // 213: ldc_w -2952360
      // 216: ldc_w 2952360
      // 219: iadd
      // 21a: istore 8
      // 21c: iload 8
      // 21e: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._jvm_bridge_153 ()[I
      // 221: arraylength
      // 222: if_icmpge 22b
      // 225: ldc_w 1122177796
      // 228: goto 22e
      // 22b: ldc_w 1897874281
      // 22e: lookupswitch 26 2 1122177796 28 1897874281 1048
      // 248: aconst_null
      // 249: athrow
      // 24a: iload 5
      // 24c: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._jvm_bridge_154 ()[I
      // 24f: arraylength
      // 250: imul
      // 251: iload 8
      // 253: iadd
      // 254: aload 4
      // 256: invokeinterface java/util/List.size ()I 1
      // 25b: if_icmpge 264
      // 25e: ldc_w 1435030783
      // 261: goto 267
      // 264: ldc_w -229541506
      // 267: lookupswitch 25 2 -229541506 991 1435030783 27
      // 280: aconst_null
      // 281: athrow
      // 282: aload 4
      // 284: iload 5
      // 286: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._jvm_bridge_155 ()[I
      // 289: arraylength
      // 28a: imul
      // 28b: iload 8
      // 28d: iadd
      // 28e: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 293: checkcast java/lang/String
      // 296: astore 9
      // 298: aload 2
      // 299: ldc_w 46
      // 29c: ldc_w 1459148605
      // 29f: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 2a2: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 2a5: ifeq 2ae
      // 2a8: ldc_w -528833403
      // 2ab: goto 2b1
      // 2ae: ldc_w -1456421625
      // 2b1: lookupswitch 27 2 -1456421625 53 -528833403 29
      // 2cc: aconst_null
      // 2cd: athrow
      // 2ce: aload 9
      // 2d0: ldc_w -1875980402
      // 2d3: lookupswitch 17 1 -1875980402 74
      // 2e4: aconst_null
      // 2e5: athrow
      // 2e6: aload 0
      // 2e7: getfield t/me/bruhstudio/bruhtriton/master/AdminMenus.plugin Lorg/bukkit/plugin/java/JavaPlugin;
      // 2ea: invokevirtual org/bukkit/plugin/java/JavaPlugin.getConfig ()Lorg/bukkit/configuration/file/FileConfiguration;
      // 2ed: aload 9
      // 2ef: astore 11
      // 2f1: new java/lang/StringBuilder
      // 2f4: dup
      // 2f5: invokespecial java/lang/StringBuilder.<init> ()V
      // 2f8: ldc_w 56
      // 2fb: ldc_w -1490151940
      // 2fe: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 301: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 304: aload 11
      // 306: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 309: ldc_w 57
      // 30c: ldc_w 22441022
      // 30f: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 312: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 315: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 318: aload 9
      // 31a: invokevirtual org/bukkit/configuration/file/FileConfiguration.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 31d: astore 10
      // 31f: aload 7
      // 321: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._jvm_bridge_156 ()[I
      // 324: iload 8
      // 326: iaload
      // 327: aload 0
      // 328: aload 2
      // 329: ldc_w 46
      // 32c: ldc_w 1459148605
      // 32f: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 332: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 335: ifeq 33e
      // 338: ldc_w -1765578249
      // 33b: goto 341
      // 33e: ldc_w -1332250022
      // 341: lookupswitch 27 2 -1765578249 29 -1332250022 57
      // 35c: aconst_null
      // 35d: athrow
      // 35e: getstatic org/bukkit/Material.CHEST Lorg/bukkit/Material;
      // 361: ldc_w -1870512771
      // 364: lookupswitch 20 1 -1870512771 97
      // 378: aconst_null
      // 379: athrow
      // 37a: iload 6
      // 37c: ifeq 385
      // 37f: ldc_w -1170620010
      // 382: goto 388
      // 385: ldc_w -1705745398
      // 388: lookupswitch 28 2 -1705745398 58 -1170620010 30
      // 3a4: aconst_null
      // 3a5: athrow
      // 3a6: getstatic org/bukkit/Material.ENCHANTED_BOOK Lorg/bukkit/Material;
      // 3a9: ldc_w 996986794
      // 3ac: lookupswitch 20 1 996986794 25
      // 3c0: aconst_null
      // 3c1: athrow
      // 3c2: getstatic org/bukkit/Material.NAME_TAG Lorg/bukkit/Material;
      // 3c5: aload 10
      // 3c7: astore 11
      // 3c9: new java/lang/StringBuilder
      // 3cc: dup
      // 3cd: invokespecial java/lang/StringBuilder.<init> ()V
      // 3d0: ldc_w 58
      // 3d3: ldc_w -476133431
      // 3d6: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 3d9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 3dc: aload 11
      // 3de: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 3e1: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 3e4: iload 6
      // 3e6: ifeq 3ef
      // 3e9: ldc_w 1485761910
      // 3ec: goto 3f2
      // 3ef: ldc_w -1988549928
      // 3f2: lookupswitch 26 2 -1988549928 60 1485761910 28
      // 40c: aconst_null
      // 40d: athrow
      // 40e: ldc_w 59
      // 411: ldc_w 1304919323
      // 414: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 417: ldc_w -1403970831
      // 41a: lookupswitch 18 1 -1403970831 113
      // 42c: aconst_null
      // 42d: athrow
      // 42e: aload 2
      // 42f: ldc_w 46
      // 432: ldc_w 1459148605
      // 435: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 438: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 43b: ifeq 444
      // 43e: ldc_w 309344809
      // 441: goto 447
      // 444: ldc_w 1561824898
      // 447: lookupswitch 25 2 309344809 27 1561824898 59
      // 460: aconst_null
      // 461: athrow
      // 462: ldc_w 60
      // 465: ldc_w 772814797
      // 468: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 46b: ldc_w 1560094831
      // 46e: lookupswitch 18 1 1560094831 29
      // 480: aconst_null
      // 481: athrow
      // 482: ldc_w 61
      // 485: ldc_w -2009559962
      // 488: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 48b: aload 9
      // 48d: astore 12
      // 48f: astore 11
      // 491: new java/lang/StringBuilder
      // 494: dup
      // 495: invokespecial java/lang/StringBuilder.<init> ()V
      // 498: aload 11
      // 49a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 49d: aload 12
      // 49f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 4a2: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 4a5: ldc_w -1831336389
      // 4a8: ldc_w -1831336385
      // 4ab: ixor
      // 4ac: anewarray 337
      // 4af: dup
      // 4b0: ldc_w 121820809
      // 4b3: ldc_w -121820809
      // 4b6: ixor
      // 4b7: ldc_w 121820809
      // 4ba: ldc_w -121820809
      // 4bd: iand
      // 4be: ldc_w 1
      // 4c1: ishl
      // 4c2: iadd
      // 4c3: aload 9
      // 4c5: astore 11
      // 4c7: new java/lang/StringBuilder
      // 4ca: dup
      // 4cb: invokespecial java/lang/StringBuilder.<init> ()V
      // 4ce: ldc_w 62
      // 4d1: ldc_w 1784753999
      // 4d4: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 4d7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 4da: aload 11
      // 4dc: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 4df: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 4e2: aastore
      // 4e3: dup
      // 4e4: ldc_w 2136259946
      // 4e7: ldc_w 2136259947
      // 4ea: ixor
      // 4eb: iload 6
      // 4ed: ifeq 4f6
      // 4f0: ldc_w 1446704736
      // 4f3: goto 4f9
      // 4f6: ldc_w 1334288639
      // 4f9: lookupswitch 27 2 1334288639 145 1446704736 29
      // 514: aconst_null
      // 515: athrow
      // 516: aload 0
      // 517: getfield t/me/bruhstudio/bruhtriton/master/AdminMenus.plugin Lorg/bukkit/plugin/java/JavaPlugin;
      // 51a: invokevirtual org/bukkit/plugin/java/JavaPlugin.getConfig ()Lorg/bukkit/configuration/file/FileConfiguration;
      // 51d: aload 9
      // 51f: astore 11
      // 521: new java/lang/StringBuilder
      // 524: dup
      // 525: invokespecial java/lang/StringBuilder.<init> ()V
      // 528: ldc_w 56
      // 52b: ldc_w -1490151940
      // 52e: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 531: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 534: aload 11
      // 536: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 539: ldc_w 63
      // 53c: ldc_w -727076175
      // 53f: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 542: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 545: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 548: ldc_w 64
      // 54b: ldc_w -1227710198
      // 54e: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 551: invokevirtual org/bukkit/configuration/file/FileConfiguration.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 554: astore 11
      // 556: new java/lang/StringBuilder
      // 559: dup
      // 55a: invokespecial java/lang/StringBuilder.<init> ()V
      // 55d: ldc_w 65
      // 560: ldc_w 387593341
      // 563: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 566: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 569: aload 11
      // 56b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 56e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 571: ldc_w 476792258
      // 574: lookupswitch 20 1 476792258 57
      // 588: aconst_null
      // 589: athrow
      // 58a: aload 1
      // 58b: invokeinterface org/bukkit/entity/Player.getName ()Ljava/lang/String; 1
      // 590: astore 11
      // 592: new java/lang/StringBuilder
      // 595: dup
      // 596: invokespecial java/lang/StringBuilder.<init> ()V
      // 599: ldc_w 66
      // 59c: ldc_w -247254386
      // 59f: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 5a2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 5a5: aload 11
      // 5a7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 5aa: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 5ad: aastore
      // 5ae: dup
      // 5af: ldc_w 79879270
      // 5b2: ldc_w -79879268
      // 5b5: ixor
      // 5b6: ldc_w 79879270
      // 5b9: ldc_w -79879268
      // 5bc: iand
      // 5bd: ldc_w 1
      // 5c0: ishl
      // 5c1: iadd
      // 5c2: ldc_w ""
      // 5c5: aastore
      // 5c6: dup
      // 5c7: ldc_w -31427136
      // 5ca: ldc_w 31427139
      // 5cd: iadd
      // 5ce: iload 6
      // 5d0: ifeq 5d9
      // 5d3: ldc_w -1367325579
      // 5d6: goto 5dc
      // 5d9: ldc_w -827893683
      // 5dc: lookupswitch 28 2 -1367325579 30 -827893683 62
      // 5f8: aconst_null
      // 5f9: athrow
      // 5fa: ldc_w 67
      // 5fd: ldc_w 1401668433
      // 600: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 603: ldc_w -71534598
      // 606: lookupswitch 18 1 -71534598 29
      // 618: aconst_null
      // 619: athrow
      // 61a: ldc_w 68
      // 61d: ldc_w 1035180669
      // 620: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 623: aastore
      // 624: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._jvm_bridge_157 (Lt/me/bruhstudio/bruhtriton/master/AdminMenus;Lorg/bukkit/Material;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Lorg/bukkit/inventory/ItemStack;
      // 627: invokeinterface org/bukkit/inventory/Inventory.setItem (ILorg/bukkit/inventory/ItemStack;)V 3
      // 62c: iinc 8 1
      // 62f: ldc_w 1649515387
      // 632: lookupswitch 18 1 1649515387 -1046
      // 644: aconst_null
      // 645: athrow
      // 646: aload 4
      // 648: invokeinterface java/util/List.isEmpty ()Z 1
      // 64d: ifeq 656
      // 650: ldc_w 1575487847
      // 653: goto 659
      // 656: ldc_w 147248983
      // 659: lookupswitch 27 2 147248983 224 1575487847 29
      // 674: aconst_null
      // 675: athrow
      // 676: aload 7
      // 678: ldc_w -302287124
      // 67b: ldc_w -302287110
      // 67e: ixor
      // 67f: aload 0
      // 680: getstatic org/bukkit/Material.BARRIER Lorg/bukkit/Material;
      // 683: ldc_w 69
      // 686: ldc_w -1610835300
      // 689: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 68c: ldc_w 70
      // 68f: ldc_w 2015723748
      // 692: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 695: ldc_w -241055785
      // 698: ldc_w 241055786
      // 69b: iadd
      // 69c: anewarray 337
      // 69f: dup
      // 6a0: ldc_w -788631737
      // 6a3: ldc_w -788631737
      // 6a6: ixor
      // 6a7: aload 2
      // 6a8: ldc_w 46
      // 6ab: ldc_w 1459148605
      // 6ae: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 6b1: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 6b4: ifeq 6bd
      // 6b7: ldc_w 1935782407
      // 6ba: goto 6c0
      // 6bd: ldc_w -2000758867
      // 6c0: lookupswitch 28 2 -2000758867 62 1935782407 30
      // 6dc: aconst_null
      // 6dd: athrow
      // 6de: ldc_w 46
      // 6e1: ldc_w 1459148605
      // 6e4: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 6e7: ldc_w 78551318
      // 6ea: lookupswitch 18 1 78551318 29
      // 6fc: aconst_null
      // 6fd: athrow
      // 6fe: ldc_w 71
      // 701: ldc_w -630366075
      // 704: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 707: astore 11
      // 709: new java/lang/StringBuilder
      // 70c: dup
      // 70d: invokespecial java/lang/StringBuilder.<init> ()V
      // 710: ldc_w 72
      // 713: ldc_w 1150680202
      // 716: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 719: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 71c: aload 11
      // 71e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 721: ldc_w 73
      // 724: ldc_w 652164405
      // 727: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 72a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 72d: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 730: aastore
      // 731: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._jvm_bridge_158 (Lt/me/bruhstudio/bruhtriton/master/AdminMenus;Lorg/bukkit/Material;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Lorg/bukkit/inventory/ItemStack;
      // 734: invokeinterface org/bukkit/inventory/Inventory.setItem (ILorg/bukkit/inventory/ItemStack;)V 3
      // 739: aload 0
      // 73a: aload 7
      // 73c: aload 2
      // 73d: iload 5
      // 73f: aload 4
      // 741: invokeinterface java/util/List.size ()I 1
      // 746: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._jvm_bridge_159 (Lt/me/bruhstudio/bruhtriton/master/AdminMenus;Lorg/bukkit/inventory/Inventory;Ljava/lang/String;II)V
      // 749: aload 0
      // 74a: aload 7
      // 74c: iload 6
      // 74e: ifeq 757
      // 751: ldc_w 657505056
      // 754: goto 75a
      // 757: ldc_w -649566306
      // 75a: lookupswitch 26 2 -649566306 60 657505056 28
      // 774: aconst_null
      // 775: athrow
      // 776: ldc_w 1
      // 779: ldc_w -1522979521
      // 77c: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 77f: ldc_w 3756116
      // 782: lookupswitch 18 1 3756116 29
      // 794: aconst_null
      // 795: athrow
      // 796: ldc_w 7
      // 799: ldc_w 1754029225
      // 79c: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._str_4431fb (II)Ljava/lang/String;
      // 79f: invokestatic t/me/bruhstudio/bruhtriton/master/AdminMenus._jvm_bridge_160 (Lt/me/bruhstudio/bruhtriton/master/AdminMenus;Lorg/bukkit/inventory/Inventory;Ljava/lang/String;)V
      // 7a2: aload 1
      // 7a3: aload 7
      // 7a5: invokeinterface org/bukkit/entity/Player.openInventory (Lorg/bukkit/inventory/Inventory;)Lorg/bukkit/inventory/InventoryView; 2
      // 7aa: pop
      // 7ab: return
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void _native_api_89(Player var1) {
      switch ((4898 * 4899 & 1) != 0 ? 216127533 : 70689392) {
         case 70689392:
            label119: {
               Inventory var2 = _jvm_bridge_161(this, _str_4431fb(74, -2029582624), _str_4431fb(12, 1368879122));
               int var6 = Bukkit.getMaxPlayers();
               <unknown> var10006;
               <unknown> var5 = var10006_1;
               Object var10003;
               byte var10005;
               ((Object[])var10003)[var10005] = _str_4431fb(76, -1015523252) + var5 + _str_4431fb(77, -1381944908) + var6;
               Object var10008;
               ((Object[])var10008)[(65958377 ^ -65958377) + ((65958377 & -65958377) << 1)] = Bukkit.getTPS()[-148990574 + 148990574];
               Object var39;
               Object var10007;
               String var7 = String.format((Locale)var39, (String)var10007, (Object[])var10008);
               ((Object[])var10003)[var10005] = _str_4431fb(79, -401450588) + var7;
               Object var10002;
               _jvm_bridge_162(this, var2, (String)var10002, (String[])var10003);
               boolean var3 = Bukkit.hasWhitelist();

               _str_4431fb(75, 1632654393);
               var10003 = new String[(268238341 ^ -268238339) + ((268238341 & -268238339) << 1)];
               var10005 = (106079930 ^ -106079930) + ((106079930 & -106079930) << 1);
               Bukkit.getOnlinePlayers().size();
               var10005 = -201417396 + 201417397;
               _str_4431fb(78, 266963721);
               var10008 = new Object[(226941190 ^ -226941189) + ((226941190 & -226941189) << 1)];
            }
         case 216127533:
            throw null;
         default:
            throw null;
      }
   }

   private ConfigurationSection _native_api_90() {
      switch ((4515 * 4516 & 1) != 0 ? -375225376 : 80834206) {
         case -375225376:
            throw null;
         case 80834206:
            Plugin var1 = Bukkit.getPluginManager()
               .getPlugin(
                  new String(
                     new char[]{
                        (char)('\ue1ac' ^ '\ue1ee'),
                        (char)(12520 ^ 12442),
                        (char)('辖' ^ '迣'),
                        (char)(27274 ^ 27362),
                        (char)(15049 ^ 15003),
                        (char)(26881 ^ 26966),
                        (char)(7896 ^ 7837),
                        (char)('顤' ^ '頒'),
                        (char)(11103 ^ 11066),
                        (char)('\uec7c' ^ '\uec12'),
                        (char)('Ꝝ' ^ 'Ꜩ'),
                        (char)(14932 ^ 14887)
                     }
                  )
               );
            switch (var1 instanceof JavaPlugin ? 832623734 : -1516149010) {
               case 832623734:
                  JavaPlugin var2 = (JavaPlugin)var1;
                  switch (var2.isEnabled() ? 1512991763 : 2059589775) {
                     case 1512991763:
                        ConfigurationSection var3 = var2.getConfig()
                           .getConfigurationSection(
                              new String(
                                 new char[]{
                                    (char)(12269 ^ 12168),
                                    (char)('훮' ^ '횘'),
                                    (char)(18365 ^ 18392),
                                    (char)(23951 ^ 24033),
                                    (char)(9329 ^ 9221),
                                    (char)(9685 ^ 9638)
                                 }
                              )
                           );
                        switch (var3 != null ? 1755330187 : 2121084807) {
                           case 1755330187:
                              return var3;
                           case 2121084807:
                              break;
                           default:
                              throw null;
                        }
                     case 2059589775:
                        break;
                     default:
                        throw null;
                  }
               case -1516149010:
                  return this.plugin
                     .getConfig()
                     .getConfigurationSection(
                        new String(
                           new char[]{
                              (char)('꒘' ^ 'ꓽ'), (char)('뜁' ^ '띷'), (char)(18199 ^ 18290), (char)(32541 ^ 32627), (char)(7201 ^ 7253), (char)(30459 ^ 30344)
                           }
                        )
                     );
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private List<String> _native_api_91() {
      switch ((1346 * 1347 & 1) != 0 ? -1925924619 : -525369452) {
         case -1925924619:
            throw null;
         case -525369452:
            ConfigurationSection var1 = _jvm_bridge_172(this);

            return switch (var1 == null ? -450779094 : -1036384871) {
               case -1036384871 -> var1.getKeys(((-231190172 + 231190172) != 0)).stream().filter(_jvm_bridge_173()).toList();
               case -450779094 -> {
                  yield List.of();
                  switch (-1804252730) {
                     case -1804252730:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private void _native_api_92(Player var1, int var2) {
      ConfigurationSection var3;
      List var4;
      int var5;
      Inventory var6;

      int var7 = switch ((8112 * 8113 & 1) != 0 ? 46113182 : 1309512206) {
         case 46113182 -> throw null;
         case 1309512206 -> {
            var3 = _jvm_bridge_174(this);
            var4 = _jvm_bridge_175(this);
            var5 = _jvm_bridge_176(var2, var4.size());
            var6 = _jvm_bridge_177(this, _str_4431fb(109, 1720790068), _str_4431fb(22, -1546916194));
            String var10002 = _str_4431fb(110, -1059425444);
            String[] var10003 = new String[(231141264 ^ -231141262) + ((231141264 & -231141262) << 1)];
            var10003[-1287564573 ^ -1287564573] = _str_4431fb(111, -1593683167);
            var10003[(6614891 ^ -6614890) + ((6614891 & -6614890) << 1)] = _str_4431fb(112, 55232776);
            _jvm_bridge_178(this, var6, var10002, var10003);
            yield 1410086640 ^ 1410086640;
         }
         default -> throw null;
      };

      while (true) {
         switch (var7 < _jvm_bridge_179().length ? 55429067 : 1406752982) {
            case 55429067:
               switch (var5 * _jvm_bridge_180().length + var7 < var4.size() ? -1251233643 : -1307668673) {
                  case -1307668673:
                     break;
                  case -1251233643:
                     String var8 = (String)var4.get(var5 * _jvm_bridge_181().length + var7);
                     String var9 = var3.getString(
                        var8 + _str_4431fb(113, -311183096),
                        this.plugin.getConfig().getString(_str_4431fb(114, 1337751039) + var8 + _str_4431fb(57, 22441022), var8)
                     );
                     Material var10 = Material.matchMaterial(
                        this.plugin.getConfig().getString(_str_4431fb(114, 1337751039) + var8 + _str_4431fb(115, 702871015), _str_4431fb(116, -1976757232))
                     );

                     byte var10001_1 = (byte)_jvm_bridge_182()[var7_1];
                     Material var16_1 = switch (var10 != null ? -519810650 : -1594270355) {
                        case -519810650 -> {
                           switch (var10.isItem() ? -1247042500 : -27504891) {
                              case -1247042500:
                                 switch (var10.isAir() ? -431969974 : -1840502580) {
                                    case -1840502580:
                                       yield var10;
                                    case -431969974:
                                       break;
                                    default:
                                       throw null;
                                 }
                              case -27504891:
                                 break;
                              default:
                                 throw null;
                           }
                        }
                        case -1594270355 -> {
                           yield Material.FIREWORK_ROCKET;
                           switch (-1042698792) {
                              case -1042698792:
                              default:
                                 throw null;
                           }
                        }
                        default -> throw null;
                     };

                     String var10004 = _str_4431fb(117, 1951783530) + var9;
                     String var10005 = _str_4431fb(118, -694295290) + var8;
                     String[] var10006 = new String[-510341035 ^ -510341034];
                     var10006[-16207964 + 16207964] = _str_4431fb(119, -1329136957) + var8;
                     var10006[-58321991 + 58321992] = "";
                     var10006[-235802504 + 235802506] = _str_4431fb(120, 286243006);
                     var6.setItem(var10001, _jvm_bridge_183(this, (Material)var16, var10004, var10005, var10006));
                     var7++;
                     switch (-182541514) {
                        case -182541514:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            case 1406752982:
               switch (var4.isEmpty() ? -984532624 : 1538201900) {
                  case -984532624:
                     int var12 = 1329507637 ^ 1329507619;
                     Material var17 = Material.BARRIER;
                     String var21 = _str_4431fb(121, -214454437);
                     String var25 = _str_4431fb(70, 2015723748);
                     String[] var29 = new String[-114795524 + 114795525];
                     var29[-65911143 + 65911143] = _str_4431fb(122, 1568670091);
                     var6.setItem(var12, _jvm_bridge_184(this, var17, var21, var25, var29));
                  case 1538201900:
                     int var13 = -190949723 + 190949761;
                     Material var18 = Material.REDSTONE_BLOCK;
                     String var22 = _str_4431fb(123, 1068037830);
                     String var26 = _str_4431fb(124, -1714297499);
                     String[] var30 = new String[-361186262 ^ -361186261];
                     var30[-152364260 + 152364260] = _str_4431fb(125, 2048518793);
                     var6.setItem(var13, _jvm_bridge_185(this, var18, var22, var26, var30));
                     var13 = (123299496 ^ -123299456) + ((123299496 & -123299456) << 1);
                     var18 = Material.PAPER;
                     var22 = _str_4431fb(126, -465409368);
                     var26 = _str_4431fb(127, 1183527227);
                     var30 = new String[-58804529 + 58804530];
                     var30[-135891929 + 135891929] = _str_4431fb(128, 548641560);
                     var6.setItem(var13, _jvm_bridge_186(this, var18, var22, var26, var30));
                     var13 = 115788405 ^ 115788383;
                     var18 = Material.COMPARATOR;
                     var22 = _str_4431fb(129, -2097399919);
                     var26 = _str_4431fb(130, 1663356619);
                     var30 = new String[-177829613 + 177829614];
                     var30[-95093864 + 95093864] = _str_4431fb(131, -848469167);
                     var6.setItem(var13, _jvm_bridge_187(this, var18, var22, var26, var30));
                     _jvm_bridge_188(this, var6, _str_4431fb(22, -1546916194), var5, var4.size());
                     _jvm_bridge_189(this, var6, _str_4431fb(1, -1522979521));
                     var1.openInventory(var6);
                     return;
                  default:
                     throw null;
               }
            default:
               throw null;
         }
      }
   }

   private void _native_api_93(Player var1, String var2) {
      switch ((1088 * 1089 & 1) != 0 ? 1255914723 : 1359963167) {
         case 1255914723:
            throw null;
         case 1359963167:
            switch (!Set.of(_str_4431fb(132, -1349128755), _str_4431fb(133, 165544926), _str_4431fb(134, -368623276)).contains(var2) ? -958020231 : 1234479509) {
               case -958020231:
                  return;
               case 1234479509:
                  Inventory var3;
                  int var6;
                  var3 = _jvm_bridge_190(this, _str_4431fb(135, 1414473434), _str_4431fb(136, 913824915));
                  var6 = -259403214 + 259403213;
                  label53:
                  switch (var2.hashCode()) {
                     case 3649607:
                        switch (var2.equals(_str_4431fb(133, 165544926)) ? 1419094978 : -1981354729) {
                           case -1981354729:
                              break label53;
                           case 1419094978:
                              var6 = 1980664683 ^ 1980664682;
                              break label53;
                           default:
                              throw null;
                        }
                     case 1097506319:
                        label49:
                        switch (var2.equals(_str_4431fb(132, -1349128755)) ? 2039855807 : 1363055762) {
                           case 1363055762:
                              break;
                           case 2039855807:
                              var6 = 4879908 ^ 4879908;
                              switch (966896750) {
                                 case 966896750:
                                    break label49;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                  }
                  String var4 = switch (var6) {
                     case 0 -> {
                        yield _str_4431fb(137, -1866458567);
                        switch (1702414725) {
                           case 1702414725:
                           default:
                              throw null;
                        }
                     }
                     case 1 -> {
                        yield _str_4431fb(138, 1927852134);
                        switch (-346367235) {
                           case -346367235:
                           default:
                              throw null;
                        }
                     }
                     default -> _str_4431fb(139, -753847844);
                  };
                  ((AdminMenus.MenuHolder)var3.getHolder()).expiresAt = System.currentTimeMillis() + (-5352978612501067156L ^ -5352978612501069988L);
                  String var10002 = _str_4431fb(140, -1118152853);
                  String[] var10003 = new String[(47911294 ^ -47911292) + ((47911294 & -47911292) << 1)];
                  var10003[-247919917 + 247919917] = _str_4431fb(58, -476133431) + var4;
                  var10003[-265887214 + 265887215] = _str_4431fb(141, 528606904);
                  _jvm_bridge_191(this, var3, var10002, var10003);
                  int var10001 = -1630393192 ^ -1630393204;
                  Material var9 = Material.LIME_CONCRETE;
                  String var10004 = _str_4431fb(142, -104135371);
                  String var10005 = _str_4431fb(143, 1542722897) + var2;
                  String[] var10006 = new String[(24979864 ^ -24979862) + ((24979864 & -24979862) << 1)];
                  var10006[(263296376 ^ -263296376) + ((263296376 & -263296376) << 1)] = _str_4431fb(144, -1002709717) + var4;
                  var10006[-117501870 + 117501871] = _str_4431fb(145, -1503371430);
                  var3.setItem(var10001, _jvm_bridge_192(this, var9, var10004, var10005, var10006));
                  var10001 = (74652606 ^ -74652582) + ((74652606 & -74652582) << 1);
                  Material var10 = Material.RED_CONCRETE;
                  var10004 = _str_4431fb(146, 11343523);
                  var10005 = _str_4431fb(12, 1368879122);
                  var10006 = new String[(3327953 ^ -3327952) + ((3327953 & -3327952) << 1)];
                  var10006[292899640 ^ 292899640] = _str_4431fb(147, -489293880);
                  var3.setItem(var10001, _jvm_bridge_193(this, var10, var10004, var10005, var10006));
                  _jvm_bridge_194(this, var3, _str_4431fb(12, 1368879122));
                  var1.openInventory(var3);
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_94(InventoryClickEvent var1) {
      switch ((8916 * 8917 & 1) != 0 ? -2135383675 : 505884542) {
         case -2135383675:
            throw null;
         case 505884542:
            Inventory var2 = var1.getView().getTopInventory();
            InventoryHolder var4 = var2.getHolder();
            switch (var4 instanceof AdminMenus.MenuHolder ? -1682107497 : -1821588537) {
               case -1821588537:
                  return;
               case -1682107497:
                  AdminMenus.MenuHolder var3 = (AdminMenus.MenuHolder)var4;
                  switch (-1598823042) {
                     case -1598823042:
                        var1.setCancelled(((-84107454 + 84107455) != 0));
                        HumanEntity var5 = var1.getWhoClicked();
                        switch (var5 instanceof Player ? -779151199 : 112657798) {
                           case -779151199:
                              Player var8 = (Player)var5;
                              switch (var1.getClickedInventory() != var2 ? 54376236 : 1594274926) {
                                 case 54376236:
                                    break;
                                 case 1594274926:
                                    switch (var1.getClick() != ClickType.LEFT ? 830835936 : -181510534) {
                                       case 830835936:
                                          switch (var1.getClick() != ClickType.RIGHT ? 2142113431 : 908454929) {
                                             case 908454929:
                                                break;
                                             case 2142113431:
                                                return;
                                             default:
                                                throw null;
                                          }
                                       case -181510534:
                                          ItemStack var9 = var1.getCurrentItem();
                                          switch (var9 != null ? -1586521740 : -784236201) {
                                             case -1586521740:
                                                switch (var9.hasItemMeta() ? -530188953 : -1231794317) {
                                                   case -1231794317:
                                                      break;
                                                   case -530188953:
                                                      switch (var3.busy ? -486185761 : 1653766233) {
                                                         case -486185761:
                                                            return;
                                                         case 1653766233:
                                                            String var6 = (String)var9.getItemMeta()
                                                               .getPersistentDataContainer()
                                                               .get(_jvm_bridge_195(this.module), PersistentDataType.STRING);
                                                            switch (var6 != null ? 1002370675 : 1826176877) {
                                                               case 1002370675:
                                                                  switch (var6.equals(
                                                                        new String(
                                                                           new char[]{
                                                                              (char)(13152 ^ 13070),
                                                                              (char)(30405 ^ 30378),
                                                                              (char)('꘢' ^ 'Ꙍ'),
                                                                              (char)('튔' ^ '틱')
                                                                           }
                                                                        )
                                                                     )
                                                                     ? 1917203911
                                                                     : -1907083888) {
                                                                     case -1907083888:
                                                                        var3.busy = ((-750216646 ^ -750216645) != 0);
                                                                        boolean var7 = var1.isRightClick();
                                                                        Bukkit.getScheduler()
                                                                           .runTask(this.plugin, _jvm_bridge_196(this, var3, var8, var2, var6, var7));
                                                                        return;
                                                                     case 1917203911:
                                                                        break;
                                                                     default:
                                                                        throw null;
                                                                  }
                                                               case 1826176877:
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
                                             case -784236201:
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
                           case 112657798:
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
         default:
            throw null;
      }
   }

   private void _native_api_95(InventoryDragEvent var1) {
      switch ((2367 * 2368 & 1) != 0 ? 1312512534 : 62352795) {
         case 62352795:
            switch (var1.getView().getTopInventory().getHolder() instanceof AdminMenus.MenuHolder ? 589423736 : -178540508) {
               case 589423736:
                  var1.setCancelled((((156924506 ^ -156924505) + ((156924506 & -156924505) << 1)) != 0));
               case -178540508:
                  return;
               default:
                  throw null;
            }
         case 1312512534:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_96(Player var1, String var2, boolean var3, AdminMenus.MenuHolder var4) {
      switch ((1135 * 1136 & 1) != 0 ? -1340031794 : -659280254) {
         case -1340031794:
            throw null;
         case -659280254:
            int var6;
            var6 = -103355306 + 103355305;
            label240:
            switch (var2.hashCode()) {
               case -1884274053:
                  switch (var2.equals(_str_4431fb(7, 1754029225)) ? 1180627332 : 698762095) {
                     case 698762095:
                        break label240;
                     case 1180627332:
                        var6 = 2056596630 ^ 2056596628;
                        switch (440580821) {
                           case 440580821:
                              break label240;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -1653850041:
                  switch (var2.equals(_str_4431fb(83, 1895086682)) ? 1717107784 : -324644192) {
                     case -324644192:
                        break label240;
                     case 1717107784:
                        var6 = (201527656 ^ -201527647) + ((201527656 & -201527647) << 1);
                        switch (-1682799682) {
                           case -1682799682:
                              break label240;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -1291329255:
                  switch (var2.equals(_str_4431fb(22, -1546916194)) ? -522086285 : 1171243851) {
                     case -522086285:
                        var6 = (195614623 ^ -195614616) + ((195614623 & -195614616) << 1);
                        switch (991638331) {
                           case 991638331:
                              break label240;
                           default:
                              throw null;
                        }
                     case 1171243851:
                        break label240;
                     default:
                        throw null;
                  }
               case -1237460524:
                  switch (var2.equals(_str_4431fb(35, -1701117339)) ? -6147076 : -806452545) {
                     case -806452545:
                        break label240;
                     case -6147076:
                        var6 = (141862489 ^ -141862485) + ((141862489 & -141862485) << 1);
                        switch (1567419519) {
                           case 1567419519:
                              break label240;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -934641255:
                  switch (var2.equals(_str_4431fb(106, -1174886341)) ? -1302058334 : 662626576) {
                     case -1302058334:
                        var6 = -175474302 + 175474314;
                     case 662626576:
                        break label240;
                     default:
                        throw null;
                  }
               case -905826493:
                  switch (var2.equals(_str_4431fb(12, 1368879122)) ? -59576774 : 1806670236) {
                     case -59576774:
                        var6 = (146455968 ^ -146455965) + ((146455968 & -146455965) << 1);
                        switch (327773811) {
                           case 327773811:
                              break label240;
                           default:
                              throw null;
                        }
                     case 1806670236:
                        break label240;
                     default:
                        throw null;
                  }
               case -892481550:
                  switch (var2.equals(_str_4431fb(102, 823511392)) ? 1065420437 : 2057299897) {
                     case 1065420437:
                        var6 = -26683408 + 26683419;
                        switch (1597142485) {
                           case 1597142485:
                              break label240;
                           default:
                              throw null;
                        }
                     case 2057299897:
                        break label240;
                     default:
                        throw null;
                  }
               case -787397269:
                  switch (var2.equals(_str_4431fb(27, -1797894165)) ? -381035423 : 656542516) {
                     case -381035423:
                        var6 = (140581835 ^ -140581827) + ((140581835 & -140581827) << 1);
                        switch (1496730247) {
                           case 1496730247:
                              break label240;
                           default:
                              throw null;
                        }
                     case 656542516:
                        break label240;
                     default:
                        throw null;
                  }
               case 3108362:
                  switch (var2.equals(_str_4431fb(17, -1163820511)) ? -557312045 : 1498913614) {
                     case -557312045:
                        var6 = -85356047 + 85356052;
                        switch (-1454969961) {
                           case -1454969961:
                              break label240;
                           default:
                              throw null;
                        }
                     case 1498913614:
                        break label240;
                     default:
                        throw null;
                  }
               case 3292253:
                  switch (var2.equals(_str_4431fb(46, 1459148605)) ? -328865980 : 903400325) {
                     case -328865980:
                        var6 = (139482317 ^ -139482311) + ((139482317 & -139482311) << 1);
                        switch (963540240) {
                           case 963540240:
                              break label240;
                           default:
                              throw null;
                        }
                     case 903400325:
                        break label240;
                     default:
                        throw null;
                  }
               case 3343801:
                  switch (var2.equals(_str_4431fb(1, -1522979521)) ? 542086184 : 1791458614) {
                     case 542086184:
                        var6 = (199913642 ^ -199913642) + ((199913642 & -199913642) << 1);
                        switch (141313945) {
                           case 141313945:
                              break label240;
                           default:
                              throw null;
                        }
                     case 1791458614:
                        break label240;
                     default:
                        throw null;
                  }
               case 94746189:
                  switch (var2.equals(_str_4431fb(86, 497933800)) ? 1611709618 : 1082259931) {
                     case 1082259931:
                        break label240;
                     case 1611709618:
                        var6 = (7862612 ^ -7862602) + ((7862612 & -7862602) << 1);
                        switch (51020524) {
                           case 51020524:
                              break label240;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 94756344:
                  switch (var2.equals(_str_4431fb(148, 1126034236)) ? -1500879019 : 1269068215) {
                     case -1500879019:
                        var6 = -17801206 + 17801207;
                        switch (1577814246) {
                           case 1577814246:
                              break;
                           default:
                              throw null;
                        }
                     case 1269068215:
                        break;
                     default:
                        throw null;
                  }
            }

            switch (var6) {
               case 0:
                  _jvm_bridge_197(this, var1);
                  switch (-1267947245) {
                     case -1267947245:
                        return;
                     default:
                        throw null;
                  }
               case 1:
                  var1.closeInventory();
                  switch (-533188602) {
                     case -533188602:
                        return;
                     default:
                        throw null;
                  }
               case 2:
                  _jvm_bridge_198(this, var1);
                  switch (-1402658921) {
                     case -1402658921:
                        return;
                     default:
                        throw null;
                  }
               case 3:
                  _jvm_bridge_199(this, var1);
                  switch (1501306863) {
                     case 1501306863:
                        return;
                     default:
                        throw null;
                  }
               case 4:
               case 5:
               case 6:
                  _jvm_bridge_200(this, var1, var2, -236182282 + 236182282);
                  switch (1389617605) {
                     case 1389617605:
                        return;
                     default:
                        throw null;
                  }
               case 7:
                  _jvm_bridge_201(this, var1, -166863484 + 166863484);
                  switch (-1910472826) {
                     case -1910472826:
                        return;
                     default:
                        throw null;
                  }
               case 8:
                  var1.performCommand(_str_4431fb(149, 759590618));
                  switch (633871157) {
                     case 633871157:
                        return;
                     default:
                        throw null;
                  }
               case 9:
                  Bukkit.setWhitelist(((switch (!Bukkit.hasWhitelist() ? -1897710894 : -303955079) {
                     case -1897710894 -> {
                        yield -373871670 ^ -373871669;
                        switch (2109068081) {
                           case 2109068081:
                           default:
                              throw null;
                        }
                     }
                     case -303955079 -> -751585571 ^ -751585571;
                     default -> throw null;
                  }) != 0));
                  _jvm_bridge_202(this, var1);
                  switch (916081679) {
                     case 916081679:
                        return;
                     default:
                        throw null;
                  }
               case 10:
                  _jvm_bridge_203(this, var1);
                  switch (-317569033) {
                     case -317569033:
                        return;
                     default:
                        throw null;
                  }
               case 11:
                  String var10001 = Bukkit.getName();
                  String var10002 = Bukkit.getBukkitVersion();
                  Locale var10003 = Locale.US;
                  String var10004 = _str_4431fb(78, 266963721);
                  Object[] var10005 = new Object[-116918387 + 116918388];
                  var10005[-86269828 + 86269828] = Bukkit.getTPS()[-1892547587 ^ -1892547587];
                  String var9 = String.format(var10003, var10004, var10005);
                  String var8 = var10002;
                  String var7 = var10001;
                  var1.sendMessage(
                     _jvm_bridge_204(_str_4431fb(150, -1886454039) + var7 + _str_4431fb(151, 1773616706) + var8 + _str_4431fb(152, -872416597) + var9)
                  );
                  switch (968492043) {
                     case 968492043:
                        return;
                     default:
                        throw null;
                  }
               case 12:
                  _jvm_bridge_205(this.module);
                  var1.sendMessage(_jvm_bridge_206(_str_4431fb(153, -1272358887)));
                  _jvm_bridge_207(this, var1);
                  switch (1002259461) {
                     case 1002259461:
                        return;
                     default:
                        throw null;
                  }
               default:
                  _jvm_bridge_208(this, var1, var2, var3, var4);
                  return;
            }
         default:
            throw null;
      }
   }

   private void _native_api_97(Player var1, String var2, boolean var3, AdminMenus.MenuHolder var4) {
      if ((4819 * 4820 & 1) != 0) {
         throw null;
      } else {
         if (var2.startsWith(_str_4431fb(154, 374467031))) {
            String[] var5 = var2.split(_str_4431fb(155, -258331098));
            if (var5.length != (-29641001 ^ -29641004)) {
               return;
            }

            int var6;
            try {
               var6 = Integer.parseInt(var5[2115488791 ^ 2115488789]);
            } catch (NumberFormatException var9) {
               return;
            }

            if (var5[2138200401 ^ 2138200400].equals(_str_4431fb(22, -1546916194))) {
               _jvm_bridge_209(this, var1, var6);
            } else if (Set.of(_str_4431fb(35, -1701117339), _str_4431fb(17, -1163820511), _str_4431fb(46, 1459148605))
               .contains(var5[(116345680 ^ -116345679) + ((116345680 & -116345679) << 1)])) {
               _jvm_bridge_210(this, var1, var5[-123102842 + 123102843], var6);
            }
         } else if (var2.startsWith(_str_4431fb(61, -2009559962)) && _jvm_bridge_211(this).contains(var2.substring(-1626890987 ^ -1626890989))) {
            _jvm_bridge_212(
               this.module,
               var1,
               _str_4431fb(156, 1388494158),
               Map.of(_str_4431fb(157, 856327728), var1.getName(), _str_4431fb(158, -1657559789), var2.substring(-261481619 + 261481625))
            );
         } else if (var2.startsWith(_str_4431fb(60, 772814797)) && _jvm_bridge_213(this).contains(var2.substring(-81954909 + 81954913))) {
            _jvm_bridge_214(
               this.module,
               var1,
               _str_4431fb(159, 2138805955),
               Map.of(_str_4431fb(157, 856327728), var1.getName(), _str_4431fb(160, -643540136), var2.substring(-72759980 + 72759984))
            );
         } else if (var2.startsWith(_str_4431fb(59, 1304919323)) && _jvm_bridge_215(this).contains(var2.substring(-233436395 + 233436400))) {
            String var14 = var2.substring(-231667991 + 231667996);
            if (var3) {
               _jvm_bridge_216(this.module, var1, _str_4431fb(161, -1142106303), Map.of(_str_4431fb(158, -1657559789), var14));
            } else {
               _jvm_bridge_217(this, var1, _str_4431fb(162, 605407695), var14);
            }
         } else if (var2.startsWith(_str_4431fb(163, -2040679896))) {
            String var10 = var2.substring((184578535 ^ -184578529) + ((184578535 & -184578529) << 1));
            if (Set.of(_str_4431fb(164, 1619440042), _str_4431fb(165, -1026637225)).contains(var10)) {
               _jvm_bridge_218(this, var1, var10, null);
            }
         } else if (var2.startsWith(_str_4431fb(118, -694295290)) && _jvm_bridge_219(this).contains(var2.substring(-1884235566 ^ -1884235554))) {
            String var13 = var2.substring(895969452 ^ 895969440);
            String var16 = _str_4431fb(114, 1337751039) + var13 + _str_4431fb(166, -1393059734);
            _jvm_bridge_220(
               this.module,
               var1,
               this.plugin.getConfig().isString(var16) ? var16 : _str_4431fb(167, 222318097),
               Map.of(_str_4431fb(168, -278346198), var13, _str_4431fb(157, 856327728), var1.getName())
            );
         } else if (var2.startsWith(_str_4431fb(169, 1234217920))) {
            String var11 = var2.substring(-235508021 + 235508027);
            if (!Set.of(_str_4431fb(170, 735668198), _str_4431fb(171, -1811838302), _str_4431fb(106, -1174886341)).contains(var11)) {
               return;
            }

            _jvm_bridge_221(this.module, var1, _str_4431fb(172, 1984573469) + var11, Map.of());
            if (var11.equals(_str_4431fb(106, -1174886341))) {
               _jvm_bridge_222(this, var1, (210309825 ^ -210309825) + ((210309825 & -210309825) << 1));
            }
         } else if (var2.startsWith(_str_4431fb(173, -797756378))) {
            _jvm_bridge_223(this, var1, var2.substring(1106073195 ^ 1106073187));
         } else if (var2.startsWith(_str_4431fb(143, 1542722897)) && var4.kind.equals(_str_4431fb(136, 913824915))) {
            if (System.currentTimeMillis() > var4.expiresAt) {
               var1.sendMessage(_jvm_bridge_224(_str_4431fb(174, -1296282325)));
               _jvm_bridge_225(this, var1);
               return;
            }

            var4.expiresAt = 0L;
            var1.closeInventory();
            String var12 = var2.substring(-177830353 + 177830361);
            int var15 = -120898320 + 120898319;
            switch (var12.hashCode()) {
               case 3649607:
                  if (var12.equals(_str_4431fb(133, 165544926))) {
                     var15 = -177594518 + 177594520;
                  }
                  break;
               case 108404047:
                  if (var12.equals(_str_4431fb(134, -368623276))) {
                     var15 = (7980611 ^ -7980611) + ((7980611 & -7980611) << 1);
                  }
                  break;
               case 1097506319:
                  if (var12.equals(_str_4431fb(132, -1349128755))) {
                     var15 = (5579421 ^ -5579420) + ((5579421 & -5579420) << 1);
                  }
            }

            switch (var15) {
               case 0:
                  var1.sendMessage(_jvm_bridge_227(_jvm_bridge_226(this.module) ? _str_4431fb(175, 484716423) : _str_4431fb(176, -47363717)));
                  break;
               case 1:
                  _jvm_bridge_228(this.module, var1, _str_4431fb(177, 1599430285), Map.of());
                  break;
               case 2:
                  _jvm_bridge_229(this.module, var1, _str_4431fb(92, -522132289), Map.of());
            }
         }
      }
   }

   private void _native_api_98(Player var1, String var2, String var3) {
      switch ((372 * 373 & 1) != 0 ? 945244110 : -1340350383) {
         case -1340350383:
            String var5;
            _jvm_bridge_230(this.module, var1);
            this.inputs.put(var1.getUniqueId(), new AdminMenus.InputRequest(var2, var3));
            var1.closeInventory();
            label35:
            switch (var2.equals(_str_4431fb(162, 605407695)) ? -2097677876 : 1749161001) {
               case -2097677876:
                  var5 = _str_4431fb(178, 966642700) + var3 + _str_4431fb(179, -1681470475);
                  switch (1231663217) {
                     case 1231663217:
                        break label35;
                     default:
                        throw null;
                  }
               case 1749161001:
                  String var4 = switch (var2.equals(_str_4431fb(164, 1619440042)) ? -932940693 : -461876777) {
                     case -932940693 -> {
                        yield _str_4431fb(180, 68055059);
                        switch (233793272) {
                           case 233793272:
                           default:
                              throw null;
                        }
                     }
                     case -461876777 -> _str_4431fb(181, -432558156);
                     default -> throw null;
                  };
                  var5 = _str_4431fb(182, 1082139684) + var4 + _str_4431fb(183, 581449124);
                  break;
               default:
                  throw null;
            }

            var1.sendMessage(_jvm_bridge_231(var5));
            var1.sendMessage(_jvm_bridge_232(_str_4431fb(184, -1932414830)));
            return;
         case 945244110:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_99(AsyncChatEvent var1) {
      switch ((8025 * 8026 & 1) != 0 ? 35824548 : -1754030483) {
         case -1754030483:
            UUID var2 = var1.getPlayer().getUniqueId();
            AdminMenus.InputRequest var3 = this.inputs.get(var2);
            switch (var3 == null ? 756329665 : -183446795) {
               case -183446795:
                  var1.setCancelled(((-1058223607 ^ -1058223608) != 0));
                  String var4 = _jvm_bridge_233().serialize(var1.message()).trim();
                  Bukkit.getScheduler().runTask(this.plugin, _jvm_bridge_234(this, var2, var3, var1, var4));
                  return;
               case 756329665:
                  return;
               default:
                  throw null;
            }
         case 35824548:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_100(Player var1, AdminMenus.InputRequest var2, String var3) {
      switch ((9393 * 9394 & 1) != 0 ? 1439126460 : -313369612) {
         case -313369612:
            this.inputs.put(var1.getUniqueId(), var2);
            var1.sendMessage(_jvm_bridge_235(new String(new char[]{(char)('\uea64' ^ '\uea42'), (char)(29258 ^ 29225)}) + var3));
            return;
         case 1439126460:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_101(PlayerQuitEvent var1) {
      switch ((9470 * 9471 & 1) != 0 ? -1400692623 : -1727644510) {
         case -1727644510:
            _jvm_bridge_236(this, var1.getPlayer());
            return;
         case -1400692623:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_102(Player var1) {
      switch ((7722 * 7723 & 1) != 0 ? -1278904174 : -2074535133) {
         case -2074535133:
            this.inputs.remove(var1.getUniqueId());
            return;
         case -1278904174:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_103(Player var1) {
      switch ((8189 * 8190 & 1) != 0 ? -277681519 : 1109004830) {
         case -277681519:
            throw null;
         case 1109004830:
            return this.inputs.containsKey(var1.getUniqueId());
         default:
            throw null;
      }
   }

   private boolean _native_api_104(Player var1) {
      switch ((6590 * 6591 & 1) != 0 ? 872371365 : 1705930802) {
         case 872371365:
            throw null;
         case 1705930802:
            Inventory var2 = var1.getOpenInventory().getTopInventory();

            return ((switch (var2 != null ? -1827124660 : 1934330357) {
               case -1827124660 -> {
                  switch (var2.getHolder() instanceof AdminMenus.MenuHolder ? 858795641 : 501237207) {
                     case 501237207:
                        break;
                     case 858795641:
                        yield -1704432403 ^ -1704432404;
                        switch (990512583) {
                           case 990512583:
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
               case 1934330357 -> -197560654 + 197560654;
               default -> throw null;
            }) != 0);
         default:
            throw null;
      }
   }

   private void _native_api_105() {
      switch ((9360 * 9361 & 1) != 0 ? -92129476 : -1899892133) {
         case -1899892133:
            this.inputs.clear();
            Iterator var1 = Bukkit.getOnlinePlayers().iterator();

            while (true) {
               switch (var1.hasNext() ? -1564046206 : 2080399139) {
                  case -1564046206:
                     Player var2 = (Player)var1.next();
                     Inventory var3 = var2.getOpenInventory().getTopInventory();
                     switch (var3 != null ? 1281358085 : -245886744) {
                        case 1281358085:
                           switch (var3.getHolder() instanceof AdminMenus.MenuHolder ? 1229756564 : -1645065992) {
                              case -1645065992:
                                 break;
                              case 1229756564:
                                 var2.closeInventory();
                                 break;
                              default:
                                 throw null;
                           }
                        case -245886744:
                           switch (-1538501724) {
                              case -1538501724:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  case 2080399139:
                     return;
                  default:
                     throw null;
               }
            }
         case -92129476:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_106(Player var1) {
      switch ((7816 * 7817 & 1) != 0 ? -580231134 : -776834358) {
         case -776834358:
            switch (var1.hasPermission(
                  new String(
                     new char[]{
                        (char)(14162 ^ 14128),
                        (char)('聺' ^ '耈'),
                        (char)('鹒' ^ '鸧'),
                        (char)('ꖗ' ^ 'ꗿ'),
                        (char)(31742 ^ 31635),
                        (char)('谭' ^ '豌'),
                        (char)('닡' ^ '늒'),
                        (char)(21029 ^ 21073),
                        (char)(8139 ^ 8110),
                        (char)(27643 ^ 27529),
                        (char)(11630 ^ 11584),
                        (char)(12865 ^ 12832),
                        (char)('肼' ^ '胘'),
                        (char)('페' ^ '폵'),
                        (char)(24644 ^ 24621),
                        (char)('햀' ^ '헮')
                     }
                  )
               )
               ? 286471724
               : -783072735) {
               case -783072735:
                  var1.sendMessage(
                     _jvm_bridge_237(
                        new String(
                           new char[]{
                              (char)(18657 ^ 18631),
                              (char)(12661 ^ 12566),
                              (char)('ꂁ' ^ '꒜'),
                              (char)(10904 ^ 11949),
                              (char)('랹' ^ '돻'),
                              (char)(7680 ^ 7712),
                              (char)(27616 ^ 28639),
                              (char)(29517 ^ 30477),
                              (char)('썾' ^ '읎'),
                              (char)('컓' ^ '쫡'),
                              (char)('춃' ^ '춭')
                           }
                        )
                     )
                  );
                  return (((91633673 ^ -91633673) + ((91633673 & -91633673) << 1)) != 0);
               case 286471724:
                  return ((1848687119 ^ 1848687118) != 0);
               default:
                  throw null;
            }
         case -580231134:
            throw null;
         default:
            throw null;
      }
   }

   private double _native_api_107() {
      switch ((1943 * 1944 & 1) != 0 ? -1512381003 : -1965525139) {
         case -1965525139:
            return Math.max(
               1.0,
               Math.min(
                  1000.0,
                  this.plugin
                     .getConfig()
                     .getDouble(
                        new String(
                           new char[]{
                              (char)('锲' ^ '镁'),
                              (char)('\uea45' ^ '\uea20'),
                              (char)('酅' ^ '鄱'),
                              (char)('\ude97' ^ '\udee3'),
                              (char)(28128 ^ 28041),
                              (char)(16845 ^ 16803),
                              (char)(27908 ^ 28003),
                              (char)(12765 ^ 12718),
                              (char)('鋫' ^ '鋅'),
                              (char)('驨' ^ '騋'),
                              (char)('\uee05' ^ '\uee69'),
                              (char)(11748 ^ 11649),
                              (char)(7120 ^ 7089),
                              (char)(24600 ^ 24682),
                              (char)('꠲' ^ 'ꠟ'),
                              (char)('骺' ^ '髟'),
                              (char)('믢' ^ '뮌'),
                              (char)('锡' ^ '镕'),
                              (char)('钇' ^ '铮'),
                              (char)(20055 ^ 20003),
                              (char)(9404 ^ 9429),
                              (char)('跥' ^ '趀'),
                              (char)('뷾' ^ '붍'),
                              (char)('춂' ^ '춯'),
                              (char)(23294 ^ 23180),
                              (char)(9465 ^ 9368),
                              (char)(14279 ^ 14243),
                              (char)(29357 ^ 29380),
                              (char)('렆' ^ '롳'),
                              (char)(4620 ^ 4735)
                           }
                        ),
                        250.0
                     )
               )
            );
         case -1512381003:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_108(Player var1) {
      switch ((8716 * 8717 & 1) != 0 ? -901367712 : 341050033) {
         case -901367712:
            throw null;
         case 341050033:
            double var2 = _jvm_bridge_238(this);
            int var4 = 1758512827 ^ 1758512827;
            Iterator var5 = var1.getNearbyEntities(var2, var2, var2).iterator();

            while (true) {
               switch (var5.hasNext() ? -1372325614 : 693025915) {
                  case -1372325614:
                     Entity var6 = (Entity)var5.next();
                     switch (var6.getLocation().distanceSquared(var1.getLocation()) <= var2 * var2 ? -161140391 : 171140525) {
                        case -161140391:
                           label59:
                           switch (!(var6 instanceof Item) ? 102084208 : -1725375107) {
                              case 102084208:
                                 switch (var6 instanceof AbstractArrow ? -1867470043 : -801318248) {
                                    case -1867470043:
                                       break;
                                    case -801318248:
                                       break label59;
                                    default:
                                       throw null;
                                 }
                              case -1725375107:
                                 var6.remove();
                                 var4++;
                                 break;
                              default:
                                 throw null;
                           }
                        case 171140525:
                           break;
                        default:
                           throw null;
                     }

                     switch (-707890262) {
                        case -707890262:
                           continue;
                        default:
                           throw null;
                     }
                  case 693025915:
                     var1.sendMessage(
                        _jvm_bridge_239(
                           new String(
                                 new char[]{
                                    (char)(21380 ^ 21410),
                                    (char)(15129 ^ 15224),
                                    (char)(5803 ^ 4744),
                                    (char)('鞅' ^ '鎱'),
                                    (char)('ꍁ' ^ 'ꝱ'),
                                    (char)(26326 ^ 25325),
                                    (char)('膆' ^ '薳'),
                                    (char)('갪' ^ 'ꠗ'),
                                    (char)(25355 ^ 26421),
                                    (char)('\ua637' ^ 'ꘗ'),
                                    (char)(12964 ^ 13979),
                                    (char)('끗' ^ '됗'),
                                    (char)(8317 ^ 9288),
                                    (char)('쁉' ^ '쑽'),
                                    (char)('鯌' ^ '鿰'),
                                    (char)('쩰' ^ '칅'),
                                    (char)('韌' ^ '鎎'),
                                    (char)(11739 ^ 10725),
                                    (char)('\ude7a' ^ '\uda48'),
                                    (char)('\ue17e' ^ '\ue15e'),
                                    (char)(7893 ^ 6893),
                                    (char)('ꭺ' ^ 'ꭚ'),
                                    (char)(31234 ^ 32323),
                                    (char)('릢' ^ '뷠'),
                                    (char)('꼢' ^ 'ꭢ'),
                                    (char)('ꀢ' ^ 'ꐗ'),
                                    (char)(23172 ^ 24255),
                                    (char)('\uec22' ^ '\uec18'),
                                    (char)(7543 ^ 7511),
                                    (char)('괣' ^ '괅'),
                                    (char)('釜' ^ '醺')
                                 }
                              )
                              + var4
                        )
                     );
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static boolean _native_api_109(String var0) {
      switch ((9761 * 9762 & 1) != 0 ? -2004974988 : -1543735990) {
         case -2004974988:
            throw null;
         case -1543735990:
            return var0.matches(
               new String(
                  new char[]{
                     (char)('\ue260' ^ '\ue23b'),
                     (char)(9600 ^ 9665),
                     (char)(18228 ^ 18201),
                     (char)('鏨' ^ '鎲'),
                     (char)(26488 ^ 26393),
                     (char)(14242 ^ 14223),
                     (char)(11284 ^ 11374),
                     (char)(25273 ^ 25225),
                     (char)(9108 ^ 9145),
                     (char)('딠' ^ '딙'),
                     (char)('ꚬ' ^ '꛳'),
                     (char)('졷' ^ '졚'),
                     (char)(9324 ^ 9265),
                     (char)('钌' ^ '铷'),
                     (char)(29514 ^ 29563),
                     (char)(5624 ^ 5588),
                     (char)(4876 ^ 4920),
                     (char)(31808 ^ 31864),
                     (char)('쯫' ^ '쮖')
                  }
               )
            );
         default:
            throw null;
      }
   }

   private static int _native_api_110(int var0, int var1) {
      switch ((6582 * 6583 & 1) != 0 ? -269541097 : -1403437932) {
         case -1403437932:
            return Math.max(
               -124857758 + 124857758,
               Math.min(
                  var0, Math.max((126427383 ^ -126427383) + ((126427383 & -126427383) << 1), (var1 - (-249760089 + 249760090)) / _jvm_bridge_240().length)
               )
            );
         case -269541097:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_111(Inventory var1, String var2, int var3, int var4) {
      switch ((70 * 71 & 1) != 0 ? 1163930679 : 35912293) {
         case 35912293:
            switch (var3 > 0 ? -1051976394 : -1037934197) {
               case -1051976394:
                  int var10001 = (173056499 ^ -173056454) + ((173056499 & -173056454) << 1);
                  Material var10003 = Material.ARROW;
                  String var10004 = _str_4431fb(185, 1830404895);
                  int var6 = var3 - (630092033 ^ 630092032);
                  var1.setItem(
                     var10001,
                     _jvm_bridge_241(
                        this,
                        var10003,
                        var10004,
                        _str_4431fb(154, 374467031) + var2 + _str_4431fb(155, -258331098) + var6,
                        new String[(16104514 ^ -16104514) + ((16104514 & -16104514) << 1)]
                     )
                  );
               case -1037934197:
                  switch ((var3 + (116318912 ^ 116318913)) * _jvm_bridge_242().length < var4 ? -824005097 : -1415837806) {
                     case -824005097:
                        int var9 = (69842011 ^ -69841959) + ((69842011 & -69841959) << 1);
                        Material var11 = Material.ARROW;
                        String var13 = _str_4431fb(186, -817771979);
                        int var7 = var3 + (29406555 ^ -29406554) + ((29406555 & -29406554) << 1);
                        var1.setItem(
                           var9,
                           _jvm_bridge_243(
                              this, var11, var13, _str_4431fb(154, 374467031) + var2 + _str_4431fb(155, -258331098) + var7, new String[-91009081 + 91009081]
                           )
                        );
                     case -1415837806:
                        int var10 = 756778777 ^ 756778793;
                        Material var12 = Material.PAPER;
                        int var14 = var3 + (-1877576802 ^ -1877576801);
                        int var8 = Math.max(1954216347 ^ 1954216346, (var4 + _jvm_bridge_244().length - (-605134744 ^ -605134743)) / _jvm_bridge_245().length);
                        int var5 = var14;
                        var1.setItem(
                           var10,
                           _jvm_bridge_246(
                              this,
                              var12,
                              _str_4431fb(187, -1450526646) + var5 + _str_4431fb(188, 196289778) + var8,
                              _str_4431fb(70, 2015723748),
                              new String[1104850786 ^ 1104850786]
                           )
                        );
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 1163930679:
            throw null;
         default:
            throw null;
      }
   }

   private Inventory _native_api_112(String var1, String var2) {
      Inventory var4;

      int var5 = switch ((2691 * 2692 & 1) != 0 ? 1073853323 : -668744667) {
         case -668744667 -> {
            AdminMenus.MenuHolder var3 = new AdminMenus.MenuHolder(var2);
            var4 = Bukkit.createInventory(
               var3,
               152111500 ^ 152111546,
               _jvm_bridge_247()
                  .append(
                     _jvm_bridge_248(
                           new String(
                                 new char[]{
                                    (char)(29531 ^ 29563),
                                    (char)(25458 ^ 25428),
                                    (char)('躥' ^ '躝'),
                                    (char)('\uf38f' ^ '펵'),
                                    (char)(6958 ^ 6926),
                                    (char)('鸒' ^ '鸴'),
                                    (char)('雽' ^ '際')
                                 }
                              )
                              + var1
                        )
                        .decoration(TextDecoration.BOLD, ((-1054008663 ^ -1054008663) != 0))
                  )
            );
            var3.inventory = var4;
            yield -649145060 ^ -649145060;
         }
         case 1073853323 -> throw null;
         default -> throw null;
      };

      while (true) {
         switch (var5 < var4.getSize() ? 1179281876 : 578095846) {
            case 578095846:
               int var10001 = 1693972018 ^ 1693971975;
               Material var10003 = Material.BARRIER;
               String var10004 = new String(
                  new char[]{
                     (char)(17878 ^ 17904),
                     (char)('軧' ^ '躄'),
                     (char)('묭' ^ '뼿'),
                     (char)(17315 ^ 18408),
                     (char)(26938 ^ 28031),
                     (char)(9100 ^ 10162),
                     (char)(7845 ^ 6801)
                  }
               );
               String var10005 = _str_4431fb(148, 1126034236);
               String[] var10006 = new String[(202874251 ^ -202874250) + ((202874251 & -202874250) << 1)];
               var10006[(259698565 ^ -259698565) + ((259698565 & -259698565) << 1)] = _str_4431fb(189, -168040330);
               var4.setItem(var10001, _jvm_bridge_250(this, var10003, var10004, var10005, var10006));
               return var4;
            case 1179281876:
               int var6 = var5 / (-404312494 ^ -404312485);
               int var7 = var5 % (482198298 ^ 482198291);
               label103:
               switch (var6 != 0 ? -1814111177 : 2078994589) {
                  case -1814111177:
                     switch (var6 != (69605992 ^ -69605987) + ((69605992 & -69605987) << 1) ? -1835278715 : 343444556) {
                        case -1835278715:
                           switch (var7 != 0 ? -1638328457 : 2007633816) {
                              case -1638328457:
                                 switch (var7 == (-1107867792 ^ -1107867784) ? -441769625 : 1686164023) {
                                    case -441769625:
                                       break;
                                    case 1686164023:
                                       break label103;
                                    default:
                                       throw null;
                                 }
                              case 2007633816:
                                 break;
                              default:
                                 throw null;
                           }
                        case 343444556:
                           break;
                        default:
                           throw null;
                     }
                  case 2078994589:
                     Material var8 = switch (var7 != 0 ? 385434307 : -424244652) {
                        case 385434307 -> {
                           switch (var7 == -89471210 + 89471218 ? -306550486 : 1091264065) {
                              case -306550486:
                                 break;
                              case 1091264065:
                                 yield Material.BLACK_STAINED_GLASS_PANE;
                              default:
                                 throw null;
                           }
                        }
                        case -424244652 -> {
                           yield Material.CYAN_STAINED_GLASS_PANE;
                           switch (-475280128) {
                              case -475280128:
                              default:
                                 throw null;
                           }
                        }
                        default -> throw null;
                     };
                     var4.setItem(
                        var5,
                        _jvm_bridge_249(
                           this,
                           var8,
                           new String(new char[]{(char)('\ue27e' ^ '\ue25e')}),
                           new String(new char[]{(char)(18850 ^ 18892), (char)(8413 ^ 8370), (char)(4445 ^ 4403), (char)('\udbda' ^ '\udbbf')}),
                           new String[-199556035 + 199556035]
                        )
                     );
                     break;
                  default:
                     throw null;
               }

               var5++;
               switch (-1937891497) {
                  case -1937891497:
                     continue;
                  default:
                     throw null;
               }
            default:
               throw null;
         }
      }
   }

   private void _native_api_113(Inventory var1, String var2, String[] var3) {
      switch ((6405 * 6406 & 1) != 0 ? 791992510 : 326788371) {
         case 326788371:
            var1.setItem(
               -39428765 + 39428769,
               _jvm_bridge_251(
                  this,
                  Material.NETHER_STAR,
                  var2,
                  new String(new char[]{(char)('鞑' ^ '響'), (char)('釓' ^ '醼'), (char)(27178 ^ 27204), (char)(14958 ^ 14859)}),
                  var3
               )
            );
            return;
         case 791992510:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_114(Inventory var1, String var2) {
      switch ((8647 * 8648 & 1) != 0 ? 1866805146 : 1563058556) {
         case 1563058556:
            int var10001 = -107477603 + 107477652;
            Material var10003 = Material.ARROW;
            String var10004 = new String(
               new char[]{
                  (char)(8670 ^ 8696),
                  (char)(12711 ^ 12741),
                  (char)(6200 ^ 14760),
                  (char)('붒' ^ '붲'),
                  (char)('꺏' ^ 'ꪒ'),
                  (char)(9111 ^ 10151),
                  (char)(14832 ^ 15815),
                  (char)(25703 ^ 24663),
                  (char)(4447 ^ 5483)
               }
            );
            String[] var10006 = new String[-62105315 + 62105316];
            var10006[-125564302 + 125564302] = new String(
               new char[]{
                  (char)('\ueb43' ^ '\ueb65'),
                  (char)(6957 ^ 6938),
                  (char)(5640 ^ 4634),
                  (char)(20124 ^ 19113),
                  (char)('\uee8f' ^ '\ueacf'),
                  (char)(6632 ^ 7637),
                  (char)(31819 ^ 30728),
                  (char)('郳' ^ '钱'),
                  (char)(30299 ^ 29207),
                  (char)('\uec8f' ^ '\ue8ce'),
                  (char)(20817 ^ 21790),
                  (char)('魃' ^ '魣'),
                  (char)('\uedf8' ^ '\ue9ca'),
                  (char)('舵' ^ '舕'),
                  (char)(12917 ^ 13898),
                  (char)(30706 ^ 29618),
                  (char)('薹' ^ '膌'),
                  (char)('\ued8f' ^ '\ue9bb'),
                  (char)(9836 ^ 8743),
                  (char)('鳺' ^ '风'),
                  (char)(16873 ^ 17834),
                  (char)(11587 ^ 10506),
                  (char)(18343 ^ 17311),
                  (char)(17106 ^ 18155),
                  (char)(23828 ^ 23860),
                  (char)('艙' ^ '蘙'),
                  (char)(6420 ^ 7460),
                  (char)('\ud86a' ^ '\udc5d'),
                  (char)(16518 ^ 17586),
                  (char)(29178 ^ 30159),
                  (char)('딳' ^ '너')
               }
            );
            var1.setItem(var10001, _jvm_bridge_252(this, var10003, var10004, var2, var10006));
            return;
         case 1866805146:
            throw null;
         default:
            throw null;
      }
   }

   private static Component _native_api_115(String var0) {
      switch ((1127 * 1128 & 1) != 0 ? 607689611 : -1804116561) {
         case -1804116561:
            return _jvm_bridge_253().deserialize(var0).decoration(TextDecoration.ITALIC, ((-9544243 + 9544243) != 0));
         case 607689611:
            throw null;
         default:
            throw null;
      }
   }

   private static Component _native_api_116() {
      switch ((3823 * 3824 & 1) != 0 ? -1327460835 : -55649693) {
         case -1327460835:
            throw null;
         case -55649693:
            String var0 = new String(
               new char[]{
                  (char)(9276 ^ 9342),
                  (char)(6986 ^ 6968),
                  (char)('醾' ^ '釋'),
                  (char)('郟' ^ '邷'),
                  (char)('訅' ^ '詑'),
                  (char)('\ud9ac' ^ '\ud9de'),
                  (char)('궽' ^ '귔'),
                  (char)('\udaad' ^ '\udad9'),
                  (char)('눺' ^ '뉕'),
                  (char)('\udf3f' ^ '\udf51')
               }
            );
            Component var1 = ((TextComponent)_jvm_bridge_254().decoration(TextDecoration.BOLD, ((-81629275 + 81629276) != 0)))
               .decoration(TextDecoration.ITALIC, (((1401244 ^ -1401244) + ((1401244 & -1401244) << 1)) != 0));
            TextColor var2 = _jvm_bridge_255(-68874844 + 73126700);
            TextColor var3 = _jvm_bridge_256((49176675 ^ -41090660) + ((49176675 & -41090660) << 1));
            int var4 = -73655319 + 73655319;

            while (true) {
               switch (var4 < var0.length() ? -201276602 : 763505287) {
                  case -201276602:
                     var1 = var1.append(
                        _jvm_bridge_258(
                           String.valueOf(var0.charAt(var4)),
                           _jvm_bridge_257((float)var4 / (float)(var0.length() - ((216235855 ^ -216235854) + ((216235855 & -216235854) << 1))), var2, var3)
                        )
                     );
                     var4++;
                     switch (-370348851) {
                        case -370348851:
                           continue;
                        default:
                           throw null;
                     }
                  case 763505287:
                     return var1;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private ItemStack _native_api_117(Material var1, String var2, String var3, String[] var4) {
      switch ((4340 * 4341 & 1) != 0 ? -1231378165 : -650561656) {
         case -1231378165:
            throw null;
         case -650561656:
            ItemStack var5 = new ItemStack(var1);
            ItemMeta var6 = var5.getItemMeta();
            var6.displayName(_jvm_bridge_259(var2));
            var6.lore(Arrays.stream(var4).map(_jvm_bridge_260()).toList());
            var6.getPersistentDataContainer().set(_jvm_bridge_261(this.module), PersistentDataType.STRING, var3);
            ItemFlag[] var10001 = new ItemFlag[(35018231 ^ -35018229) + ((35018231 & -35018229) << 1)];
            var10001[(97634817 ^ -97634817) + ((97634817 & -97634817) << 1)] = ItemFlag.HIDE_ATTRIBUTES;
            var10001[-94608176 + 94608177] = ItemFlag.HIDE_ENCHANTS;
            var6.addItemFlags(var10001);
            var5.setItemMeta(var6);
            return var5;
         default:
            throw null;
      }
   }

   private void _native_api_118(UUID var1, AdminMenus.InputRequest var2, AsyncChatEvent var3, String var4) {
      if ((861 * 862 & 1) != 0) {
         throw null;
      } else if (this.inputs.remove(var1, var2) && var3.getPlayer().isOnline()) {
         Player var5 = var3.getPlayer();
         if (_jvm_bridge_262(this, var5)) {
            if (!var4.equalsIgnoreCase(_str_4431fb(190, 1445219330)) && !var4.equalsIgnoreCase(_str_4431fb(191, 812436949))) {
               if (var2.kind.equals(_str_4431fb(162, 605407695))) {
                  if (!_jvm_bridge_264(this).contains(var2.target)) {
                     var5.sendMessage(_jvm_bridge_265(_str_4431fb(192, -1835752462)));
                  } else if (!var4.isBlank()
                     && var4.length() <= (242182557 ^ -242182429) + ((242182557 & -242182429) << 1)
                     && var4.indexOf((178372756 ^ -178372722) + ((178372756 & -178372722) << 1)) < 0
                     && var4.indexOf(-212746449 + 212746541) < 0
                     && !var4.chars().anyMatch(_jvm_bridge_266())) {
                     if (_jvm_bridge_268(
                        this.module, var5, _str_4431fb(194, -586781173), Map.of(_str_4431fb(158, -1657559789), var2.target, _str_4431fb(162, 605407695), var4)
                     )) {
                        FileConfiguration var10000 = this.plugin.getConfig();
                        String var11 = var2.target;
                        var10000.set(_str_4431fb(56, -1490151940) + var11 + _str_4431fb(63, -727076175), var4);
                        this.plugin.saveConfig();
                     }
                  } else {
                     _jvm_bridge_267(this, var5, var2, _str_4431fb(193, 2094919702));
                  }
               } else {
                  long var6;
                  try {
                     var6 = Long.parseLong(var4.replace(_str_4431fb(195, -1085357028), ""));
                  } catch (NumberFormatException var10) {
                     _jvm_bridge_269(this, var5, var2, _str_4431fb(196, 427279527));
                     return;
                  }

                  if (var6 > 0L && var6 <= (-1307186182451311304L ^ -1307185188914733768L)) {
                     String var9 = var2.kind;
                     _jvm_bridge_271(
                        this.module,
                        var5,
                        _str_4431fb(198, 1709747043) + var9 + _str_4431fb(199, -971973879),
                        Map.of(_str_4431fb(157, 856327728), var5.getName(), _str_4431fb(200, -1604790425), Long.toString(var6))
                     );
                  } else {
                     _jvm_bridge_270(this, var5, var2, _str_4431fb(197, -71286832));
                  }
               }
            } else {
               _jvm_bridge_263(this, var5);
            }
         }
      }
   }

   private void _native_api_119(AdminMenus.MenuHolder var1, Player var2, Inventory var3, String var4, boolean var5) {
      switch ((7868 * 7869 & 1) != 0 ? -1994108172 : 1283937630) {
         case -1994108172:
            throw null;
         case 1283937630:
            var1.busy = (((150727236 ^ -150727236) + ((150727236 & -150727236) << 1)) != 0);
            switch (var2.isOnline() ? -2134663610 : -1426646900) {
               case -2134663610:
                  switch (var2.getOpenInventory().getTopInventory() != var3 ? 1897999180 : 2081249061) {
                     case 1897999180:
                        break;
                     case 2081249061:
                        switch (!_jvm_bridge_272(this, var2) ? -1220883925 : -352451162) {
                           case -1220883925:
                              var2.closeInventory();
                              return;
                           case -352451162:
                              _jvm_bridge_273(this, var2, var4, var5, var1);
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -1426646900:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static Predicate _jvm_bridge_120() {
      return AdminMenus::validId;
   }

   private static Predicate _jvm_bridge_121() {
      return AdminMenus::validId;
   }

   private static Predicate _jvm_bridge_122() {
      return AdminMenus::validId;
   }

   private static Runnable _jvm_bridge_123(AdminMenus var0, AdminMenus.MenuHolder var1, Player var2, Inventory var3, String var4, boolean var5) {
      return () -> this._native_api_119(var1, var2, var3, var4, var5);
   }

   private static Runnable _jvm_bridge_124(AdminMenus var0, UUID var1, AdminMenus.InputRequest var2, AsyncChatEvent var3, String var4) {
      return () -> this._native_api_118(var1, var2, var3, var4);
   }

   private static Function _jvm_bridge_125() {
      return AdminMenus::text;
   }

   private static IntPredicate _jvm_bridge_126() {
      return Character::isISOControl;
   }

   private static boolean _jvm_bridge_127(AdminMenus var0, Player var1) {
      return var0.canUse(var1);
   }

   private static void _jvm_bridge_128(MasterModule var0, Player var1) {
      var0.pauseWizard(var1);
   }

   private static void _jvm_bridge_129(AdminMenus var0, Player var1) {
      var0.cancelInput(var1);
   }

   private static Inventory _jvm_bridge_130(AdminMenus var0, String var1, String var2) {
      return var0.menu(var1, var2);
   }

   private static boolean _jvm_bridge_131(MasterModule var0) {
      return var0.isComplete();
   }

   private static void _jvm_bridge_132(AdminMenus var0, Inventory var1, String var2, String[] var3) {
      var0.header(var1, var2, var3);
   }

   private static Component _jvm_bridge_133() {
      return _f_53d542();
   }

   private static ItemStack _jvm_bridge_134(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_135(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_136(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_137(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_138(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static Inventory _jvm_bridge_139(AdminMenus var0, String var1, String var2) {
      return var0.menu(var1, var2);
   }

   private static void _jvm_bridge_140(AdminMenus var0, Inventory var1, String var2, String[] var3) {
      var0.header(var1, var2, var3);
   }

   private static ItemStack _jvm_bridge_141(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_142(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_143(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_144(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static void _jvm_bridge_145(AdminMenus var0, Inventory var1, String var2) {
      var0.back(var1, var2);
   }

   private static Predicate _jvm_bridge_146() {
      return _lambda_bridge_38();
   }

   private static Predicate _jvm_bridge_147() {
      return _lambda_bridge_39();
   }

   private static List _jvm_bridge_148(AdminMenus var0) {
      return var0.kits();
   }

   private static List _jvm_bridge_149(AdminMenus var0) {
      return var0.groups();
   }

   private static int _jvm_bridge_150(int var0, int var1) {
      return clampPage(var0, var1);
   }

   private static Inventory _jvm_bridge_151(AdminMenus var0, String var1, String var2) {
      return var0.menu(var1, var2);
   }

   private static void _jvm_bridge_152(AdminMenus var0, Inventory var1, String var2, String[] var3) {
      var0.header(var1, var2, var3);
   }

   private static int[] _jvm_bridge_153() {
      return _f_2da19d();
   }

   private static int[] _jvm_bridge_154() {
      return _f_7deff0();
   }

   private static int[] _jvm_bridge_155() {
      return _f_a56d70();
   }

   private static int[] _jvm_bridge_156() {
      return _f_b556d4();
   }

   private static ItemStack _jvm_bridge_157(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_158(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static void _jvm_bridge_159(AdminMenus var0, Inventory var1, String var2, int var3, int var4) {
      var0.pagination(var1, var2, var3, var4);
   }

   private static void _jvm_bridge_160(AdminMenus var0, Inventory var1, String var2) {
      var0.back(var1, var2);
   }

   private static Inventory _jvm_bridge_161(AdminMenus var0, String var1, String var2) {
      return var0.menu(var1, var2);
   }

   private static void _jvm_bridge_162(AdminMenus var0, Inventory var1, String var2, String[] var3) {
      var0.header(var1, var2, var3);
   }

   private static ItemStack _jvm_bridge_163(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static double _jvm_bridge_164(AdminMenus var0) {
      return var0.radius();
   }

   private static ItemStack _jvm_bridge_165(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_166(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_167(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_168(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_169(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_170(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static void _jvm_bridge_171(AdminMenus var0, Inventory var1, String var2) {
      var0.back(var1, var2);
   }

   private static ConfigurationSection _jvm_bridge_172(AdminMenus var0) {
      return var0.eventSource();
   }

   private static Predicate _jvm_bridge_173() {
      return _lambda_bridge_40();
   }

   private static ConfigurationSection _jvm_bridge_174(AdminMenus var0) {
      return var0.eventSource();
   }

   private static List _jvm_bridge_175(AdminMenus var0) {
      return var0.eventIds();
   }

   private static int _jvm_bridge_176(int var0, int var1) {
      return clampPage(var0, var1);
   }

   private static Inventory _jvm_bridge_177(AdminMenus var0, String var1, String var2) {
      return var0.menu(var1, var2);
   }

   private static void _jvm_bridge_178(AdminMenus var0, Inventory var1, String var2, String[] var3) {
      var0.header(var1, var2, var3);
   }

   private static int[] _jvm_bridge_179() {
      return _f_8525b5();
   }

   private static int[] _jvm_bridge_180() {
      return _f_8d94a8();
   }

   private static int[] _jvm_bridge_181() {
      return _f_e7eb6f();
   }

   private static int[] _jvm_bridge_182() {
      return _f_1c5579();
   }

   private static ItemStack _jvm_bridge_183(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_184(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_185(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_186(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_187(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static void _jvm_bridge_188(AdminMenus var0, Inventory var1, String var2, int var3, int var4) {
      var0.pagination(var1, var2, var3, var4);
   }

   private static void _jvm_bridge_189(AdminMenus var0, Inventory var1, String var2) {
      var0.back(var1, var2);
   }

   private static Inventory _jvm_bridge_190(AdminMenus var0, String var1, String var2) {
      return var0.menu(var1, var2);
   }

   private static void _jvm_bridge_191(AdminMenus var0, Inventory var1, String var2, String[] var3) {
      var0.header(var1, var2, var3);
   }

   private static ItemStack _jvm_bridge_192(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_193(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static void _jvm_bridge_194(AdminMenus var0, Inventory var1, String var2) {
      var0.back(var1, var2);
   }

   private static NamespacedKey _jvm_bridge_195(MasterModule var0) {
      return var0.actionKey();
   }

   private static Runnable _jvm_bridge_196(AdminMenus var0, AdminMenus.MenuHolder var1, Player var2, Inventory var3, String var4, boolean var5) {
      return _lambda_bridge_41(var0, var1, var2, var3, var4, var5);
   }

   private static void _jvm_bridge_197(AdminMenus var0, Player var1) {
      var0.openMain(var1);
   }

   private static void _jvm_bridge_198(AdminMenus var0, Player var1) {
      var0.openStorage(var1);
   }

   private static void _jvm_bridge_199(AdminMenus var0, Player var1) {
      var0.openServer(var1);
   }

   private static void _jvm_bridge_200(AdminMenus var0, Player var1, String var2, int var3) {
      var0.openList(var1, var2, var3);
   }

   private static void _jvm_bridge_201(AdminMenus var0, Player var1, int var2) {
      var0.openEvents(var1, var2);
   }

   private static void _jvm_bridge_202(AdminMenus var0, Player var1) {
      var0.openServer(var1);
   }

   private static void _jvm_bridge_203(AdminMenus var0, Player var1) {
      var0.clearEntities(var1);
   }

   private static String _jvm_bridge_204(String var0) {
      return MasterModule.color(var0);
   }

   private static void _jvm_bridge_205(MasterModule var0) {
      var0.reloadPlugin();
   }

   private static String _jvm_bridge_206(String var0) {
      return MasterModule.color(var0);
   }

   private static void _jvm_bridge_207(AdminMenus var0, Player var1) {
      var0.openServer(var1);
   }

   private static void _jvm_bridge_208(AdminMenus var0, Player var1, String var2, boolean var3, AdminMenus.MenuHolder var4) {
      var0.dynamic(var1, var2, var3, var4);
   }

   private static void _jvm_bridge_209(AdminMenus var0, Player var1, int var2) {
      var0.openEvents(var1, var2);
   }

   private static void _jvm_bridge_210(AdminMenus var0, Player var1, String var2, int var3) {
      var0.openList(var1, var2, var3);
   }

   private static List _jvm_bridge_211(AdminMenus var0) {
      return var0.groups();
   }

   private static boolean _jvm_bridge_212(MasterModule var0, Player var1, String var2, Map var3) {
      return var0.runConfigured(var1, var2, var3);
   }

   private static List _jvm_bridge_213(AdminMenus var0) {
      return var0.kits();
   }

   private static boolean _jvm_bridge_214(MasterModule var0, Player var1, String var2, Map var3) {
      return var0.runConfigured(var1, var2, var3);
   }

   private static List _jvm_bridge_215(AdminMenus var0) {
      return var0.groups();
   }

   private static boolean _jvm_bridge_216(MasterModule var0, Player var1, String var2, Map var3) {
      return var0.runConfigured(var1, var2, var3);
   }

   private static void _jvm_bridge_217(AdminMenus var0, Player var1, String var2, String var3) {
      var0.requestInput(var1, var2, var3);
   }

   private static void _jvm_bridge_218(AdminMenus var0, Player var1, String var2, String var3) {
      var0.requestInput(var1, var2, var3);
   }

   private static List _jvm_bridge_219(AdminMenus var0) {
      return var0.eventIds();
   }

   private static boolean _jvm_bridge_220(MasterModule var0, Player var1, String var2, Map var3) {
      return var0.runConfigured(var1, var2, var3);
   }

   private static boolean _jvm_bridge_221(MasterModule var0, Player var1, String var2, Map var3) {
      return var0.runConfigured(var1, var2, var3);
   }

   private static void _jvm_bridge_222(AdminMenus var0, Player var1, int var2) {
      var0.openEvents(var1, var2);
   }

   private static void _jvm_bridge_223(AdminMenus var0, Player var1, String var2) {
      var0.openConfirm(var1, var2);
   }

   private static String _jvm_bridge_224(String var0) {
      return MasterModule.color(var0);
   }

   private static void _jvm_bridge_225(AdminMenus var0, Player var1) {
      var0.openServer(var1);
   }

   private static boolean _jvm_bridge_226(MasterModule var0) {
      return var0.resetSetup();
   }

   private static String _jvm_bridge_227(String var0) {
      return MasterModule.color(var0);
   }

   private static boolean _jvm_bridge_228(MasterModule var0, Player var1, String var2, Map var3) {
      return var0.runConfigured(var1, var2, var3);
   }

   private static boolean _jvm_bridge_229(MasterModule var0, Player var1, String var2, Map var3) {
      return var0.runConfigured(var1, var2, var3);
   }

   private static void _jvm_bridge_230(MasterModule var0, Player var1) {
      var0.pauseWizard(var1);
   }

   private static String _jvm_bridge_231(String var0) {
      return MasterModule.color(var0);
   }

   private static String _jvm_bridge_232(String var0) {
      return MasterModule.color(var0);
   }

   private static PlainTextComponentSerializer _jvm_bridge_233() {
      return PlainTextComponentSerializer.plainText();
   }

   private static Runnable _jvm_bridge_234(AdminMenus var0, UUID var1, AdminMenus.InputRequest var2, AsyncChatEvent var3, String var4) {
      return _lambda_bridge_42(var0, var1, var2, var3, var4);
   }

   private static String _jvm_bridge_235(String var0) {
      return MasterModule.color(var0);
   }

   private static void _jvm_bridge_236(AdminMenus var0, Player var1) {
      var0.cancelInput(var1);
   }

   private static String _jvm_bridge_237(String var0) {
      return MasterModule.color(var0);
   }

   private static double _jvm_bridge_238(AdminMenus var0) {
      return var0.radius();
   }

   private static String _jvm_bridge_239(String var0) {
      return MasterModule.color(var0);
   }

   private static int[] _jvm_bridge_240() {
      return _f_6d951a();
   }

   private static ItemStack _jvm_bridge_241(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static int[] _jvm_bridge_242() {
      return _f_aad2b9();
   }

   private static ItemStack _jvm_bridge_243(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static int[] _jvm_bridge_244() {
      return _f_306040();
   }

   private static int[] _jvm_bridge_245() {
      return _f_b9e8f7();
   }

   private static ItemStack _jvm_bridge_246(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static Component _jvm_bridge_247() {
      return _f_938303();
   }

   private static Component _jvm_bridge_248(String var0) {
      return text(var0);
   }

   private static ItemStack _jvm_bridge_249(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_250(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_251(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static ItemStack _jvm_bridge_252(AdminMenus var0, Material var1, String var2, String var3, String[] var4) {
      return var0.item(var1, var2, var3, var4);
   }

   private static LegacyComponentSerializer _jvm_bridge_253() {
      return _f_a88a6f();
   }

   private static TextComponent _jvm_bridge_254() {
      return Component.empty();
   }

   private static TextColor _jvm_bridge_255(int var0) {
      return TextColor.color(var0);
   }

   private static TextColor _jvm_bridge_256(int var0) {
      return TextColor.color(var0);
   }

   private static TextColor _jvm_bridge_257(float var0, RGBLike var1, RGBLike var2) {
      return TextColor.lerp(var0, var1, var2);
   }

   private static TextComponent _jvm_bridge_258(String var0, TextColor var1) {
      return Component.text(var0, var1);
   }

   private static Component _jvm_bridge_259(String var0) {
      return text(var0);
   }

   private static Function _jvm_bridge_260() {
      return _lambda_bridge_43();
   }

   private static NamespacedKey _jvm_bridge_261(MasterModule var0) {
      return var0.actionKey();
   }

   private static boolean _jvm_bridge_262(AdminMenus var0, Player var1) {
      return var0.canUse(var1);
   }

   private static void _jvm_bridge_263(AdminMenus var0, Player var1) {
      var0.openMain(var1);
   }

   private static List _jvm_bridge_264(AdminMenus var0) {
      return var0.groups();
   }

   private static String _jvm_bridge_265(String var0) {
      return MasterModule.color(var0);
   }

   private static IntPredicate _jvm_bridge_266() {
      return _lambda_bridge_44();
   }

   private static void _jvm_bridge_267(AdminMenus var0, Player var1, AdminMenus.InputRequest var2, String var3) {
      var0.retry(var1, var2, var3);
   }

   private static boolean _jvm_bridge_268(MasterModule var0, Player var1, String var2, Map var3) {
      return var0.runConfigured(var1, var2, var3);
   }

   private static void _jvm_bridge_269(AdminMenus var0, Player var1, AdminMenus.InputRequest var2, String var3) {
      var0.retry(var1, var2, var3);
   }

   private static void _jvm_bridge_270(AdminMenus var0, Player var1, AdminMenus.InputRequest var2, String var3) {
      var0.retry(var1, var2, var3);
   }

   private static boolean _jvm_bridge_271(MasterModule var0, Player var1, String var2, Map var3) {
      return var0.runConfigured(var1, var2, var3);
   }

   private static boolean _jvm_bridge_272(AdminMenus var0, Player var1) {
      return var0.canUse(var1);
   }

   private static void _jvm_bridge_273(AdminMenus var0, Player var1, String var2, boolean var3, AdminMenus.MenuHolder var4) {
      var0.route(var1, var2, var3, var4);
   }

   private static record InputRequest(String kind, String target) {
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
      private static String[] _c_9a872b;
      private static byte[][] _b_cb34ec;

      @Override
      public final String toString() {
         return this._native_api_10();
      }

      @Override
      public final int hashCode() {
         return this._native_api_11();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_12(var1);
      }

      public String kind() {
         return this._native_api_13();
      }

      public String target() {
         return this._native_api_14();
      }

      private static void _sec_d9b008() {
      }

      static {
         _native_clinit_15();
      }

      private static String _str_f67ec1(int var0, int var1) {
         String var2 = _c_9a872b[var0];
         switch (var2 != null ? -515562974 : -126555300) {
            case -515562974:
               return var2;
            case -126555300:
               byte[] var3 = _b_cb34ec[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -95,
                  16,
                  39,
                  65,
                  -25,
                  127,
                  29,
                  -36,
                  -110,
                  -24,
                  51,
                  20,
                  -22,
                  72,
                  -37,
                  34,
                  -84,
                  -28,
                  -95,
                  53,
                  44,
                  -29,
                  -126,
                  -36,
                  38,
                  -116,
                  39,
                  93,
                  -124,
                  59,
                  46,
                  -70
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 38977918 : 1387823918) {
                     case 38977918:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (1287328434) {
                           case 1287328434:
                              continue;
                           default:
                              throw null;
                        }
                     case 1387823918:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_9a872b[var0] = var7;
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
         _b_cb34ec[0] = new byte[]{72, -87, -79, 116, 77, -45, -128, -27, 52, 10, -88, 32, 89, -32};
         _b_cb34ec[1] = new byte[]{-117, -44, -108, -26, -43, -65, -6, 123, -72, 57, -111, -67, -36, -124, 104, -107, -56, 39, 7, -110, 4, 51, 55, 119};
         _b_cb34ec[2] = new byte[]{-63, 30, -54, 88, -60, 99, -26, -57, -81};
         _b_cb34ec[3] = new byte[]{60, -79, 20, -82, 53, -45, 45};
         _b_cb34ec[4] = new byte[]{80, -105, 104, 8, 2};
         _b_cb34ec[5] = new byte[]{120, -87, -74, 110, 62, -57};
      }

      private String _native_api_10() {
         switch ((1454 * 1455 & 1) != 0 ? 955394329 : -1477138089) {
            case -1477138089:
               return _jvm_bridge_16(this);
            case 955394329:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_11() {
         switch ((3207 * 3208 & 1) != 0 ? 1706893449 : 258416632) {
            case 258416632:
               return _jvm_bridge_17(this);
            case 1706893449:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_12(Object var1) {
         switch ((4632 * 4633 & 1) != 0 ? 1495006474 : -1059961834) {
            case -1059961834:
               return _jvm_bridge_18(this, var1);
            case 1495006474:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_13() {
         switch ((4071 * 4072 & 1) != 0 ? 39377011 : -1369355519) {
            case -1369355519:
               return this.kind;
            case 39377011:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_14() {
         switch ((884 * 885 & 1) != 0 ? 1247671007 : -625825063) {
            case -625825063:
               return this.target;
            case 1247671007:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_15() {
         _c_9a872b = new String[6];
         _b_cb34ec = new byte[6][];
         _str_chunk_0();
         _sec_d9b008();
      }

      private static String _jvm_bridge_16(AdminMenus.InputRequest var0) {
         return ("AdminMenus.InputRequest[kind=" + (var0).kind() + ", target=" + (var0).target() + "]");
      }

      private static int _jvm_bridge_17(AdminMenus.InputRequest var0) {
         return java.util.Objects.hash((var0).kind(), (var0).target());
      }

      private static boolean _jvm_bridge_18(AdminMenus.InputRequest var0, Object var1) {
         return ((var1) instanceof AdminMenus.InputRequest _o && java.util.Objects.equals((var0).kind(), _o.kind()) && java.util.Objects.equals((var0).target(), _o.target()));
      }
   }

   private static final class MenuHolder implements InventoryHolder {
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
      private final String kind;
      private Inventory inventory;
      private boolean busy;
      private long expiresAt;
      private static String[] _c_81ab0e;
      private static byte[][] _b_dec462;

      private MenuHolder(String var1) {
         this.kind = var1;
      }

      public Inventory getInventory() {
         return this._native_api_6();
      }

      private static void _sec_16bc6a() {
      }

      static {
         _native_clinit_7();
      }

      private static String _str_bdd45c(int var0, int var1) {
         String var2 = _c_81ab0e[var0];
         switch (var2 != null ? 1578026285 : -2108099233) {
            case -2108099233:
               byte[] var3 = _b_dec462[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  29, 48, 87, -10, 89, -68, -49, 58, 83, 96, -19, -119, 25, 85, 77, 16, 116, 85, 62, -85, 4, -44, -121, 32, -53, 3, 87, 95, -46, -33, 120, -114
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -439330646 : -2142983609) {
                     case -2142983609:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_81ab0e[var0] = var7;
                        return var7;
                     case -439330646:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-795883134) {
                           case -795883134:
                              continue;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case 1578026285:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_dec462[0] = new byte[]{36, -72, 19, -27, 35, 33, -128, 37, 37, -77, -92, -101, 122, -52};
         _b_dec462[1] = new byte[]{-45, -48, 54, 119, -113, 88, -6, -69, -99, -107, -99, 6, -53, -67, 44, -127, -12, -78, 74, 42, -56, 32, -32, -83};
         _b_dec462[2] = new byte[]{-92, 82, 107, -55, -93, -52, -27, 7, -73};
         _b_dec462[3] = new byte[]{99, -25, -75, 63, 104, 102, 46};
         _b_dec462[4] = new byte[]{-121, -113, -54, -103, -41};
         _b_dec462[5] = new byte[]{72, -72, 21, -1, 12, 53};
      }

      private Inventory _native_api_6() {
         switch ((6349 * 6350 & 1) != 0 ? 462666961 : -985264866) {
            case -985264866:
               return this.inventory;
            case 462666961:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_7() {
         _c_81ab0e = new String[6];
         _b_dec462 = new byte[6][];
         _str_chunk_0();
         _sec_16bc6a();
      }
   }
}
