package t.me.bruhstudio.bruhtriton.master;

import io.papermc.paper.event.player.AsyncChatEvent;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.IntPredicate;
import java.util.function.Predicate;
import java.util.logging.Logger;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import net.kyori.adventure.title.Title;
import net.kyori.adventure.title.Title.Times;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.NamespacedKey;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.command.TabExecutor;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.PluginDescriptionFile;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;
import t.me.bruhstudio.bruhtriton.BruhTriton;

public final class MasterModule implements Listener, TabExecutor {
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
   private BukkitTask reminderTask;
   private final Map<UUID, WizardSession> sessions = new ConcurrentHashMap<>();
   private final Set<UUID> pendingInvites = ConcurrentHashMap.newKeySet();
   private YamlConfiguration setup;
   private File setupFile;
   private AdminMenus menus;
   private NamespacedKey actionKey;
   private static final String[] WIZARD_NAMES = new String[]{
      _str_412bdb(110, -434888590),
      _str_412bdb(111, -2016836877),
      _str_412bdb(112, 629177982),
      _str_412bdb(113, -876966409),
      _str_412bdb(114, 1769082625),
      _str_412bdb(115, 254767642),
      _str_412bdb(116, -1394159113),
      _str_412bdb(117, 1386244546),
      _str_412bdb(118, -262672348),
      _str_412bdb(119, -1777490835)
   };
   private static final String[] WIZARD_PROMPTS = new String[]{
      _str_412bdb(120, 935662317),
      _str_412bdb(121, -704739513),
      _str_412bdb(122, 2075501281),
      _str_412bdb(123, 425920874),
      _str_412bdb(124, -1088666569),
      _str_412bdb(125, 1557378290),
      _str_412bdb(126, -1031204566),
      _str_412bdb(127, 1614853651),
      _str_412bdb(128, 108717949),
      _str_412bdb(129, -1540236506)
   };
   private static final String[] WIZARD_KEYS = WizardSession.TEXT_KEYS;
   private static final Times WIZARD_TITLE_TIMES = Times.times(Duration.ZERO, Duration.ofSeconds(30L), Duration.ZERO);
   private static String[] _c_1f7a7 = new String[136];
   private static byte[][] _b_22a9a2 = new byte[136][];

   public MasterModule(BruhTriton var1) {
      this.plugin = var1;
   }

   JavaPlugin host() {
      return this._native_api_99();
   }

   void reloadPlugin() {
      this._native_api_100();
   }

   FileConfiguration getConfig() {
      return this._native_api_101();
   }

   void saveConfig() {
      this._native_api_102();
   }

   File getDataFolder() {
      return this._native_api_103();
   }

   Logger getLogger() {
      return this._native_api_104();
   }

   public static void migrateLegacyFiles(Path var0) {
      _native_api_105(var0);
   }

   public void reload() {
      this._native_api_106();
   }

   private void scheduleReminders() {
      this._native_api_107();
   }

   public void disable() {
      this._native_api_108();
   }

   void pauseWizard(Player var1) {
      this._native_api_109(var1);
   }

   public void enable() {
      this._native_api_110();
   }

   private void printStartupBanner() {
      this._native_api_111();
   }

   public boolean onCommand(CommandSender var1, Command var2, String var3, String[] var4) {
      return this._native_api_112(var1, var2, var3, var4);
   }

   private void handleWizardCommand(Player var1, String[] var2) {
      this._native_api_113(var1, var2);
   }

   @EventHandler
   public void onJoin(PlayerJoinEvent var1) {
      this._native_api_114(var1);
   }

   @EventHandler
   public void onQuit(PlayerQuitEvent var1) {
      this._native_api_115(var1);
   }

   @EventHandler
   public void onChat(AsyncChatEvent var1) {
      this._native_api_116(var1);
   }

   private void displayInviteTitle(Player var1) {
      this._native_api_117(var1);
   }

   private void invite(Player var1) {
      this._native_api_118(var1);
   }

   private void startWizard(Player var1) {
      this._native_api_119(var1);
   }

   private void keepWizardTitlesVisible() {
      this._native_api_120();
   }

   private void remindActiveWizardSteps() {
      this._native_api_121();
   }

   private void displayStepTitle(Player var1, WizardSession var2) {
      this._native_api_122(var1, var2);
   }

   private void showStep(Player var1, WizardSession var2) {
      this._native_api_123(var1, var2);
   }

   private void showCaseKeys(Player var1, WizardSession var2) {
      this._native_api_124(var1, var2);
   }

   private void claimCaseKey(Player var1, WizardSession var2, String var3) {
      this._native_api_125(var1, var2, var3);
   }

   private void showValue(Player var1, int var2, String var3, boolean var4) {
      this._native_api_126(var1, var2, var3, var4);
   }

   private void advance(Player var1, WizardSession var2) {
      this._native_api_127(var1, var2);
   }

   private void finishWizard(Player var1, WizardSession var2) {
      this._native_api_128(var1, var2);
   }

   private Map<String, String> placeholderValues(Map<String, String> var1) {
      return this._native_api_129(var1);
   }

   private void applySavedPlaceholders() {
      this._native_api_130();
   }

   private void finishSetup(Player var1, WizardSession var2) {
      this._native_api_131(var1, var2);
   }

   public boolean runConfigured(Player var1, String var2, Map<String, String> var3) {
      return this._native_api_132(var1, var2, var3);
   }

   public boolean resetSetup() {
      return this._native_api_133();
   }

   public boolean isComplete() {
      return this._native_api_134();
   }

   public NamespacedKey actionKey() {
      return this._native_api_135();
   }

   public AdminMenus menus() {
      return this._native_api_136();
   }

   private boolean saveSetup() {
      return this._native_api_137();
   }

   private void sendReminders() {
      this._native_api_138();
   }

   private void help(Player var1) {
      this._native_api_139(var1);
   }

   public List<String> onTabComplete(CommandSender var1, Command var2, String var3, String[] var4) {
      return this._native_api_140(var1, var2, var3, var4);
   }

   private void line(Player var1) {
      this._native_api_141(var1);
   }

   public Component button(String var1, String var2, String var3, NamedTextColor var4) {
      return this._native_api_142(var1, var2, var3, var4);
   }

   public static String color(String var0) {
      return _native_api_143(var0);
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
      _sec_a00fd3();
   }

   private static Runnable _lambda_bridge_50(MasterModule var0) {
      return _jvm_bridge_147(var0);
   }

   private static Runnable _lambda_bridge_51(MasterModule var0) {
      return _jvm_bridge_148(var0);
   }

   private static Runnable _lambda_bridge_52(MasterModule var0) {
      return _jvm_bridge_149(var0);
   }

   private static Runnable _lambda_bridge_53(MasterModule var0, Player var1) {
      switch ((8982 * 8983 & 1) != 0 ? 1366347597 : -1543524775) {
         case -1543524775:
            return _jvm_bridge_150(var0, var1);
         case 1366347597:
            throw null;
         default:
            throw null;
      }
   }

   private static Runnable _lambda_bridge_54(MasterModule var0, AsyncChatEvent var1, WizardSession var2, int var3, String var4) {
      switch ((6186 * 6187 & 1) != 0 ? -1659505954 : -214516203) {
         case -1659505954:
            throw null;
         case -214516203:
            return _jvm_bridge_151(var0, var1, var2, var3, var4);
         default:
            throw null;
      }
   }

   private static Predicate _lambda_bridge_55(String var0) {
      return _jvm_bridge_152(var0);
   }

   private static IntPredicate _lambda_bridge_56() {
      return _jvm_bridge_153();
   }

   private static void _sec_a00fd3() {
   }

   private static Times _f_79cb26() {
      return WIZARD_TITLE_TIMES;
   }

   private static String[] _f_c9b471() {
      return WIZARD_KEYS;
   }

   private static String[] _f_f1f57f() {
      return WIZARD_KEYS;
   }

   private static String[] _f_e265b5() {
      return WIZARD_KEYS;
   }

   private static String[] _f_fee24a() {
      return WIZARD_PROMPTS;
   }

   private static String[] _f_7f783() {
      return WIZARD_NAMES;
   }

   private static Times _f_15fe77() {
      return WIZARD_TITLE_TIMES;
   }

   private static String[] _f_501293() {
      return WIZARD_NAMES;
   }

   private static String[] _f_87ad62() {
      return WIZARD_NAMES;
   }

   private static String[] _f_51f6c9() {
      return WIZARD_KEYS;
   }

   private static String[] _f_cc0db7() {
      return WIZARD_KEYS;
   }

   private static String[] _f_218b56() {
      return WIZARD_PROMPTS;
   }

   private static String[] _f_cb53e() {
      return WIZARD_KEYS;
   }

   private static String[] _f_8e3acf() {
      return WIZARD_KEYS;
   }

   private static String[] _f_e78d5() {
      return WIZARD_NAMES;
   }

   private static String[] _f_f0a71e() {
      return WIZARD_KEYS;
   }

   private static String[] _f_c854e4() {
      return WIZARD_KEYS;
   }

   private static String[] _f_d2bbeb() {
      return WIZARD_KEYS;
   }

