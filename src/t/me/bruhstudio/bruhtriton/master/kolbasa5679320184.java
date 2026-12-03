package t.me.bruhstudio.bruhtriton.master;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Iterator;
import java.util.Map;
import org.bukkit.configuration.file.FileConfiguration;

final class kolbasa5679320184 {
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
   private static String[] _c_ac4ca4;
   private static byte[][] _b_26d3ab;

   private kolbasa5679320184() {
   }

   static void kolbasa6047213589(Path var0) {
      if ((919 * 920 & 1) != 0) {
         throw null;
      } else {
         Path var1 = var0.resolveSibling(
            new String(
               new char[]{
                  (char)(14994 ^ 15056),
                  (char)(17585 ^ 17603),
                  (char)('ꢴ' ^ 'ꣁ'),
                  (char)('핦' ^ '픎'),
                  (char)('頢' ^ '顯'),
                  (char)(29169 ^ 29072),
                  (char)('\ue814' ^ '\ue867'),
                  (char)(17476 ^ 17456),
                  (char)('蓟' ^ '蒺'),
                  (char)('\ue779' ^ '\ue70b')
               }
            )
         );

         try {
            Files.createDirectories(var0);
            String[] var10000 = new String[(115319825 ^ -115319823) + ((115319825 & -115319823) << 1)];
            var10000[-224342721 + 224342721] = new String(
               new char[]{
                  (char)(10458 ^ 10425),
                  (char)(29949 ^ 29842),
                  (char)('띲' ^ '뜜'),
                  (char)(7766 ^ 7728),
                  (char)('\uedc4' ^ '\uedad'),
                  (char)('쾴' ^ '쿓'),
                  (char)(24681 ^ 24647),
                  (char)(25485 ^ 25588),
                  (char)('馱' ^ '駜'),
                  (char)(5660 ^ 5744)
               }
            );
            var10000[-438031835 ^ -438031836] = new String(
               new char[]{
                  (char)('\ud8fd' ^ '\ud88e'),
                  (char)(20044 ^ 20009),
                  (char)(6589 ^ 6601),
                  (char)('믥' ^ '뮐'),
                  (char)(9956 ^ 9876),
                  (char)('脔' ^ '脺'),
                  (char)(4208 ^ 4105),
                  (char)(31001 ^ 31092),
                  (char)(11511 ^ 11419)
               }
            );
            String[] var2 = var10000;
            int var3 = var2.length;

            for (int var4 = -57197365 + 57197365; var4 < var3; var4++) {
               String var5 = var2[var4];
               Path var6 = var1.resolve(var5);
               Path var7 = var0.resolve(var5);
               if (Files.isRegularFile(var6) && !Files.exists(var7)) {
                  Files.copy(var6, var7);
               }
            }
         } catch (IOException var8) {
            throw new IllegalStateException(_str_8c2e58(0, 574488714), var8);
         }
      }
   }

