package t.me.bruhstudio.bruhtriton;

import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.UnaryOperator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class FormattedText {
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
   private static final Pattern TOKEN = Pattern.compile(_str_4b27c1(0, 2123114186));
   private static final Pattern OPAQUE = Pattern.compile(_str_4b27c1(1, -524537105));
   private static String[] _c_efd561 = new String[8];
   private static byte[][] _b_3025cd = new byte[8][];

   static String plain(String var0) {
      return _native_api_22(var0);
   }

   static String retarget(String var0, String var1) {
      return _native_api_23(var0, var1);
   }

   private static void split(String var0, List<String> var1, List<FormattedText.Style> var2) {
      _native_api_24(var0, var1, var2);
   }

   static String rewrite(String var0, Pattern var1, UnaryOperator<String> var2) {
      return _native_api_25(var0, var1, var2);
   }

   private static String rewriteLiteral(String var0, Pattern var1, UnaryOperator<String> var2) {
      return _native_api_26(var0, var1, var2);
   }

   static {
      _str_chunk_0();
      _sec_5ef7ba();
   }

   private static Consumer _lambda_bridge_9(StringBuilder var0) {
      return _jvm_bridge_29(var0);
   }

   private static IntConsumer _lambda_bridge_10(List var0) {
      return _jvm_bridge_30(var0);
   }

   private static IntConsumer _lambda_bridge_11(List var0) {
      return _jvm_bridge_31(var0);
   }

   private static void _sec_5ef7ba() {
   }

   private static Pattern _f_cf5959() {
      return TOKEN;
   }

   private static Pattern _f_e8573a() {
      return TOKEN;
   }

   private static Pattern _f_f68bf6() {
      return OPAQUE;
   }

   private static Pattern _f_51da11() {
      return TOKEN;
   }

   private static Pattern _f_a7c08b() {
      return TOKEN;
   }

   private static String _str_4b27c1(int var0, int var1) {
      String var2 = _c_efd561[var0];
      switch (var2 != null ? -1159482572 : -150580208) {
         case -1159482572:
            return var2;
         case -150580208:
            byte[] var3 = _b_3025cd[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -76,
               -121,
               -50,
               -115,
               83,
               4,
               -105,
               -5,
               73,
               123,
               -121,
               -101,
               -16,
               -33,
               32,
               -51,
               -39,
               8,
               66,
               1,
               -18,
               -99,
               -24,
               -82,
               99,
               101,
               -26,
               77,
               60,
               -21,
               56,
               -63
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1704838501 : -1557097934) {
                  case -1557097934:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_efd561[var0] = var7;
                     return var7;
                  case 1704838501:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1044339724) {
                        case -1044339724:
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
      _b_3025cd[0] = new byte[]{
         86,
         -98,
         43,
         -38,
         -62,
         4,
         -39,
         34,
         -34,
         126,
         80,
         -43,
         23,
         -64,
         -51,
         -98,
         117,
         115,
         -75,
         73,
         89,
         -57,
         63,
         -10,
         107,
         -28,
         55,
         104,
         -58,
         -32,
         -115,
         -34,
         83,
         -57,
         41,
         -34,
         -10,
         80,
         99,
         -40,
         -1,
         97,
         80,
         -69,
         4,
         -91,
         -34,
         -17,
         125,
         115,
         -27,
         65,
         88,
         -98,
         6,
         -94,
         -36,
         43,
         12,
         70,
         -104,
         -66,
         -47,
         -53,
         10,
         -56,
         44,
         -108,
         -22,
         125,
         111,
         -19,
         -26,
         48,
         110,
         -70,
         97,
         -89,
         -119,
         -17,
         97,
         114,
         -96,
         34,
         15,
         -98
      };
      _b_3025cd[1] = new byte[]{
         7,
         -18,
         30,
         12,
         -46,
         81,
         118,
         64,
         -6,
         58,
         103,
         40,
         66,
         -57,
         -93,
         113,
         109,
         21,
         -110,
         -128,
         111,
         -56,
         9,
         50,
         -87,
         12,
         4,
         -120,
         -113,
         -85,
         -40,
         79,
         6,
         -98,
         87
      };
      _b_3025cd[2] = new byte[]{102, -16, 79, -86, -62, 102, 29, -48, -44, 87, 11, -67, 120, -71};
      _b_3025cd[3] = new byte[]{108, -42, -105, 64, -109, 81, -102, 54, -111, 63, -49, 88, 52, -122, 121, 16, 79, 94, 14, -52, 52, -40, -73, 111};
      _b_3025cd[4] = new byte[]{-117, 119, -21, -2, 47, -26, -92, -118, 43};
      _b_3025cd[5] = new byte[]{87, -7, 53, -127, -1, 119, 111};
      _b_3025cd[6] = new byte[]{-109, 46, 106, 39, 96};
      _b_3025cd[7] = new byte[]{-8, 58, -75, -56, 31, -72};
   }

   private static String _native_api_22(String var0) {
      switch ((21 * 22 & 1) != 0 ? 549788210 : 905704972) {
         case 549788210:
            throw null;
         case 905704972:
            return _jvm_bridge_32().matcher(var0).replaceAll("");
         default:
            throw null;
      }
   }

   private static String _native_api_23(String var0, String var1) {
      switch ((1339 * 1340 & 1) != 0 ? 2004826371 : -1604917554) {
         case -1604917554:
            ArrayList var2 = new ArrayList();
            ArrayList var3 = new ArrayList();
            _jvm_bridge_33(var0, var2, var3);
            ArrayList var4 = new ArrayList();
            ArrayList var5 = new ArrayList();
            _jvm_bridge_34(var1, var4, var5);
            ArrayList var6 = new ArrayList();
            int var7 = -898006903 ^ -898006903;

            while (true) {
               switch (var7 <= var4.size() ? 443036060 : 461836079) {
                  case 443036060:
                     var6.add(new ArrayList());
                     var7++;
                     switch (-675917069) {
                        case -675917069:
                           continue;
                        default:
                           throw null;
                     }
                  case 461836079:
                     Iterator var10 = var3.iterator();

                     while (true) {
                        switch (var10.hasNext() ? -1277563157 : 1984797363) {
                           case -1277563157:
                              FormattedText.Style var14 = (FormattedText.Style)var10.next();

                              int var15 = switch (var2.isEmpty() ? 714749538 : 1811041388) {
                                 case 714749538 -> {
                                    yield (97674024 ^ -97674024) + ((97674024 & -97674024) << 1);
                                    switch (-358545907) {
                                       case -358545907:
                                       default:
                                          throw null;
                                    }
                                 }
                                 case 1811041388 -> (int)Math.round((double)var14.position * (double)var4.size() / (double)var2.size());
                                 default -> throw null;
                              };

                              int var9 = var15;
                              ((List)var6.get(var9)).add(var14.token);
                              switch (-2122554947) {
                                 case -2122554947:
                                    continue;
                                 default:
                                    throw null;
                              }
                           case 1984797363:
                              Iterator var11 = var5.iterator();

                              while (true) {
                                 switch (var11.hasNext() ? 777960115 : -1970419755) {
                                    case -1970419755:
                                       StringBuilder var12 = new StringBuilder();
                                       int var13 = (109303644 ^ -109303644) + ((109303644 & -109303644) << 1);

                                       while (true) {
                                          switch (var13 <= var4.size() ? 1189152583 : 1435474969) {
                                             case 1189152583:
                                                List var10000 = (List)var6.get(var13);
                                                Objects.requireNonNull(var12);
                                                var10000.forEach(_jvm_bridge_35(var12));
                                                switch (var13 < var4.size() ? 1193031764 : 299544537) {
                                                   case 299544537:
                                                      break;
                                                   case 1193031764:
                                                      var12.append((String)var4.get(var13));
                                                      break;
                                                   default:
                                                      throw null;
                                                }

                                                var13++;
                                                switch (4576388) {
                                                   case 4576388:
                                                      continue;
                                                   default:
                                                      throw null;
                                                }
                                             case 1435474969:
                                                return var12.toString();
                                             default:
                                                throw null;
                                          }
                                       }
                                    case 777960115:
                                       FormattedText.Style var8 = (FormattedText.Style)var11.next();
                                       ((List)var6.get(var8.position)).add(var8.token);
                                       switch (-1289707828) {
                                          case -1289707828:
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
            }
         case 2004826371:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_24(String var0, List<String> var1, List<FormattedText.Style> var2) {
      switch ((3814 * 3815 & 1) != 0 ? 1741697472 : 153372415) {
         case 153372415:
            Matcher var3 = _jvm_bridge_36().matcher(var0);
            int var4 = -110601968 + 110601968;

            while (true) {
               switch (var3.find() ? 365019637 : 1363827023) {
                  case 365019637:
                     var0.substring(var4, var3.start()).codePoints().forEach(_jvm_bridge_37(var1));
                     var2.add(new FormattedText.Style(var1.size(), var3.group()));
                     var4 = var3.end();
                     switch (-288392422) {
                        case -288392422:
                           continue;
                        default:
                           throw null;
                     }
                  case 1363827023:
                     var0.substring(var4).codePoints().forEach(_jvm_bridge_38(var1));
                     return;
                  default:
                     throw null;
               }
            }
         case 1741697472:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_25(String var0, Pattern var1, UnaryOperator<String> var2) {
      switch ((7244 * 7245 & 1) != 0 ? -1262626035 : -1532575041) {
         case -1532575041:
            switch (var1 == null ? -1489730074 : -1715637362) {
               case -1715637362:
                  Matcher var3 = _jvm_bridge_39().matcher(var0);
                  StringBuilder var4 = new StringBuilder();
                  int var5 = -130887641 + 130887641;

                  while (true) {
                     switch (var3.find() ? 440214905 : -1629860473) {
                        case -1629860473:
                           return var4.append(_jvm_bridge_42(var0.substring(var5), var1, var2)).toString();
                        case 440214905:
                           switch (_jvm_bridge_40().matcher(var3.group()).matches() ? 1583481804 : 1544714655) {
                              case 1544714655:
                                 var4.append(_jvm_bridge_41(var0.substring(var5, var3.start()), var1, var2));
                                 var4.append(var3.group());
                                 var5 = var3.end();
                                 switch (-1595398456) {
                                    case -1595398456:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              case 1583481804:
                                 switch (-1271310632) {
                                    case -1271310632:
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
               case -1489730074:
                  return var0;
               default:
                  throw null;
            }
         case -1262626035:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_26(String var0, Pattern var1, UnaryOperator<String> var2) {
      switch ((4874 * 4875 & 1) != 0 ? -1637468634 : 400771775) {
         case -1637468634:
            throw null;
         case 400771775:
            StringBuilder var3 = new StringBuilder();
            ArrayList var4 = new ArrayList();
            ArrayList var5 = new ArrayList();
            Matcher var6 = _jvm_bridge_43().matcher(var0);
            int var7 = -397156212 ^ -397156212;

            while (true) {
               switch (var7 < var0.length() ? 1500989292 : 1486714472) {
                  case 1486714472:
                     Matcher var12 = var1.matcher(var3);
                     ArrayList var8 = new ArrayList();

                     while (true) {
                        switch (var12.find() ? 180746596 : 1294415103) {
                           case 180746596:
                              switch (var12.start() == var12.end() ? 93447692 : -650845437) {
                                 case -650845437:
                                    int var13 = (Integer)var4.get(var12.start());
                                    int var14 = (Integer)var5.get(var12.end() - ((168685485 ^ -168685484) + ((168685485 & -168685484) << 1)));
                                    var8.add(new FormattedText.Edit(var13, var14, _jvm_bridge_44(var0.substring(var13, var14), var2.apply(var12.group()))));
                                    switch (739971528) {
                                       case 739971528:
                                          continue;
                                       default:
                                          throw null;
                                    }
                                 case 93447692:
                                    switch (959930917) {
                                       case 959930917:
                                          continue;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case 1294415103:
                              StringBuilder var9 = new StringBuilder(var0);
                              int var10 = var8.size() - (718802805 ^ 718802804);

                              while (true) {
                                 switch (var10 >= 0 ? -1475669315 : -1551354358) {
                                    case -1551354358:
                                       return var9.toString();
                                    case -1475669315:
                                       FormattedText.Edit var11 = (FormattedText.Edit)var8.get(var10);
                                       var9.replace(var11.start, var11.end, var11.value);
                                       var10--;
                                       switch (-775239915) {
                                          case -775239915:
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
                  case 1500989292:
                     switch (var6.find(var7) ? 1540180590 : -1458125501) {
                        case 1540180590:
                           switch (var6.start() == var7 ? 1536864467 : -1604761934) {
                              case -1604761934:
                                 break;
                              case 1536864467:
                                 var7 = var6.end();
                                 switch (310286669) {
                                    case 310286669:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case -1458125501:
                           var3.append(var0.charAt(var7));
                           var4.add(var7);
                           var5.add(var7 + (24661461 ^ -24661460) + ((24661461 & -24661460) << 1));
                           var7++;
                           switch (841762206) {
                              case 841762206:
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
   }

   private static void _native_api_27(List var0, int var1) {
      switch ((6224 * 6225 & 1) != 0 ? 2131841457 : 1085915297) {
         case 1085915297:
            var0.add(new String(Character.toChars(var1)));
            return;
         case 2131841457:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_28(List var0, int var1) {
      switch ((65 * 66 & 1) != 0 ? -1568046028 : 1708110511) {
         case -1568046028:
            throw null;
         case 1708110511:
            var0.add(new String(Character.toChars(var1)));
            return;
         default:
            throw null;
      }
   }

   private static Consumer _jvm_bridge_29(StringBuilder var0) {
      return var0::append;
   }

   private static IntConsumer _jvm_bridge_30(List var0) {
      return var1 -> _native_api_28(var0, var1);
   }

   private static IntConsumer _jvm_bridge_31(List var0) {
      return var1 -> _native_api_27(var0, var1);
   }

   private static Pattern _jvm_bridge_32() {
      return _f_cf5959();
   }

   private static void _jvm_bridge_33(String var0, List var1, List var2) {
      split(var0, var1, var2);
   }

   private static void _jvm_bridge_34(String var0, List var1, List var2) {
      split(var0, var1, var2);
   }

   private static Consumer _jvm_bridge_35(StringBuilder var0) {
      return _lambda_bridge_9(var0);
   }

   private static Pattern _jvm_bridge_36() {
      return _f_e8573a();
   }

   private static IntConsumer _jvm_bridge_37(List var0) {
      return _lambda_bridge_10(var0);
   }

   private static IntConsumer _jvm_bridge_38(List var0) {
      return _lambda_bridge_11(var0);
   }

   private static Pattern _jvm_bridge_39() {
      return _f_f68bf6();
   }

   private static Pattern _jvm_bridge_40() {
      return _f_51da11();
   }

   private static String _jvm_bridge_41(String var0, Pattern var1, UnaryOperator var2) {
      return rewriteLiteral(var0, var1, var2);
   }

   private static String _jvm_bridge_42(String var0, Pattern var1, UnaryOperator var2) {
      return rewriteLiteral(var0, var1, var2);
   }

   private static Pattern _jvm_bridge_43() {
      return _f_a7c08b();
   }

   private static String _jvm_bridge_44(String var0, String var1) {
      return retarget(var0, var1);
   }

   private static record Edit(int start, int end, String value) {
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
      private static String[] _c_76c8ce;
      private static byte[][] _b_65d36e;

      @Override
      public final String toString() {
         return this._native_api_11();
      }

      @Override
      public final int hashCode() {
         return this._native_api_12();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_13(var1);
      }

      public int start() {
         return this._native_api_14();
      }

      public int end() {
         return this._native_api_15();
      }

      public String value() {
         return this._native_api_16();
      }

      private static void _sec_1f589b() {
      }

      static {
         _native_clinit_17();
      }

      private static String _str_294eb7(int var0, int var1) {
         String var2 = _c_76c8ce[var0];
         switch (var2 != null ? -1687199641 : 1732630278) {
            case -1687199641:
               return var2;
            case 1732630278:
               byte[] var3 = _b_65d36e[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  29,
                  -98,
                  73,
                  -1,
                  74,
                  -105,
                  102,
                  -72,
                  125,
                  -80,
                  33,
                  -6,
                  -51,
                  -9,
                  -117,
                  -91,
                  -125,
                  23,
                  52,
                  63,
                  -26,
                  -81,
                  27,
                  -66,
                  95,
                  -19,
                  60,
                  126,
                  60,
                  120,
                  -94,
                  69
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 847173674 : -726590039) {
                     case -726590039:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_76c8ce[var0] = var7;
                        return var7;
                     case 847173674:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-204392258) {
                           case -204392258:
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
         _b_65d36e[0] = new byte[]{6, 40, 14, -16, 18, 52, 42, -69, 41, 93, 107, -12, -116, 80};
         _b_65d36e[1] = new byte[]{-45, 6, 21, 98, -100, 11, 110, 37, -77, 61, 108, 105, 31, 103, -41, 40, 3, -120, 125, -94, 42, 35, 65, 47};
         _b_65d36e[2] = new byte[]{-126, 112, 74, -36, -106, 107, 115, -103, -65};
         _b_65d36e[3] = new byte[]{17, -65, -105, 42, 9, -69, -69};
         _b_65d36e[4] = new byte[]{65, 101, -24, -116, 2};
         _b_65d36e[5] = new byte[]{-6, -79, 54, -22, -83, -71};
      }

      private String _native_api_11() {
         switch ((7124 * 7125 & 1) != 0 ? -1901836011 : 340175871) {
            case -1901836011:
               throw null;
            case 340175871:
               return _jvm_bridge_18(this);
            default:
               throw null;
         }
      }

      private int _native_api_12() {
         switch ((8849 * 8850 & 1) != 0 ? 690328979 : -2069795337) {
            case -2069795337:
               return _jvm_bridge_19(this);
            case 690328979:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_13(Object var1) {
         switch ((5981 * 5982 & 1) != 0 ? -751899704 : 641653556) {
            case -751899704:
               throw null;
            case 641653556:
               return _jvm_bridge_20(this, var1);
            default:
               throw null;
         }
      }

      private int _native_api_14() {
         switch ((8357 * 8358 & 1) != 0 ? 585877531 : -668326350) {
            case -668326350:
               return this.start;
            case 585877531:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_15() {
         switch ((5538 * 5539 & 1) != 0 ? -23580317 : -340596443) {
            case -340596443:
               return this.end;
            case -23580317:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_16() {
         switch ((6839 * 6840 & 1) != 0 ? -1240085601 : -1889457535) {
            case -1889457535:
               return this.value;
            case -1240085601:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_17() {
         _c_76c8ce = new String[6];
         _b_65d36e = new byte[6][];
         _str_chunk_0();
         _sec_1f589b();
      }

      private static String _jvm_bridge_18(FormattedText.Edit var0) {
         return ("FormattedText.Edit[start=" + (var0).start() + ", end=" + (var0).end() + ", value=" + (var0).value() + "]");
      }

      private static int _jvm_bridge_19(FormattedText.Edit var0) {
         return java.util.Objects.hash((var0).start(), (var0).end(), (var0).value());
      }

      private static boolean _jvm_bridge_20(FormattedText.Edit var0, Object var1) {
         return ((var1) instanceof FormattedText.Edit _o && java.util.Objects.equals((var0).start(), _o.start()) && java.util.Objects.equals((var0).end(), _o.end()) && java.util.Objects.equals((var0).value(), _o.value()));
      }
   }

   private static record Style(int position, String token) {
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
      private static String[] _c_2f14af;
      private static byte[][] _b_2b8f0c;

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

      public int position() {
         return this._native_api_13();
      }

      public String token() {
         return this._native_api_14();
      }

      private static void _sec_e2f38a() {
      }

      static {
         _native_clinit_15();
      }

      private static String _str_a1188b(int var0, int var1) {
         String var2 = _c_2f14af[var0];
         switch (var2 != null ? 1034385660 : -1757275920) {
            case -1757275920:
               byte[] var3 = _b_2b8f0c[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  24,
                  9,
                  69,
                  -31,
                  -117,
                  -76,
                  -107,
                  -90,
                  28,
                  -93,
                  0,
                  107,
                  -52,
                  54,
                  -121,
                  -102,
                  80,
                  -16,
                  -5,
                  -2,
                  -66,
                  -91,
                  -44,
                  71,
                  -3,
                  -83,
                  100,
                  46,
                  31,
                  -73,
                  60,
                  -72
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 139007246 : 11173793) {
                     case 11173793:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_2f14af[var0] = var7;
                        return var7;
                     case 139007246:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (983742432) {
                           case 983742432:
                              continue;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case 1034385660:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_2b8f0c[0] = new byte[]{-33, -34, -113, -89, 15, 118, 84, -20, -108, 47, -57, 44, 81, -16};
         _b_2b8f0c[1] = new byte[]{-5, 22, -85, 53, 112, -81, 47, 114, -1, -87, -1, -79, 51, 33, 105, 94, -3, -24, 0, 42, 95, -82, 60, -97};
         _b_2b8f0c[2] = new byte[]{31, 60, -13, -117, -49, -109, 53, -50, 70};
         _b_2b8f0c[3] = new byte[]{-58, 69, 45, 125, 26, -11, -2};
         _b_2b8f0c[4] = new byte[]{-109, -27, 87, -37, 20};
         _b_2b8f0c[5] = new byte[]{-3, 113, -120, -67, 110, -51};
      }

      private String _native_api_10() {
         switch ((3466 * 3467 & 1) != 0 ? -371946162 : -483333200) {
            case -483333200:
               return _jvm_bridge_16(this);
            case -371946162:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_11() {
         switch ((5715 * 5716 & 1) != 0 ? 944064599 : 2146275657) {
            case 944064599:
               throw null;
            case 2146275657:
               return _jvm_bridge_17(this);
            default:
               throw null;
         }
      }

      private boolean _native_api_12(Object var1) {
         switch ((9226 * 9227 & 1) != 0 ? 2053032756 : -756506357) {
            case -756506357:
               return _jvm_bridge_18(this, var1);
            case 2053032756:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_13() {
         switch ((5114 * 5115 & 1) != 0 ? 2061647027 : 1481884227) {
            case 1481884227:
               return this.position;
            case 2061647027:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_14() {
         switch ((5485 * 5486 & 1) != 0 ? 455582194 : -1366054990) {
            case -1366054990:
               return this.token;
            case 455582194:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_15() {
         _c_2f14af = new String[6];
         _b_2b8f0c = new byte[6][];
         _str_chunk_0();
         _sec_e2f38a();
      }

      private static String _jvm_bridge_16(FormattedText.Style var0) {
         return ("FormattedText.Style[position=" + (var0).position() + ", token=" + (var0).token() + "]");
      }

      private static int _jvm_bridge_17(FormattedText.Style var0) {
         return java.util.Objects.hash((var0).position(), (var0).token());
      }

      private static boolean _jvm_bridge_18(FormattedText.Style var0, Object var1) {
         return ((var1) instanceof FormattedText.Style _o && java.util.Objects.equals((var0).position(), _o.position()) && java.util.Objects.equals((var0).token(), _o.token()));
      }
   }
}
