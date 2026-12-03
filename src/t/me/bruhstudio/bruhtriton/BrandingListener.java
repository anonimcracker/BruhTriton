package t.me.bruhstudio.bruhtriton;

import java.nio.charset.StandardCharsets;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.player.PlayerLoginEvent;
import org.bukkit.event.player.PlayerLoginEvent.Result;
import org.bukkit.event.server.ServerListPingEvent;

public final class BrandingListener implements Listener {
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
   private static String[] _c_ac595;
   private static byte[][] _b_11d2c1;

   public BrandingListener(BruhTriton var1) {
      this.plugin = var1;
   }

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public void ping(ServerListPingEvent var1) {
      this._native_api_10(var1);
   }

   @EventHandler(
      priority = EventPriority.HIGHEST,
      ignoreCancelled = true
   )
   public void kick(PlayerKickEvent var1) {
      this._native_api_11(var1);
   }

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public void login(PlayerLoginEvent var1) {
      this._native_api_12(var1);
   }

   private static void _sec_8e1f82() {
   }

   static {
      _native_clinit_13();
   }

   private static String _str_c0c9f1(int var0, int var1) {
      String var2 = _c_ac595[var0];
      switch (var2 != null ? -2029622287 : -506816047) {
         case -2029622287:
            return var2;
         case -506816047:
            byte[] var3 = _b_11d2c1[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -114,
               -118,
               -84,
               109,
               58,
               -99,
               26,
               48,
               -26,
               90,
               -24,
               101,
               -87,
               -71,
               -29,
               -127,
               103,
               -26,
               -65,
               -72,
               120,
               -53,
               60,
               16,
               -27,
               -115,
               -65,
               -26,
               88,
               30,
               114,
               -18
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 8183919 : 1148279276) {
                  case 8183919:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (443255892) {
                        case 443255892:
                           continue;
                        default:
                           throw null;
                     }
                  case 1148279276:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_ac595[var0] = var7;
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
      _b_11d2c1[0] = new byte[]{-122, 73, 6, 52, 113, 75, -69, 101, -95, -62, 79, 61, -5, 107};
      _b_11d2c1[1] = new byte[]{-16, 2, 35, -90, 92, 17, -63, -5, -104, -57, 118, -96, -53, 57, 108, 90, 87, 105, 37, 115, 4, 87, -75, -41};
      _b_11d2c1[2] = new byte[]{-14, 60, 124, 24, 5, 57, -36, 71, -57};
      _b_11d2c1[3] = new byte[]{-47, -49, -93, -18, 42, -43, 22};
      _b_11d2c1[4] = new byte[]{-92, -36, -34, 72, 4};
      _b_11d2c1[5] = new byte[]{-48, -32, 2, 46, 100, -10};
   }

   private void _native_api_10(ServerListPingEvent var1) {
      switch ((2088 * 2089 & 1) != 0 ? -1998304431 : -1888409706) {
         case -1998304431:
            throw null;
         case -1888409706:
            var1.setMotd(_jvm_bridge_14(this.plugin, var1.getMotd()));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_11(PlayerKickEvent var1) {
      switch ((1533 * 1534 & 1) != 0 ? -1013187425 : -789193773) {
         case -1013187425:
            throw null;
         case -789193773:
            var1.setReason(_jvm_bridge_15(this.plugin, var1.getReason()));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_12(PlayerLoginEvent var1) {
      switch ((2513 * 2514 & 1) != 0 ? -83536933 : 1776159417) {
         case -83536933:
            throw null;
         case 1776159417:
            switch (var1.getResult() != Result.ALLOWED ? -1406599040 : -411778286) {
               case -1406599040:
                  var1.setKickMessage(_jvm_bridge_16(this.plugin, var1.getKickMessage()));
               case -411778286:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_clinit_13() {
      _c_ac595 = new String[6];
      _b_11d2c1 = new byte[6][];
      _str_chunk_0();
      _sec_8e1f82();
   }

   private static String _jvm_bridge_14(BruhTriton var0, String var1) {
      return var0.renderBranding(var1);
   }

   private static String _jvm_bridge_15(BruhTriton var0, String var1) {
      return var0.renderBranding(var1);
   }

   private static String _jvm_bridge_16(BruhTriton var0, String var1) {
      return var0.renderBranding(var1);
   }
}