   static boolean kolbasa1347068952(FileConfiguration var0) {
      switch ((9920 * 9921 & 1) != 0 ? -233781743 : -2097982968) {
         case -2097982968:
            int var1 = -207773121 + 207773121;
            switch (!var0.contains(_str_8c2e58(1, -1140134678), (((76163469 ^ -76163468) + ((76163469 & -76163468) << 1)) != 0)) ? 974626142 : -691628143) {
               case 974626142:
                  var0.set(_str_8c2e58(1, -1140134678), _str_8c2e58(2, 508823412));
                  var1 = -225748019 + 225748020;
               case -691628143:
                  Map var2 = Map.of(_str_8c2e58(3, -123956781), _str_8c2e58(4, 1524643172), _str_8c2e58(5, 891881010), _str_8c2e58(6, -1754157630));
                  Map var3 = Map.of(_str_8c2e58(3, -123956781), _str_8c2e58(7, 1908051145), _str_8c2e58(5, 891881010), _str_8c2e58(8, -746176766));
                  Iterator var4 = var2.keySet().iterator();

                  while (true) {
                     switch (var4.hasNext() ? 140994217 : -1862574185) {
                        case -1862574185:
                           return (boolean)var1;
                        case 140994217:
                           String var5 = (String)var4.next();
                           switch (((String)var2.get(var5)).equals(var0.getString(_str_8c2e58(9, -1378958696) + var5)) ? -1704475866 : 1268764253) {
                              case -1704475866:
                                 var0.set(_str_8c2e58(9, -1378958696) + var5, var3.get(var5));
                                 var1 = (221741860 ^ -221741859) + ((221741860 & -221741859) << 1);
                              case 1268764253:
                                 break;
                              default:
                                 throw null;
                           }

                           switch (-321222890) {
                              case -321222890:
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
         case -233781743:
            throw null;
         default:
            throw null;
      }
   }

   private static void _sec_a510c0() {
   }

   static {
      _native_clinit_8();
   }

   private static String _str_8c2e58(int var0, int var1) {
      String var2 = _c_ac4ca4[var0];
      switch (var2 != null ? 1735644268 : -1013759971) {
         case -1013759971:
            byte[] var3 = _b_26d3ab[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -98,
               65,
               15,
               -61,
               -16,
               -73,
               29,
               45,
               -63,
               -100,
               -39,
               -21,
               -108,
               12,
               56,
               -118,
               97,
               65,
               -42,
               82,
               -79,
               124,
               84,
               37,
               55,
               -42,
               -117,
               21,
               -16,
               -35,
               -53,
               24
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1568955047 : -1452504342) {
                  case -1452504342:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_ac4ca4[var0] = var7;
                     return var7;
                  case 1568955047:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-527646704) {
                        case -527646704:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1735644268:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_26d3ab[0] = new byte[]{
         -60,
         -36,
         -31,
         84,
         90,
         102,
         -96,
         -33,
         -1,
         76,
         87,
         25,
         -91,
         -36,
         -72,
         121,
         106,
         -112,
         100,
         80,
         -21,
         -61,
         -70,
         -78,
         108,
         86,
         101,
         -126,
         -86,
         96,
         37,
         -113,
         -59,
         -64,
         -32,
         99,
         -86,
         15,
         3,
         -33,
         -10,
         76,
         87,
         24,
         -97,
         -35,
         -124,
         121,
         107,
         -111,
         86,
         -96,
         -126,
         -84,
         -48,
         -41,
         5,
         -10,
         -9,
         69,
         15,
         -75,
         -72,
         91,
         103,
         53,
         84,
         -109,
         90,
         103,
         -111,
         47,
         9,
         -18,
         -110,
         -95,
         74,
         126,
         111,
         -36,
         -124,
         47
      };
      _b_26d3ab[1] = new byte[]{23, -52, 118, 26, 105, 117, 127, -16, 71, 28, -68, 32, 27, -123, 92};
      _b_26d3ab[2] = new byte[]{
         58,
         -29,
         -118,
         80,
         84,
         11,
         -103,
         -120,
         101,
         37,
         92,
         118,
         48,
         -77,
         -68,
         41,
         -60,
         -57,
         82,
         -10,
         21,
         -61,
         -48,
         -126,
         99,
         1,
         101,
         -37,
         49,
         10,
         38,
         -41,
         107
      };
      _b_26d3ab[3] = new byte[]{38, -71, -25, 22, 68, 79, -9, -80};
      _b_26d3ab[4] = new byte[]{-111, 29, -101, -71, -17, -23, -108, 3, -40, -119, 66, -63, -100, 88, -95, -75, 119, 9};
      _b_26d3ab[5] = new byte[]{-55, 49, 67, -104, -74, -100, 71, 108, -110, -24, -124};
      _b_26d3ab[6] = new byte[]{63, -125, 16, 32, 87, 105, 24, -102, 112, 69, -55, 14, 34};
      _b_26d3ab[7] = new byte[]{
         53,
         -65,
         -64,
         -38,
         82,
         82,
         -45,
         47,
         50,
         114,
         17,
         -17,
         53,
         -21,
         -21,
         -113,
         -37,
         -19,
         11,
         74,
         14,
         -107,
         -50,
         47,
         -114,
         54,
         80,
         29,
         92,
         35,
         12,
         73,
         44,
         -90,
         -36,
         -58,
         68
      };
      _b_26d3ab[8] = new byte[]{
         -2,
         12,
         -4,
         120,
         -128,
         -1,
         -2,
         -120,
         -90,
         -51,
         43,
         75,
         -84,
         80,
         -47,
         55,
         23,
         27,
         35,
         -11,
         -109,
         48,
         -90,
         -105,
         71,
         -99,
         45,
         -67,
         -105,
         -108,
         40,
         -91,
         -24,
         3
      };
      _b_26d3ab[9] = new byte[]{111, -19, -75, 11, 15, 7, -78, -12, 48, 49, 121, 53, 34};
      _b_26d3ab[10] = new byte[]{42, -32, 127, -86, 7, 3, 102, 72, 58, 102, -92, -125, 122, -68};
   }

   private static void _str_chunk_1() {
      _b_26d3ab[11] = new byte[]{-83, 43, 27, 68, -37, -39, 93, -86, -14, -29, -36, 98, -69, 110, 44, 29, 28, 44, -41, -43, -128, 2, 70, -82};
      _b_26d3ab[12] = new byte[]{-97, -20, -39, -2, -78, 8, -35, 18, -99};
      _b_26d3ab[13] = new byte[]{120, 127, -122, -116, 89, -124, -105};
      _b_26d3ab[14] = new byte[]{45, 62, 90, 39, 87};
      _b_26d3ab[15] = new byte[]{-82, -92, 5, -52, -64, 83};
   }

   private static void _native_clinit_8() {
      _c_ac4ca4 = new String[16];
      _b_26d3ab = new byte[16][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_a510c0();
   }
}
