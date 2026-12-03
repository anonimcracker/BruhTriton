package t.me.bruhstudio.bruhtriton;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

final class BrandBindings {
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
   private static String[] _c_e01d80;
   private static byte[][] _b_b42281;

   static void mergeDefaults(JsonObject var0, JsonObject var1) {
      _native_api_13(var0, var1);
   }

   static void refresh(JsonObject var0, String var1, String var2, String var3) {
      _native_api_14(var0, var1, var2, var3);
   }

   private static String setting(JsonObject var0, String var1, String var2) {
      return _native_api_15(var0, var1, var2);
   }

   private static String value(JsonObject var0) {
      return _native_api_16(var0);
   }

   private static Map<String, JsonObject> items(JsonObject var0) {
      return _native_api_17(var0);
   }

   private static void _sec_37fd4d() {
   }

   static {
      _native_clinit_18();
   }

   private static String _str_5c5513(int var0, int var1) {
      String var2 = _c_e01d80[var0];
      switch (var2 != null ? 1498320613 : 2063553398) {
         case 1498320613:
            return var2;
         case 2063553398:
            byte[] var3 = _b_b42281[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -23,
               -47,
               -37,
               48,
               104,
               52,
               2,
               124,
               124,
               -92,
               -6,
               115,
               -24,
               -61,
               -69,
               -80,
               -91,
               -73,
               123,
               -47,
               120,
               -106,
               112,
               -84,
               10,
               -67,
               100,
               -41,
               -31,
               110,
               29,
               97
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -2101323920 : 659362206) {
                  case -2101323920:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-332895450) {
                        case -332895450:
                           continue;
                        default:
                           throw null;
                     }
                  case 659362206:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_e01d80[var0] = var7;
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
      _b_b42281[0] = new byte[]{-27, -74, 109, 33, 53, 72, -88, 91};
      _b_b42281[1] = new byte[]{87, -38, 65, -78, -35, 56, -111};
      _b_b42281[2] = new byte[]{-122, -44, 29, 4, 31, 53, -35, 93};
      _b_b42281[3] = new byte[]{21, -8, -43, -9};
      _b_b42281[4] = new byte[]{81, 19, -93, 67, -50, -25, 125};
      _b_b42281[5] = new byte[]{126, -56, 102, 58, -20, 58, -78, 126};
      _b_b42281[6] = new byte[]{64, 16, 55, -111, -61};
      _b_b42281[7] = new byte[]{46, -16, -5, 117, -109, 36};
      _b_b42281[8] = new byte[]{-97};
      _b_b42281[9] = new byte[]{-10, -16, -120, -94};
      _b_b42281[10] = new byte[]{-108, -46, 88, 19, 6};
      _b_b42281[11] = new byte[]{101, -96, 16};
      _b_b42281[12] = new byte[]{110, 62, -17, 11, -103, -116, 43, 26, -93, 7, -104, 91, 104, 60, -56, -120};
      _b_b42281[13] = new byte[]{-50, 90, -70, 48, 84, -15, 56, 35};
      _b_b42281[14] = new byte[]{91, 96, 100, -118};
   }

   private static void _str_chunk_1() {
      _b_b42281[15] = new byte[]{-97, 103, 58, 125};
      _b_b42281[16] = new byte[]{88, 39, 24, -50, -57};
      _b_b42281[17] = new byte[]{-7, 25, -64, -84, 127};
      _b_b42281[18] = new byte[]{-48, -102, -106, 48, 72, 127, 70, 126, 90};
      _b_b42281[19] = new byte[]{-107, -70, 94, -92, 51};
      _b_b42281[20] = new byte[]{-56, 1, 45, 113, 10, -15, -1, 49, 18, 47, 1, 51, -109, 2};
      _b_b42281[21] = new byte[]{58, 7, -26, -37, -93, -26, 107, -105, -81, 103, -42, -106, 39, 29, -122, 75, 56, 102, 83, 58, -87, 84, 75, 75};
      _b_b42281[22] = new byte[]{8, -101, -88, -91, -54, 108, 103, -21, -64};
      _b_b42281[23] = new byte[]{-24, -63, -1, 27, 38, 41, 37};
      _b_b42281[24] = new byte[]{13, 46, 79, -4, -104};
      _b_b42281[25] = new byte[]{-38, -125, 0, 83, 91, 103};
   }

   private static void _native_api_13(JsonObject var0, JsonObject var1) {
      switch ((6925 * 6926 & 1) != 0 ? 439536642 : -447938287) {
         case -447938287:
            Map var2 = _jvm_bridge_19(var0);
            Iterator var3 = _jvm_bridge_20(var1).entrySet().iterator();

            while (true) {
               switch (var3.hasNext() ? 1238511931 : -230216151) {
                  case -230216151:
                     return;
                  case 1238511931:
                     Entry var4 = (Entry)var3.next();
                     JsonObject var5 = (JsonObject)var4.getValue();
                     switch (!_jvm_bridge_21(
                           var5,
                           new String(
                              new char[]{
                                 (char)(14893 ^ 14927),
                                 (char)('ꉶ' ^ 'ꈟ'),
                                 (char)(16443 ^ 16469),
                                 (char)('舸' ^ '艜'),
                                 (char)('욖' ^ '웿'),
                                 (char)('뿌' ^ '뾢'),
                                 (char)(13006 ^ 12969)
                              }
                           )
                        )
                        ? -340153461
                        : -1566159817) {
                        case -1566159817:
                           JsonObject var6 = (JsonObject)var2.get(var4.getKey());
                           label90:
                           switch (var6 == null ? -1466007986 : 2004652743) {
                              case -1466007986:
                                 _jvm_bridge_24(
                                    _jvm_bridge_22(
                                       var0,
                                       new String(
                                          new char[]{(char)('髶' ^ '骟'), (char)(27889 ^ 27781), (char)('엪' ^ '얏'), (char)('韱' ^ '鞜'), (char)(25177 ^ 25130)}
                                       )
                                    ),
                                    _jvm_bridge_23(var5)
                                 );
                                 switch (1899707027) {
                                    case 1899707027:
                                       break label90;
                                    default:
                                       throw null;
                                 }
                              case 2004652743:
                                 switch (!_jvm_bridge_25(
                                       var6,
                                       new String(
                                          new char[]{
                                             (char)(20363 ^ 20457),
                                             (char)(5472 ^ 5385),
                                             (char)('\ue34f' ^ '\ue321'),
                                             (char)(32741 ^ 32641),
                                             (char)(16866 ^ 16779),
                                             (char)(9768 ^ 9798),
                                             (char)(31290 ^ 31325)
                                          }
                                       )
                                    )
                                    ? -1784307047
                                    : 464287903) {
                                    case -1784307047:
                                       String var7 = _jvm_bridge_26(var6);
                                       switch (var7 != null ? 1998997821 : 1267401122) {
                                          case 1267401122:
                                             continue;
                                          case 1998997821:
                                             switch (!var7.contains(
                                                   new String(
                                                      new char[]{
                                                         (char)(26257 ^ 26314),
                                                         (char)('훶' ^ '횚'),
                                                         (char)('빎' ^ '븯'),
                                                         (char)('ꍽ' ^ 'ꌓ'),
                                                         (char)('\ud83f' ^ '\ud858'),
                                                         (char)('舠' ^ '艽')
                                                      }
                                                   )
                                                )
                                                ? -2145486981
                                                : -645934340) {
                                                case -2145486981:
                                                   switch (var7.contains(_str_5c5513(0, 2026115881)) ? 102833820 : 1649796824) {
                                                      case 102833820:
                                                         switch (1028047879) {
                                                            case 1028047879:
                                                               continue;
                                                            default:
                                                               throw null;
                                                         }
                                                      case 1649796824:
                                                         JsonObject var8 = _jvm_bridge_28(_jvm_bridge_27(var5, _str_5c5513(1, -420191524)));
                                                         _jvm_bridge_29(var8, _str_5c5513(2, 1152081947), var7);
                                                         _jvm_bridge_30(var6, _str_5c5513(1, -420191524), var8);
                                                         break label90;
                                                      default:
                                                         throw null;
                                                   }
                                                case -645934340:
                                                   continue;
                                                default:
                                                   throw null;
                                             }
                                          default:
                                             throw null;
                                       }
                                    case 464287903:
                                       break label90;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }

                           switch (-665972139) {
                              case -665972139:
                                 continue;
                              default:
                                 throw null;
                           }
                        case -340153461:
                           switch (-768734475) {
                              case -768734475:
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
         case 439536642:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_14(JsonObject var0, String var1, String var2, String var3) {
      switch ((5514 * 5515 & 1) != 0 ? 965587349 : -1753483026) {
         case -1753483026:
            Map var4 = _jvm_bridge_31(var0);
            HashMap var5 = new HashMap();
            Iterator var6 = Map.of(_str_5c5513(3, -1570551662), var1, _str_5c5513(4, 1746895), var2, _str_5c5513(5, 1875999971), var3).entrySet().iterator();

            while (true) {
               switch (var6.hasNext() ? -1223589076 : -728505806) {
                  case -1223589076:
                     Entry var18 = (Entry)var6.next();
                     String var19 = _jvm_bridge_32((JsonObject)var4.get(var18.getValue()));
                     switch (var19 != null ? 58849668 : -240623641) {
                        case -240623641:
                           break;
                        case 58849668:
                           var5.put((String)var18.getKey(), _jvm_bridge_33(var19));
                           break;
                        default:
                           throw null;
                     }

                     switch (731937835) {
                        case 731937835:
                           continue;
                        default:
                           throw null;
                     }
                  case -728505806:
                     var6 = var4.entrySet().iterator();

                     while (true) {
                        switch (var6.hasNext() ? 763583520 : -349240714) {
                           case -349240714:
                              return;
                           case 763583520:
                              Entry var7 = (Entry)var6.next();
                              JsonObject var8 = (JsonObject)var7.getValue();
                              switch (!_jvm_bridge_34(var8, _str_5c5513(1, -420191524)) ? 1992610918 : 1475891096) {
                                 case 1475891096:
                                    JsonObject var9;
                                    String var10;
                                    int var13;
                                    var9 = _jvm_bridge_35(var8, _str_5c5513(1, -420191524));
                                    var10 = _jvm_bridge_36(var9, _str_5c5513(6, -846616369), "");
                                    var13 = -108077911 + 108077910;
                                    label246:
                                    switch (var10.hashCode()) {
                                       case -1360467711:
                                          switch (var10.equals(_str_5c5513(5, 1875999971)) ? 494124339 : -154424400) {
                                             case -154424400:
                                                break label246;
                                             case 494124339:
                                                var13 = 1757438355 ^ 1757438353;
                                                break label246;
                                             default:
                                                throw null;
                                          }
                                       case 3373707:
                                          switch (var10.equals(_str_5c5513(3, -1570551662)) ? 466248772 : -2004553849) {
                                             case -2004553849:
                                                break label246;
                                             case 466248772:
                                                var13 = (239165311 ^ -239165311) + ((239165311 & -239165311) << 1);
                                                switch (-1845769227) {
                                                   case -1845769227:
                                                      break label246;
                                                   default:
                                                      throw null;
                                                }
                                             default:
                                                throw null;
                                          }
                                       case 1224335515:
                                          switch (var10.equals(_str_5c5513(4, 1746895)) ? -1053633388 : 2082654837) {
                                             case -1053633388:
                                                var13 = -1441492494 ^ -1441492493;
                                                switch (-683782508) {
                                                   case -683782508:
                                                      break;
                                                   default:
                                                      throw null;
                                                }
                                             case 2082654837:
                                                break;
                                             default:
                                                throw null;
                                          }
                                    }

                                    String var10000 = switch (var13) {
                                       case 0 -> {
                                          yield var1;
                                          switch (356652643) {
                                             case 356652643:
                                             default:
                                                throw null;
                                          }
                                       }
                                       case 1 -> {
                                          yield var2;
                                          switch (-1062671635) {
                                             case -1062671635:
                                             default:
                                                throw null;
                                          }
                                       }
                                       case 2 -> {
                                          yield var3;
                                          switch (-503788999) {
                                             case -503788999:
                                             default:
                                                throw null;
                                          }
                                       }
                                       default -> "";
                                    };

                                    String var11 = var10000;
                                    switch (((String)var7.getKey()).equals(var11) ? -760472869 : 156603484) {
                                       case -760472869:
                                          switch (400598499) {
                                             case 400598499:
                                                continue;
                                             default:
                                                throw null;
                                          }
                                       case 156603484:
                                          String var12 = (String)var5.get(var10);
                                          switch (var12 != null ? -429815971 : -1555052920) {
                                             case -1555052920:
                                                continue;
                                             case -429815971:
                                                switch (!var12.isBlank() ? -1627956355 : 1667814912) {
                                                   case -1627956355:
                                                      switch (!var12.contains(_str_5c5513(7, 725699996)) ? 691778666 : 903844009) {
                                                         case 691778666:
                                                            switch (var12.contains(_str_5c5513(8, -1988080557)) ? 1377307755 : -2131955424) {
                                                               case -2131955424:
                                                                  String var21 = _jvm_bridge_37(var9, _str_5c5513(9, -147370382), _str_5c5513(10, 1458528779));

                                                                  var12_1 = switch (var10.equals(_str_5c5513(4, 1746895)) ? -403890012 : -2037355715) {
                                                                     case -2037355715 -> {
                                                                        switch (var21.equals(_str_5c5513(11, -1264122887)) ? 73966006 : -1746193132) {
                                                                           case -1746193132:
                                                                           case 73966006:
                                                                              switch (!var12.matches(_str_5c5513(12, 308138159)) ? 1978516550 : 978497375) {
                                                                                 case 978497375:
                                                                                 case 1978516550:
                                                                                    yield _str_5c5513(13, 1880489807) + var12;
                                                                                 default:
                                                                                    throw null;
                                                                              }
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     }
                                                                     case -403890012 -> {
                                                                        SetupPlaceholders.Site var14 = _jvm_bridge_38(var12);

                                                                        String var24 = switch (var21.equals(_str_5c5513(11, -1264122887))
                                                                           ? -1831117845
                                                                           : 576210450) {
                                                                           case -1831117845 -> {
                                                                              yield _jvm_bridge_39(var14);
                                                                              switch (1680606878) {
                                                                                 case 1680606878:
                                                                                 default:
                                                                                    throw null;
                                                                              }
                                                                           }
                                                                           case 576210450 -> _jvm_bridge_40(var14);
                                                                           default -> throw null;
                                                                        };

                                                                        yield var24;
                                                                        switch (-755147987) {
                                                                           case -755147987:
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     }
                                                                     default -> throw null;
                                                                  };

                                                                  int var15;
                                                                  String var22 = _jvm_bridge_41(var9, _str_5c5513(14, -540225327), _str_5c5513(15, 1032114973));
                                                                  var15 = (36172229 ^ -36172230) + ((36172229 & -36172230) << 1);
                                                                  label177:
                                                                  switch (var22.hashCode()) {
                                                                     case 103164673:
                                                                        switch (var22.equals(_str_5c5513(16, -1682662947)) ? 71542529 : -213501311) {
                                                                           case -213501311:
                                                                              break label177;
                                                                           case 71542529:
                                                                              var15 = -557279937 ^ -557279937;
                                                                              switch (1574059021) {
                                                                                 case 1574059021:
                                                                                    break label177;
                                                                                 default:
                                                                                    throw null;
                                                                              }
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     case 111499426:
                                                                        switch (var22.equals(_str_5c5513(17, -110380955)) ? 118495318 : 1347302894) {
                                                                           case 118495318:
                                                                              var15 = -618239318 ^ -618239317;
                                                                           case 1347302894:
                                                                              break;
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                  }

                                                                  String var25 = switch (var15) {
                                                                     case 0 -> {
                                                                        yield var12.toLowerCase(Locale.ROOT);
                                                                        switch (-540502380) {
                                                                           case -540502380:
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     }
                                                                     case 1 -> {
                                                                        yield var12.toUpperCase(Locale.ROOT);
                                                                        switch (1066768009) {
                                                                           case 1066768009:
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     }
                                                                     default -> var12;
                                                                  };

                                                                  var12 = var25;
                                                                  var22 = _jvm_bridge_43(var9, _str_5c5513(2, 1152081947), _jvm_bridge_42(var8));
                                                                  switch (var22 != null ? 148731700 : 202707816) {
                                                                     case 148731700:
                                                                        _jvm_bridge_46(
                                                                           _jvm_bridge_44(var8, _str_5c5513(18, 1730357845)),
                                                                           _str_5c5513(19, -958783986),
                                                                           _jvm_bridge_45(var22, var12)
                                                                        );
                                                                     case 202707816:
                                                                        switch (1857976119) {
                                                                           case 1857976119:
                                                                              continue;
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     default:
                                                                        throw null;
                                                                  }
                                                               case 1377307755:
                                                                  switch (-1723055773) {
                                                                     case -1723055773:
                                                                        continue;
                                                                     default:
                                                                        throw null;
                                                                  }
                                                               default:
                                                                  throw null;
                                                            }
                                                         case 903844009:
                                                            continue;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 1667814912:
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
                                 case 1992610918:
                                    switch (-1435259349) {
                                       case -1435259349:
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
         case 965587349:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_15(JsonObject var0, String var1, String var2) {
      switch ((450 * 451 & 1) != 0 ? -778498502 : 2041847120) {
         case -778498502:
            throw null;
         case 2041847120:
            return switch (_jvm_bridge_47(var0, var1) ? -467149434 : -1245278202) {
               case -1245278202 -> var2;
               case -467149434 -> {
                  yield _jvm_bridge_49(_jvm_bridge_48(var0, var1));
                  switch (1269867448) {
                     case 1269867448:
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

   private static String _native_api_16(JsonObject var0) {
      switch ((2735 * 2736 & 1) != 0 ? -56979511 : 866092810) {
         case -56979511:
            throw null;
         case 866092810:
            switch (var0 != null ? -787502640 : -1307792378) {
               case -787502640:
                  switch (!_jvm_bridge_50(
                        var0,
                        new String(
                           new char[]{
                              (char)(23725 ^ 23745),
                              (char)('쬌' ^ '쭭'),
                              (char)(31015 ^ 31049),
                              (char)('\ud89c' ^ '\ud8fb'),
                              (char)('쌉' ^ '썼'),
                              (char)('꧌' ^ 'ꦭ'),
                              (char)('藞' ^ '薹'),
                              (char)(17837 ^ 17864),
                              (char)(9055 ^ 9004)
                           }
                        )
                     )
                     ? 501794394
                     : 1091843437) {
                     case 501794394:
                        break;
                     case 1091843437:
                        JsonElement var1 = _jvm_bridge_52(
                           _jvm_bridge_51(
                              var0,
                              new String(
                                 new char[]{
                                    (char)(13398 ^ 13370),
                                    (char)('\ue0d0' ^ '\ue0b1'),
                                    (char)('답' ^ '늛'),
                                    (char)(29097 ^ 29134),
                                    (char)('\udce1' ^ '\udc94'),
                                    (char)('옉' ^ '왨'),
                                    (char)('\udc26' ^ '\udc41'),
                                    (char)(24958 ^ 24859),
                                    (char)('馫' ^ '駘')
                                 }
                              )
                           ),
                           new String(new char[]{(char)(11469 ^ 11455), (char)('챹' ^ '찌'), (char)('쌦' ^ '썹'), (char)('ꊲ' ^ 'ꋠ'), (char)('ꌨ' ^ 'ꍽ')})
                        );

                        return switch (var1 != null ? -2018388622 : 1965608103) {
                           case -2018388622 -> {
                              switch (_jvm_bridge_53(var1) ? 658734418 : 162482897) {
                                 case 162482897:
                                    break;
                                 case 658734418:
                                    yield _jvm_bridge_54(var1);
                                    switch (-117930122) {
                                       case -117930122:
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           }
                           case 1965608103 -> null;
                           default -> throw null;
                        };
                     default:
                        throw null;
                  }
               case -1307792378:
                  return null;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static Map<String, JsonObject> _native_api_17(JsonObject var0) {
      switch ((6302 * 6303 & 1) != 0 ? -1237572006 : 928023303) {
         case -1237572006:
            throw null;
         case 928023303:
            LinkedHashMap var1 = new LinkedHashMap();
            Iterator var2 = _jvm_bridge_56(
               _jvm_bridge_55(
                  var0, new String(new char[]{(char)('\udb6b' ^ '\udb02'), (char)('赍' ^ '费'), (char)('ꆢ' ^ 'ꇇ'), (char)(22175 ^ 22258), (char)(19319 ^ 19204)})
               )
            );

            while (true) {
               switch (var2.hasNext() ? 1316201897 : -523232373) {
                  case -523232373:
                     return var1;
                  case 1316201897:
                     JsonElement var3 = (JsonElement)var2.next();
                     JsonObject var4 = _jvm_bridge_57(var3);
                     switch (_jvm_bridge_58(var4, new String(new char[]{(char)(15702 ^ 15677), (char)('란' ^ '럥'), (char)('왼' ^ '옅')}))
                        ? 171387623
                        : -1578857455) {
                        case -1578857455:
                           break;
                        case 171387623:
                           var1.put(
                              _jvm_bridge_60(_jvm_bridge_59(var4, new String(new char[]{(char)(10665 ^ 10690), (char)(18759 ^ 18722), (char)('鵜' ^ '鴥')}))),
                              var4
                           );
                           break;
                        default:
                           throw null;
                     }

                     switch (1613405055) {
                        case 1613405055:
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

   private static void _native_clinit_18() {
      _c_e01d80 = new String[26];
      _b_b42281 = new byte[26][];
      _str_chunk_0();
      _str_chunk_1();
      _sec_37fd4d();
   }

   private static Map _jvm_bridge_19(JsonObject var0) {
      return items(var0);
   }

   private static Map _jvm_bridge_20(JsonObject var0) {
      return items(var0);
   }

   private static boolean _jvm_bridge_21(JsonObject var0, String var1) {
      return var0.has(var1);
   }

   private static JsonArray _jvm_bridge_22(JsonObject var0, String var1) {
      return var0.getAsJsonArray(var1);
   }

   private static JsonObject _jvm_bridge_23(JsonObject var0) {
      return var0.deepCopy();
   }

   private static void _jvm_bridge_24(JsonArray var0, JsonElement var1) {
      var0.add(var1);
   }

   private static boolean _jvm_bridge_25(JsonObject var0, String var1) {
      return var0.has(var1);
   }

   private static String _jvm_bridge_26(JsonObject var0) {
      return value(var0);
   }

   private static JsonObject _jvm_bridge_27(JsonObject var0, String var1) {
      return var0.getAsJsonObject(var1);
   }

   private static JsonObject _jvm_bridge_28(JsonObject var0) {
      return var0.deepCopy();
   }

   private static void _jvm_bridge_29(JsonObject var0, String var1, String var2) {
      var0.addProperty(var1, var2);
   }

   private static void _jvm_bridge_30(JsonObject var0, String var1, JsonElement var2) {
      var0.add(var1, var2);
   }

   private static Map _jvm_bridge_31(JsonObject var0) {
      return items(var0);
   }

   private static String _jvm_bridge_32(JsonObject var0) {
      return value(var0);
   }

   private static String _jvm_bridge_33(String var0) {
      return FormattedText.plain(var0);
   }

   private static boolean _jvm_bridge_34(JsonObject var0, String var1) {
      return var0.has(var1);
   }

   private static JsonObject _jvm_bridge_35(JsonObject var0, String var1) {
      return var0.getAsJsonObject(var1);
   }

   private static String _jvm_bridge_36(JsonObject var0, String var1, String var2) {
      return setting(var0, var1, var2);
   }

   private static String _jvm_bridge_37(JsonObject var0, String var1, String var2) {
      return setting(var0, var1, var2);
   }

   private static SetupPlaceholders.Site _jvm_bridge_38(String var0) {
      return SetupPlaceholders.Site.parse(var0);
   }

   private static String _jvm_bridge_39(SetupPlaceholders.Site var0) {
      return var0.url();
   }

   private static String _jvm_bridge_40(SetupPlaceholders.Site var0) {
      return var0.host();
   }

   private static String _jvm_bridge_41(JsonObject var0, String var1, String var2) {
      return setting(var0, var1, var2);
   }

   private static String _jvm_bridge_42(JsonObject var0) {
      return value(var0);
   }

   private static String _jvm_bridge_43(JsonObject var0, String var1, String var2) {
      return setting(var0, var1, var2);
   }

   private static JsonObject _jvm_bridge_44(JsonObject var0, String var1) {
      return var0.getAsJsonObject(var1);
   }

   private static String _jvm_bridge_45(String var0, String var1) {
      return FormattedText.retarget(var0, var1);
   }

   private static void _jvm_bridge_46(JsonObject var0, String var1, String var2) {
      var0.addProperty(var1, var2);
   }

   private static boolean _jvm_bridge_47(JsonObject var0, String var1) {
      return var0.has(var1);
   }

   private static JsonElement _jvm_bridge_48(JsonObject var0, String var1) {
      return var0.get(var1);
   }

   private static String _jvm_bridge_49(JsonElement var0) {
      return var0.getAsString();
   }

   private static boolean _jvm_bridge_50(JsonObject var0, String var1) {
      return var0.has(var1);
   }

   private static JsonObject _jvm_bridge_51(JsonObject var0, String var1) {
      return var0.getAsJsonObject(var1);
   }

   private static JsonElement _jvm_bridge_52(JsonObject var0, String var1) {
      return var0.get(var1);
   }

   private static boolean _jvm_bridge_53(JsonElement var0) {
      return var0.isJsonPrimitive();
   }

   private static String _jvm_bridge_54(JsonElement var0) {
      return var0.getAsString();
   }

   private static JsonArray _jvm_bridge_55(JsonObject var0, String var1) {
      return var0.getAsJsonArray(var1);
   }

   private static Iterator _jvm_bridge_56(JsonArray var0) {
      return var0.iterator();
   }

   private static JsonObject _jvm_bridge_57(JsonElement var0) {
      return var0.getAsJsonObject();
   }

   private static boolean _jvm_bridge_58(JsonObject var0, String var1) {
      return var0.has(var1);
   }

   private static JsonElement _jvm_bridge_59(JsonObject var0, String var1) {
      return var0.get(var1);
   }

   private static String _jvm_bridge_60(JsonElement var0) {
      return var0.getAsString();
   }
}