   private static String _str_412bdb(int var0, int var1) {
      String var2 = _c_1f7a7[var0];
      switch (var2 != null ? -970401476 : -1323414149) {
         case -1323414149:
            byte[] var3 = _b_22a9a2[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -120, 112, 7, -49, -14, 7, -128, 53, -86, -78, -55, -122, 73, -70, 97, 56, -67, -84, -39, 14, 101, 28, 13, -41, 9, 94, 1, -126, 42, 24, 57, -51
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 105344116 : 748262839) {
                  case 105344116:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1239265328) {
                        case 1239265328:
                           continue;
                        default:
                           throw null;
                     }
                  case 748262839:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_1f7a7[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case -970401476:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_22a9a2[0] = new byte[]{
         -9,
         -46,
         18,
         103,
         125,
         -23,
         -58,
         -8,
         -79,
         93,
         -68,
         75,
         93,
         85,
         26,
         -12,
         -109,
         66,
         -112,
         51,
         26,
         -100,
         25,
         74,
         118,
         -33,
         21,
         24,
         85,
         -97,
         45,
         82,
         -9,
         -1,
         19,
         80,
         -116,
         -76,
         101,
         91,
         96,
         -7,
         121,
         -21,
         -56,
         -4,
         -55,
         73,
         60,
         -77,
         -52,
         -117,
         27,
         -94,
         24,
         117,
         119,
         -31,
         20,
         47,
         85,
         -107,
         45,
         92,
         -10,
         -51,
         18,
         103,
         125,
         -23,
         -63,
         -8,
         -75,
         93,
         -75,
         75,
         93,
         -66,
         -124,
         -12,
         -109,
         67,
         -94,
         -62,
         75,
         -14,
         74,
         26,
         24,
         -80,
         75,
         79,
         56,
         -9,
         68,
         0,
         -110,
         111,
         18,
         110,
         -115,
         -120,
         -108,
         -87,
         -44,
         15,
         -36,
         46,
         55,
         5,
         116,
         -107,
         50,
         66,
         -99,
         -61,
         116,
         -14,
         77,
         27,
         38,
         -79,
         116,
         79,
         56,
         -9,
         73,
         0,
         -102,
         -97,
         124,
         -14,
         -115,
         -119,
         -107,
         -99,
         -43,
         58,
         44,
         75,
         94,
         85,
         19,
         -11,
         -82,
         67,
         -87,
         -61,
         119,
         -13,
         125,
         26,
         27,
         -79,
         124,
         79,
         60,
         9
      };
   }

   private static void _str_chunk_1() {
      _b_22a9a2[1] = new byte[]{
         -30,
         4,
         23,
         -39,
         44,
         -79,
         -25,
         38,
         2,
         115,
         -85,
         -25,
         -106,
         126,
         113,
         46,
         103,
         26,
         -66,
         29,
         -51,
         -35,
         111,
         -74,
         -42,
         -102,
         17,
         -108,
         -16,
         -82,
         94,
         -34,
         32,
         -79,
         101,
         -82,
         45,
         -61,
         -112,
         35,
         112,
         4,
         -82,
         -107,
         -31,
         123,
         3,
         89,
         98,
         104,
         -55,
         24,
         -65,
         -86,
         106,
         -60,
         -95,
         -97,
         99,
         -29,
         -11,
         -36,
         41,
         -37,
         82,
         -58,
         96,
         -36,
         90,
         -58,
         -30,
         84,
         117,
         118,
         -39,
         -112,
         -109,
         12,
         6,
         43,
         21,
         109,
         -69,
         111,
         -70,
         -40,
         29,
         -63,
         -45,
         -24,
         102,
         -111,
         -126,
         -39,
         91,
         -84,
         87,
         -76,
         23,
         -39,
         40,
         -79,
         -25,
         38,
         2,
         115,
         -85,
         -25,
         -106,
         126,
         113,
         46,
         103,
         26,
         -66,
         29,
         -51,
         -35,
         111,
         -74,
         -42,
         -102,
         17,
         -108,
         -16,
         -82,
         94,
         -34,
         32,
         -79,
         101,
         -82,
         45,
         -61,
         -112,
         35,
         112,
         4,
         -82,
         -107,
         -31,
         123,
         3,
         89,
         98,
         111
      };
      _b_22a9a2[2] = new byte[]{39, -58, 73, 123, -20};
      _b_22a9a2[3] = new byte[]{101, 13, 68, 40, 31, 122, -61, 16, -5, 73, -118, 97, -58, -75, 87, -73, 36, -93, -13, -99, -25, 15, 78, 48};
      _b_22a9a2[4] = new byte[]{56, -67, -3, 54, -60, -54, -72, 112, 26, 127, -15, -61, -7, 119, 89, 125, 13, 97};
      _b_22a9a2[5] = new byte[]{125, -88, 70};
      _b_22a9a2[6] = new byte[]{
         25,
         -30,
         -83,
         71,
         99,
         -107,
         42,
         -33,
         105,
         117,
         43,
         125,
         -116,
         125,
         -113,
         -7,
         99,
         62,
         115,
         68,
         84,
         12,
         -89,
         95,
         -17,
         -124,
         -28,
         68,
         -1,
         -49,
         -109,
         69,
         25,
         -30,
         -83,
         71,
         99,
         -107,
         42,
         -67,
         59,
         32,
         99,
         14,
         -40,
         40,
         -53
      };
   }

   private static void _str_chunk_2() {
      _b_22a9a2[7] = new byte[]{
         59,
         -45,
         -92,
         20,
         -63,
         102,
         84,
         -21,
         -37,
         -92,
         24,
         42,
         79,
         -87,
         -62,
         -29,
         -66,
         -51,
         13,
         -48,
         20,
         10,
         -36,
         123,
         15,
         77,
         -94,
         89,
         41,
         121,
         -19,
         19,
         -7,
         102,
         -42,
         99,
         -12,
         20,
         35,
         -18,
         -87,
         -45,
         29,
         88,
         56,
         -84,
         -80,
         -108,
         -69,
         -65,
         122,
         -43,
         102,
         125,
         -39,
         9,
         120,
         72,
         -48,
         46,
         44,
         11,
         -102,
         22,
         -117,
         17,
         -45,
         17,
         -125,
         17,
         81,
         -103,
         -84,
         -95,
         106,
         93,
         74,
         -37,
         -75,
         -26,
         -52,
         -70,
         8,
         -94,
         99,
         15,
         -82,
         12,
         10,
         63,
         -43,
         92,
         91,
         14,
         -24,
         97,
         -114,
         99,
         -92,
         20,
         -15,
         102,
         84,
         -21,
         -37,
         -92,
         24,
         42,
         79,
         -87,
         -62,
         -29,
         -66,
         -51,
         13,
         -48,
         20,
         10,
         -36,
         123,
         15,
         77,
         -94,
         89,
         41,
         121,
         -19,
         19,
         -7,
         102,
         -42,
         99,
         -12,
         20,
         35,
         -18,
         -87,
         -45,
         29,
         88,
         56,
         -84,
         -80,
         -108,
         -69,
         -116
      };
      _b_22a9a2[8] = new byte[]{
         -28,
         -83,
         -101,
         -74,
         47,
         -38,
         -34,
         59,
         122,
         -37,
         -105,
         -70,
         -102,
         -105,
         -92,
         4,
         65,
         -127,
         20,
         50,
         -111,
         49,
         -50,
         27,
         -107,
         20,
         -81,
         -34,
         -74,
         86,
         -106,
         -95,
         21,
         14,
         -87,
         -107,
         110,
         79,
         46,
         100,
         -58,
         111,
         -105,
         74,
         37,
         103,
         63,
         -12,
         -47,
         113,
         -121,
         -62,
         9,
         -63,
         83,
         27,
         101,
         -125,
         95,
         78,
         70,
         -59,
         103,
         1,
         -28,
         -83,
         89,
         -63,
         43,
         107
      };
      _b_22a9a2[9] = new byte[]{
         18,
         -53,
         -45,
         -56,
         -39,
         -68,
         -106,
         69,
         -116,
         -67,
         -33,
         -60,
         111,
         -15,
         -30,
         122,
         -70,
         -26,
         97,
         -68,
         -16,
         -26,
         95,
         40,
         -38,
         -85,
         23,
         -64,
         34,
         82,
         -114,
         -113,
         -121,
         59,
         -126,
         -115,
         -4,
         76,
         6,
         -121,
         -64,
         -99,
         47,
         -86,
         34,
         -96,
         -122,
         40,
         -42,
         -76,
         63,
         35,
         15,
         58,
         -21,
         -5,
         -109,
         -27,
         23,
         48,
         -80,
         -93,
         47,
         127,
         18,
         -53,
         17,
         125,
         104,
         -68,
         -106,
         69,
         -123,
         -72
      };
   }

   private static void _str_chunk_3() {
      _b_22a9a2[10] = new byte[]{
         68,
         110,
         21,
         105,
         -113,
         25,
         80,
         -28,
         -38,
         24,
         25,
         101,
         56,
         84,
         33,
         -38,
         -42,
         66,
         -103,
         -19,
         50,
         -13,
         113,
         52,
         88,
         -80,
         65,
         96,
         73,
         6,
         25,
         67,
         -76,
         -2,
         38,
         125,
         -49,
         -69,
         -95,
         -122,
         -106,
         50,
         -23,
         12,
         117,
         62,
         65,
         -69,
         113,
         66,
         -98,
         -19,
         57,
         -14,
         79,
         52,
         80,
         -79,
         113,
         96,
         78,
         -10,
         124,
         46,
         -39,
         -98,
         71,
         -36,
         62,
         25,
         80,
         38,
         102,
         -84,
         25,
         -107,
         -123,
         -92,
         -79,
         43,
         -77,
         7,
         -72
      };
      _b_22a9a2[11] = new byte[]{
         -13,
         -62,
         66,
         -117,
         56,
         -75,
         7,
         6,
         111,
         -68,
         78,
         -121,
         -116,
         -8,
         112,
         57,
         94,
         -18,
         -54,
         15,
         -114,
         94,
         31,
         -41,
         -48,
         29,
         39,
         -126,
         -2,
         -86,
         78,
         -93,
         3,
         87,
         113,
         -98,
         121,
         39,
         -9,
         90,
         33,
         -99,
         -66,
         -25,
         -61,
         -81,
         22,
         89,
         54,
         -123,
         -81,
         83,
         -18,
         51,
         122,
         -74,
         -125,
         67,
         -122,
         -125,
         -52,
         90,
         46,
         -51,
         82,
         51,
         34,
         -49,
         41,
         69,
         -103,
         52,
         72,
         -16,
         -44,
         -121,
         -94,
         8,
         -26,
         -55,
         -58,
         30,
         94,
         -1,
         30,
         108,
         63,
         -105
      };
   }

   private static void _str_chunk_4() {
      _b_22a9a2[12] = new byte[]{
         34,
         6,
         -72,
         45,
         -30,
         -77,
         72,
         -46,
         -62,
         113,
         4,
         19,
         86,
         124,
         -34,
         -38,
         -89,
         24,
         17,
         -23,
         13,
         -33,
         -64,
         66,
         22,
         -104,
         -66,
         96,
         48,
         -84,
         -15,
         42,
         -32,
         -77,
         -54,
         90,
         -19,
         -63,
         63,
         -41,
         -80,
         6,
         1,
         97,
         33,
         121,
         -84,
         -83,
         -94,
         106,
         102,
         -20,
         127,
         -88,
         -59,
         48,
         97,
         -99,
         -52,
         23,
         53,
         -34,
         -122,
         47,
         -110,
         -60,
         -49,
         40,
         -102,
         -60,
         77,
         -96,
         -75,
         116,
         118,
         100,
         83,
         14,
         -87,
         -33,
         -43,
         111,
         20,
         -101,
         122,
         -38,
         -78,
         53,
         19,
         -22,
         -55,
         101,
         66,
         -37,
         -12,
         88,
         -105,
         -74,
         -72,
         45,
         -24,
         -77,
         72,
         -46,
         -62,
         113,
         4,
         19,
         86,
         124,
         -34,
         -38,
         -89,
         24,
         17,
         -23,
         13,
         -33,
         -64,
         66,
         22,
         -104,
         -66,
         96,
         48,
         -84,
         -15,
         42,
         -32,
         -77,
         -54,
         90,
         -19,
         -63,
         63,
         -41,
         -80,
         6,
         1,
         97,
         33,
         121,
         -84,
         -83,
         -94,
         103
      };
      _b_22a9a2[13] = new byte[]{117, -20, 127, -75, 28, -102};
      _b_22a9a2[14] = new byte[]{27, 59, -68, 29, 119, 76, 39, -5, 52, -27};
      _b_22a9a2[15] = new byte[]{-4, -72, -9, -1, -54, -55, 119, 4, -56, 103, 34, -16, 45, 101, -120, 15, -54, 114};
      _b_22a9a2[16] = new byte[]{14, 117, -63, 89, 123, 17, 64, -65, 43, -73, 84, 25, -55, -96, -69, -88};
      _b_22a9a2[17] = new byte[]{4, 1, -68, -50, -120, -96, 58, 43, 32, 112, 29, -53, 99, 120, -70, 116, -91, -112};
   }

   private static void _str_chunk_5() {
      _b_22a9a2[18] = new byte[]{
         -86,
         38,
         -13,
         80,
         38,
         -128,
         117,
         -74,
         127,
         7,
         60,
         4,
         -99,
         51,
         -107,
         -125,
         105,
         33,
         45,
         -76,
         65,
         105,
         91,
         -96,
         101,
         61,
         87,
         -23,
         90,
         64,
         115,
         -17,
         92,
         -1,
         3,
         29,
         73,
         -32,
         31,
         -25,
         27,
         85,
         84,
         85,
         -52,
         92,
         -64,
         -22,
         7,
         75,
         70,
         -36,
         -43,
         -5,
         -100,
         4,
         -115,
         -72,
         -82,
         -96,
         -2,
         -112,
         -51,
         122,
         93,
         -57,
         -13,
         120,
         38,
         -121,
         116,
         -121,
         126,
         54,
         60,
         4,
         -100,
         14,
         -107,
         -116,
         105,
         46,
         45,
         -79,
         -80,
         -96,
         7
      };
      _b_22a9a2[19] = new byte[]{
         82,
         -118,
         12,
         -46,
         40,
         -37,
         -117,
         38,
         112,
         111,
         -62,
         -111,
         -109,
         106,
         -102,
         75,
         3,
         28,
         -68,
         124,
         -18,
         -83,
         84,
         -91,
         -128,
         -18,
         101,
         -15,
         -99,
         -88,
         82,
         78,
         82,
         -88,
         12,
         -33,
         41,
         -25,
         -117,
         40,
         112,
         104,
         -61,
         -90,
         109
      };
      _b_22a9a2[20] = new byte[]{37, 42, -5, -25, 80};
      _b_22a9a2[21] = new byte[]{-4, 68, 57, 93, -123};
      _b_22a9a2[22] = new byte[]{-37, -54, 103, 56, -90};
      _b_22a9a2[23] = new byte[]{-10, -63, 67, -123, -119, -69};
      _b_22a9a2[24] = new byte[]{
         23,
         57,
         32,
         -99,
         -101,
         -111,
         -89,
         64,
         -62,
         30,
         -18,
         -10,
         32,
         33,
         71,
         115,
         -43,
         4,
         -2,
         118,
         13,
         -78,
         42,
         -89,
         97,
         -7,
         -42,
         -102,
         44,
         -32,
         123,
         -44,
         -79,
         -120,
         69,
         -41,
         -4,
         -1,
         -57,
         45,
         -96,
         75,
         -66,
         -97,
         115,
         66,
         32,
         32,
         -79,
         84,
         -109,
         22,
         108,
         26
      };
      _b_22a9a2[25] = new byte[]{41, -116, -44, -54};
      _b_22a9a2[26] = new byte[]{125, 14, 6, -77};
      _b_22a9a2[27] = new byte[]{-87, 25, 98, 9};
      _b_22a9a2[28] = new byte[]{-118, -11, -96, -7};
      _b_22a9a2[29] = new byte[]{-93, -11, -28, 87, -52, -125};
      _b_22a9a2[30] = new byte[]{3, -104, 44, 59, 127, -30};
      _b_22a9a2[31] = new byte[]{-88, 21, 29, -116, -53, 124, -106, 103, -97, -42};
      _b_22a9a2[32] = new byte[]{61, -55, 0, 78, 125, -46, -48, -34, 105, 115, -68, 112, -6, 57, 122, -49, 103, 108, -114};
   }

   private static void _str_chunk_6() {
      _b_22a9a2[33] = new byte[]{
         -63,
         0,
         51,
         42,
         77,
         -95,
         -76,
         -11,
         21,
         22,
         -3,
         76,
         -10,
         28,
         84,
         -63,
         3,
         61,
         -19,
         -53,
         -38,
         -65,
         56,
         32,
         70,
         -99,
         86,
         43,
         -59,
         -38,
         94,
         101,
         88,
         -77,
         92,
         103,
         45,
         58
      };
      _b_22a9a2[34] = new byte[]{83, 51, -15, -72, 38, 13, 124, 89, 127, -32, 34};
      _b_22a9a2[35] = new byte[]{
         -64,
         65,
         -122,
         -46,
         76,
         -24,
         1,
         57,
         21,
         103,
         72,
         -118,
         -9,
         83,
         -32,
         52,
         -13,
         46,
         55,
         99,
         -117,
         -98,
         -30,
         -69,
         -34,
         -36,
         -28,
         -18,
         -4,
         -101,
         -22,
         -95,
         83,
         2,
         -121,
         -5,
         76,
         -27,
         1,
         58,
         20,
         88,
         -72,
         -22,
         -101,
         56,
         -128,
         85,
         82,
         47,
         10,
         98,
         -66,
         -97,
         -36,
         -69,
         -41,
         34
      };
      _b_22a9a2[36] = new byte[]{
         41,
         -4,
         -33,
         113,
         -91,
         12,
         89,
         -106,
         -4,
         -117,
         17,
         17,
         31,
         -127,
         73,
         -54,
         -115,
         -57,
         97,
         -4,
         88,
         118,
         -123,
         36,
         5,
         52,
         -117,
         -114,
         -115,
         115,
         -82,
         62,
         -113,
         27,
         -79,
         61,
         -63,
         108,
         54,
         -57,
         -106,
         -39,
         119,
         116,
         118,
         -48,
         -21,
         -53,
         -74,
         45,
         -15,
         3,
         -128,
         -43,
         112,
         -99,
         -6,
         -105,
         96,
         -44,
         -62,
         -51,
         17,
         -100,
         106,
         -65,
         122,
         -99
      };
      _b_22a9a2[37] = new byte[]{
         3,
         -109,
         21,
         -104,
         -113,
         59,
         -110,
         71,
         -42,
         -80,
         -37,
         -5,
         -60,
         -24,
         28,
         43,
         -82,
         -2,
         -83,
         29,
         120,
         78,
         116,
         -60,
         26,
         12,
         113,
         -111,
         55,
         75,
         121,
         -33,
         -87,
         -46,
         21,
         -66,
         127,
         85,
         -2,
         38,
         -73,
         -31,
         -118,
         -108,
         102,
         -24,
         22,
         42,
         -112,
         14,
         -53,
         112,
         24,
         46,
         30,
         -107,
         117,
         94,
         18,
         -63,
         87,
         36,
         43,
         -73,
         -11,
         72,
         21,
         -76,
         127,
         84,
         -61,
         38,
         -74,
         -32,
         -75,
         -108,
         100,
         -24,
         25,
         43,
         -88,
         15
      };
      _b_22a9a2[38] = new byte[]{-118, -2, 46, 51, 123, 57, -87, -13, 35, -116, -32, 69, -64, -72, -72, 4};
      _b_22a9a2[39] = new byte[]{84, 7, -62, -67, 105, 127, 86, 65, 45, -62, 12, -95, -51, -58, -84, 94, 60, -35, 78, 122, -30, 104, -56, -92};
   }

   private static void _str_chunk_7() {
      _b_22a9a2[40] = new byte[]{
         -46,
         45,
         -71,
         -38,
         -88,
         114,
         63,
         19,
         -15,
         -7,
         118,
         -95,
         19,
         -56,
         -34,
         31,
         -26,
         -22,
         -105,
         123,
         82,
         6,
         -45,
         -93,
         2,
         69,
         -19,
         -10,
         32,
         2,
         -23,
         -72,
         -69,
         106,
         -45,
         -69,
         -5
      };
      _b_22a9a2[41] = new byte[]{-88, 11, -16, 52, -46, 103, -121};
      _b_22a9a2[42] = new byte[]{-51};
      _b_22a9a2[43] = new byte[]{47};
      _b_22a9a2[44] = new byte[]{18, -36, 97};
      _b_22a9a2[45] = new byte[]{16};
      _b_22a9a2[46] = new byte[]{
         -77, 46, -28, 34, 63, -47, 99, -6, 102, 84, 42, 78, -124, 96, -126, -3, 113, 74, -48, 94, 21, 3, 19, -44, 113, 74, 68, -105, 69, 80, 120, -56
      };
      _b_22a9a2[47] = new byte[]{
         113, 71, 60, 67, -3, -72, -69, -101, -92, 61, -14, 47, 70, 9, 90, -100, -77, 35, 8, 63, -50, 61, -117, -93, -7, 60, -109, -32, -112, 101, -92, -71, 37
      };
      _b_22a9a2[48] = new byte[]{
         -101,
         71,
         115,
         -27,
         23,
         -72,
         -12,
         61,
         78,
         61,
         -67,
         -119,
         -84,
         9,
         21,
         58,
         89,
         35,
         71,
         -103,
         32,
         127,
         -56,
         25,
         18,
         60,
         -36,
         24,
         108,
         114,
         -17,
         12,
         -40,
         13,
         -115,
         10,
         -78,
         50,
         22,
         -73,
         -86,
         -117,
         88
      };
      _b_22a9a2[49] = new byte[]{
         112,
         50,
         -116,
         7,
         -4,
         -51,
         11,
         -33,
         -91,
         72,
         66,
         107,
         71,
         124,
         -22,
         -40,
         -78,
         86,
         -72,
         123,
         -33,
         15,
         37,
         -31,
         -72,
         86,
         62,
         -7,
         -109,
         5,
         77,
         -11,
         47,
         121,
         57,
         -24,
         90,
         24,
         -87
      };
      _b_22a9a2[50] = new byte[]{
         91,
         -109,
         -58,
         -87,
         -41,
         108,
         65,
         113,
         -114,
         -23,
         8,
         -59,
         108,
         -35,
         -96,
         118,
         -103,
         -9,
         -14,
         -43,
         -26,
         -84,
         50,
         79,
         -109,
         -24,
         63,
         20,
         -90,
         -80,
         77,
         68,
         11,
         -50,
         100
      };
      _b_22a9a2[51] = new byte[]{
         9,
         -116,
         31,
         -54,
         -123,
         115,
         -104,
         18,
         -36,
         -10,
         -47,
         -90,
         62,
         -62,
         121,
         21,
         -53,
         -24,
         43,
         -74,
         -74,
         -10,
         -88,
         42,
         -127,
         -41,
         -80,
         73,
         -24,
         -82,
         -121,
         48,
         93,
         -10,
         -96,
         35
      };
      _b_22a9a2[52] = new byte[]{-61, -18};
      _b_22a9a2[53] = new byte[]{-44, 102};
      _b_22a9a2[54] = new byte[]{-68, -5, 3, -8, -127, -125, -105, 4, -59, 62, -51, -28, 37, 58, 109, 27, -44, 33, -113, 45, 26, -104, 18, -5, 50};
   }

   private static void _str_chunk_8() {
      _b_22a9a2[55] = new byte[]{121, 91, -8, -92, 3, 10, 126, 101, 90, -119, 54, -22, 72};
      _b_22a9a2[56] = new byte[]{117, -112, 63, -5, -1, -117, -21, 100, 61, 63, -111, -41, -45, 55, 57, 105, 45, 33, -113};
      _b_22a9a2[57] = new byte[]{41, 53, 73, 104, 83, 101, -49, -96, 11, -48, -122, 26, -24, -43, 46, -84, 28, -50, -105, -90, 46, -26};
      _b_22a9a2[58] = new byte[]{29, 19, -125, -65, -105, 9, 102, 33, 100, -68, 44, -110, -116, -76, -123, 45, 69, -94, 61};
      _b_22a9a2[59] = new byte[]{-127};
      _b_22a9a2[60] = new byte[]{
         -125,
         -13,
         17,
         93,
         -126,
         116,
         -44,
         -19,
         81,
         -63,
         -101,
         94,
         -119,
         -55,
         0,
         -32,
         120,
         47,
         -49,
         -100,
         -27,
         36,
         27,
         113,
         -119,
         90,
         23,
         31,
         -86,
         34,
         -33,
         -104
      };
      _b_22a9a2[61] = new byte[]{-55, 1, -117, 20, -12, 121, 31, -24, -80, -60, 69, 8, 80, -64, -27, -9, -95, -37, 7, -50, 110, 119, -121};
      _b_22a9a2[62] = new byte[]{
         36,
         3,
         125,
         54,
         95,
         107,
         -6,
         -52,
         6,
         -25,
         -78,
         72,
         -27,
         -18,
         -21,
         -92,
         123,
         96,
         -93,
         -3,
         -55,
         78,
         118,
         26,
         -91,
         9,
         123,
         123,
         -122,
         64,
         67,
         60,
         36,
         41,
         125,
         63,
         95,
         104,
         10,
         -88,
         94,
         -114,
         -45,
         26,
         -122,
         -121,
         72
      };
      _b_22a9a2[63] = new byte[]{-28, 122, -77, -96, 21, -67, 52, 80, 77, 8, 125, -32, 94, -51};
      _b_22a9a2[64] = new byte[]{60, -116, 110, 42, 1, -12, -6, -42, 69, 73, -96, 54, -91, 77, 0, -55, 84, 86, -30, -4, -97, -31, 125};
      _b_22a9a2[65] = new byte[]{96, 15, 6, 126, 26, 82, -128, -80, 67, -39, -55, 3, -96, -39, 96, -128, 85, -12, -39, -122, 125, 45, 85, 54, -127, 110, 98};
      _b_22a9a2[66] = new byte[]{-17, 72, 94, -121, 30, -65, -39, 124, 70, 53, -112, -14, -91, 3, 56, 77, 81, 44, -128, 123, -119, -88, -92, 93};
      _b_22a9a2[67] = new byte[]{62, 42, 55, -49, 3, 82, -93, 51, 71, -17, -7, -45, -89, -21, 89, 44, 86, -16, -69, 8, -105, 77, 63};
   }

   private static void _str_chunk_9() {
      _b_22a9a2[68] = new byte[]{
         -11,
         71,
         -82,
         106,
         -114,
         20,
         40,
         -82,
         -41,
         -108,
         96,
         32,
         52,
         -108,
         -55,
         -95,
         -63,
         -74,
         -128,
         -59,
         119,
         91,
         -12,
         28,
         17,
         24,
         -50,
         73,
         58,
         94,
         -11,
         6,
         -112,
         -58,
         -82,
         99,
         -113,
         44,
         41,
         -98,
         -42,
         -93,
         96,
         40,
         52,
         -111,
         -56,
         -101,
         -64,
         -113,
         -128,
         -59,
         112,
         -86,
         -92,
         115,
         116,
         125,
         -87,
         25,
         87,
         59,
         -112,
         111,
         -12,
         100,
         -82,
         108,
         127,
         65,
         77,
         -2,
         -73,
         -12,
         11,
         76,
         104,
         -3,
         -112,
         -13,
         -91
      };
      _b_22a9a2[69] = new byte[]{
         -86, -114, -32, -31, 91, 73, 103, 22, 3, -52, 46, -108, -32, -58, -122, 45, -28, -94, 114, 103, -116, 18, -101, -66, -46, 80, -93, -21, -13, -26, 83
      };
      _b_22a9a2[70] = new byte[]{40, 77, -102, -28, 21, 53, 14, 24, 81, -120, 84, -8, -79, -116, -12, 7, 64, -105, 22, 51, -117, 45, -127, -20, -22};
      _b_22a9a2[71] = new byte[]{
         77,
         -11,
         126,
         -72,
         55,
         -87,
         -7,
         75,
         111,
         29,
         65,
         -86,
         -19,
         125,
         124,
         20,
         31,
         -101,
         -96,
         115,
         -96,
         -75,
         116,
         -82,
         -51,
         -55,
         121,
         -50,
         -17,
         -78,
         65,
         -124,
         77,
         -38,
         127,
         -117,
         54,
         -97
      };
      _b_22a9a2[72] = new byte[]{
         47,
         -2,
         -120,
         63,
         -94,
         53,
         15,
         -29,
         -5,
         -69,
         71,
         99,
         24,
         -77,
         30,
         -118,
         -122,
         -59,
         61,
         -67,
         106,
         116,
         -43,
         101,
         61,
         55,
         -25,
         -64,
         123,
         21,
         -74,
         17,
         -40,
         72,
         -119,
         47,
         -94,
         61,
         15,
         -24,
         -5,
         -74,
         70,
         84,
         -24,
         -46,
         -68,
         -118,
         -126,
         -59,
         61,
         -67,
         104,
         117,
         -24,
         101,
         54,
         -57,
         -114,
         82,
         123,
         31,
         70,
         127,
         -69,
         24,
         -40,
         125,
         -58,
         110,
         99,
         -122,
         -92,
         43,
         70,
         91,
         24,
         -74,
         -17,
         -38,
         -20,
         -89,
         86,
         -46,
         52,
         28,
         114,
         101,
         53,
         55,
         -18,
         49,
         42,
         112,
         -28,
         126,
         -119,
         25,
         -26,
         125,
         -54,
         110,
         101,
         -121,
         -109,
         43,
         71,
         101,
         24,
         -78,
         -18,
         -28,
         -19,
         -107,
         86,
         -42,
         52,
         29,
         124
      };
   }

   private static void _str_chunk_10() {
      _b_22a9a2[73] = new byte[]{
         -61,
         54,
         -62,
         80,
         79,
         -56,
         68,
         -76,
         23,
         120,
         12,
         51,
         4,
         27,
         -61,
         -24,
         96,
         13,
         126,
         -34,
         -67,
         -68,
         -104,
         6,
         -20,
         -1,
         -95,
         82,
         -6,
         -71,
         -108,
         28,
         106,
         33,
         -62,
         115,
         79,
         -58,
         68,
         -76,
         22,
         65,
         12,
         51,
         -11,
         75,
         -92,
         -120,
         -16,
         12,
         65,
         -33,
         -118,
         -67,
         -96,
         -9,
         -76,
         -107,
         -60,
         63,
         -105,
         -41,
         -4,
         114,
         53,
         -69,
         -62,
         119,
         -65,
         -90,
         43,
         -28,
         69,
         19,
         102,
         86,
         -97,
         26,
         -6,
         -23,
         87,
         13,
         124,
         -33,
         -122,
         -68,
         -102,
         6,
         -27,
         -2,
         -101,
         -84
      };
      _b_22a9a2[74] = new byte[]{-22, 26, -72, 11, -128};
      _b_22a9a2[75] = new byte[]{
         -28,
         106,
         81,
         26,
         -104,
         29,
         105,
         28,
         -122,
         -94,
         40,
         -17,
         122,
         -82,
         -117,
         95,
         39,
         106,
         -113,
         -9,
         -1,
         -33,
         91,
         32,
         99,
         -9,
         58,
         21,
         -43,
         65,
         111,
         55,
         18,
         -71,
         80,
         9,
         105,
         -4,
         -41,
         -14,
         48,
         117,
         -97,
         116,
         -45,
         126,
         54,
         -12,
         -41,
         5,
         -27,
         -103,
         -102,
         -75,
         50,
         65,
         -62,
         -10,
         12,
         -21
      };
      _b_22a9a2[76] = new byte[]{
         -18,
         -2,
         106,
         -80,
         98,
         14,
         -19,
         102,
         58,
         -65,
         -92,
         -35,
         -39,
         -74,
         -4,
         13,
         64,
         -59,
         -44,
         59,
         -109,
         117,
         0,
         -29,
         -53,
         55,
         4,
         -73,
         -33,
         -127,
         84,
         -102,
         25,
         66,
         106,
         -98,
         98,
         14,
         -20,
         65,
         59,
         -119,
         84,
         69,
         111,
         50,
         -4,
         13,
         71,
         -59,
         -33,
         58,
         -85,
         116,
         55,
         20,
         126,
         -55,
         -100,
         -73,
         -10,
         113,
         58,
         -8,
         126,
         25,
         7,
         -6,
         12,
         -98,
         -19,
         109,
         58,
         -69,
         -92,
         -43,
         -39,
         -69,
         12,
         97,
         45,
         -91,
         -75,
         105,
         -12,
         41,
         -112,
         -30,
         -10,
         55,
         2,
         -73,
         -40,
         112,
         6,
         -8,
         118,
         24,
         58,
         -6,
         15,
         110,
         -125,
         -16,
         59,
         -118,
         -92,
         -39,
         -39,
         -67,
         12,
         102,
         44,
         -103,
         -76,
         81,
         -11,
         27,
         -112,
         -29,
         -54,
         55,
         15,
         -73,
         -44,
         113,
         48,
         -8,
         117,
         25,
         4,
         4
      };
      _b_22a9a2[77] = new byte[]{36, 41};
   }

   private static void _str_chunk_11() {
      _b_22a9a2[78] = new byte[]{-39, -21, 87, -109, -28, -109, -61, 111, -96, 46, -103, -113, 64, 42, 57, 112, -79, 49, -37, 68, 122, -106, 74, -34};
      _b_22a9a2[79] = new byte[]{
         -23,
         3,
         13,
         -118,
         -109,
         82,
         -117,
         75,
         -54,
         -47,
         -61,
         -60,
         -40,
         -118,
         59,
         38,
         -71,
         -99,
         -77,
         16,
         97,
         -35,
         -25,
         57,
         104,
         5,
         10,
         -9,
         74,
         119,
         51,
         -124,
         3,
         -79
      };
      _b_22a9a2[80] = new byte[]{
         -15,
         -19,
         68,
         52,
         0,
         42,
         -61,
         -53,
         88,
         -102,
         -118,
         74,
         -69,
         -81,
         34,
         -52,
         79,
         -77,
         -102,
         -50,
         103,
         113,
         3,
         107,
         -69,
         51,
         51,
         62,
         -86,
         117,
         10,
         113,
         52,
         29,
         13,
         115,
         74,
         106,
         -80,
         121,
         -43
      };
      _b_22a9a2[81] = new byte[]{-31, -124, 60, -88, -36, -4, -88, 84, -104, 65, -14, -76, 120, 69, 82, 75, -119, 94, -80, 122, 74, -28, 45, -74, 39};
      _b_22a9a2[82] = new byte[]{
         20,
         -123,
         -43,
         -63,
         111,
         -42,
         83,
         5,
         54,
         86,
         27,
         -117,
         -43,
         86,
         -78,
         10,
         32,
         116,
         -5,
         110,
         -108,
         -104,
         -65,
         -74,
         -60,
         -37,
         -127,
         -29,
         -26,
         -100,
         -123,
         -83,
         125,
         -12,
         -65,
         -81,
         6,
         115,
         83,
         4,
         54,
         87,
         27,
         -120,
         -44,
         110,
         -77,
         50,
         33,
         64
      };
      _b_22a9a2[83] = new byte[]{
         25,
         109,
         -18,
         6,
         -107,
         -57,
         105,
         -47,
         -52,
         78,
         32,
         110,
         47,
         68,
         -120,
         -45,
         -38,
         98,
         49,
         -41,
         -14,
         -78,
         -122,
         80,
         53,
         -16,
         -116,
         4,
         45,
         -73,
         -121,
         75,
         -113,
         46,
         -18,
         38,
         -107,
         -57,
         104,
         -30,
         -51,
         119,
         32,
         101,
         -34,
         20,
         -17,
         -66,
         -70,
         2,
         82,
         -120,
         103,
         -77,
         -76,
         80,
         54,
         -16,
         -115,
         4,
         32,
         -74,
         -72,
         74,
         -80,
         46,
         -18,
         38,
         -107,
         -52,
         104,
         -29,
         -51,
         126,
         32,
         110,
         46,
         125,
         120,
         -66,
         -73,
         2,
         80,
         -119,
         83,
         -77,
         -74,
         80,
         62,
         -16,
         -122,
         4,
         36,
         -74,
         -70,
         75,
         -121,
         46,
         -18,
         36,
         -107,
         -52,
         105,
         -41,
         -51,
         114,
         33,
         81,
         47,
         70,
         -119,
         -19,
         -38,
         109,
         48,
         -27,
         2,
         -46,
         26
      };
   }

   private static void _str_chunk_12() {
      _b_22a9a2[84] = new byte[]{
         122,
         46,
         32,
         -102,
         -10,
         -118,
         -89,
         120,
         -82,
         49,
         -18,
         -62,
         77,
         57,
         -74,
         31,
         -45,
         65,
         -101,
         41,
         8,
         -16,
         123,
         -16,
         109,
         67,
         38,
         -56,
         46,
         -112,
         31,
         -72,
         124,
         -99,
         66,
         24,
         69,
         85,
         25,
         -92,
         23,
         -24,
         16,
         8,
         -16,
         -21,
         -72
      };
      _b_22a9a2[85] = new byte[]{-97, 70, -35, 63, -21, 45, 79, -44, -67, -123, 9, 96, 25, -127, -82, -34, -90, -39, 16, -14, 109, 33};
      _b_22a9a2[86] = new byte[]{-115, 17, 14, -115, -30, 120};
      _b_22a9a2[87] = new byte[]{-97, 17, 72, 99, -22, 127};
      _b_22a9a2[88] = new byte[]{-33};
      _b_22a9a2[89] = new byte[]{
         -11,
         103,
         90,
         78,
         121,
         -58,
         45,
         -8,
         114,
         22,
         -16,
         74,
         -94,
         30,
         87,
         -12,
         88,
         9,
         -43,
         -61,
         -78,
         72,
         81,
         74,
         -126,
         -108,
         93,
         27,
         -96,
         -20,
         100,
         97,
         3,
         -71,
         90,
         107,
         120,
         -15,
         -36,
         -91,
         -47,
         22,
         -5,
         74,
         -87,
         30,
         89,
         -12,
         95,
         9,
         -43,
         -61,
         -69,
         -72,
         62,
         27,
         -23,
         -6,
         56,
         78,
         -60,
         -67,
         52,
         0,
         88,
         42,
         -86,
         3,
         54,
         -94,
         -115,
         -7,
         79,
         22,
         -10,
         74,
         -89,
         31,
         108,
         -11,
         106,
         9,
         -42,
         -62,
         -117,
         72,
         -16,
         -89,
         51,
         73,
         -23,
         -10,
         30,
         0,
         -48,
         -76,
         -95,
         119,
         -92,
         -71,
         -38,
         28,
         99,
         9,
         33,
         126,
         100,
         74,
         -83,
         30,
         82,
         -12,
         84,
         9,
         -42,
         -62,
         -128,
         -71,
         0,
         27,
         -22,
         -5,
         14,
         78,
         -60,
         76,
         100,
         102,
         3,
         -76,
         90,
         97,
         121,
         -58,
         -36,
         -87,
         32,
         78,
         -108,
         47,
         -62,
         115,
         60,
         -100,
         54,
         109,
         122
      };
   }

   private static void _str_chunk_13() {
      _b_22a9a2[90] = new byte[]{
         -112,
         -94,
         -111,
         -8,
         26,
         -103,
         69,
         103,
         -42,
         45,
         63,
         -44,
         58,
         37,
         -103,
         107,
         -12,
         50,
         19,
         -84,
         125,
         -20,
         -102,
         -43,
         17,
         -87,
         -105,
         -68,
         50,
         -30,
         -81,
         -14,
         -112,
         -121,
         -112,
         -49,
         -21,
         -60,
         -26,
         102,
         -29,
         45,
         49,
         -43,
         4,
         36,
         -89,
         106,
         -59,
         51,
         34,
         93,
         60,
         -125,
         -10,
         -123,
         124,
         -64,
         -52,
         -48,
         87,
         119,
         -81,
         -14,
         -112,
         -113,
         -112,
         -52,
         -21,
         -54,
         23,
         55,
         -78,
         67,
         95,
         -67,
         81,
         79,
         -9,
         2,
         85,
         51,
         37,
         -84,
         125,
         -20,
         -101,
         -18,
         17,
         -92,
         -105,
         -71,
         51,
         -42,
         -82,
         -54,
         -112,
         -127,
         -111,
         -10,
         -22,
         -4,
         22,
         2,
         -77,
         125,
         95,
         -76,
         81,
         73,
         9
      };
      _b_22a9a2[91] = new byte[]{
         -97, 88, 13, -118, -21, 51, -97, 97, -67, -101, -39, -43, 25, -116, 109, 113, -75, -125, -53, 75, 124, 63, 94, -112, 30, 110, 26
      };
      _b_22a9a2[92] = new byte[]{-89, -29, 66, 124, -54};
      _b_22a9a2[93] = new byte[]{-112, 19, -106, -34, -4, 115, 77};
      _b_22a9a2[94] = new byte[]{54, -64, -18, -68, 90, -96, 53, 81, 3, 10, 59, -19, -87, 8, -120, 82, 5, 9};
      _b_22a9a2[95] = new byte[]{-102, -104, 57, 20, -17, -27, -89, -5, -65};
      _b_22a9a2[96] = new byte[]{-33, -78, 98, -10, -86, -49, -4, 25, -6, 50, -93, -74};
      _b_22a9a2[97] = new byte[]{-11, -30, -86, 81, -128, -97, 52, -66, -48, 98, 104, 28};
   }

   private static void _str_chunk_14() {
      _b_22a9a2[98] = new byte[]{
         44,
         44,
         45,
         -34,
         -96,
         -115,
         90,
         104,
         -85,
         93,
         -121,
         -38,
         123,
         85,
         32,
         100,
         -127,
         66,
         -94,
         83,
         107,
         3,
         38,
         -38,
         91,
         -33,
         42,
         -117,
         121,
         -89,
         19,
         -15,
         -38,
         -14,
         45,
         -5,
         -95,
         -70,
         -85,
         53,
         8,
         -2,
         86,
         126,
         -66,
         -11,
         -75,
         -51,
         82,
         -1,
         13,
         -94,
         55,
         -66,
         39,
         -21,
         90,
         -32,
         42,
         -116,
         121,
         -89,
         19,
         -1,
         -38,
         -10,
         45,
         -7,
         -96,
         -120,
         90,
         105,
         -99,
         92,
         -70,
         -37,
         90,
         -91,
         75,
         9,
         -17,
         38,
         3,
         82,
         80,
         -13,
         71,
         -117,
         57,
         -79,
         78,
         -33,
         40,
         -10,
         75,
         -111,
         -65,
         -97,
         64,
         -109,
         -64,
         22
      };
      _b_22a9a2[99] = new byte[]{-36, 83, 102, 67, -89, 53, -31, -71, -2, -80, -88, 10, -19, -24, 76, -103};
      _b_22a9a2[100] = new byte[]{
         57, 25, -71, -82, 67, 113, 63, 101, 27, -64, 119, -26, 8, -94, -78, 56, 108, -75, 54, 15, -122, 5, -29, -41, -42, 70, -38, -126, -10, 0, -25
      };
      _b_22a9a2[101] = new byte[]{
         -36,
         -72,
         7,
         -43,
         98,
         50,
         50,
         99,
         8,
         -70,
         63,
         65,
         -21,
         -83,
         -106,
         -50,
         31,
         -65,
         47,
         -56,
         55,
         101,
         -106,
         113,
         -53,
         38,
         -90,
         37,
         -38,
         96,
         -97,
         107,
         68,
         9,
         -108,
         105,
         61,
         126,
         22,
         98,
         -8,
         61,
         -40,
         32,
         -89,
         -61,
         -14,
         -98,
         114,
         -44,
         113,
         88,
         -58,
         54,
         -5,
         30,
         -86,
         119,
         -9,
         68,
         -120,
         3,
         -49,
         0,
         42,
         108,
         -15,
         4,
         80,
         22,
         119,
         -52,
         -8,
         -53,
         91,
         32,
         -123,
         -62,
         -58,
         -97,
         77,
         -44,
         124,
         -88,
         -88,
         101,
         -106,
         113,
         -59,
         -41,
         -10,
         115,
         -120,
         4,
         -50,
         59,
         42,
         108,
         -15,
         14,
         -96,
         -120,
         -64,
         108,
         -71,
         127,
         -126,
         -103,
         85,
         53,
         112,
         96
      };
      _b_22a9a2[102] = new byte[]{-121, 54, 8, 70, 118, -61, -113, -72, 46, 116, -58, 58, -51, 126, 110, -125, -55, -27, 71, 93, 124, 51, -100, -32, 0};
      _b_22a9a2[103] = new byte[]{90, 56, -10, 23, 102, 64};
   }

   private static void _str_chunk_15() {
      _b_22a9a2[104] = new byte[]{
         72,
         -100,
         -102,
         22,
         50,
         -49,
         29,
         -18,
         107,
         75,
         84,
         95,
         -120,
         68,
         13,
         -77,
         17,
         14,
         32,
         -123,
         -56,
         -65,
         -49,
         -84,
         -56,
         -81,
         -99,
         102,
         -21,
         -22,
         -91,
         38,
         72,
         -80,
         -101,
         47,
         50,
         -64,
         28,
         -45,
         106,
         120,
         84,
         82
      };
      _b_22a9a2[105] = new byte[]{
         117,
         25,
         -29,
         -88,
         -115,
         40,
         86,
         94,
         81,
         -101,
         -82,
         80,
         -13,
         -47,
         10,
         -88,
         8,
         -125,
         -7,
         -111,
         110,
         -89,
         -37,
         -112,
         3,
         -48,
         -42,
         -7,
         32,
         -108,
         -17,
         -117,
         -125,
         -62,
         -48,
         -67,
         9,
         -40,
         52,
         29,
         -6,
         109,
         123,
         -81,
         34,
         100,
         -32,
         17,
         -34,
         -113,
         -1,
         39,
         3,
         -61,
         -69,
         -1,
         83,
         -128,
         -123,
         -86,
         113,
         -57,
         -127,
         -28,
         -22,
         -81,
         -69,
         -26,
         -111,
         36,
         -90,
         28,
         -50,
         108,
         79,
         -81,
         42,
         101,
         -43,
         17,
         -34,
         115,
         100,
         39,
         11,
         -61,
         -72,
         -2,
         106,
         -127,
         -65,
         91,
         33,
         -81,
         31,
         -28,
         -21,
         -81,
         -77,
         -26,
         -100,
         -40,
         59,
         29,
         -13,
         108,
         68,
         81
      };
      _b_22a9a2[106] = new byte[]{
         -95,
         93,
         123,
         34,
         -120,
         32,
         -22,
         -40,
         -52,
         -119,
         -104,
         119,
         102,
         -45,
         104,
         69,
         50,
         119,
         -57,
         -73,
         12,
         124,
         81,
         58,
         115,
         121,
         75,
         111,
         76,
         35,
         104,
         60,
         -89,
         76,
         92,
         36,
         -120,
         56,
         -110,
         -118,
         -118,
         -97,
         -123,
         108,
         46,
         -127,
         45,
         -50,
         -58,
         -116,
         -119,
         -79,
         24,
         54,
         95,
         39,
         103,
         117,
         19,
         61,
         10,
         54,
         99,
         63,
         -18,
         81
      };
      _b_22a9a2[107] = new byte[]{
         59, 118, 60, 111, -73, -122, -70, -120, -18, 1, -14, 15, 13, 11, -86, -44, -97, 77, -126, -30, 74, -4, 102, 58, 23, -66, 104, -112
      };
   }

   private static void _str_chunk_16() {
      _b_22a9a2[108] = new byte[]{
         -104,
         65,
         116,
         -6,
         20,
         -24,
         -13,
         39,
         77,
         103,
         -70,
         -111,
         -81,
         85,
         18,
         34,
         91,
         75,
         90,
         124,
         -18,
         -98,
         27,
         85,
         -17,
         -80,
         114,
         -98,
         -52,
         -4,
         74,
         -38,
         111,
         -96,
         -124,
         -67,
         117,
         -124,
         -88,
         70,
         30,
         49,
         -26,
         4,
         -81,
         87,
         19,
         25,
         90,
         127,
         -85,
         46,
         -126,
         -59,
         126,
         -55,
         17
      };
      _b_22a9a2[109] = new byte[]{
         86,
         -114,
         -117,
         29,
         -38,
         40,
         12,
         -64,
         -126,
         -101,
         69,
         126,
         96,
         -91,
         -19,
         -51,
         101,
         -31,
         56,
         -98,
         40,
         -95,
         -127,
         38,
         33,
         125,
         -115,
         121,
         2,
         48,
         -75,
         56,
         80,
         -33,
         110,
         -71,
         42,
         75,
         93,
         -91,
         -22,
         -1,
         41,
         22,
         3,
         -9,
         -125,
         -88,
         -2,
         -31,
         59,
         -98,
         47,
         -95,
         -127,
         38,
         33,
         118,
         -115,
         117,
         -14,
         85,
         -38,
         93,
         -59,
         60,
         -37,
         95,
         -65,
         74,
         97,
         -91,
         -20,
         -2,
         20,
         22,
         15,
         -9,
         -113,
         88,
         -108,
         -80,
         84,
         -52,
         76,
         1,
         -127,
         41,
         33,
         121,
         115
      };
      _b_22a9a2[110] = new byte[]{
         42, -51, -61, -103, 80, -112, 68, 97, 8, 34, 13, -35, -21, 34, -91, 107, -17, 93, 76, 56, -94, -19, -103, -31, -55, -82, -96, -75, -40, -24, -99
      };
      _b_22a9a2[111] = new byte[]{-85, 83, 30, -8, -47, 60, -104, 48, 121, -31, -127, -47, 15, -23, 40, 111, -4, -2, -91, 88, 22, 78, 116};
      _b_22a9a2[112] = new byte[]{-94, 107, -21, -113, -21, 11, 97, 125};
      _b_22a9a2[113] = new byte[]{
         -81,
         109,
         109,
         -80,
         -44,
         10,
         -22,
         75,
         -116,
         -66,
         83,
         0,
         -41,
         89,
         -66,
         -112,
         56,
         64,
         5,
         -79,
         -65,
         64,
         54,
         -52,
         75,
         2,
         59,
         -103,
         111,
         69,
         54,
         -41,
         -1,
         45,
         13
      };
      _b_22a9a2[114] = new byte[]{-51, 22, 6, -59, -100, 122, -106};
      _b_22a9a2[115] = new byte[]{-60, 73};
      _b_22a9a2[116] = new byte[]{
         -81, 48, 49, -35, -44, 84, 70, 73, -30, -78, -81, -6, 6, -69, 53, 69, -59, -83, -120, 114, 40, 29, 83, 91, -86, -22, -117, 75, -70, -69, -66, 12
      };
   }

   private static void _str_chunk_17() {
      _b_22a9a2[117] = new byte[]{
         -102,
         -117,
         118,
         22,
         -32,
         -38,
         -16,
         -41,
         -71,
         89,
         -72,
         88,
         -85,
         2,
         64,
         -70,
         -54,
         21,
         -56,
         -116,
         18,
         85,
         125,
         58,
         26,
         -73,
         113,
         104,
         56,
         -61,
         73,
         39,
         -102,
         -94,
         119,
         40,
         -32,
         -35,
         -16,
         -33,
         -71,
         85
      };
      _b_22a9a2[118] = new byte[]{
         124,
         31,
         -127,
         -65,
         6,
         73,
         7,
         119,
         94,
         -9,
         79,
         -10,
         -67,
         -16,
         -26,
         120,
         -71,
         -116,
         51,
         46,
         -15,
         61,
         -37,
         -10,
         -81,
         127,
         -42,
         -94,
         -80,
         56,
         -37,
         -19,
         22
      };
      _b_22a9a2[119] = new byte[]{53, 70, -37, -46, 79, 23, 93, 19, 22, -111, 20, -96, 4, -50, -42, 126, 107, -39, 90, 73, -113, 104, -75, -111, -35};
      _b_22a9a2[120] = new byte[]{
         -75,
         -16,
         18,
         74,
         -49,
         -96,
         -107,
         -74,
         -105,
         24,
         -35,
         51,
         116,
         29,
         -124,
         -33,
         -19,
         110,
         -84,
         -23,
         63,
         -34,
         122,
         48,
         84,
         -100,
         121,
         101,
         127,
         -38,
         73,
         -38,
         -76,
         -29,
         18,
         77,
         -50,
         -107,
         -107,
         -80,
         -105,
         21,
         -35,
         49,
         116,
         24,
         -124,
         -33,
         -30,
         -98,
         -51,
         -66,
         88,
         -66,
         25,
         98
      };
      _b_22a9a2[121] = new byte[]{
         31,
         101,
         41,
         -88,
         101,
         53,
         -82,
         84,
         61,
         -115,
         -26,
         -47,
         -34,
         -120,
         -65,
         61,
         74,
         -5,
         -109,
         10,
         -94,
         75,
         70,
         -45,
         -49,
         -7,
         46,
         -42,
         -67,
         47,
         23,
         -95,
         30,
         117,
         41,
         -86,
         -107,
         80,
         -52,
         -64,
         60,
         -78,
         -25,
         -29,
         -33,
         -65
      };
      _b_22a9a2[122] = new byte[]{
         -71,
         64,
         98,
         6,
         -61,
         16,
         -27,
         -6,
         -101,
         -88,
         -83,
         127,
         120,
         -83,
         -12,
         -110,
         -35,
         -33,
         -19,
         -92,
         15,
         110,
         3,
         124,
         82,
         45,
         55,
         -39,
         -97,
         -33,
         -32,
         -45,
         14,
         -96,
         -45,
         -39,
         51,
         117,
         -121,
         110,
         -102,
         -105,
         -84,
         77,
         121,
         -102
      };
   }

   private static void _str_chunk_18() {
      _b_22a9a2[123] = new byte[]{
         50,
         -21,
         -76,
         100,
         72,
         -69,
         51,
         -104,
         16,
         3,
         123,
         29,
         -13,
         6,
         34,
         -15,
         103,
         117,
         14,
         -58,
         -113,
         -59,
         -37,
         31,
         -30,
         119,
         -78,
         36,
         -112,
         -81,
         -118,
         96,
         50,
         -61,
         -76,
         109,
         73,
         -128,
         50,
         -85,
         16,
         14,
         122,
         34,
         -13,
         11,
         -45,
         -82,
         -9,
         117,
         0,
         55,
         66,
         124,
         0,
         -85,
         0,
         37,
         3,
         -3,
         52,
         60,
         -117,
         85,
         50,
         -52,
         -75,
         86,
         72,
         -68,
         51,
         -103,
         17,
         59,
         123,
         28
      };
      _b_22a9a2[124] = new byte[]{
         111,
         -90,
         -53,
         -62,
         21,
         -10,
         76,
         62,
         77,
         78,
         4,
         -69,
         -82,
         75,
         93,
         86,
         11,
         57,
         68,
         96,
         -39,
         -120,
         -86,
         -72,
         -124,
         -53,
         -98,
         29,
         -51,
         -31,
         -11,
         -62,
         -97,
         112,
         114,
         3,
         -90,
         44,
         -18,
         -18
      };
      _b_22a9a2[125] = new byte[]{
         -86,
         86,
         4,
         33,
         -48,
         6,
         -125,
         -35,
         -120,
         -66,
         -53,
         88,
         107,
         -69,
         -110,
         -75,
         -50,
         -55,
         -117,
         -125,
         28,
         120,
         101,
         91,
         65,
         59,
         81,
         -2,
         8,
         17,
         58,
         33,
         90,
         20,
         103,
         66,
         -128,
         98,
         -48,
         -71,
         -25,
         -42,
         -91,
         11,
         56,
         46,
         -28,
         47
      };
      _b_22a9a2[126] = new byte[]{
         114,
         -13,
         94,
         -65,
         8,
         -93,
         -39,
         67,
         80,
         27,
         -111,
         -58,
         -77,
         30,
         -56,
         43,
         22,
         108,
         -47,
         29,
         -60,
         -35,
         63,
         -59,
         -103,
         -98,
         11,
         96,
         -48,
         -76,
         96,
         -65,
         -126,
         -79,
         63,
         -35,
         102,
         -57,
         -117,
         39,
         48,
         -125,
         -112,
         -5,
         -78,
         43,
         56,
         66,
         71,
         15,
         -127,
         67,
         -97,
         -70,
         84,
         -81,
         -13,
         -9
      };
      _b_22a9a2[127] = new byte[]{
         75,
         84,
         -106,
         36,
         49,
         0,
         16,
         -32,
         104,
         -124,
         89,
         94,
         -117,
         -114,
         -15,
         -19,
         -114,
         -54,
         42,
         -65,
         -10,
         123,
         -50,
         103,
         -91,
         56,
         -2,
         51,
         -70,
         -114,
         -87,
         31,
         -69,
         23,
         -64,
         127,
         81,
         96,
         66,
         -123,
         12
      };
   }

   private static void _str_chunk_19() {
      _b_22a9a2[128] = new byte[]{
         37,
         8,
         -84,
         73,
         95,
         94,
         42,
         -127,
         7,
         -32,
         98,
         0,
         -27,
         -47,
         -54,
         -68,
         16,
         -2,
         -125,
         -40,
         -86,
         43,
         -59,
         1,
         -63,
         105,
         -49,
         85,
         -58,
         47,
         -2,
         27,
         72,
         70,
         -10,
         25,
         58,
         -64,
         42,
         -121,
         7,
         -27,
         99,
         61,
         -28,
         -32,
         -54,
         -75,
         16,
         -2
      };
      _b_22a9a2[129] = new byte[]{
         126,
         54,
         -26,
         -37,
         4,
         106,
         97,
         45,
         92,
         -47,
         41,
         -96,
         -65,
         -44,
         112,
         76,
         38,
         -89,
         88,
         -118,
         -109,
         122,
         -19,
         -16,
         -1,
         51,
         -32,
         -101,
         -35,
         72,
         -40,
         -36,
         -114,
         123,
         -116,
         -69,
         97,
         12,
         8,
         64,
         13,
         -72,
         115,
         2,
         -65,
         -45,
         112,
         77,
         28,
         -89,
         88,
         123,
         -63,
         23,
         -119
      };
      _b_22a9a2[130] = new byte[]{-36, 104, -113, -17, -27, 10, 3, 25, -79, -15, 76, -89, 71, -77};
      _b_22a9a2[131] = new byte[]{13, 44, -44, 77, 111, 95, 7, -73, 47, -5, 11, 10, -48, -18, -78, -86, 118, -9, 31, -116, -30, 84, -40, 89};
      _b_22a9a2[132] = new byte[]{-11, 80, 21, 51, -52, 53, -124, -53, -118};
      _b_22a9a2[133] = new byte[]{36, 102, 116, -123, 17, 28, -16};
      _b_22a9a2[134] = new byte[]{-123, -51, -88, 98, -21};
      _b_22a9a2[135] = new byte[]{-109, -62, -9, -43, -23, -76};
   }

   private JavaPlugin _native_api_99() {
      switch ((4756 * 4757 & 1) != 0 ? -2117177714 : 429509503) {
         case -2117177714:
            throw null;
         case 429509503:
            return this.plugin;
         default:
            throw null;
      }
   }

   private void _native_api_100() {
      switch ((8724 * 8725 & 1) != 0 ? 1324939061 : 331195827) {
         case 331195827:
            _jvm_bridge_154(this.plugin);
            return;
         case 1324939061:
            throw null;
         default:
            throw null;
      }
   }

   private FileConfiguration _native_api_101() {
      switch ((7772 * 7773 & 1) != 0 ? 1646714632 : -367749797) {
         case -367749797:
            return _jvm_bridge_155(this.plugin);
         case 1646714632:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_102() {
      switch ((4877 * 4878 & 1) != 0 ? 1470624471 : 1902913797) {
         case 1470624471:
            throw null;
         case 1902913797:
            _jvm_bridge_156(this.plugin);
            return;
         default:
            throw null;
      }
   }

   private File _native_api_103() {
      switch ((79 * 80 & 1) != 0 ? 1712858350 : 117214684) {
         case 117214684:
            return _jvm_bridge_157(this.plugin);
         case 1712858350:
            throw null;
         default:
            throw null;
      }
   }

   private Logger _native_api_104() {
      switch ((676 * 677 & 1) != 0 ? -699326553 : 1154713760) {
         case -699326553:
            throw null;
         case 1154713760:
            return _jvm_bridge_158(this.plugin);
         default:
            throw null;
      }
   }

   private static void _native_api_105(Path var0) {
      switch ((1801 * 1802 & 1) != 0 ? 526465865 : 285086987) {
         case 285086987:
            _jvm_bridge_159(var0);
            return;
         case 526465865:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_106() {
      switch ((6685 * 6686 & 1) != 0 ? -1570940343 : -1864127071) {
         case -1864127071:
            _jvm_bridge_160(this.plugin);
            switch (_jvm_bridge_162(_jvm_bridge_161(this)) ? -2004775340 : -1682459521) {
               case -2004775340:
                  _jvm_bridge_163(this);
               case -1682459521:
                  _jvm_bridge_164(this);
                  switch (this.menus != null ? 979480025 : -939171129) {
                     case 979480025:
                        _jvm_bridge_165(this.menus);
                     case -939171129:
                        _jvm_bridge_166(this);
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case -1570940343:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_107() {
      switch ((298 * 299 & 1) != 0 ? 1405451713 : -1761871019) {
         case -1761871019:
            switch (this.reminderTask != null ? 1849430604 : -589456706) {
               case 1849430604:
                  this.reminderTask.cancel();
               case -589456706:
                  long var1 = Math.max(
                        1L,
                        Math.min(
                           2815769485369723635L ^ 2815769485369732499L,
                           _jvm_bridge_167(this)
                              .getLong(
                                 new String(
                                    new char[]{
                                       (char)('엳' ^ '얀'),
                                       (char)('\udc07' ^ '\udc62'),
                                       (char)(27127 ^ 27011),
                                       (char)('늈' ^ '닼'),
                                       (char)('\ueb49' ^ '\ueb20'),
                                       (char)('땒' ^ '딼'),
                                       (char)('\ue356' ^ '\ue331'),
                                       (char)(10271 ^ 10348),
                                       (char)('闬' ^ '闂'),
                                       (char)('\ue250' ^ '\ue222'),
                                       (char)('\ueebf' ^ '\ueeda'),
                                       (char)(29412 ^ 29321),
                                       (char)(9591 ^ 9502),
                                       (char)(9496 ^ 9590),
                                       (char)('ꌍ' ^ 'ꍩ'),
                                       (char)('알' ^ '씩'),
                                       (char)(9224 ^ 9338),
                                       (char)(7693 ^ 7712),
                                       (char)(10439 ^ 10410),
                                       (char)('\udd27' ^ '\udd4e'),
                                       (char)(27187 ^ 27229),
                                       (char)('겡' ^ '곔'),
                                       (char)('뱎' ^ '밺'),
                                       (char)(11862 ^ 11827),
                                       (char)('\ue473' ^ '\ue400')
                                    }
                                 ),
                                 7298111578912029030L ^ 7298111578912029033L
                              )
                        )
                     )
                     * (-2704765931190034766L ^ -2704765931190035966L);
                  this.reminderTask = Bukkit.getScheduler().runTaskTimer(this.plugin, _jvm_bridge_168(this), 3593089388950004629L ^ 3593089388950004721L, var1);
                  return;
               default:
                  throw null;
            }
         case 1405451713:
            throw null;
         default:
            throw null;
      }
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void _native_api_108() {
      label81: {
         <unknown> var1;

         var1_1 = switch ((780 * 781 & 1) != 0 ? -1318421273 : 1938672194) {
            case -1318421273 -> throw null;
            case 1938672194 -> {
               switch (this.menus != null ? -1964462056 : -346357821) {
                  case -1964462056:
                     _jvm_bridge_169(this.menus);
                  case -346357821:
                     yield Bukkit.getOnlinePlayers().iterator();

                     while (true) {
                        switch (var1.hasNext() ? 1381020648 : -465391230) {
                           case -465391230:
                              this.sessions.clear();
                              this.pendingInvites.clear();
                              Bukkit.getScheduler().cancelTasks(this.plugin);
                              return;
                           case 1381020648:
                              Player var2 = (Player)var1.next();
                              label61:
                              switch (!this.sessions.containsKey(var2.getUniqueId()) ? -1100476762 : -2131099668) {
                                 case -1100476762:
                                    switch (this.pendingInvites.contains(var2.getUniqueId()) ? -1566642165 : -1820412043) {
                                       case -1820412043:
                                          break label61;
                                       case -1566642165:
                                          break;
                                       default:
                                          throw null;
                                    }
                                 case -2131099668:
                                    var2.clearTitle();
                                    break;
                                 default:
                                    throw null;
                              }

                              switch (-94856613) {
                                 case -94856613:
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
            default -> throw null;
         };
      }
   }

   private void _native_api_109(Player var1) {
      switch ((4700 * 4701 & 1) != 0 ? 225931354 : 384371701) {
         case 225931354:
            throw null;
         case 384371701:
            int var2 = switch (this.sessions.remove(var1.getUniqueId()) != null ? 141022624 : 1116809980) {
               case 141022624 -> {
                  yield -1776966055 ^ -1776966056;
                  switch (-479638192) {
                     case -479638192:
                     default:
                        throw null;
                  }
               }
               case 1116809980 -> -1346057885 ^ -1346057885;
               default -> throw null;
            };
            boolean var3 = this.pendingInvites.remove(var1.getUniqueId());
            switch (var2 == 0 ? 807423154 : 725429668) {
               case 807423154:
                  switch (var3 ? -965584769 : 1510728179) {
                     case -965584769:
                        break;
                     case 1510728179:
                        return;
                     default:
                        throw null;
                  }
               case 725429668:
                  var1.clearTitle();
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_110() {
      if ((9336 * 9337 & 1) != 0) {
         throw null;
      } else {
         if (_jvm_bridge_171(_jvm_bridge_170(this))) {
            _jvm_bridge_172(this);
         }

         this.setupFile = new File(
            _jvm_bridge_173(this),
            new String(
               new char[]{
                  (char)(13354 ^ 13401),
                  (char)('뜴' ^ '띑'),
                  (char)(17904 ^ 17796),
                  (char)(12728 ^ 12749),
                  (char)(6416 ^ 6496),
                  (char)('\ud8c1' ^ '\ud8ef'),
                  (char)(21178 ^ 21187),
                  (char)(24602 ^ 24695),
                  (char)(29592 ^ 29684)
               }
            )
         );
         this.setup = new YamlConfiguration();
         if (this.setupFile.isFile()) {
            try {
               this.setup.load(this.setupFile);
            } catch (InvalidConfigurationException | IOException var2) {
               throw new IllegalStateException(_str_412bdb(0, 499466159), var2);
            }
         }

         this.actionKey = new NamespacedKey(
            this.plugin,
            new String(
               new char[]{
                  (char)(8243 ^ 8274), (char)(19502 ^ 19533), (char)(11472 ^ 11428), (char)(18211 ^ 18250), (char)(10298 ^ 10325), (char)(12178 ^ 12284)
               }
            )
         );
         _jvm_bridge_174(this);
         this.menus = new AdminMenus(this);
         Bukkit.getPluginManager().registerEvents(this, this.plugin);
         Bukkit.getPluginManager().registerEvents(this.menus, this.plugin);
         _jvm_bridge_175(this);
         Bukkit.getScheduler()
            .runTaskTimer(this.plugin, _jvm_bridge_176(this), -5893451681970854352L ^ -5893451681970854304L, -3775909233498251771L ^ -3775909233498251691L);
         Bukkit.getScheduler()
            .runTaskTimer(this.plugin, _jvm_bridge_177(this), 6354816561141762503L ^ 6354816561141762283L, 3694647509853244221L ^ 3694647509853243921L);
         _jvm_bridge_178(this);
      }
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void _native_api_111() {
      switch ((1814 * 1815 & 1) != 0 ? 636931736 : -70687743) {
         case -70687743:
            ConsoleCommandSender var1 = Bukkit.getConsoleSender();
            var1.sendMessage(_jvm_bridge_179("", NamedTextColor.GREEN));
            var1.sendMessage(_jvm_bridge_180(_str_412bdb(1, -2081270710), NamedTextColor.DARK_GREEN));
            String var2 = _jvm_bridge_182(this.plugin).getVersion();
            Object var10004;
            ((Object[])var10004)[1976434594 ^ 1976434594] = TextDecoration.BOLD;
            <unknown> var10001;
            Object var10002;
            Object var10003;
            var1.sendMessage(
               ((TextComponent)var10001.append(_jvm_bridge_183((String)var10002, (TextColor)var10003, (TextDecoration[])var10004)))
                  .append(_jvm_bridge_184(_str_412bdb(5, 181423383), NamedTextColor.DARK_GREEN))
            );
            var1.sendMessage(
               ((TextComponent)_jvm_bridge_185(_str_412bdb(2, 564958863), NamedTextColor.DARK_GREEN)
                     .append(_jvm_bridge_186(_str_412bdb(6, -1467305295), NamedTextColor.GREEN)))
                  .append(_jvm_bridge_187(_str_412bdb(5, 181423383), NamedTextColor.DARK_GREEN))
            );
            var1.sendMessage(_jvm_bridge_188(_str_412bdb(7, 1312916371), NamedTextColor.DARK_GREEN));
            var1.sendMessage(_jvm_bridge_189(_str_412bdb(8, -327221940), NamedTextColor.GREEN));
            var1.sendMessage(_jvm_bridge_190(_str_412bdb(9, -1841914950), NamedTextColor.GREEN));

            _jvm_bridge_181(_str_412bdb(2, 564958863), NamedTextColor.DARK_GREEN);
            var10002 = _str_412bdb(3, -949789235) + var2 + _str_412bdb(4, 1696132496);
            var10004 = new TextDecoration[-762027587 ^ -762027588];
            var1.sendMessage(_jvm_bridge_192(switch (_jvm_bridge_191(this) ? -879676170 : 1801447823) {
               case -879676170 -> {
                  yield _str_412bdb(10, 871382764);
                  switch (-847143331) {
                     case -847143331:
                     default:
                        throw null;
                  }
               }
               case 1801447823 -> _str_412bdb(11, -777547173);
               default -> throw null;
            }, NamedTextColor.GREEN));
            var1.sendMessage(_jvm_bridge_193(_str_412bdb(12, 2002605706), NamedTextColor.DARK_GREEN));
            var1.sendMessage(_jvm_bridge_194("", NamedTextColor.GREEN));
            return;
         case 636931736:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_112(CommandSender var1, Command var2, String var3, String[] var4) {
      switch ((3422 * 3423 & 1) != 0 ? -37734552 : 80049650) {
         case -37734552:
            throw null;
         case 80049650:
            switch (var4.length > 0 ? -1881255089 : 1690122198) {
               case -1881255089:
                  switch (var4[(157594178 ^ -157594178) + ((157594178 & -157594178) << 1)].equalsIgnoreCase(_str_412bdb(13, 353696143))
                     ? -64741261
                     : 1940249063) {
                     case -64741261:
                        switch (var2.getName().equalsIgnoreCase(_str_412bdb(14, -1160889871)) ? -255331200 : 1754775716) {
                           case -255331200:
                              switch (!var1.hasPermission(_str_412bdb(15, 1485158934)) ? 257333912 : 45377197) {
                                 case 257333912:
                                    switch (!var1.hasPermission(_str_412bdb(16, -21792796)) ? -1869010111 : -629725661) {
                                       case -1869010111:
                                          var1.sendMessage(_jvm_bridge_195(_str_412bdb(17, -1670704470)));
                                          return ((-101620216 + 101620217) != 0);
                                       case -629725661:
                                          break;
                                       default:
                                          throw null;
                                    }
                                 case 45377197:
                                    _jvm_bridge_196(this.plugin);
                                    var1.sendMessage(_jvm_bridge_197(_str_412bdb(18, 35927812)));
                                    return ((1202643791 ^ 1202643790) != 0);
                                 default:
                                    throw null;
                              }
                           case 1754775716:
                              break;
                           default:
                              throw null;
                        }
                     case 1940249063:
                        break;
                     default:
                        throw null;
                  }
               case 1690122198:
                  switch (var1 instanceof Player ? 2128731046 : 759480570) {
                     case 759480570:
                        var1.sendMessage(_str_412bdb(19, -1545904118));
                        return (((36737429 ^ -36737428) + ((36737429 & -36737428) << 1)) != 0);
                     case 2128731046:
                        Player var5 = (Player)var1;
                        switch (-919986814) {
                           case -919986814:
                              switch (!var5.hasPermission(_str_412bdb(16, -21792796)) ? -765188966 : -478398781) {
                                 case -765188966:
                                    var5.sendMessage(_jvm_bridge_198(_str_412bdb(17, -1670704470)));
                                    return ((-20245522 + 20245523) != 0);
                                 case -478398781:
                                    switch (var2.getName().equalsIgnoreCase(_str_412bdb(20, 1100037836)) ? 1401858451 : 1508698320) {
                                       case 1401858451:
                                          _jvm_bridge_199(this.menus, var5);
                                          return ((878376802 ^ 878376803) != 0);
                                       case 1508698320:
                                          switch (var4.length == 0 ? -1539394198 : 1167571673) {
                                             case -1539394198:
                                                _jvm_bridge_200(this, var5);
                                                return ((-156082975 + 156082976) != 0);
                                             case 1167571673:
                                                int var7;
                                                String var6 = var4[(177995224 ^ -177995224) + ((177995224 & -177995224) << 1)].toLowerCase(Locale.ROOT);
                                                var7 = (128805925 ^ -128805926) + ((128805925 & -128805926) << 1);
                                                label147:
                                                switch (var6.hashCode()) {
                                                   case -934641255:
                                                      switch (var6.equals(_str_412bdb(13, 353696143)) ? 446865678 : -1677091022) {
                                                         case -1677091022:
                                                            break label147;
                                                         case 446865678:
                                                            var7 = 65560928 ^ 65560931;
                                                            switch (-454269102) {
                                                               case -454269102:
                                                                  break label147;
                                                               default:
                                                                  throw null;
                                                            }
                                                         default:
                                                            throw null;
                                                      }
                                                   case -787397269:
                                                      switch (var6.equals(_str_412bdb(23, 725538825)) ? 338691526 : -776976243) {
                                                         case -776976243:
                                                            break label147;
                                                         case 338691526:
                                                            var7 = -622174339 ^ -622174343;
                                                            break label147;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 92668751:
                                                      switch (var6.equals(_str_412bdb(20, 1100037836)) ? -1880838336 : -897658221) {
                                                         case -1880838336:
                                                            var7 = (25681094 ^ -25681092) + ((25681094 & -25681092) << 1);
                                                            switch (-1616491163) {
                                                               case -1616491163:
                                                                  break label147;
                                                               default:
                                                                  throw null;
                                                            }
                                                         case -897658221:
                                                            break label147;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 109329021:
                                                      switch (var6.equals(_str_412bdb(21, -414559993)) ? -503281857 : 1839452563) {
                                                         case -503281857:
                                                            var7 = -158319801 + 158319801;
                                                            switch (-1042769125) {
                                                               case -1042769125:
                                                                  break label147;
                                                               default:
                                                                  throw null;
                                                            }
                                                         case 1839452563:
                                                            break label147;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 109757538:
                                                      label137:
                                                      switch (var6.equals(_str_412bdb(22, -2063479264)) ? 847096282 : 23858550) {
                                                         case 23858550:
                                                            break;
                                                         case 847096282:
                                                            var7 = -112873360 + 112873361;
                                                            switch (-346060082) {
                                                               case -346060082:
                                                                  break label137;
                                                               default:
                                                                  throw null;
                                                            }
                                                         default:
                                                            throw null;
                                                      }
                                                }

                                                switch (var7) {
                                                   case 0:
                                                   case 1:
                                                      _jvm_bridge_201(this, var5);
                                                      switch (1079663706) {
                                                         case 1079663706:
                                                            return ((-689002541 ^ -689002542) != 0);
                                                         default:
                                                            throw null;
                                                      }
                                                   case 2:
                                                      _jvm_bridge_202(this.menus, var5);
                                                      switch (244740372) {
                                                         case 244740372:
                                                            return ((-689002541 ^ -689002542) != 0);
                                                         default:
                                                            throw null;
                                                      }
                                                   case 3:
                                                      _jvm_bridge_203(this.plugin);
                                                      var5.sendMessage(_jvm_bridge_204(_str_412bdb(24, -923326279)));
                                                      switch (1440582814) {
                                                         case 1440582814:
                                                            return ((-689002541 ^ -689002542) != 0);
                                                         default:
                                                            throw null;
                                                      }
                                                   case 4:
                                                      _jvm_bridge_205(this, var5, var4);
                                                      switch (-1346733486) {
                                                         case -1346733486:
                                                            return ((-689002541 ^ -689002542) != 0);
                                                         default:
                                                            throw null;
                                                      }
                                                   default:
                                                      _jvm_bridge_206(this, var5);
                                                      return ((-689002541 ^ -689002542) != 0);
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

   private void _native_api_113(Player var1, String[] var2) {
      switch ((5455 * 5456 & 1) != 0 ? -156857494 : -857424696) {
         case -857424696:
            switch (var2.length < (67118601 ^ -67118599) + ((67118601 & -67118599) << 1) ? -1983676200 : -1093611844) {
               case -1983676200:
                  _jvm_bridge_207(this, var1);
                  return;
               case -1093611844:
                  WizardSession var3;
                  int var5;
                  var3 = this.sessions.get(var1.getUniqueId());
                  String var4 = var2[-108931142 + 108931143].toLowerCase(Locale.ROOT);
                  var5 = (167411253 ^ -167411254) + ((167411253 & -167411254) << 1);
                  label274:
                  switch (var4.hashCode()) {
                     case -1367724422:
                        switch (var4.equals(_str_412bdb(30, -1757050392)) ? -23098452 : -350827841) {
                           case -350827841:
                              break label274;
                           case -23098452:
                              var5 = (58913886 ^ -58913879) + ((58913886 & -58913879) << 1);
                              break label274;
                           default:
                              throw null;
                        }
                     case -1274442605:
                        switch (var4.equals(_str_412bdb(29, -242357171)) ? 475110701 : 1173056369) {
                           case 475110701:
                              var5 = -2106258481 ^ -2106258487;
                              switch (-594333319) {
                                 case -594333319:
                                    break label274;
                                 default:
                                    throw null;
                              }
                           case 1173056369:
                              break label274;
                           default:
                              throw null;
                        }
                     case 3015911:
                        switch (var4.equals(_str_412bdb(25, 1857068483)) ? 747907425 : 390440289) {
                           case 390440289:
                              break label274;
                           case 747907425:
                              var5 = (17635579 ^ -17635578) + ((17635579 & -17635578) << 1);
                              switch (-396338837) {
                                 case -396338837:
                                    break label274;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 3046192:
                        switch (var4.equals(_str_412bdb(28, 1406461025)) ? 1762946708 : -1950778379) {
                           case -1950778379:
                              break label274;
                           case 1762946708:
                              var5 = (97831390 ^ -97831385) + ((97831390 & -97831385) << 1);
                              switch (-202743922) {
                                 case -202743922:
                                    break label274;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 3377907:
                        switch (var4.equals(_str_412bdb(27, -1306719153)) ? -1070095656 : 1242596859) {
                           case -1070095656:
                              var5 = 397328305 ^ 397328306;
                              switch (-1825770488) {
                                 case -1825770488:
                                    break label274;
                                 default:
                                    throw null;
                              }
                           case 1242596859:
                              break label274;
                           default:
                              throw null;
                        }
                     case 3532159:
                        switch (var4.equals(_str_412bdb(26, 208147846)) ? 913736558 : -855113110) {
                           case -855113110:
                              break label274;
                           case 913736558:
                              var5 = 795859322 ^ 795859320;
                              switch (-523548344) {
                                 case -523548344:
                                    break label274;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 92668751:
                        switch (var4.equals(_str_412bdb(20, 1100037836)) ? 846863287 : 1853119881) {
                           case 846863287:
                              var5 = -701168857 ^ -701168861;
                              switch (2012229247) {
                                 case 2012229247:
                                    break label274;
                                 default:
                                    throw null;
                              }
                           case 1853119881:
                              break label274;
                           default:
                              throw null;
                        }
                     case 109757538:
                        switch (var4.equals(_str_412bdb(22, -2063479264)) ? -974706077 : 1596969740) {
                           case -974706077:
                              var5 = (155451860 ^ -155451860) + ((155451860 & -155451860) << 1);
                              switch (-423404934) {
                                 case -423404934:
                                    break;
                                 default:
                                    throw null;
                              }
                           case 1596969740:
                              break;
                           default:
                              throw null;
                        }
                  }

                  label322: {
                     switch (var5) {
                        case 0:
                           _jvm_bridge_208(this, var1);
                           switch (1120427839) {
                              case 1120427839:
                                 return;
                              default:
                                 throw null;
                           }
                        case 1:
                           switch (var3 != null ? -1487181023 : 972731752) {
                              case -1487181023:
                                 _jvm_bridge_209(var3);
                                 _jvm_bridge_210(this, var1, var3);
                                 switch (-376753546) {
                                    case -376753546:
                                       return;
                                    default:
                                       throw null;
                                 }
                              case 972731752:
                                 return;
                              default:
                                 throw null;
                           }
                        case 2:
                           switch (var3 != null ? 542535030 : -1270586297) {
                              case -1270586297:
                                 return;
                              case 542535030:
                                 switch (_jvm_bridge_211(var3) < -66097815 + 66097823 ? -1010130454 : 562957517) {
                                    case -1010130454:
                                       _jvm_bridge_212(var3);
                                       _jvm_bridge_213(this, var1, var3);
                                       switch (948947961) {
                                          case 948947961:
                                             return;
                                          default:
                                             throw null;
                                       }
                                    case 562957517:
                                       return;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case 3:
                           switch (var3 != null ? 2076122598 : 905812058) {
                              case 905812058:
                                 return;
                              case 2076122598:
                                 switch (_jvm_bridge_214(var3) == (691581082 ^ 691581074) ? 1482965092 : -1079097477) {
                                    case -1079097477:
                                       return;
                                    case 1482965092:
                                       _jvm_bridge_215(this, var1, var3);
                                       switch (1424102040) {
                                          case 1424102040:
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
                        case 4:
                           switch (var3 != null ? 1774838202 : -1263125538) {
                              case -1263125538:
                                 return;
                              case 1774838202:
                                 switch (_jvm_bridge_216(var3) == (240194892 ^ -240194885) + ((240194892 & -240194885) << 1) ? -1976685634 : 1407443724) {
                                    case -1976685634:
                                       switch (var2.length > (861109643 ^ 861109641) ? -1173672671 : 947719976) {
                                          case -1173672671:
                                             String var6 = var2[(158018968 ^ -158018966) + ((158018968 & -158018966) << 1)];
                                             ConfigurationSection var7 = _jvm_bridge_217(this).getConfigurationSection(_str_412bdb(31, 896735056));
                                             switch (var6.matches(_str_412bdb(32, -617940754)) ? -2037699129 : -1327385066) {
                                                case -2037699129:
                                                   switch (var7 != null ? 1135464059 : -1854958977) {
                                                      case -1854958977:
                                                         break label322;
                                                      case 1135464059:
                                                         switch (!var7.isConfigurationSection(var6) ? -720248604 : 332114568) {
                                                            case -720248604:
                                                               break label322;
                                                            case 332114568:
                                                               _jvm_bridge_219(var3, _str_412bdb(34, 513484730), var6);
                                                               _jvm_bridge_220(this, var1, var3);
                                                               switch (384058265) {
                                                                  case 384058265:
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
                                                case -1327385066:
                                                   break label322;
                                                default:
                                                   throw null;
                                             }
                                          case 947719976:
                                             return;
                                          default:
                                             throw null;
                                       }
                                    case 1407443724:
                                       return;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case 5:
                           switch (var3 != null ? -295349467 : 23765641) {
                              case -295349467:
                                 switch (_jvm_bridge_221(var3) == (1537662602 ^ 1537662595) ? -41475693 : 1424387614) {
                                    case -41475693:
                                       switch (var2.length > (162487096 ^ -162487094) + ((162487096 & -162487094) << 1) ? 308910802 : 1136648149) {
                                          case 308910802:
                                             _jvm_bridge_222(this, var1, var3, var2[(216367980 ^ -216367978) + ((216367980 & -216367978) << 1)]);
                                             switch (2141370736) {
                                                case 2141370736:
                                                   return;
                                                default:
                                                   throw null;
                                             }
                                          case 1136648149:
                                             return;
                                          default:
                                             throw null;
                                       }
                                    case 1424387614:
                                       return;
                                    default:
                                       throw null;
                                 }
                              case 23765641:
                                 return;
                              default:
                                 throw null;
                           }
                        case 6:
                           switch (var3 != null ? -1304861028 : 1078039995) {
                              case -1304861028:
                                 switch (_jvm_bridge_223(var3) == (1012110688 ^ 1012110697) ? 170598508 : -507850544) {
                                    case -507850544:
                                       break;
                                    case 170598508:
                                       _jvm_bridge_224(this, var1, var3);
                                       switch (-1624661440) {
                                          case -1624661440:
                                             return;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              case 1078039995:
                                 var1.sendMessage(_jvm_bridge_225(_str_412bdb(35, -1135521170)));
                                 switch (-53944281) {
                                    case -53944281:
                                       return;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case 7:
                           _jvm_bridge_226(this, var1);
                           var1.sendMessage(_jvm_bridge_227(_str_412bdb(36, 570997639)));
                     }

                     return;
                  }

                  var1.sendMessage(_jvm_bridge_218(_str_412bdb(33, 2028213103)));
                  return;
               default:
                  throw null;
            }
         case -156857494:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_114(PlayerJoinEvent var1) {
      switch ((7189 * 7190 & 1) != 0 ? -749454490 : -1994701039) {
         case -1994701039:
            Player var2 = var1.getPlayer();
            switch (!_jvm_bridge_228(this) ? -1727006999 : 652302756) {
               case -1727006999:
                  switch (var2.hasPermission(
                        new String(
                           new char[]{
                              (char)('뭿' ^ '묝'),
                              (char)(17990 ^ 17972),
                              (char)(24163 ^ 24086),
                              (char)(10213 ^ 10125),
                              (char)('섄' ^ '셩'),
                              (char)(32284 ^ 32381),
                              (char)(25059 ^ 24976),
                              (char)('锊' ^ '镾'),
                              (char)('욗' ^ '웲'),
                              (char)(12448 ^ 12498),
                              (char)('헛' ^ '헵'),
                              (char)('颣' ^ '飂'),
                              (char)(15751 ^ 15843),
                              (char)('\uda62' ^ '\uda0f'),
                              (char)('\udc55' ^ '\udc3c'),
                              (char)('\ue71c' ^ '\ue772')
                           }
                        )
                     )
                     ? -1233467038
                     : -1178184705) {
                     case -1233467038:
                        Bukkit.getScheduler().runTaskLater(this.plugin, _jvm_bridge_229(this, var2), 7002265216424583360L ^ 7002265216424583400L);
                     case -1178184705:
                        break;
                     default:
                        throw null;
                  }
               case 652302756:
                  return;
               default:
                  throw null;
            }
         case -749454490:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_115(PlayerQuitEvent var1) {
      switch ((5328 * 5329 & 1) != 0 ? 1608836960 : 1943876501) {
         case 1608836960:
            throw null;
         case 1943876501:
            this.sessions.remove(var1.getPlayer().getUniqueId());
            this.pendingInvites.remove(var1.getPlayer().getUniqueId());
            return;
         default:
            throw null;
      }
   }

   private void _native_api_116(AsyncChatEvent var1) {
      switch ((4812 * 4813 & 1) != 0 ? -149003028 : 1921764117) {
         case -149003028:
            throw null;
         case 1921764117:
            WizardSession var2 = this.sessions.get(var1.getPlayer().getUniqueId());
            switch (var2 != null ? 115292230 : -502529851) {
               case 115292230:
                  switch (!_jvm_bridge_230(var2) ? -1114852025 : -162278251) {
                     case -1114852025:
                        break;
                     case -162278251:
                        var1.setCancelled(((-61535470 + 61535471) != 0));
                        int var3 = _jvm_bridge_231(var2);
                        String var4 = _jvm_bridge_232().serialize(var1.message()).trim();
                        Bukkit.getScheduler().runTask(this.plugin, _jvm_bridge_233(this, var1, var2, var3, var4));
                        return;
                     default:
                        throw null;
                  }
               case -502529851:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_117(Player var1) {
      switch ((1904 * 1905 & 1) != 0 ? -143963495 : 1837310866) {
         case -143963495:
            throw null;
         case 1837310866:
            String var10001 = new String(
               new char[]{
                  (char)('\ue4be' ^ '\ue09d'),
                  (char)('짟' ^ '춞'),
                  (char)(10674 ^ 11760),
                  (char)('귍' ^ 'ꧽ'),
                  (char)(29155 ^ 30174),
                  (char)('買' ^ '袇'),
                  (char)(17946 ^ 16936),
                  (char)('꧹' ^ '귂'),
                  (char)(5660 ^ 4644),
                  (char)(6829 ^ 7839),
                  (char)(19823 ^ 18783),
                  (char)('蛳' ^ '苆'),
                  (char)('ꎞ' ^ 'Ꞣ'),
                  (char)('꼮' ^ '꼎'),
                  (char)('鰑' ^ '顐'),
                  (char)('\ue571' ^ '\ue140'),
                  (char)(15164 ^ 16130),
                  (char)(23214 ^ 24302),
                  (char)(26042 ^ 24960),
                  (char)('\ud8ef' ^ '\udcac'),
                  (char)('\ue456' ^ '\ue478'),
                  (char)('쿚' ^ '쿴'),
                  (char)(6588 ^ 6546)
               }
            );
            NamedTextColor var10002 = NamedTextColor.GREEN;
            TextDecoration[] var10003 = new TextDecoration[-25981266 + 25981267];
            var10003[(226931938 ^ -226931938) + ((226931938 & -226931938) << 1)] = TextDecoration.BOLD;
            var1.showTitle(
               _jvm_bridge_237(
                  _jvm_bridge_234(var10001, var10002, var10003),
                  _jvm_bridge_235(
                     new String(
                        new char[]{
                           (char)(10439 ^ 11494),
                           (char)(13756 ^ 12672),
                           (char)('\ue9bd' ^ '\ued83'),
                           (char)('\udba3' ^ '\udfe1'),
                           (char)('\ue484' ^ '\ue0c4'),
                           (char)(20926 ^ 21894),
                           (char)('辶' ^ '说'),
                           (char)('쵅' ^ '쥰'),
                           (char)(31758 ^ 31790),
                           (char)('뺴' ^ '몆'),
                           (char)(24265 ^ 24297),
                           (char)('鉙' ^ '阞'),
                           (char)('蒧' ^ '肗'),
                           (char)('캗' ^ '쫕')
                        }
                     ),
                     NamedTextColor.GRAY
                  ),
                  _jvm_bridge_236()
               )
            );
            return;
         default:
            throw null;
      }
   }

   private void _native_api_118(Player var1) {
      switch ((818 * 819 & 1) != 0 ? -1873875962 : -861368928) {
         case -1873875962:
            throw null;
         case -861368928:
            this.pendingInvites.add(var1.getUniqueId());
            _jvm_bridge_238(this, var1);
            _jvm_bridge_239(this, var1);
            var1.sendMessage(
               _jvm_bridge_240(
                  new String(
                     new char[]{
                        (char)('\uee3b' ^ '\uee1d'),
                        (char)(11747 ^ 11648),
                        (char)('퀽' ^ '퀛'),
                        (char)(25158 ^ 25130),
                        (char)('\ue28f' ^ '\ue6ac'),
                        (char)(19214 ^ 20303),
                        (char)('쁨' ^ '쐪'),
                        (char)(18559 ^ 19535),
                        (char)(23887 ^ 22898),
                        (char)('뻓' ^ '뫣'),
                        (char)('ꮀ' ^ '꾲'),
                        (char)('蝂' ^ '荹'),
                        (char)('항' ^ '텕'),
                        (char)('踎' ^ '証'),
                        (char)(6631 ^ 7639),
                        (char)('륒' ^ '뵧'),
                        (char)(23295 ^ 24259),
                        (char)('轶' ^ '轖'),
                        (char)(17472 ^ 16385),
                        (char)(9886 ^ 8879),
                        (char)('鰵' ^ '頋'),
                        (char)('觤' ^ '趤'),
                        (char)(9206 ^ 10188),
                        (char)('쟈' ^ '쎋'),
                        (char)(15064 ^ 15094),
                        (char)('뙫' ^ '뙅'),
                        (char)('\uee9f' ^ '\ueeb1'),
                        (char)('칁' ^ '칡'),
                        (char)('쒷' ^ '쒑'),
                        (char)('陷' ^ '陀'),
                        (char)('\uec3a' ^ '\ue81b'),
                        (char)('訤' ^ '踘'),
                        (char)('\ueffa' ^ '\uebc4'),
                        (char)(13986 ^ 13024),
                        (char)('蒪' ^ '胪'),
                        (char)(12376 ^ 13408),
                        (char)('陞' ^ '鈜'),
                        (char)('鼑' ^ '鬤'),
                        (char)(23004 ^ 23036),
                        (char)(22008 ^ 20938),
                        (char)('낺' ^ '낚'),
                        (char)('\udbd0' ^ '\udf97'),
                        (char)('읅' ^ '썵'),
                        (char)(32412 ^ 31454)
                     }
                  )
               )
            );
            var1.sendMessage(_jvm_bridge_241(_str_412bdb(37, -1010662739)));
            var1.sendMessage(_jvm_bridge_242(this, _str_412bdb(38, 1643753049), _str_412bdb(39, 129439219), _str_412bdb(40, -1519465846), NamedTextColor.GREEN));
            _jvm_bridge_243(this, var1);
            return;
         default:
            throw null;
      }
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void _native_api_119(Player var1) {
      label98: {
         <unknown> var4;

         var4_1 = switch ((2823 * 2824 & 1) != 0 ? 1743827352 : 1838195173) {
            case 1743827352 -> throw null;
            case 1838195173 -> {
               _jvm_bridge_244(this.menus, var1);
               var1.closeInventory();
               this.pendingInvites.remove(var1.getUniqueId());

               WizardSession var2 = new WizardSession(((switch (!_jvm_bridge_245(this) ? -1709278839 : -20541073) {
                  case -1709278839 -> {
                     yield -387642568 ^ -387642567;
                     switch (668927656) {
                        case 668927656:
                        default:
                           throw null;
                     }
                  }
                  case -20541073 -> (213565760 ^ -213565760) + ((213565760 & -213565760) << 1);
                  default -> throw null;
               }) != 0));
               ArrayList var3 = new ArrayList<>(Arrays.asList(_jvm_bridge_246()));
               var3.add(
                  new String(
                     new char[]{
                        (char)(28089 ^ 28120),
                        (char)('쟁' ^ '장'),
                        (char)('화' ^ '혹'),
                        (char)(27351 ^ 27326),
                        (char)(9683 ^ 9661),
                        (char)(17990 ^ 18027),
                        (char)(26964 ^ 26931),
                        (char)(13594 ^ 13672),
                        (char)('\uaac9' ^ 'ꪦ'),
                        (char)(31257 ^ 31340),
                        (char)(12183 ^ 12263)
                     }
                  )
               );
               yield var3.iterator();

               while (true) {
                  switch (var4.hasNext() ? 521126479 : 656416843) {
                     case 521126479:
                        String var5 = (String)var4.next();
                        String var6 = this.setup
                           .getString(
                              new String(
                                    new char[]{
                                       (char)(21749 ^ 21638),
                                       (char)(14059 ^ 13966),
                                       (char)('꧁' ^ '꦳'),
                                       (char)(12250 ^ 12204),
                                       (char)(5546 ^ 5583),
                                       (char)('詚' ^ '訨'),
                                       (char)(20480 ^ 20526)
                                    }
                                 )
                                 + var5
                           );

                        var6 = switch (var6 != null ? -773768372 : -1499079038) {
                           case -773768372 -> {
                              switch (var6.isBlank() ? -1941970233 : 2084668475) {
                                 case -1941970233:
                                    break;
                                 case 2084668475:
                                 default:
                                    throw null;
                              }
                           }
                           case -1499079038 -> _jvm_bridge_247(this.plugin, var5);
                           default -> throw null;
                        };

                        switch (var6 != null ? 441973531 : 1307826537) {
                           case 441973531:
                              _jvm_bridge_248(var2, var5, var6);
                           case 1307826537:
                              switch (1989454729) {
                                 case 1989454729:
                                    continue;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 656416843:
                        this.sessions.put(var1.getUniqueId(), var2);
                        _jvm_bridge_249(this, var1, var2);
                        return;
                     default:
                        throw null;
                  }
               }
            }
            default -> throw null;
         };
      }
   }

   private void _native_api_120() {
      switch ((2254 * 2255 & 1) != 0 ? -1046195466 : 2060946306) {
         case -1046195466:
            throw null;
         case 2060946306:
            Iterator var1 = Bukkit.getOnlinePlayers().iterator();

            while (true) {
               switch (var1.hasNext() ? -578898634 : -210137274) {
                  case -578898634:
                     Player var2 = (Player)var1.next();
                     switch (!var2.hasPermission(
                           new String(
                              new char[]{
                                 (char)('鷆' ^ '鶤'),
                                 (char)(17672 ^ 17786),
                                 (char)(30515 ^ 30534),
                                 (char)('콺' ^ '켒'),
                                 (char)(31006 ^ 31091),
                                 (char)(20640 ^ 20673),
                                 (char)('誇' ^ '諴'),
                                 (char)('讳' ^ '诇'),
                                 (char)('꾯' ^ '꿊'),
                                 (char)('鸀' ^ '鹲'),
                                 (char)(31883 ^ 31909),
                                 (char)('펨' ^ '평'),
                                 (char)('\ue88d' ^ '\ue8e9'),
                                 (char)(9520 ^ 9565),
                                 (char)('钑' ^ '铸'),
                                 (char)(15772 ^ 15858)
                              }
                           )
                        )
                        ? -1432863617
                        : -971675318) {
                        case -1432863617:
                           _jvm_bridge_250(this, var2);
                           switch (-372789) {
                              case -372789:
                                 continue;
                              default:
                                 throw null;
                           }
                        case -971675318:
                           WizardSession var3 = this.sessions.get(var2.getUniqueId());
                           label65:
                           switch (var3 != null ? -1234736592 : 1720272704) {
                              case -1234736592:
                                 _jvm_bridge_251(this, var2, var3);
                                 switch (-1518111539) {
                                    case -1518111539:
                                       break label65;
                                    default:
                                       throw null;
                                 }
                              case 1720272704:
                                 switch (this.pendingInvites.contains(var2.getUniqueId()) ? -1076734849 : -1443640870) {
                                    case -1443640870:
                                       break label65;
                                    case -1076734849:
                                       switch (_jvm_bridge_252(this) ? -1942628104 : -1632796780) {
                                          case -1942628104:
                                             this.pendingInvites.remove(var2.getUniqueId());
                                             var2.clearTitle();
                                             switch (-198901631) {
                                                case -198901631:
                                                   break label65;
                                                default:
                                                   throw null;
                                             }
                                          case -1632796780:
                                             _jvm_bridge_253(this, var2);
                                             break label65;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }

                           switch (1310397075) {
                              case 1310397075:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  case -210137274:
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private void _native_api_121() {
      switch ((851 * 852 & 1) != 0 ? -392324079 : -1266006521) {
         case -1266006521:
            Iterator var1 = Bukkit.getOnlinePlayers().iterator();

            while (true) {
               switch (var1.hasNext() ? 1586098687 : -1149132761) {
                  case -1149132761:
                     return;
                  case 1586098687:
                     Player var2 = (Player)var1.next();
                     switch (!var2.hasPermission(
                           new String(
                              new char[]{
                                 (char)(5175 ^ 5205),
                                 (char)('駜' ^ '馮'),
                                 (char)('\ud9b8' ^ '\ud9cd'),
                                 (char)('꒚' ^ 'ꓲ'),
                                 (char)(16728 ^ 16693),
                                 (char)('\ueee1' ^ '\uee80'),
                                 (char)('萜' ^ '葯'),
                                 (char)(12322 ^ 12374),
                                 (char)('\ue0cd' ^ '\ue0a8'),
                                 (char)(24541 ^ 24495),
                                 (char)('騵' ^ '騛'),
                                 (char)(20726 ^ 20631),
                                 (char)('襾' ^ '褚'),
                                 (char)('\udbc3' ^ '\udbae'),
                                 (char)(21985 ^ 21896),
                                 (char)('\ue513' ^ '\ue57d')
                              }
                           )
                        )
                        ? 809382022
                        : -554013116) {
                        case -554013116:
                           UUID var3 = var2.getUniqueId();
                           WizardSession var4 = this.sessions.get(var3);
                           label62:
                           switch (var4 != null ? 1502222946 : -1806278546) {
                              case -1806278546:
                                 switch (this.pendingInvites.contains(var3) ? -1525144150 : -1124576525) {
                                    case -1525144150:
                                       switch (!_jvm_bridge_256(this) ? 940833386 : 1756147475) {
                                          case 940833386:
                                             _jvm_bridge_257(this, var2);
                                          case 1756147475:
                                             break label62;
                                          default:
                                             throw null;
                                       }
                                    case -1124576525:
                                       break label62;
                                    default:
                                       throw null;
                                 }
                              case 1502222946:
                                 _jvm_bridge_255(this, var2, var4);
                                 switch (-1987612252) {
                                    case -1987612252:
                                       break label62;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }

                           switch (571071195) {
                              case 571071195:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 809382022:
                           _jvm_bridge_254(this, var2);
                           switch (-1779893769) {
                              case -1779893769:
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
         case -392324079:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_122(Player var1, WizardSession var2) {
      switch ((6710 * 6711 & 1) != 0 ? 511905467 : 358329298) {
         case 358329298:
            int var3 = _jvm_bridge_258(var2);

            String var4 = switch (var3 < _jvm_bridge_259().length ? -1117763256 : -1928288451) {
               case -1928288451 -> null;
               case -1117763256 -> {
                  yield (String)_jvm_bridge_260(var2).get(_jvm_bridge_261()[var3]);
                  switch (-615888195) {
                     case -615888195:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };

            String var5 = switch (var4 != null ? 612355597 : 1532341632) {
               case 612355597 -> {
                  switch (!var4.isBlank() ? 265511984 : 718436311) {
                     case 265511984:
                        yield new String(new char[]{(char)('ꋸ' ^ 'ꋐ')}) + var4 + new String(new char[]{(char)('鷭' ^ '鷄')});
                        switch (-906929812) {
                           case -906929812:
                           default:
                              throw null;
                        }
                     case 718436311:
                        break;
                     default:
                        throw null;
                  }
               }
               case 1532341632 -> _jvm_bridge_262()[var3];
               default -> throw null;
            };
            String var10001 = _jvm_bridge_263()[var3];
            NamedTextColor var10002 = NamedTextColor.GREEN;
            TextDecoration[] var10003 = new TextDecoration[-98050307 + 98050308];
            var10003[-29260128 + 29260128] = TextDecoration.BOLD;
            var1.showTitle(_jvm_bridge_267(_jvm_bridge_264(var10001, var10002, var10003), _jvm_bridge_265(var5, NamedTextColor.GRAY), _jvm_bridge_266()));
            return;
         case 511905467:
            throw null;
         default:
            throw null;
      }
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void _native_api_123(Player var1, WizardSession var2) {
      switch ((1644 * 1645 & 1) != 0 ? 1664864548 : -62106315) {
         case -62106315:
            int var3 = _jvm_bridge_268(var2);
            _jvm_bridge_269(this, var1, var2);
            _jvm_bridge_270(this, var1);
            int var10000 = var3 + (-819139662 ^ -819139661);
            int var9 = _jvm_bridge_271().length;
            int var8 = var10000;
            Component var4 = _jvm_bridge_272(
                  _str_412bdb(41, 1260901360) + var8 + _str_412bdb(42, -388136342) + var9 + _str_412bdb(43, -1902838905), NamedTextColor.GRAY
               )
               .append(_jvm_bridge_274(_jvm_bridge_273()[var3], NamedTextColor.WHITE));
            switch (var3 < _jvm_bridge_275().length ? 629445727 : 1394230143) {
               case 629445727:
                  String var5 = (String)_jvm_bridge_276(var2).get(_jvm_bridge_277()[var3]);
                  label191:
                  switch (var5 != null ? 1515960049 : 1407483220) {
                     case 1407483220:
                        break;
                     case 1515960049:
                        switch (!var5.isBlank() ? -1894319388 : -755233355) {
                           case -1894319388:
                              var4 = var4.append(_jvm_bridge_278(_str_412bdb(44, 743345312) + var5 + _str_412bdb(45, -771378767), NamedTextColor.GRAY));
                           case -755233355:
                              break label191;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 1394230143:
                  break;
               default:
                  throw null;
            }

            var1.sendMessage(var4);
            var1.sendMessage(_jvm_bridge_280(_jvm_bridge_279()[var3], NamedTextColor.GRAY));
            label246:
            switch (var3) {
               case 0:
               case 1:
               case 2:
               case 3:
               case 4:
               case 5:
               case 6:
                  switch (var3 == (118742554 ^ -118742553) + ((118742554 & -118742553) << 1) ? 240623325 : 485174423) {
                     case 240623325:
                        var1.sendMessage(_jvm_bridge_281(_str_412bdb(46, 1882416669)));
                     case 485174423:
                        switch (var3 == -46696782 + 46696784 ? 2090855474 : -1066802278) {
                           case 2090855474:
                              var1.sendMessage(_jvm_bridge_282(_str_412bdb(47, 300617695)));
                           case -1066802278:
                              switch (var3 == (1966614368 ^ 1966614371) ? -1887347057 : 629740901) {
                                 case -1887347057:
                                    var1.sendMessage(_jvm_bridge_283(_str_412bdb(48, -1213984971)));
                                 case 629740901:
                                    switch (var3 == (-1571761833 ^ -1571761837) ? 188719367 : -91094295) {
                                       case 188719367:
                                          var1.sendMessage(_jvm_bridge_284(_str_412bdb(49, 1432058590)));
                                       case -91094295:
                                          switch (var3 == (22202262 ^ -22202257) + ((22202262 & -22202257) << 1) ? -730743219 : 477903974) {
                                             case -730743219:
                                                var1.sendMessage(_jvm_bridge_285(_str_412bdb(50, -82715659)));
                                             case 477903974:
                                                switch (var3 == (-415867535 ^ -415867529) ? 355031416 : 27784365) {
                                                   case 27784365:
                                                      break label246;
                                                   case 355031416:
                                                      var1.sendMessage(_jvm_bridge_286(_str_412bdb(51, -1731672921)));
                                                      switch (993600782) {
                                                         case 993600782:
                                                            break label246;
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
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 7:
                  ConfigurationSection var12 = _jvm_bridge_287(this).getConfigurationSection(_str_412bdb(31, 896735056));
                  switch (var12 != null ? 1296177653 : 248813041) {
                     case 1296177653:
                        Iterator var14 = var12.getKeys(((1114123889 ^ 1114123889) != 0)).iterator();

                        label241:
                        while (true) {
                           switch (var14.hasNext() ? -837463850 : -636001634) {
                              case -837463850:
                                 String var7 = (String)var14.next();
                                 switch (!var7.matches(_str_412bdb(32, -617940754)) ? -1333131055 : 1398339980) {
                                    case -1333131055:
                                       switch (1127215306) {
                                          case 1127215306:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    case 1398339980:
                                       String var16 = var7.toUpperCase(Locale.ROOT);
                                       var1.sendMessage(
                                          _jvm_bridge_288(
                                             this,
                                             _str_412bdb(52, 1048690192) + var16 + _str_412bdb(53, -591836292),
                                             _str_412bdb(54, 1115089179) + var7,
                                             _str_412bdb(55, -533808863) + var7,
                                             NamedTextColor.GREEN
                                          )
                                       );
                                       switch (-1212536215) {
                                          case -1212536215:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              case -636001634:
                                 break label241;
                              default:
                                 throw null;
                           }
                        }
                     case 248813041:
                        switch (1711694254) {
                           case 1711694254:
                              break label246;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 8:
                  int var10 = (228601254 ^ -228601254) + ((228601254 & -228601254) << 1);

                  while (true) {
                     switch (var10 < _jvm_bridge_289().length ? -1588932388 : 1866736156) {
                        case -1588932388:
                           String var6 = (String)_jvm_bridge_290(var2).get(_jvm_bridge_291()[var10]);

                           String var10003_1 = switch (var6 != null ? -118319243 : 434815303) {
                              case -118319243 -> {
                                 switch (var6.isBlank() ? 484079122 : -1579334896) {
                                    case -1579334896:
                                       yield var6;
                                    case 484079122:
                                       break;
                                    default:
                                       throw null;
                                 }
                              }
                              case 434815303 -> {
                                 yield _str_412bdb(56, -2115478227);
                                 switch (183512572) {
                                    case 183512572:
                                    default:
                                       throw null;
                                 }
                              }
                              default -> throw null;
                           };

                           _jvm_bridge_292(this, var1, var10, (String)var10003, ((-262978589 + 262978589) != 0));
                           var10++;
                           switch (1404318167) {
                              case 1404318167:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 1866736156:
                           String var11 = (String)_jvm_bridge_293(var2).get(_str_412bdb(34, 513484730));

                           <unknown> var10001_1 = (<unknown>)_jvm_bridge_294(_str_412bdb(57, 664787569), NamedTextColor.WHITE);
                           String var10002_1 = switch (var11 != null ? -1872821811 : 1572938615) {
                              case -1872821811 -> {
                                 switch (var11.isBlank() ? -1646173744 : 216246683) {
                                    case -1646173744:
                                       break;
                                    case 216246683:
                                       yield var11;
                                    default:
                                       throw null;
                                 }
                              }
                              case 1572938615 -> {
                                 yield _str_412bdb(58, -984293819);
                                 switch (653247523) {
                                    case 653247523:
                                    default:
                                       throw null;
                                 }
                              }
                              default -> throw null;
                           };

                           <unknown> var15 = var10002_1;
                           var1.sendMessage(
                              var10001.append(_jvm_bridge_295(_str_412bdb(59, 1795971617) + var15 + _str_412bdb(45, -771378767), NamedTextColor.GRAY))
                           );
                           var1.sendMessage(
                              _jvm_bridge_296(this, _str_412bdb(60, 147235664), _str_412bdb(61, -1359080594), _str_412bdb(62, 1286270076), NamedTextColor.GREEN)
                           );
                           switch (1646150704) {
                              case 1646150704:
                                 break label246;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  }
               case 9:
                  _jvm_bridge_297(this, var1, var2);
            }

            Object var13 = _jvm_bridge_298();
            switch (var3 > 0 ? 1457961647 : -1059153838) {
               case 1457961647:
                  var13 = var13.append(
                     _jvm_bridge_299(this, _str_412bdb(63, -228316617), _str_412bdb(64, -1877238117), _str_412bdb(65, 835772472), NamedTextColor.GRAY)
                  );
               case -1059153838:
                  switch (var3 < (19275746 ^ -19275738) + ((19275746 & -19275738) << 1) ? -93307076 : -656003688) {
                     case -93307076:
                        var13 = var13.append(_jvm_bridge_300())
                           .append(
                              _jvm_bridge_301(this, _str_412bdb(66, -678881220), _str_412bdb(67, 1967274137), _str_412bdb(68, 460953261), NamedTextColor.GRAY)
                           );
                     case -656003688:
                        var1.sendMessage((Component)var13);
                        _jvm_bridge_302(this, var1);
                        var1.sendMessage(
                           _jvm_bridge_303(this, _str_412bdb(69, -1187520903), _str_412bdb(70, 1592745871), _str_412bdb(71, -56092907), NamedTextColor.GRAY)
                        );
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 1664864548:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_124(Player var1, WizardSession var2) {
      switch ((868 * 869 & 1) != 0 ? -423387736 : 819021382) {
         case -423387736:
            throw null;
         case 819021382:
            label80:
            switch (!_jvm_bridge_304(var2) ? -1515192232 : -1421090677) {
               case -1515192232:
                  var1.sendMessage(_jvm_bridge_305(_str_412bdb(72, 1650440577)));
                  var1.sendMessage(_jvm_bridge_306(_str_412bdb(73, 1405293)));
                  switch (-1346594470) {
                     case -1346594470:
                        break label80;
                     default:
                        throw null;
                  }
               case -1421090677:
                  ConfigurationSection var3 = _jvm_bridge_307(this).getConfigurationSection(_str_412bdb(74, -1580463359));
                  switch (var3 != null ? -190435946 : 1924947810) {
                     case -190435946:
                        switch (var3.getKeys(((-2062451570 ^ -2062451570) != 0)).isEmpty() ? 61153098 : 668847133) {
                           case 61153098:
                              break;
                           case 668847133:
                              var1.sendMessage(_jvm_bridge_309(_str_412bdb(76, -440551104)));
                              Iterator var4 = var3.getKeys(((-22235835 ^ -22235835) != 0)).iterator();

                              while (true) {
                                 switch (var4.hasNext() ? 1123880055 : -1226472632) {
                                    case -1226472632:
                                       break label80;
                                    case 1123880055:
                                       String var5 = (String)var4.next();
                                       switch (!var5.matches(_str_412bdb(32, -617940754)) ? 1496315715 : -813164719) {
                                          case -813164719:
                                             String var6 = var3.getString(var5, var5).trim().toUpperCase(Locale.forLanguageTag(_str_412bdb(77, -1955910434)));
                                             var1.sendMessage(
                                                _jvm_bridge_310(
                                                   this,
                                                   _str_412bdb(52, 1048690192) + var6 + _str_412bdb(53, -591836292),
                                                   _str_412bdb(78, 690157950) + var5,
                                                   _str_412bdb(79, -824450639) + var6,
                                                   NamedTextColor.GREEN
                                                )
                                             );
                                             switch (-1296007184) {
                                                case -1296007184:
                                                   continue;
                                                default:
                                                   throw null;
                                             }
                                          case 1496315715:
                                             switch (-2025659446) {
                                                case -2025659446:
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
                           default:
                              throw null;
                        }
                     case 1924947810:
                        var1.sendMessage(_jvm_bridge_308(_str_412bdb(75, 1199995210)));
                        switch (1325334284) {
                           case 1325334284:
                              break label80;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }

            var1.sendMessage(_jvm_bridge_311(this, _str_412bdb(80, 1821621538), _str_412bdb(81, 306812486), _str_412bdb(82, -1342024628), NamedTextColor.GREEN));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_125(Player var1, WizardSession var2, String var3) {
      switch ((6822 * 6823 & 1) != 0 ? -260739557 : 790784317) {
         case -260739557:
            throw null;
         case 790784317:
            switch (_jvm_bridge_312(var2) ? 384215701 : -1513122676) {
               case 384215701:
                  switch (_jvm_bridge_313(this) ? -1893182038 : -1678998834) {
                     case -1893182038:
                        break;
                     case -1678998834:
                        ConfigurationSection var4 = _jvm_bridge_315(this).getConfigurationSection(_str_412bdb(74, -1580463359));
                        switch (var4 != null ? -1654283066 : 816585112) {
                           case -1654283066:
                              label42:
                              switch (var4.contains(var3) ? 2082543847 : 750597226) {
                                 case 750597226:
                                    break;
                                 case 2082543847:
                                    switch (!var3.matches(_str_412bdb(32, -617940754)) ? -786099179 : 1984064060) {
                                       case -786099179:
                                          break label42;
                                       case 1984064060:
                                          _jvm_bridge_317(
                                             this,
                                             var1,
                                             _str_412bdb(85, -1783736194),
                                             Map.of(
                                                _str_412bdb(86, 996674933),
                                                var1.getName(),
                                                _str_412bdb(28, 1406461025),
                                                var3,
                                                _str_412bdb(87, -652211082),
                                                _str_412bdb(88, 2127940710)
                                             )
                                          );
                                          return;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case 816585112:
                              var1.sendMessage(_jvm_bridge_316(_str_412bdb(84, -134791724)));
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -1513122676:
                  var1.sendMessage(_jvm_bridge_314(_str_412bdb(83, 1446608567)));
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_126(Player var1, int var2, String var3, boolean var4) {
      switch ((1755 * 1756 & 1) != 0 ? -771044378 : -753202112) {
         case -771044378:
            throw null;
         case -753202112:
            String var6 = _jvm_bridge_318()[var2];
            Component var5 = _jvm_bridge_319(var6 + new String(new char[]{(char)(8140 ^ 8182), (char)('왮' ^ '왎')}), NamedTextColor.WHITE)
               .append(
                  _jvm_bridge_320(
                     new String(new char[]{(char)(16841 ^ 16865)}) + var3 + new String(new char[]{(char)('\ue500' ^ '\ue529')}), NamedTextColor.GRAY
                  )
               );
            var1.sendMessage(var5);
            switch (var4 ? 166063699 : -1581945379) {
               case 166063699:
                  var1.sendActionBar(var5);
               case -1581945379:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_127(Player var1, WizardSession var2) {
      switch ((8069 * 8070 & 1) != 0 ? 2044100197 : -1048690455) {
         case -1048690455:
            _jvm_bridge_321(var2);
            _jvm_bridge_322(this, var1, var2);
            return;
         case 2044100197:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_128(Player var1, WizardSession var2) {
      switch ((5626 * 5627 & 1) != 0 ? -2127885968 : 216837718) {
         case -2127885968:
            throw null;
         case 216837718:
            Map var3 = _jvm_bridge_324(this, _jvm_bridge_323(var2));
            switch (!_jvm_bridge_325(this.plugin, var3) ? -367050762 : -1964363808) {
               case -1964363808:
                  _jvm_bridge_327(this, var1, var2);
                  return;
               case -367050762:
                  var1.sendMessage(_jvm_bridge_326(_str_412bdb(89, 479032411)));
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private Map<String, String> _native_api_129(Map<String, String> var1) {
      switch ((1228 * 1229 & 1) != 0 ? 1537485595 : 1089354241) {
         case 1089354241:
            LinkedHashMap var2 = new LinkedHashMap();
            String[] var3 = _jvm_bridge_328();
            int var4 = var3.length;
            int var5 = 1754663664 ^ 1754663664;

            while (true) {
               switch (var5 < var4 ? -58282897 : -1180187251) {
                  case -1180187251:
                     return var2;
                  case -58282897:
                     String var6 = var3[var5];
                     String var7 = (String)var1.get(var6);
                     String var8 = _jvm_bridge_329(this)
                        .getString(
                           new String(
                                 new char[]{
                                    (char)(14864 ^ 14947),
                                    (char)('쫷' ^ '쪒'),
                                    (char)('뺚' ^ '뻮'),
                                    (char)('ꛥ' ^ 'Ꚑ'),
                                    (char)('춸' ^ '췈'),
                                    (char)(24523 ^ 24550),
                                    (char)(24159 ^ 24111),
                                    (char)('쁬' ^ '쀀'),
                                    (char)(5167 ^ 5198),
                                    (char)('퇉' ^ '톪'),
                                    (char)('늹' ^ '닜'),
                                    (char)(18202 ^ 18290),
                                    (char)('蘫' ^ '虄'),
                                    (char)('잶' ^ '쟚'),
                                    (char)('돳' ^ '뎗'),
                                    (char)('\ueaef' ^ '\uea8a'),
                                    (char)('뮷' ^ '믅'),
                                    (char)('\ue346' ^ '\ue335'),
                                    (char)('먱' ^ '먟')
                                 }
                              )
                              + var6,
                           ""
                        );
                     switch (var7 != null ? 1864004648 : 401752124) {
                        case 1864004648:
                           switch (!var7.isBlank() ? -437469329 : 1963176165) {
                              case -437469329:
                                 switch (!var8.isBlank() ? -336939576 : -1595741528) {
                                    case -1595741528:
                                       break;
                                    case -336939576:
                                       var2.put(var8, var7);
                                       break;
                                    default:
                                       throw null;
                                 }
                              case 1963176165:
                                 break;
                              default:
                                 throw null;
                           }
                        case 401752124:
                           var5++;
                           switch (-248681504) {
                              case -248681504:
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
         case 1537485595:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_130() {
      switch ((6006 * 6007 & 1) != 0 ? -947328259 : 1741749649) {
         case -947328259:
            throw null;
         case 1741749649:
            switch (this.setup != null ? -802274282 : 173527382) {
               case -802274282:
                  switch (!_jvm_bridge_330(this) ? -2079340501 : -1375827576) {
                     case -2079340501:
                        break;
                     case -1375827576:
                        LinkedHashMap var1 = new LinkedHashMap();
                        String[] var2 = _jvm_bridge_331();
                        int var3 = var2.length;
                        int var4 = -77917913 + 77917913;

                        while (true) {
                           switch (var4 < var3 ? 1483327885 : -918993708) {
                              case -918993708:
                                 switch (!_jvm_bridge_333(this.plugin, _jvm_bridge_332(this, var1)) ? 611607208 : -1815854070) {
                                    case 611607208:
                                       _jvm_bridge_334(this).warning(_str_412bdb(90, -2109321272));
                                    case -1815854070:
                                       return;
                                    default:
                                       throw null;
                                 }
                              case 1483327885:
                                 String var5 = var2[var4];
                                 var1.put(
                                    var5,
                                    this.setup
                                       .getString(
                                          new String(
                                                new char[]{
                                                   (char)(16626 ^ 16513),
                                                   (char)(4510 ^ 4603),
                                                   (char)(27052 ^ 27102),
                                                   (char)(4215 ^ 4097),
                                                   (char)('돽' ^ '뎘'),
                                                   (char)(10041 ^ 10059),
                                                   (char)('袇' ^ '袩')
                                                }
                                             )
                                             + var5,
                                          ""
                                       )
                                 );
                                 var4++;
                                 switch (-313291975) {
                                    case -313291975:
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
               case 173527382:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_131(Player var1, WizardSession var2) {
      switch ((4407 * 4408 & 1) != 0 ? -1372842989 : -1689467538) {
         case -1689467538:
            String var3 = (String)_jvm_bridge_335(var2).get(_str_412bdb(34, 513484730));
            switch (var3 != null ? -656697027 : 343960311) {
               case -656697027:
                  label141:
                  switch (!var3.isBlank() ? 1820478919 : -1297802388) {
                     case -1297802388:
                        break;
                     case 1820478919:
                        switch (!_jvm_bridge_336(
                              this, var1, _str_412bdb(91, 545146494), Map.of(_str_412bdb(86, 996674933), var1.getName(), _str_412bdb(92, -970268344), var3)
                           )
                           ? 1712760097
                           : -2060401293) {
                           case -2060401293:
                              break label141;
                           case 1712760097:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 343960311:
                  YamlConfiguration var4 = this.setup;
                  this.setup = new YamlConfiguration();
                  Iterator var5 = var4.getValues(((580109240 ^ 580109241) != 0)).entrySet().iterator();

                  while (true) {
                     switch (var5.hasNext() ? -402003647 : 837155071) {
                        case -402003647:
                           Entry var15 = (Entry)var5.next();
                           switch (!(var15.getValue() instanceof ConfigurationSection) ? 992201148 : 1505635836) {
                              case 992201148:
                                 this.setup.set((String)var15.getKey(), var15.getValue());
                              case 1505635836:
                                 break;
                              default:
                                 throw null;
                           }

                           switch (-758733664) {
                              case -758733664:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 837155071:
                           String[] var10 = _jvm_bridge_337();
                           int var6 = var10.length;
                           int var7 = -53598798 + 53598798;

                           while (true) {
                              switch (var7 < var6 ? 187549942 : -1619395828) {
                                 case -1619395828:
                                    var5 = _jvm_bridge_339(var2).entrySet().iterator();

                                    while (true) {
                                       switch (var5.hasNext() ? 422001459 : 1437210037) {
                                          case 422001459:
                                             Entry var14 = (Entry)var5.next();
                                             switch (((String)var14.getKey()).equals(_str_412bdb(34, 513484730)) ? 1825201054 : 1064249012) {
                                                case 1064249012:
                                                   break;
                                                case 1825201054:
                                                   this.setup.set(_str_412bdb(94, 94098893), var14.getValue());
                                                   break;
                                                default:
                                                   throw null;
                                             }

                                             switch (1161776305) {
                                                case 1161776305:
                                                   continue;
                                                default:
                                                   throw null;
                                             }
                                          case 1437210037:
                                             this.setup.set(_str_412bdb(95, -1420589199), Boolean.valueOf(((-13252656 + 13252657) != 0)));
                                             this.setup.set(_str_412bdb(96, 1225305396), var1.getName());
                                             this.setup.set(_str_412bdb(97, -289342178), System.currentTimeMillis());
                                             switch (!_jvm_bridge_340(this) ? -1982208317 : -949016065) {
                                                case -1982208317:
                                                   this.setup = var4;
                                                   var1.sendMessage(_jvm_bridge_341(_str_412bdb(98, -1929756798)));
                                                   return;
                                                case -949016065:
                                                   this.sessions.remove(var1.getUniqueId());
                                                   this.pendingInvites.remove(var1.getUniqueId());
                                                   var5 = this.pendingInvites.iterator();

                                                   while (true) {
                                                      switch (var5.hasNext() ? 1586184801 : 1753698113) {
                                                         case 1586184801:
                                                            UUID var13 = (UUID)var5.next();
                                                            Player var16 = Bukkit.getPlayer(var13);
                                                            switch (var16 != null ? 2103181333 : 569635420) {
                                                               case 569635420:
                                                                  break;
                                                               case 2103181333:
                                                                  var16.clearTitle();
                                                                  break;
                                                               default:
                                                                  throw null;
                                                            }

                                                            switch (-426204800) {
                                                               case -426204800:
                                                                  continue;
                                                               default:
                                                                  throw null;
                                                            }
                                                         case 1753698113:
                                                            this.pendingInvites.clear();
                                                            var1.clearTitle();
                                                            String var10001 = _str_412bdb(99, 850505860);
                                                            NamedTextColor var10002 = NamedTextColor.GREEN;
                                                            TextDecoration[] var10003 = new TextDecoration[1963943766 ^ 1963943767];
                                                            var10003[(249737283 ^ -249737283) + ((249737283 & -249737283) << 1)] = TextDecoration.BOLD;
                                                            var1.showTitle(
                                                               _jvm_bridge_345(
                                                                  _jvm_bridge_342(var10001, var10002, var10003),
                                                                  _jvm_bridge_343(_str_412bdb(100, -798046111), NamedTextColor.GRAY),
                                                                  _jvm_bridge_344(
                                                                     Duration.ofMillis(-2955680482689093108L ^ -2955680482689092924L),
                                                                     Duration.ofSeconds(-9150226910035629849L ^ -9150226910035629853L),
                                                                     Duration.ofMillis(7185520132694082104L ^ 7185520132694082472L)
                                                                  )
                                                               )
                                                            );
                                                            var1.sendMessage(_jvm_bridge_346(_str_412bdb(101, 1982245234)));
                                                            var1.sendMessage(
                                                               _jvm_bridge_347(
                                                                  this,
                                                                  _str_412bdb(102, 400516692),
                                                                  _str_412bdb(103, -1248515587),
                                                                  _str_412bdb(104, 1531736592),
                                                                  NamedTextColor.GREEN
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
                                          default:
                                             throw null;
                                       }
                                    }
                                 case 187549942:
                                    String var8 = var10[var7];
                                    this.setup.set(_str_412bdb(93, 1742931563) + var8, _jvm_bridge_338(var2).getOrDefault(var8, ""));
                                    var7++;
                                    switch (1853131063) {
                                       case 1853131063:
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
               default:
                  throw null;
            }
         case -1372842989:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_132(Player var1, String var2, Map<String, String> var3) {
      switch ((3905 * 3906 & 1) != 0 ? 285761190 : 2142352824) {
         case 285761190:
            throw null;
         case 2142352824:
            return _jvm_bridge_348(this.plugin, var1, var2, var3);
         default:
            throw null;
      }
   }

   private boolean _native_api_133() {
      switch ((957 * 958 & 1) != 0 ? -738560130 : -1153319090) {
         case -1153319090:
            boolean var1 = _jvm_bridge_349(this);
            this.setup
               .set(
                  new String(
                     new char[]{
                        (char)(11741 ^ 11710),
                        (char)('鑟' ^ '鐰'),
                        (char)(27505 ^ 27420),
                        (char)(12071 ^ 12119),
                        (char)('훫' ^ '횇'),
                        (char)('욋' ^ '웮'),
                        (char)('좣' ^ '죗'),
                        (char)(30073 ^ 29980),
                        (char)(13596 ^ 13688)
                     }
                  ),
                  Boolean.valueOf(((1074731750 ^ 1074731750) != 0))
               );
            switch (!_jvm_bridge_350(this) ? -1687550438 : -496632783) {
               case -1687550438:
                  this.setup
                     .set(
                        new String(
                           new char[]{
                              (char)('\ue8aa' ^ '\ue8c9'),
                              (char)('ꪮ' ^ '꫁'),
                              (char)('ꋹ' ^ 'ꊔ'),
                              (char)('끃' ^ '뀳'),
                              (char)('풬' ^ '퓀'),
                              (char)('윂' ^ '읧'),
                              (char)(12073 ^ 12125),
                              (char)('ꩪ' ^ 'ꨏ'),
                              (char)(14524 ^ 14552)
                           }
                        ),
                        var1
                     );
                  return ((46948239 ^ 46948239) != 0);
               case -496632783:
                  Iterator var2 = Bukkit.getOnlinePlayers().iterator();

                  while (true) {
                     switch (var2.hasNext() ? -1334362024 : 1679485368) {
                        case -1334362024:
                           Player var3 = (Player)var2.next();
                           _jvm_bridge_351(this, var3);
                           switch (630732031) {
                              case 630732031:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 1679485368:
                           return ((1837150630 ^ 1837150631) != 0);
                        default:
                           throw null;
                     }
                  }
               default:
                  throw null;
            }
         case -738560130:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_134() {
      switch ((9589 * 9590 & 1) != 0 ? -2048836401 : -520996467) {
         case -2048836401:
            throw null;
         case -520996467:
            return this.setup
               .getBoolean(
                  new String(
                     new char[]{
                        (char)('软' ^ '輌'),
                        (char)('ꌍ' ^ 'ꍢ'),
                        (char)('뀾' ^ '끓'),
                        (char)('\ue7b2' ^ '\ue7c2'),
                        (char)('뗱' ^ '떝'),
                        (char)('藾' ^ '薛'),
                        (char)('\ueef4' ^ '\uee80'),
                        (char)(17066 ^ 17103),
                        (char)('铘' ^ '钼')
                     }
                  ),
                  ((-245009721 + 245009721) != 0)
               );
         default:
            throw null;
      }
   }

   private NamespacedKey _native_api_135() {
      switch ((3623 * 3624 & 1) != 0 ? 873639324 : 1838603454) {
         case 873639324:
            throw null;
         case 1838603454:
            return this.actionKey;
         default:
            throw null;
      }
   }

   private AdminMenus _native_api_136() {
      switch ((1010 * 1011 & 1) != 0 ? 145413781 : -1372889828) {
         case -1372889828:
            return this.menus;
         case 145413781:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_137() {
      if ((8281 * 8282 & 1) != 0) {
         throw null;
      } else {
         Path var1 = this.setupFile.toPath();
         Path var2 = var1.resolveSibling(
            new String(
               new char[]{
                  (char)('褦' ^ '襕'),
                  (char)('띖' ^ '뜳'),
                  (char)('몡' ^ '뫕'),
                  (char)('혵' ^ '홀'),
                  (char)('Ꜻ' ^ 'Ꝋ'),
                  (char)('뷦' ^ '뷈'),
                  (char)(5050 ^ 5059),
                  (char)(16329 ^ 16292),
                  (char)(13217 ^ 13261),
                  (char)(14926 ^ 14944),
                  (char)('蛃' ^ '蚷'),
                  (char)('긑' ^ '깼'),
                  (char)(20855 ^ 20743)
               }
            )
         );

         int var4;
         try {
            Files.writeString(var2, this.setup.saveToString(), StandardCharsets.UTF_8);

            try {
               CopyOption[] var19 = new CopyOption[-134506438 + 134506440];
               var19[(248689486 ^ -248689486) + ((248689486 & -248689486) << 1)] = StandardCopyOption.ATOMIC_MOVE;
               var19[-134332957 + 134332958] = StandardCopyOption.REPLACE_EXISTING;
               Files.move(var2, var1, var19);
            } catch (AtomicMoveNotSupportedException var16) {
               CopyOption[] var10002 = new CopyOption[(122808374 ^ -122808373) + ((122808374 & -122808373) << 1)];
               var10002[-166834413 + 166834413] = StandardCopyOption.REPLACE_EXISTING;
               Files.move(var2, var1, var10002);
            }

            return ((-207560886 + 207560887) != 0);
         } catch (IOException var17) {
            Logger var10000 = _jvm_bridge_352(this);
            String var8 = var17.getMessage();
            var10000.severe(
               new String(
                     new char[]{
                        (char)('訕' ^ '踈'),
                        (char)(22684 ^ 23721),
                        (char)(8022 ^ 8054),
                        (char)('칰' ^ '쨳'),
                        (char)('뜣' ^ '댗'),
                        (char)(9820 ^ 8812),
                        (char)('현' ^ '툿'),
                        (char)(32584 ^ 31606),
                        (char)(17692 ^ 16733),
                        (char)('\ued7b' ^ '\ue937'),
                        (char)('閣' ^ '閃'),
                        (char)('엸' ^ '솹'),
                        (char)(6472 ^ 7542),
                        (char)(16078 ^ 14987),
                        (char)(23064 ^ 24152),
                        (char)(8446 ^ 9422),
                        (char)(26113 ^ 25148),
                        (char)('꤇' ^ '괿'),
                        (char)(20672 ^ 21634),
                        (char)('ꃓ' ^ '꒟'),
                        (char)(16860 ^ 16892),
                        (char)(19987 ^ 20064),
                        (char)(27280 ^ 27381),
                        (char)(24945 ^ 24837),
                        (char)('\udfba' ^ '\udfcf'),
                        (char)(23476 ^ 23492),
                        (char)(19416 ^ 19446),
                        (char)('뺧' ^ '뻞'),
                        (char)(15733 ^ 15640),
                        (char)(22000 ^ 21916),
                        (char)('뫣' ^ '뫙'),
                        (char)(23248 ^ 23280)
                     }
                  )
                  + var8
            );
            var4 = -93865038 + 93865038;
         } finally {
            try {
               Files.deleteIfExists(var2);
            } catch (IOException var15) {
            }
         }

         return (boolean)var4;
      }
   }

   private void _native_api_138() {
      switch ((3497 * 3498 & 1) != 0 ? 516488783 : -450443800) {
         case -450443800:
            switch (!_jvm_bridge_353(this) ? 352144007 : -1572833525) {
               case -1572833525:
                  Iterator var1 = Bukkit.getOnlinePlayers().iterator();

                  while (true) {
                     switch (var1.hasNext() ? -1377803501 : 1256649810) {
                        case -1377803501:
                           Player var2 = (Player)var1.next();
                           switch (var2.hasPermission(
                                 new String(
                                    new char[]{
                                       (char)(30605 ^ 30703),
                                       (char)('ꢧ' ^ '꣕'),
                                       (char)('\uebf7' ^ '\ueb82'),
                                       (char)(20700 ^ 20660),
                                       (char)(31254 ^ 31355),
                                       (char)(18359 ^ 18390),
                                       (char)('쌡' ^ '썒'),
                                       (char)('芙' ^ '苭'),
                                       (char)(25948 ^ 25913),
                                       (char)('푁' ^ '퐳'),
                                       (char)(25549 ^ 25571),
                                       (char)('콨' ^ '켉'),
                                       (char)(31785 ^ 31821),
                                       (char)('\ueb5b' ^ '\ueb36'),
                                       (char)(7568 ^ 7673),
                                       (char)(14100 ^ 14202)
                                    }
                                 )
                              )
                              ? -696166266
                              : -648719299) {
                              case -696166266:
                                 var2.sendMessage(
                                    _jvm_bridge_354(
                                       new String(
                                          new char[]{
                                             (char)(32004 ^ 32034),
                                             (char)('译' ^ '记'),
                                             (char)('봀' ^ '봦'),
                                             (char)('먺' ^ '멖'),
                                             (char)(12525 ^ 6091),
                                             (char)('며' ^ '멐'),
                                             (char)(29558 ^ 30571),
                                             (char)('퇭' ^ '헽'),
                                             (char)(6341 ^ 7386),
                                             (char)('\ud844' ^ '\udc5a'),
                                             (char)('\udce6' ^ '\ud8fa'),
                                             (char)('\ud9e3' ^ '\uddfb'),
                                             (char)(22094 ^ 21075),
                                             (char)('휅' ^ '팕'),
                                             (char)(16542 ^ 17539),
                                             (char)(7019 ^ 8051),
                                             (char)(19872 ^ 18869),
                                             (char)(20763 ^ 20795),
                                             (char)('\uef6a' ^ '\ueb74'),
                                             (char)(7270 ^ 6212),
                                             (char)('鳞' ^ '鳾'),
                                             (char)('돯' ^ '뎭'),
                                             (char)(14545 ^ 14467),
                                             (char)(14745 ^ 14796),
                                             (char)('董' ^ '萫'),
                                             (char)(24487 ^ 24564),
                                             (char)(31556 ^ 31504),
                                             (char)(8937 ^ 8892),
                                             (char)('贃' ^ '赇'),
                                             (char)(29552 ^ 29497),
                                             (char)('층' ^ '칺')
                                          }
                                       )
                                    )
                                 );
                                 var2.sendMessage(_jvm_bridge_355(_str_412bdb(105, -117043237)));
                              case -648719299:
                                 break;
                              default:
                                 throw null;
                           }

                           switch (-262179577) {
                              case -262179577:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 1256649810:
                           return;
                        default:
                           throw null;
                     }
                  }
               case 352144007:
                  return;
               default:
                  throw null;
            }
         case 516488783:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_139(Player var1) {
      switch ((8471 * 8472 & 1) != 0 ? 529851646 : -1937010369) {
         case -1937010369:
            var1.sendMessage(_jvm_bridge_356(_str_412bdb(106, -1623306481)));
            return;
         case 529851646:
            throw null;
         default:
            throw null;
      }
   }

   private List<String> _native_api_140(CommandSender var1, Command var2, String var3, String[] var4) {
      switch ((7018 * 7019 & 1) != 0 ? 330549346 : -3034082) {
         case -3034082:
            switch (!var1.hasPermission(_str_412bdb(16, -21792796)) ? -79570647 : -766481335) {
               case -766481335:
                  List var5 = switch (var4.length == (-586861779 ^ -586861780) ? -1548203334 : -1793202063) {
                     case -1793202063 -> {
                        switch (var4.length == (-1039092497 ^ -1039092499) ? 904958747 : -2420775) {
                           case 904958747:
                              switch (var4[980162210 ^ 980162210].equalsIgnoreCase(_str_412bdb(23, 725538825)) ? 1143054850 : 275594226) {
                                 case 275594226:
                                    break;
                                 case 1143054850:
                                    yield List.of(
                                       _str_412bdb(22, -2063479264),
                                       _str_412bdb(25, 1857068483),
                                       _str_412bdb(26, 208147846),
                                       _str_412bdb(27, -1306719153),
                                       _str_412bdb(29, -242357171),
                                       _str_412bdb(30, -1757050392)
                                    );
                                    switch (-589717026) {
                                       case -589717026:
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case -2420775:
                              yield List.of();
                           default:
                              throw null;
                        }
                     }
                     case -1548203334 -> {
                        yield List.of(_str_412bdb(21, -414559993), _str_412bdb(20, 1100037836), _str_412bdb(13, 353696143));
                        switch (-1821249955) {
                           case -1821249955:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  };
                  String var6 = var4[var4.length - (1028315814 ^ 1028315815)].toLowerCase(Locale.ROOT);
                  return var5.stream().filter(_jvm_bridge_357(var6)).toList();
               case -79570647:
                  return switch (var4.length == (-1073047247 ^ -1073047248) ? -1010362831 : -643744752) {
                     case -1010362831 -> {
                        label78:
                        switch (var1.hasPermission(_str_412bdb(15, 1485158934)) ? 424933862 : 222936731) {
                           case 222936731:
                              break;
                           case 424933862:
                              switch (_str_412bdb(13, 353696143)
                                    .startsWith(var4[(139794605 ^ -139794605) + ((139794605 & -139794605) << 1)].toLowerCase(Locale.ROOT))
                                 ? -1795352611
                                 : 713364373) {
                                 case -1795352611:
                                    yield List.of(_str_412bdb(13, 353696143));
                                    switch (1252891180) {
                                       case 1252891180:
                                       default:
                                          throw null;
                                    }
                                 case 713364373:
                                    break label78;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     }
                     case -643744752 -> List.of();
                     default -> throw null;
                  };
               default:
                  throw null;
            }
         case 330549346:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_141(Player var1) {
      switch ((452 * 453 & 1) != 0 ? -852612226 : -610237686) {
         case -852612226:
            throw null;
         case -610237686:
            var1.sendMessage(
               _jvm_bridge_358(
                  new String(
                     new char[]{
                        (char)(14261 ^ 14227),
                        (char)(10193 ^ 10217),
                        (char)('톡' ^ '톇'),
                        (char)(27348 ^ 27321),
                        (char)('骹' ^ '骔'),
                        (char)('ꈈ' ^ 'ꈥ'),
                        (char)(21663 ^ 21682),
                        (char)('내' ^ '낙'),
                        (char)('裐' ^ '製'),
                        (char)(10698 ^ 10727),
                        (char)('鹆' ^ '鹫'),
                        (char)(32023 ^ 32058),
                        (char)('됎' ^ '됣'),
                        (char)(14474 ^ 14503),
                        (char)(16723 ^ 16766),
                        (char)('딍' ^ '딠'),
                        (char)(21456 ^ 21501),
                        (char)('쁨' ^ '쁅'),
                        (char)(20191 ^ 20210),
                        (char)('酳' ^ '酞'),
                        (char)(29209 ^ 29236),
                        (char)(16137 ^ 16164),
                        (char)(25204 ^ 25177),
                        (char)(30911 ^ 30866),
                        (char)(27536 ^ 27581),
                        (char)(25661 ^ 25616),
                        (char)('쵡' ^ '쵌'),
                        (char)(23955 ^ 23998),
                        (char)('鞬' ^ '鞁'),
                        (char)('뉄' ^ '뉩'),
                        (char)(13388 ^ 13409),
                        (char)('뇀' ^ '뇭'),
                        (char)(7651 ^ 7630),
                        (char)('鼯' ^ '鼂'),
                        (char)('頤' ^ '頉'),
                        (char)(22263 ^ 22234)
                     }
                  )
               )
            );
            return;
         default:
            throw null;
      }
   }

   private Component _native_api_142(String var1, String var2, String var3, NamedTextColor var4) {
      switch ((2193 * 2194 & 1) != 0 ? -1108137233 : 803718934) {
         case -1108137233:
            throw null;
         case 803718934:
            TextDecoration[] var10002 = new TextDecoration[-201117319 + 201117320];
            var10002[1531666063 ^ 1531666063] = TextDecoration.BOLD;
            return ((TextComponent)_jvm_bridge_359(var1, var4, var10002).clickEvent(_jvm_bridge_360(var2)))
               .hoverEvent(_jvm_bridge_361(var3, NamedTextColor.GRAY));
         default:
            throw null;
      }
   }

   private static String _native_api_143(String var0) {
      switch ((3158 * 3159 & 1) != 0 ? 1238884597 : -1083454903) {
         case -1083454903:
            return ChatColor.translateAlternateColorCodes((char)(1362422146 ^ 1362422180), var0);
         case 1238884597:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_144(String var0, String var1) {
      switch ((948 * 949 & 1) != 0 ? -126882851 : -1393333396) {
         case -1393333396:
            return var1.startsWith(var0);
         case -126882851:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_145(AsyncChatEvent var1, WizardSession var2, int var3, String var4) {
      switch ((8153 * 8154 & 1) != 0 ? 464184610 : -2046884702) {
         case -2046884702:
            switch (this.sessions.get(var1.getPlayer().getUniqueId()) == var2 ? 753262511 : 1422462665) {
               case 753262511:
                  switch (_jvm_bridge_362(var2) != var3 ? -1162380848 : 280082348) {
                     case -1162380848:
                        break;
                     case 280082348:
                        switch (var1.getPlayer().isOnline() ? -345299701 : -791494142) {
                           case -345299701:
                              switch (!var1.getPlayer()
                                    .hasPermission(
                                       new String(
                                          new char[]{
                                             (char)('驋' ^ '騩'),
                                             (char)('훇' ^ '횵'),
                                             (char)('꓃' ^ '꒶'),
                                             (char)(14955 ^ 14851),
                                             (char)(11523 ^ 11630),
                                             (char)('졲' ^ '젓'),
                                             (char)('\uddc7' ^ '\uddb4'),
                                             (char)('ꌝ' ^ 'ꍩ'),
                                             (char)(12460 ^ 12489),
                                             (char)('ꫴ' ^ 'ꪆ'),
                                             (char)(23885 ^ 23907),
                                             (char)('輝' ^ '轼'),
                                             (char)(15099 ^ 15007),
                                             (char)(4676 ^ 4649),
                                             (char)('\ue907' ^ '\ue96e'),
                                             (char)('鬽' ^ '魓')
                                          }
                                       )
                                    )
                                 ? -211816703
                                 : -26153344) {
                                 case -211816703:
                                    break;
                                 case -26153344:
                                    switch (!var4.equalsIgnoreCase(
                                          new String(
                                             new char[]{
                                                (char)('빸' ^ '멆'),
                                                (char)(11715 ^ 10625),
                                                (char)(20832 ^ 21852),
                                                (char)('ꑾ' ^ 'ꁋ'),
                                                (char)(5426 ^ 4367),
                                                (char)('붐' ^ '릠')
                                             }
                                          )
                                       )
                                       ? -1890694314
                                       : -1915338909) {
                                       case -1890694314:
                                          switch (var4.equalsIgnoreCase(
                                                new String(
                                                   new char[]{
                                                      (char)('럡' ^ '랂'),
                                                      (char)(22660 ^ 22757),
                                                      (char)(5883 ^ 5781),
                                                      (char)('\udbd2' ^ '\udbb1'),
                                                      (char)('\ud9c0' ^ '\ud9a5'),
                                                      (char)(22837 ^ 22873)
                                                   }
                                                )
                                             )
                                             ? 255920058
                                             : 647498593) {
                                             case 255920058:
                                                break;
                                             case 647498593:
                                                switch (var4.isBlank() ? -1846097466 : 1256368742) {
                                                   case -1846097466:
                                                      var1.getPlayer().sendMessage(_jvm_bridge_366(_str_412bdb(108, -1566354890)));
                                                      return;
                                                   case 1256368742:
                                                      switch (var4.length() <= (-121903401 ^ -121903145) ? 1479533411 : 571623081) {
                                                         case 1479533411:
                                                            switch (var4.chars().anyMatch(_jvm_bridge_367()) ? 1609620305 : 657174501) {
                                                               case 657174501:
                                                                  _jvm_bridge_369(var2, var4);
                                                                  _jvm_bridge_370(this, var1.getPlayer(), var3, var4, ((-128878489 + 128878490) != 0));
                                                                  _jvm_bridge_371(this, var1.getPlayer(), var2);
                                                                  return;
                                                               case 1609620305:
                                                                  break;
                                                               default:
                                                                  throw null;
                                                            }
                                                         case 571623081:
                                                            var1.getPlayer().sendMessage(_jvm_bridge_368(_str_412bdb(109, 1079811576)));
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
                                       case -1915338909:
                                          _jvm_bridge_364(this, var1.getPlayer());
                                          var1.getPlayer().sendMessage(_jvm_bridge_365(_str_412bdb(107, 1022046613)));
                                          return;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case -791494142:
                              _jvm_bridge_363(this, var1.getPlayer());
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 1422462665:
                  return;
               default:
                  throw null;
            }
         case 464184610:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_146(Player var1) {
      switch ((8692 * 8693 & 1) != 0 ? 253404456 : -1806098829) {
         case -1806098829:
            switch (var1.isOnline() ? 462330511 : -155417759) {
               case 462330511:
                  switch (var1.hasPermission(
                        new String(
                           new char[]{
                              (char)(12369 ^ 12339),
                              (char)(6644 ^ 6534),
                              (char)('씏' ^ '앺'),
                              (char)(30321 ^ 30233),
                              (char)(14902 ^ 14939),
                              (char)('\ue19f' ^ '\ue1fe'),
                              (char)('ꙮ' ^ 'ꘝ'),
                              (char)('섫' ^ '셟'),
                              (char)('覓' ^ '觶'),
                              (char)('鎲' ^ '鏀'),
                              (char)(30009 ^ 29975),
                              (char)('촨' ^ '쵉'),
                              (char)(17656 ^ 17564),
                              (char)('鮃' ^ '鯮'),
                              (char)(31911 ^ 31950),
                              (char)(16175 ^ 16193)
                           }
                        )
                     )
                     ? -1585239293
                     : 1368991918) {
                     case -1585239293:
                        switch (!_jvm_bridge_372(this) ? 103791905 : 1980293030) {
                           case 103791905:
                              switch (!this.sessions.containsKey(var1.getUniqueId()) ? -16468650 : -337518407) {
                                 case -337518407:
                                    break;
                                 case -16468650:
                                    switch (!_jvm_bridge_373(this.menus, var1) ? 1148444695 : -332386774) {
                                       case -332386774:
                                          return;
                                       case 1148444695:
                                          switch (!_jvm_bridge_374(this.menus, var1) ? -1464809227 : -432318516) {
                                             case -1464809227:
                                                _jvm_bridge_375(this, var1);
                                                return;
                                             case -432318516:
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
                           case 1980293030:
                              break;
                           default:
                              throw null;
                        }
                     case 1368991918:
                        break;
                     default:
                        throw null;
                  }
               case -155417759:
                  return;
               default:
                  throw null;
            }
         case 253404456:
            throw null;
         default:
            throw null;
      }
   }

   private static Runnable _jvm_bridge_147(MasterModule var0) {
      return var0::sendReminders;
   }

   private static Runnable _jvm_bridge_148(MasterModule var0) {
      return var0::keepWizardTitlesVisible;
   }

   private static Runnable _jvm_bridge_149(MasterModule var0) {
      return var0::remindActiveWizardSteps;
   }

   private static Runnable _jvm_bridge_150(MasterModule var0, Player var1) {
      return () -> this._native_api_146(var1);
   }

   private static Runnable _jvm_bridge_151(MasterModule var0, AsyncChatEvent var1, WizardSession var2, int var3, String var4) {
      return () -> this._native_api_145(var1, var2, var3, var4);
   }

   private static Predicate _jvm_bridge_152(String var0) {
      return var1 -> _native_api_144(var0, var1);
   }

   private static IntPredicate _jvm_bridge_153() {
      return Character::isISOControl;
   }

   private static void _jvm_bridge_154(BruhTriton var0) {
      var0.reloadPlugin();
   }

   private static FileConfiguration _jvm_bridge_155(BruhTriton var0) {
      return var0.getConfig();
   }

   private static void _jvm_bridge_156(BruhTriton var0) {
      var0.saveConfig();
   }

   private static File _jvm_bridge_157(BruhTriton var0) {
      return var0.getDataFolder();
   }

   private static Logger _jvm_bridge_158(BruhTriton var0) {
      return var0.getLogger();
   }

   private static void _jvm_bridge_159(Path var0) {
      kolbasa5679320184.kolbasa6047213589(var0);
   }

   private static void _jvm_bridge_160(BruhTriton var0) {
      var0.reloadConfig();
   }

   private static FileConfiguration _jvm_bridge_161(MasterModule var0) {
      return var0.getConfig();
   }

   private static boolean _jvm_bridge_162(FileConfiguration var0) {
      return kolbasa5679320184.kolbasa1347068952(var0);
   }

   private static void _jvm_bridge_163(MasterModule var0) {
      var0.saveConfig();
   }

   private static void _jvm_bridge_164(MasterModule var0) {
      var0.scheduleReminders();
   }

   private static void _jvm_bridge_165(AdminMenus var0) {
      var0.closeAll();
   }

   private static void _jvm_bridge_166(MasterModule var0) {
      var0.applySavedPlaceholders();
   }

   private static FileConfiguration _jvm_bridge_167(MasterModule var0) {
      return var0.getConfig();
   }

   private static Runnable _jvm_bridge_168(MasterModule var0) {
      return _lambda_bridge_50(var0);
   }

   private static void _jvm_bridge_169(AdminMenus var0) {
      var0.closeAll();
   }

   private static FileConfiguration _jvm_bridge_170(MasterModule var0) {
      return var0.getConfig();
   }

   private static boolean _jvm_bridge_171(FileConfiguration var0) {
      return kolbasa5679320184.kolbasa1347068952(var0);
   }

   private static void _jvm_bridge_172(MasterModule var0) {
      var0.saveConfig();
   }

   private static File _jvm_bridge_173(MasterModule var0) {
      return var0.getDataFolder();
   }

   private static void _jvm_bridge_174(MasterModule var0) {
      var0.applySavedPlaceholders();
   }

   private static void _jvm_bridge_175(MasterModule var0) {
      var0.scheduleReminders();
   }

   private static Runnable _jvm_bridge_176(MasterModule var0) {
      return _lambda_bridge_51(var0);
   }

   private static Runnable _jvm_bridge_177(MasterModule var0) {
      return _lambda_bridge_52(var0);
   }

   private static void _jvm_bridge_178(MasterModule var0) {
      var0.printStartupBanner();
   }

   private static TextComponent _jvm_bridge_179(String var0, TextColor var1) {
      return Component.text(var0, var1);
   }

   private static TextComponent _jvm_bridge_180(String var0, TextColor var1) {
      return Component.text(var0, var1);
   }

   private static TextComponent _jvm_bridge_181(String var0, TextColor var1) {
      return Component.text(var0, var1);
   }

   private static PluginDescriptionFile _jvm_bridge_182(BruhTriton var0) {
      return var0.getDescription();
   }

   private static TextComponent _jvm_bridge_183(String var0, TextColor var1, TextDecoration[] var2) {
      return Component.text(var0, var1, var2);
   }

   private static TextComponent _jvm_bridge_184(String var0, TextColor var1) {
      return Component.text(var0, var1);
   }

   private static TextComponent _jvm_bridge_185(String var0, TextColor var1) {
      return Component.text(var0, var1);
   }

   private static TextComponent _jvm_bridge_186(String var0, TextColor var1) {
      return Component.text(var0, var1);
   }

   private static TextComponent _jvm_bridge_187(String var0, TextColor var1) {
      return Component.text(var0, var1);
   }

   private static TextComponent _jvm_bridge_188(String var0, TextColor var1) {
      return Component.text(var0, var1);
   }

   private static TextComponent _jvm_bridge_189(String var0, TextColor var1) {
      return Component.text(var0, var1);
   }

   private static TextComponent _jvm_bridge_190(String var0, TextColor var1) {
      return Component.text(var0, var1);
   }

   private static boolean _jvm_bridge_191(MasterModule var0) {
      return var0.isComplete();
   }

   private static TextComponent _jvm_bridge_192(String var0, TextColor var1) {
      return Component.text(var0, var1);
   }

   private static TextComponent _jvm_bridge_193(String var0, TextColor var1) {
      return Component.text(var0, var1);
   }

   private static TextComponent _jvm_bridge_194(String var0, TextColor var1) {
      return Component.text(var0, var1);
   }

   private static String _jvm_bridge_195(String var0) {
      return color(var0);
   }

   private static void _jvm_bridge_196(BruhTriton var0) {
      var0.reloadPlugin();
   }

   private static String _jvm_bridge_197(String var0) {
      return color(var0);
   }

   private static String _jvm_bridge_198(String var0) {
      return color(var0);
   }

   private static void _jvm_bridge_199(AdminMenus var0, Player var1) {
      var0.openMain(var1);
   }

   private static void _jvm_bridge_200(MasterModule var0, Player var1) {
      var0.help(var1);
   }

   private static void _jvm_bridge_201(MasterModule var0, Player var1) {
      var0.startWizard(var1);
   }

   private static void _jvm_bridge_202(AdminMenus var0, Player var1) {
      var0.openMain(var1);
   }

   private static void _jvm_bridge_203(BruhTriton var0) {
      var0.reloadPlugin();
   }

   private static String _jvm_bridge_204(String var0) {
      return color(var0);
   }

   private static void _jvm_bridge_205(MasterModule var0, Player var1, String[] var2) {
      var0.handleWizardCommand(var1, var2);
   }

   private static void _jvm_bridge_206(MasterModule var0, Player var1) {
      var0.help(var1);
   }

   private static void _jvm_bridge_207(MasterModule var0, Player var1) {
      var0.startWizard(var1);
   }

   private static void _jvm_bridge_208(MasterModule var0, Player var1) {
      var0.startWizard(var1);
   }

   private static void _jvm_bridge_209(WizardSession var0) {
      var0.back();
   }

   private static void _jvm_bridge_210(MasterModule var0, Player var1, WizardSession var2) {
      var0.showStep(var1, var2);
   }

   private static int _jvm_bridge_211(WizardSession var0) {
      return var0.step();
   }

   private static void _jvm_bridge_212(WizardSession var0) {
      var0.skip();
   }

   private static void _jvm_bridge_213(MasterModule var0, Player var1, WizardSession var2) {
      var0.advance(var1, var2);
   }

   private static int _jvm_bridge_214(WizardSession var0) {
      return var0.step();
   }

   private static void _jvm_bridge_215(MasterModule var0, Player var1, WizardSession var2) {
      var0.advance(var1, var2);
   }

   private static int _jvm_bridge_216(WizardSession var0) {
      return var0.step();
   }

   private static FileConfiguration _jvm_bridge_217(MasterModule var0) {
      return var0.getConfig();
   }

   private static String _jvm_bridge_218(String var0) {
      return color(var0);
   }

   private static void _jvm_bridge_219(WizardSession var0, String var1, String var2) {
      var0.put(var1, var2);
   }

   private static void _jvm_bridge_220(MasterModule var0, Player var1, WizardSession var2) {
      var0.advance(var1, var2);
   }

   private static int _jvm_bridge_221(WizardSession var0) {
      return var0.step();
   }

   private static void _jvm_bridge_222(MasterModule var0, Player var1, WizardSession var2, String var3) {
      var0.claimCaseKey(var1, var2, var3);
   }

   private static int _jvm_bridge_223(WizardSession var0) {
      return var0.step();
   }

   private static void _jvm_bridge_224(MasterModule var0, Player var1, WizardSession var2) {
      var0.finishWizard(var1, var2);
   }

   private static String _jvm_bridge_225(String var0) {
      return color(var0);
   }

   private static void _jvm_bridge_226(MasterModule var0, Player var1) {
      var0.pauseWizard(var1);
   }

   private static String _jvm_bridge_227(String var0) {
      return color(var0);
   }

   private static boolean _jvm_bridge_228(MasterModule var0) {
      return var0.isComplete();
   }

   private static Runnable _jvm_bridge_229(MasterModule var0, Player var1) {
      return _lambda_bridge_53(var0, var1);
   }

   private static boolean _jvm_bridge_230(WizardSession var0) {
      return var0.expectsText();
   }

   private static int _jvm_bridge_231(WizardSession var0) {
      return var0.step();
   }

   private static PlainTextComponentSerializer _jvm_bridge_232() {
      return PlainTextComponentSerializer.plainText();
   }

   private static Runnable _jvm_bridge_233(MasterModule var0, AsyncChatEvent var1, WizardSession var2, int var3, String var4) {
      return _lambda_bridge_54(var0, var1, var2, var3, var4);
   }

   private static TextComponent _jvm_bridge_234(String var0, TextColor var1, TextDecoration[] var2) {
      return Component.text(var0, var1, var2);
   }

   private static TextComponent _jvm_bridge_235(String var0, TextColor var1) {
      return Component.text(var0, var1);
   }

   private static Times _jvm_bridge_236() {
      return _f_79cb26();
   }

   private static Title _jvm_bridge_237(Component var0, Component var1, Times var2) {
      return Title.title(var0, var1, var2);
   }

   private static void _jvm_bridge_238(MasterModule var0, Player var1) {
      var0.displayInviteTitle(var1);
   }

   private static void _jvm_bridge_239(MasterModule var0, Player var1) {
      var0.line(var1);
   }

   private static String _jvm_bridge_240(String var0) {
      return color(var0);
   }

   private static String _jvm_bridge_241(String var0) {
      return color(var0);
   }

   private static Component _jvm_bridge_242(MasterModule var0, String var1, String var2, String var3, NamedTextColor var4) {
      return var0.button(var1, var2, var3, var4);
   }

   private static void _jvm_bridge_243(MasterModule var0, Player var1) {
      var0.line(var1);
   }

   private static void _jvm_bridge_244(AdminMenus var0, Player var1) {
      var0.cancelInput(var1);
   }

   private static boolean _jvm_bridge_245(MasterModule var0) {
      return var0.isComplete();
   }

   private static String[] _jvm_bridge_246() {
      return _f_c9b471();
   }

   private static String _jvm_bridge_247(BruhTriton var0, String var1) {
      return var0.setupPlaceholderValue(var1);
   }

   private static void _jvm_bridge_248(WizardSession var0, String var1, String var2) {
      var0.put(var1, var2);
   }

   private static void _jvm_bridge_249(MasterModule var0, Player var1, WizardSession var2) {
      var0.showStep(var1, var2);
   }

   private static void _jvm_bridge_250(MasterModule var0, Player var1) {
      var0.pauseWizard(var1);
   }

   private static void _jvm_bridge_251(MasterModule var0, Player var1, WizardSession var2) {
      var0.displayStepTitle(var1, var2);
   }

   private static boolean _jvm_bridge_252(MasterModule var0) {
      return var0.isComplete();
   }

   private static void _jvm_bridge_253(MasterModule var0, Player var1) {
      var0.displayInviteTitle(var1);
   }

   private static void _jvm_bridge_254(MasterModule var0, Player var1) {
      var0.pauseWizard(var1);
   }

   private static void _jvm_bridge_255(MasterModule var0, Player var1, WizardSession var2) {
      var0.showStep(var1, var2);
   }

   private static boolean _jvm_bridge_256(MasterModule var0) {
      return var0.isComplete();
   }

   private static void _jvm_bridge_257(MasterModule var0, Player var1) {
      var0.invite(var1);
   }

   private static int _jvm_bridge_258(WizardSession var0) {
      return var0.step();
   }

   private static String[] _jvm_bridge_259() {
      return _f_f1f57f();
   }

   private static Map _jvm_bridge_260(WizardSession var0) {
      return var0.values();
   }

   private static String[] _jvm_bridge_261() {
      return _f_e265b5();
   }

   private static String[] _jvm_bridge_262() {
      return _f_fee24a();
   }

   private static String[] _jvm_bridge_263() {
      return _f_7f783();
   }

   private static TextComponent _jvm_bridge_264(String var0, TextColor var1, TextDecoration[] var2) {
      return Component.text(var0, var1, var2);
   }

   private static TextComponent _jvm_bridge_265(String var0, TextColor var1) {
      return Component.text(var0, var1);
   }

   private static Times _jvm_bridge_266() {
      return _f_15fe77();
   }

   private static Title _jvm_bridge_267(Component var0, Component var1, Times var2) {
      return Title.title(var0, var1, var2);
   }

   private static int _jvm_bridge_268(WizardSession var0) {
      return var0.step();
   }

   private static void _jvm_bridge_269(MasterModule var0, Player var1, WizardSession var2) {
      var0.displayStepTitle(var1, var2);
   }

   private static void _jvm_bridge_270(MasterModule var0, Player var1) {
      var0.line(var1);
   }

   private static String[] _jvm_bridge_271() {
      return _f_501293();
   }

   private static TextComponent _jvm_bridge_272(String var0, TextColor var1) {
      return Component.text(var0, var1);
   }

   private static String[] _jvm_bridge_273() {
      return _f_87ad62();
   }

   private static TextComponent _jvm_bridge_274(String var0, TextColor var1) {
      return Component.text(var0, var1);
   }

   private static String[] _jvm_bridge_275() {
      return _f_51f6c9();
   }

   private static Map _jvm_bridge_276(WizardSession var0) {
      return var0.values();
   }

   private static String[] _jvm_bridge_277() {
      return _f_cc0db7();
   }

   private static TextComponent _jvm_bridge_278(String var0, TextColor var1) {
      return Component.text(var0, var1);
   }

   private static String[] _jvm_bridge_279() {
      return _f_218b56();
   }

   private static TextComponent _jvm_bridge_280(String var0, TextColor var1) {
      return Component.text(var0, var1);
   }

   private static String _jvm_bridge_281(String var0) {
      return color(var0);
   }

   private static String _jvm_bridge_282(String var0) {
      return color(var0);
   }

   private static String _jvm_bridge_283(String var0) {
      return color(var0);
   }

   private static String _jvm_bridge_284(String var0) {
      return color(var0);
   }

   private static String _jvm_bridge_285(String var0) {
      return color(var0);
   }

   private static String _jvm_bridge_286(String var0) {
      return color(var0);
   }

   private static FileConfiguration _jvm_bridge_287(MasterModule var0) {
      return var0.getConfig();
   }

   private static Component _jvm_bridge_288(MasterModule var0, String var1, String var2, String var3, NamedTextColor var4) {
      return var0.button(var1, var2, var3, var4);
   }

   private static String[] _jvm_bridge_289() {
      return _f_cb53e();
   }

   private static Map _jvm_bridge_290(WizardSession var0) {
      return var0.values();
   }

   private static String[] _jvm_bridge_291() {
      return _f_8e3acf();
   }

   private static void _jvm_bridge_292(MasterModule var0, Player var1, int var2, String var3, boolean var4) {
      var0.showValue(var1, var2, var3, var4);
   }

   private static Map _jvm_bridge_293(WizardSession var0) {
      return var0.values();
   }

   private static TextComponent _jvm_bridge_294(String var0, TextColor var1) {
      return Component.text(var0, var1);
   }

   private static TextComponent _jvm_bridge_295(String var0, TextColor var1) {
      return Component.text(var0, var1);
   }

   private static Component _jvm_bridge_296(MasterModule var0, String var1, String var2, String var3, NamedTextColor var4) {
      return var0.button(var1, var2, var3, var4);
   }

   private static void _jvm_bridge_297(MasterModule var0, Player var1, WizardSession var2) {
      var0.showCaseKeys(var1, var2);
   }

   private static TextComponent _jvm_bridge_298() {
      return Component.empty();
   }

   private static Component _jvm_bridge_299(MasterModule var0, String var1, String var2, String var3, NamedTextColor var4) {
      return var0.button(var1, var2, var3, var4);
   }

   private static TextComponent _jvm_bridge_300() {
      return Component.space();
   }

   private static Component _jvm_bridge_301(MasterModule var0, String var1, String var2, String var3, NamedTextColor var4) {
      return var0.button(var1, var2, var3, var4);
   }

   private static void _jvm_bridge_302(MasterModule var0, Player var1) {
      var0.line(var1);
   }

   private static Component _jvm_bridge_303(MasterModule var0, String var1, String var2, String var3, NamedTextColor var4) {
      return var0.button(var1, var2, var3, var4);
   }

   private static boolean _jvm_bridge_304(WizardSession var0) {
      return var0.canClaimKeys();
   }

   private static String _jvm_bridge_305(String var0) {
      return color(var0);
   }

   private static String _jvm_bridge_306(String var0) {
      return color(var0);
   }

   private static FileConfiguration _jvm_bridge_307(MasterModule var0) {
      return var0.getConfig();
   }

   private static String _jvm_bridge_308(String var0) {
      return color(var0);
   }

   private static String _jvm_bridge_309(String var0) {
      return color(var0);
   }

   private static Component _jvm_bridge_310(MasterModule var0, String var1, String var2, String var3, NamedTextColor var4) {
      return var0.button(var1, var2, var3, var4);
   }

   private static Component _jvm_bridge_311(MasterModule var0, String var1, String var2, String var3, NamedTextColor var4) {
      return var0.button(var1, var2, var3, var4);
   }

   private static boolean _jvm_bridge_312(WizardSession var0) {
      return var0.canClaimKeys();
   }

   private static boolean _jvm_bridge_313(MasterModule var0) {
      return var0.isComplete();
   }

   private static String _jvm_bridge_314(String var0) {
      return color(var0);
   }

   private static FileConfiguration _jvm_bridge_315(MasterModule var0) {
      return var0.getConfig();
   }

   private static String _jvm_bridge_316(String var0) {
      return color(var0);
   }

   private static boolean _jvm_bridge_317(MasterModule var0, Player var1, String var2, Map var3) {
      return var0.runConfigured(var1, var2, var3);
   }

   private static String[] _jvm_bridge_318() {
      return _f_e78d5();
   }

   private static TextComponent _jvm_bridge_319(String var0, TextColor var1) {
      return Component.text(var0, var1);
   }

   private static TextComponent _jvm_bridge_320(String var0, TextColor var1) {
      return Component.text(var0, var1);
   }

   private static void _jvm_bridge_321(WizardSession var0) {
      var0.next();
   }

   private static void _jvm_bridge_322(MasterModule var0, Player var1, WizardSession var2) {
      var0.showStep(var1, var2);
   }

   private static Map _jvm_bridge_323(WizardSession var0) {
      return var0.values();
   }

   private static Map _jvm_bridge_324(MasterModule var0, Map var1) {
      return var0.placeholderValues(var1);
   }

   private static boolean _jvm_bridge_325(BruhTriton var0, Map var1) {
      return var0.updateSetupPlaceholders(var1);
   }

   private static String _jvm_bridge_326(String var0) {
      return color(var0);
   }

   private static void _jvm_bridge_327(MasterModule var0, Player var1, WizardSession var2) {
      var0.finishSetup(var1, var2);
   }

   private static String[] _jvm_bridge_328() {
      return _f_f0a71e();
   }

   private static FileConfiguration _jvm_bridge_329(MasterModule var0) {
      return var0.getConfig();
   }

   private static boolean _jvm_bridge_330(MasterModule var0) {
      return var0.isComplete();
   }

   private static String[] _jvm_bridge_331() {
      return _f_c854e4();
   }

   private static Map _jvm_bridge_332(MasterModule var0, Map var1) {
      return var0.placeholderValues(var1);
   }

   private static boolean _jvm_bridge_333(BruhTriton var0, Map var1) {
      return var0.updateSetupPlaceholders(var1);
   }

   private static Logger _jvm_bridge_334(MasterModule var0) {
      return var0.getLogger();
   }

   private static Map _jvm_bridge_335(WizardSession var0) {
      return var0.values();
   }

   private static boolean _jvm_bridge_336(MasterModule var0, Player var1, String var2, Map var3) {
      return var0.runConfigured(var1, var2, var3);
   }

   private static String[] _jvm_bridge_337() {
      return _f_d2bbeb();
   }

   private static Map _jvm_bridge_338(WizardSession var0) {
      return var0.values();
   }

   private static Map _jvm_bridge_339(WizardSession var0) {
      return var0.values();
   }

   private static boolean _jvm_bridge_340(MasterModule var0) {
      return var0.saveSetup();
   }

   private static String _jvm_bridge_341(String var0) {
      return color(var0);
   }

   private static TextComponent _jvm_bridge_342(String var0, TextColor var1, TextDecoration[] var2) {
      return Component.text(var0, var1, var2);
   }

   private static TextComponent _jvm_bridge_343(String var0, TextColor var1) {
      return Component.text(var0, var1);
   }

   private static Times _jvm_bridge_344(Duration var0, Duration var1, Duration var2) {
      return Times.times(var0, var1, var2);
   }

   private static Title _jvm_bridge_345(Component var0, Component var1, Times var2) {
      return Title.title(var0, var1, var2);
   }

   private static String _jvm_bridge_346(String var0) {
      return color(var0);
   }

   private static Component _jvm_bridge_347(MasterModule var0, String var1, String var2, String var3, NamedTextColor var4) {
      return var0.button(var1, var2, var3, var4);
   }

   private static boolean _jvm_bridge_348(JavaPlugin var0, Player var1, String var2, Map var3) {
      return ConfiguredCommands.execute(var0, var1, var2, var3);
   }

   private static boolean _jvm_bridge_349(MasterModule var0) {
      return var0.isComplete();
   }

   private static boolean _jvm_bridge_350(MasterModule var0) {
      return var0.saveSetup();
   }

   private static void _jvm_bridge_351(MasterModule var0, Player var1) {
      var0.pauseWizard(var1);
   }

   private static Logger _jvm_bridge_352(MasterModule var0) {
      return var0.getLogger();
   }

   private static boolean _jvm_bridge_353(MasterModule var0) {
      return var0.isComplete();
   }

   private static String _jvm_bridge_354(String var0) {
      return color(var0);
   }

   private static String _jvm_bridge_355(String var0) {
      return color(var0);
   }

   private static String _jvm_bridge_356(String var0) {
      return color(var0);
   }

   private static Predicate _jvm_bridge_357(String var0) {
      return _lambda_bridge_55(var0);
   }

   private static String _jvm_bridge_358(String var0) {
      return color(var0);
   }

   private static TextComponent _jvm_bridge_359(String var0, TextColor var1, TextDecoration[] var2) {
      return Component.text(var0, var1, var2);
   }

   private static ClickEvent _jvm_bridge_360(String var0) {
      return ClickEvent.runCommand(var0);
   }

   private static TextComponent _jvm_bridge_361(String var0, TextColor var1) {
      return Component.text(var0, var1);
   }

   private static int _jvm_bridge_362(WizardSession var0) {
      return var0.step();
   }

   private static void _jvm_bridge_363(MasterModule var0, Player var1) {
      var0.pauseWizard(var1);
   }

   private static void _jvm_bridge_364(MasterModule var0, Player var1) {
      var0.pauseWizard(var1);
   }

   private static String _jvm_bridge_365(String var0) {
      return color(var0);
   }

   private static String _jvm_bridge_366(String var0) {
      return color(var0);
   }

   private static IntPredicate _jvm_bridge_367() {
      return _lambda_bridge_56();
   }

   private static String _jvm_bridge_368(String var0) {
      return color(var0);
   }

   private static void _jvm_bridge_369(WizardSession var0, String var1) {
      var0.acceptText(var1);
   }

   private static void _jvm_bridge_370(MasterModule var0, Player var1, int var2, String var3, boolean var4) {
      var0.showValue(var1, var2, var3, var4);
   }

   private static void _jvm_bridge_371(MasterModule var0, Player var1, WizardSession var2) {
      var0.advance(var1, var2);
   }

   private static boolean _jvm_bridge_372(MasterModule var0) {
      return var0.isComplete();
   }

   private static boolean _jvm_bridge_373(AdminMenus var0, Player var1) {
      return var0.hasInput(var1);
   }

   private static boolean _jvm_bridge_374(AdminMenus var0, Player var1) {
      return var0.isOpen(var1);
   }

   private static void _jvm_bridge_375(MasterModule var0, Player var1) {
      var0.invite(var1);
   }
}
