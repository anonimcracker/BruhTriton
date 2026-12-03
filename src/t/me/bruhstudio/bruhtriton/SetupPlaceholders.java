package t.me.bruhstudio.bruhtriton;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.lang.runtime.ObjectMethods;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.function.UnaryOperator;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

final class SetupPlaceholders {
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
   private final Map<String, String> replacements = new LinkedHashMap<>();
   private final Map<String, String> updates;
   private static String[] _c_537065;
   private static byte[][] _b_87f3a0;

   private SetupPlaceholders(Map<String, String> var1) {
      this.updates = new LinkedHashMap<>(var1);
   }

   static void apply(JsonObject var0, Map<String, String> var1, String var2, String var3, String var4) {
      _native_api_22(var0, var1, var2, var3, var4);
   }

   private void update(JsonObject var1, String var2, String var3, String var4) {
      this._native_api_23(var1, var2, var3, var4);
   }

   private void setDerived(Map<String, String> var1, String var2, String var3) {
      this._native_api_24(var1, var2, var3);
   }

   private static boolean literal(String var0) {
      return _native_api_25(var0);
   }

   private static String plain(String var0) {
      return _native_api_26(var0);
   }

   private void replace(String var1, String var2) {
      this._native_api_27(var1, var2);
   }

   private Pattern replacementPattern() {
      return this._native_api_28();
   }

   private String rewrite(String var1, Pattern var2) {
      return this._native_api_29(var1, var2);
   }

   private static ToIntFunction _lambda_bridge_11() {
      return _jvm_bridge_32();
   }

   private static Function _lambda_bridge_12() {
      return _jvm_bridge_33();
   }

   private static UnaryOperator _lambda_bridge_13(SetupPlaceholders var0) {
      return _jvm_bridge_34(var0);
   }

   private static void _sec_331a4e() {
   }

   static {
      _native_clinit_35();
   }

   private static String _str_ff70b9(int var0, int var1) {
      String var2 = _c_537065[var0];
      switch (var2 != null ? 890748644 : 1436396081) {
         case 890748644:
            return var2;
         case 1436396081:
            byte[] var3 = _b_87f3a0[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               103,
               61,
               22,
               118,
               76,
               119,
               -19,
               104,
               33,
               -67,
               -59,
               -123,
               -120,
               77,
               -57,
               87,
               -61,
               -99,
               -59,
               42,
               6,
               114,
               114,
               -127,
               0,
               -75,
               44,
               -124,
               112,
               15,
               -45,
               20
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -166640541 : -1857990261) {
                  case -1857990261:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_537065[var0] = var7;
                     return var7;
                  case -166640541:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-858361340) {
                        case -858361340:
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
      _b_87f3a0[0] = new byte[]{19, 60, -110, 121, 34};
      _b_87f3a0[1] = new byte[]{104, -51, -73};
      _b_87f3a0[2] = new byte[]{-9, -121, -10, 79, -59, -51, 4, 83, -82};
      _b_87f3a0[3] = new byte[]{127, -122, 14, -100, 115};
      _b_87f3a0[4] = new byte[]{-76, -47, 95, 9, -62};
      _b_87f3a0[5] = new byte[]{-98, -127, -108, 102, -24, -41, 105, 113};
      _b_87f3a0[6] = new byte[]{5, 26, -49, -60, 115, 78, 55, -56};
      _b_87f3a0[7] = new byte[]{-64, 31, 4, 105};
      _b_87f3a0[8] = new byte[]{62, 94, 62, -128, 72, 25, -34, -106, 106, -34, -9};
      _b_87f3a0[9] = new byte[]{5, -22, 118, -2, 115, -83, -106, -24, 81, 106, -65, 70, -11, -100, -92, -33, -96};
      _b_87f3a0[10] = new byte[]{22, 78, -87, 95, 96, 9, 73, 73, 66, -50, 96, -25, -1, 39, 124, 126, -77};
      _b_87f3a0[11] = new byte[]{65, -65, -6, -77, 40, -24, 10, -86, 14, 49, 53, 74, -81, -120, 40, -102};
      _b_87f3a0[12] = new byte[]{100, 21, 14, 16, 73, 3, -6, 1, 45, -126};
      _b_87f3a0[13] = new byte[]{47, 90, 69, 114, 2, 76, -81, 112, 110, -50, -98, -105};
      _b_87f3a0[14] = new byte[]{85, 104, -97, -35, 120, 126, 117, -33, 20, -4, 68, 56, -10, 8, 64, -2, -9};
   }

   private static void _str_chunk_1() {
      _b_87f3a0[15] = new byte[]{77, -109, -41, 63, 90, -24};
      _b_87f3a0[16] = new byte[]{66, 67, -92, -84, -9, -63, -105, 105, -30, -118, 33, 89, -38, 28, 44, -4, -98};
      _b_87f3a0[17] = new byte[]{44, -111, 56, -5, 1, -121, -52, -22, 101, 6, -92, 5, -50, -1, -25, -58, -113, 39};
      _b_87f3a0[18] = new byte[]{52, -30, 113, 101, 25, -12, -123, 116, 125, 117, -19, -102, -42, -116, -91};
      _b_87f3a0[19] = new byte[]{-83, 113, -120, -60, -128, 103, 124, -43, -28, -26, 20, 44, 80, 3, 93, -7};
      _b_87f3a0[20] = new byte[]{11, 33, -62, 38, 38, 55, 54, 55, 66, -74, 94, -41, -23, 84, 23, 27};
      _b_87f3a0[21] = new byte[]{60, -70, 10, -117};
      _b_87f3a0[22] = new byte[]{22, -83, 74, -8};
      _b_87f3a0[23] = new byte[]{
         -93,
         -82,
         36,
         94,
         -115,
         -122,
         -54,
         1,
         -109,
         85,
         28,
         118,
         60,
         -40,
         -20,
         46,
         19,
         50,
         -13,
         24,
         -124,
         -111,
         6,
         -89,
         -111,
         38,
         30,
         -84,
         -79,
         -2,
         -12,
         125,
         -43,
         -43,
         -49,
         -123,
         -8,
         -102,
         -83,
         12,
         -27,
         74,
         -65,
         -4,
         7,
         -34,
         -89,
         53,
         87,
         122,
         -9
      };
      _b_87f3a0[24] = new byte[]{16, 49, -21};
      _b_87f3a0[25] = new byte[]{85, -106, -5, 2, 61, -55, 11, 16, 92, 77, 37, -16, -32, -9};
      _b_87f3a0[26] = new byte[]{-16, 33, 33, 108, -61, 111, -114, 114, -74, -76, -29, -111, 3, 89, -16, 93, 26, -122, -25, 48, -109, 122, 67, -105};
      _b_87f3a0[27] = new byte[]{54, -51, 93, -50, 94, -107, -80, -46, 45};
      _b_87f3a0[28] = new byte[]{-75, -12, -128, 63, -47, -77, 120};
      _b_87f3a0[29] = new byte[]{-26, -81, -35, -103, -39};
   }

   private static void _str_chunk_2() {
      _b_87f3a0[30] = new byte[]{12, 5, 3, -10, 39, 78};
   }

   private static void _native_api_22(JsonObject var0, Map<String, String> var1, String var2, String var3, String var4) {
      switch ((456 * 457 & 1) != 0 ? -151857335 : 53017028) {
         case -151857335:
            throw null;
         case 53017028:
            _jvm_bridge_36(new SetupPlaceholders(var1), var0, var2, var3, var4);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_23(JsonObject var1, String var2, String var3, String var4) {
      switch ((9348 * 9349 & 1) != 0 ? 1466612144 : 714453861) {
         case 714453861:
            JsonArray var5 = _jvm_bridge_37(var1, _str_ff70b9(0, 1658942749));
            LinkedHashMap var6 = new LinkedHashMap();
            Iterator var7 = _jvm_bridge_38(var5);

            while (true) {
               switch (var7.hasNext() ? -442773208 : 733244114) {
                  case -442773208:
                     JsonElement var21 = (JsonElement)var7.next();
                     JsonObject var22 = _jvm_bridge_39(var21);
                     switch (_jvm_bridge_40(var22, _str_ff70b9(1, -52914844)) ? -425902224 : 1543727639) {
                        case -425902224:
                           switch (_jvm_bridge_41(var22, _str_ff70b9(2, 1586420732)) ? -1127350377 : 1860042261) {
                              case -1127350377:
                                 JsonElement var29 = _jvm_bridge_43(_jvm_bridge_42(var22, _str_ff70b9(2, 1586420732)), _str_ff70b9(3, -1203253654));
                                 label422:
                                 switch (var29 != null ? 1205814954 : 480638804) {
                                    case 480638804:
                                       break;
                                    case 1205814954:
                                       switch (_jvm_bridge_44(var29) ? -858803693 : -1518793565) {
                                          case -1518793565:
                                             break label422;
                                          case -858803693:
                                             var6.put(_jvm_bridge_46(_jvm_bridge_45(var22, _str_ff70b9(1, -52914844))), _jvm_bridge_47(var29));
                                             break label422;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              case 1860042261:
                                 break;
                              default:
                                 throw null;
                           }
                        case 1543727639:
                           switch (1618707236) {
                              case 1618707236:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  case 733244114:
                     String var20 = this.updates.get(var2);
                     String var8 = this.updates.get(var3);
                     String var9 = this.updates.get(var4);
                     switch (var8 != null ? -1079377249 : 1236318057) {
                        case -1079377249:
                           label564:
                           switch (!var8.isBlank() ? 1373196032 : 790177141) {
                              case 790177141:
                                 break;
                              case 1373196032:
                                 SetupPlaceholders.Site var10 = _jvm_bridge_48(var8);
                                 Iterator var11 = var6.entrySet().iterator();

                                 while (true) {
                                    switch (var11.hasNext() ? -440774592 : 741186762) {
                                       case -440774592:
                                          Entry var12 = (Entry)var11.next();
                                          String var13 = (String)var12.getKey();
                                          String var14 = _jvm_bridge_49((String)var12.getValue());
                                          label549:
                                          switch (!var13.equals(var3) ? 434276441 : 1344981353) {
                                             case 434276441:
                                                switch (var13.startsWith(_str_ff70b9(4, 440239520)) ? -1870107118 : -1748712655) {
                                                   case -1870107118:
                                                      break;
                                                   case -1748712655:
                                                      break label549;
                                                   default:
                                                      throw null;
                                                }
                                             case 1344981353:
                                                switch (!_jvm_bridge_50(var14) ? 972136659 : -144429972) {
                                                   case -144429972:
                                                      SetupPlaceholders.Site var15 = _jvm_bridge_51(var14);
                                                      _jvm_bridge_52(this, var15.host, var10.host);
                                                      _jvm_bridge_53(this, var15.url, var10.url);
                                                      switch (var13.equals(_str_ff70b9(5, 1979110794)) ? -1027324111 : 2075349066) {
                                                         case -1027324111:
                                                            _jvm_bridge_54(this, var14, var10.url);
                                                         case 2075349066:
                                                            switch (var13.equals(_str_ff70b9(6, -676508143)) ? 971659526 : 1652688950) {
                                                               case 971659526:
                                                                  _jvm_bridge_55(
                                                                     this,
                                                                     var14,
                                                                     switch (var14.toLowerCase(Locale.ROOT).startsWith(_str_ff70b9(7, 828724688))
                                                                        ? 937919557
                                                                        : -1018808666) {
                                                                        case -1018808666 -> var10.host;
                                                                        case 937919557 -> {
                                                                           String var48 = var10.host;
                                                                           yield _str_ff70b9(7, 828724688) + var48;
                                                                           switch (-132713964) {
                                                                              case -132713964:
                                                                              default:
                                                                                 throw null;
                                                                           }
                                                                        }
                                                                        default -> throw null;
                                                                     }
                                                                  );
                                                               case 1652688950:
                                                                  break label549;
                                                               default:
                                                                  throw null;
                                                            }
                                                         default:
                                                            throw null;
                                                      }
                                                   case 972136659:
                                                      switch (1656199904) {
                                                         case 1656199904:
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

                                          switch (-1574784856) {
                                             case -1574784856:
                                                continue;
                                             default:
                                                throw null;
                                          }
                                       case 741186762:
                                          _jvm_bridge_56(this, var6, _str_ff70b9(8, -1822684630), var10.host);
                                          _jvm_bridge_57(this, var6, _str_ff70b9(9, -317407727), var10.host.toLowerCase(Locale.ROOT));
                                          _jvm_bridge_58(this, var6, _str_ff70b9(10, 1288378882), var10.host.toUpperCase(Locale.ROOT));
                                          _jvm_bridge_59(this, var6, _str_ff70b9(5, 1979110794), var10.url);
                                          switch (var6.containsKey(_str_ff70b9(6, -676508143)) ? 1175642434 : 979224810) {
                                             case 979224810:
                                                break label564;
                                             case 1175642434:
                                                _jvm_bridge_61(
                                                   this,
                                                   var6,
                                                   _str_ff70b9(6, -676508143),
                                                   switch (_jvm_bridge_60((String)var6.get(_str_ff70b9(6, -676508143)))
                                                         .toLowerCase(Locale.ROOT)
                                                         .startsWith(_str_ff70b9(7, 828724688))
                                                      ? 1070264093
                                                      : -1796370511) {
                                                      case -1796370511 -> var10.host;
                                                      case 1070264093 -> {
                                                         String var19 = var10.host;
                                                         yield _str_ff70b9(7, 828724688) + var19;
                                                         switch (663122295) {
                                                            case 663122295:
                                                            default:
                                                               throw null;
                                                         }
                                                      }
                                                      default -> throw null;
                                                   }
                                                );
                                                break label564;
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
                        case 1236318057:
                           break;
                        default:
                           throw null;
                     }

                     label529:
                     switch (var9 != null ? 111401653 : -191648256) {
                        case -191648256:
                           break;
                        case 111401653:
                           switch (!var9.isBlank() ? -1950757802 : 6114560) {
                              case -1950757802:
                                 Iterator var23 = var6.entrySet().iterator();

                                 while (true) {
                                    switch (var23.hasNext() ? -1278059357 : -139837981) {
                                       case -1278059357:
                                          Entry var30 = (Entry)var23.next();
                                          label510:
                                          switch (!((String)var30.getKey()).equals(var4) ? 1350833283 : 990146145) {
                                             case 1350833283:
                                                switch (((String)var30.getKey()).equals(_str_ff70b9(11, -1367151798)) ? 1162129475 : -1613587873) {
                                                   case -1613587873:
                                                      break label510;
                                                   case 1162129475:
                                                      break;
                                                   default:
                                                      throw null;
                                                }
                                             case 990146145:
                                                switch (_jvm_bridge_63(_jvm_bridge_62((String)var30.getValue())) ? -468312774 : -807288355) {
                                                   case -807288355:
                                                      break label510;
                                                   case -468312774:
                                                      _jvm_bridge_65(this, _jvm_bridge_64((String)var30.getValue()), var9);
                                                      break label510;
                                                   default:
                                                      throw null;
                                                }
                                             default:
                                                throw null;
                                          }

                                          switch (931961264) {
                                             case 931961264:
                                                continue;
                                             default:
                                                throw null;
                                          }
                                       case -139837981:
                                          _jvm_bridge_66(this, var6, _str_ff70b9(11, -1367151798), var9);
                                          break label529;
                                       default:
                                          throw null;
                                    }
                                 }
                              case 6114560:
                                 break label529;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }

                     label490:
                     switch (var20 != null ? 256051979 : -200656860) {
                        case -200656860:
                           break;
                        case 256051979:
                           switch (!var20.isBlank() ? -167129179 : 1157437602) {
                              case -167129179:
                                 Iterator var24 = var6.entrySet().iterator();

                                 while (true) {
                                    switch (var24.hasNext() ? 315805731 : 1383229368) {
                                       case 315805731:
                                          Entry var33 = (Entry)var24.next();
                                          label459:
                                          switch (!((String)var33.getKey()).equals(var2) ? 1675439314 : 1227543294) {
                                             case 1675439314:
                                                switch (((String)var33.getKey()).startsWith(_str_ff70b9(12, 142170721)) ? 31097166 : 641665235) {
                                                   case 31097166:
                                                      break;
                                                   case 641665235:
                                                      break label459;
                                                   default:
                                                      throw null;
                                                }
                                             case 1227543294:
                                                String var37 = _jvm_bridge_67((String)var33.getValue());
                                                switch (_jvm_bridge_68(var37) ? -1045649863 : -89011235) {
                                                   case -1045649863:
                                                      _jvm_bridge_69(this, var37, var20);
                                                   case -89011235:
                                                      break label459;
                                                   default:
                                                      throw null;
                                                }
                                             default:
                                                throw null;
                                          }

                                          switch (-823914703) {
                                             case -823914703:
                                                continue;
                                             default:
                                                throw null;
                                          }
                                       case 1383229368:
                                          var24 = List.of(_str_ff70b9(13, 1781667114), _str_ff70b9(14, -974641328)).iterator();

                                          while (true) {
                                             switch (var24.hasNext() ? -421242917 : 284315225) {
                                                case -421242917:
                                                   String var32 = (String)var24.next();
                                                   String var36 = (String)var6.get(var32);
                                                   switch (var36 != null ? 1487133479 : 1772744199) {
                                                      case 1487133479:
                                                         label353:
                                                         switch (!var36.contains(_str_ff70b9(15, 664846961)) ? -713656203 : -1830052263) {
                                                            case -1830052263:
                                                               break;
                                                            case -713656203:
                                                               String var41 = _jvm_bridge_70(var36).replaceFirst(_str_ff70b9(16, -2120741511), "").trim();
                                                               switch (_jvm_bridge_71(var41) ? -184537905 : 176130974) {
                                                                  case -184537905:
                                                                     _jvm_bridge_72(this, var41, var20);
                                                                  case 176130974:
                                                                     break label353;
                                                                  default:
                                                                     throw null;
                                                               }
                                                            default:
                                                               throw null;
                                                         }
                                                      case 1772744199:
                                                         switch (-1158559579) {
                                                            case -1158559579:
                                                               continue;
                                                            default:
                                                               throw null;
                                                         }
                                                      default:
                                                         throw null;
                                                   }
                                                case 284315225:
                                                   var24 = List.of(_str_ff70b9(12, 142170721), _str_ff70b9(17, -481305047), _str_ff70b9(18, 2097589553))
                                                      .iterator();

                                                   while (true) {
                                                      switch (var24.hasNext() ? 1399407327 : -561045310) {
                                                         case -561045310:
                                                            _jvm_bridge_74(this, var6, _str_ff70b9(19, -587252056), var20.toUpperCase(Locale.ROOT));
                                                            _jvm_bridge_75(this, var6, _str_ff70b9(20, 1052077582), var20.toLowerCase(Locale.ROOT));
                                                            break label490;
                                                         case 1399407327:
                                                            String var31 = (String)var24.next();
                                                            _jvm_bridge_73(this, var6, var31, var20);
                                                            switch (811097848) {
                                                               case 811097848:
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
                              case 1157437602:
                                 break label490;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }

                     Iterator var27 = this.updates.entrySet().iterator();

                     while (true) {
                        switch (var27.hasNext() ? 1032156245 : 1407832911) {
                           case 1032156245:
                              Entry var35 = (Entry)var27.next();
                              String var40 = (String)var6.get(var35.getKey());
                              switch (var40 != null ? -2057369447 : -1117046854) {
                                 case -2057369447:
                                    switch (!((String)var35.getValue()).isBlank() ? -833394928 : 619956288) {
                                       case -833394928:
                                          switch (_jvm_bridge_77(_jvm_bridge_76(var40)) ? 851417018 : 76078832) {
                                             case 76078832:
                                                break;
                                             case 851417018:
                                                _jvm_bridge_79(this, _jvm_bridge_78(var40), (String)var35.getValue());
                                                break;
                                             default:
                                                throw null;
                                          }
                                       case 619956288:
                                          break;
                                       default:
                                          throw null;
                                    }
                                 case -1117046854:
                                    switch (842116595) {
                                       case 842116595:
                                          continue;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case 1407832911:
                              Pattern var28 = _jvm_bridge_80(this);
                              LinkedHashSet var34 = new LinkedHashSet<>(this.updates.keySet());
                              Iterator var38 = _jvm_bridge_81(var5);

                              label443:
                              while (true) {
                                 switch (var38.hasNext() ? -885567746 : -1638316096) {
                                    case -1638316096:
                                       var38 = var34.iterator();

                                       while (true) {
                                          switch (var38.hasNext() ? 1512809572 : -1178928914) {
                                             case -1178928914:
                                                return;
                                             case 1512809572:
                                                String var43 = (String)var38.next();
                                                JsonObject var45 = new JsonObject();
                                                JsonObject var47 = new JsonObject();
                                                _jvm_bridge_97(var45, _str_ff70b9(1, -52914844), var43);
                                                _jvm_bridge_98(var45, _str_ff70b9(21, -1737687505), _str_ff70b9(22, -98241275));
                                                _jvm_bridge_99(var47, _str_ff70b9(3, -1203253654), this.updates.get(var43));
                                                _jvm_bridge_100(var45, _str_ff70b9(2, 1586420732), var47);
                                                _jvm_bridge_101(var5, var45);
                                                switch (-348434465) {
                                                   case -348434465:
                                                      continue;
                                                   default:
                                                      throw null;
                                                }
                                             default:
                                                throw null;
                                          }
                                       }
                                    case -885567746:
                                       JsonElement var42 = (JsonElement)var38.next();
                                       JsonObject var44 = _jvm_bridge_82(var42);
                                       switch (!_jvm_bridge_83(var44, _str_ff70b9(1, -52914844)) ? 1730371235 : 1587387244) {
                                          case 1587387244:
                                             String var46 = _jvm_bridge_85(_jvm_bridge_84(var44, _str_ff70b9(1, -52914844)));

                                             JsonObject var16 = switch (_jvm_bridge_86(var44, _str_ff70b9(2, 1586420732)) ? -1028355150 : 576655041) {
                                                case -1028355150 -> {
                                                   yield _jvm_bridge_87(var44, _str_ff70b9(2, 1586420732));
                                                   switch (1355380626) {
                                                      case 1355380626:
                                                      default:
                                                         throw null;
                                                   }
                                                }
                                                case 576655041 -> new JsonObject();
                                                default -> throw null;
                                             };
                                             Iterator var17 = new ArrayList(_jvm_bridge_88(var16)).iterator();

                                             while (true) {
                                                switch (var17.hasNext() ? 268593518 : 884826878) {
                                                   case 268593518:
                                                      Entry var18 = (Entry)var17.next();
                                                      switch (_jvm_bridge_89((JsonElement)var18.getValue()) ? 1574522149 : 735932841) {
                                                         case 1574522149:
                                                            switch (_jvm_bridge_91(_jvm_bridge_90((JsonElement)var18.getValue())) ? -1686105456 : 1064710486) {
                                                               case -1686105456:
                                                                  _jvm_bridge_94(
                                                                     var16,
                                                                     (String)var18.getKey(),
                                                                     _jvm_bridge_93(this, _jvm_bridge_92((JsonElement)var18.getValue()), var28)
                                                                  );
                                                               case 1064710486:
                                                                  break;
                                                               default:
                                                                  throw null;
                                                            }
                                                         case 735932841:
                                                            switch (1827930324) {
                                                               case 1827930324:
                                                                  continue;
                                                               default:
                                                                  throw null;
                                                            }
                                                         default:
                                                            throw null;
                                                      }
                                                   case 884826878:
                                                      switch (this.updates.containsKey(var46) ? -2146613647 : 1623563074) {
                                                         case -2146613647:
                                                            _jvm_bridge_95(var16, _str_ff70b9(3, -1203253654), this.updates.get(var46));
                                                            _jvm_bridge_96(var44, _str_ff70b9(2, 1586420732), var16);
                                                            var34.remove(var46);
                                                         case 1623563074:
                                                            switch (-1855449804) {
                                                               case -1855449804:
                                                                  continue label443;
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
                                          case 1730371235:
                                             switch (1845111793) {
                                                case 1845111793:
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
                  default:
                     throw null;
               }
            }
         case 1466612144:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_24(Map<String, String> var1, String var2, String var3) {
      switch ((4720 * 4721 & 1) != 0 ? 810758542 : -724304264) {
         case -724304264:
            switch (var1.containsKey(var2) ? -786433221 : 1015455865) {
               case -786433221:
                  switch (!this.updates.containsKey(var2) ? 904570162 : 424800122) {
                     case 424800122:
                        break;
                     case 904570162:
                        switch (_jvm_bridge_103(_jvm_bridge_102((String)var1.get(var2))) ? 511734608 : 1847270976) {
                           case 511734608:
                              String var4 = (String)var1.get(var2);
                              this.updates.put(var2, _jvm_bridge_104(var4, var3));
                              return;
                           case 1847270976:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 1015455865:
                  return;
               default:
                  throw null;
            }
         case 810758542:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_25(String var0) {
      switch ((2290 * 2291 & 1) != 0 ? -2087404658 : -2016070079) {
         case -2087404658:
            throw null;
         case -2016070079:
            return ((switch (!var0.isBlank() ? -192228068 : 2108573775) {
               case -192228068 -> {
                  switch (!var0.contains(
                        new String(
                           new char[]{
                              (char)(19332 ^ 19423),
                              (char)(8385 ^ 8365),
                              (char)('\ud8aa' ^ '\ud8cb'),
                              (char)('\udd5e' ^ '\udd30'),
                              (char)('쭢' ^ '쬅'),
                              (char)(21392 ^ 21453)
                           }
                        )
                     )
                     ? 1525949093
                     : 1837237972) {
                     case 1525949093:
                        switch (!var0.contains(
                              new String(
                                 new char[]{
                                    (char)(24775 ^ 24802),
                                    (char)('蝈' ^ '蜼'),
                                    (char)(17699 ^ 17745),
                                    (char)('괛' ^ '굲'),
                                    (char)('茊' ^ '荾'),
                                    (char)(30097 ^ 30206),
                                    (char)('ꉅ' ^ 'ꈫ'),
                                    (char)('횾' ^ '훡')
                                 }
                              )
                           )
                           ? -1707367398
                           : 1708170610) {
                           case -1707367398:
                              yield -195257215 + 195257216;
                              switch (-1865009349) {
                                 case -1865009349:
                                 default:
                                    throw null;
                              }
                           case 1708170610:
                              break;
                           default:
                              throw null;
                        }
                     case 1837237972:
                        break;
                     default:
                        throw null;
                  }
               }
               case 2108573775 -> 942468824 ^ 942468824;
               default -> throw null;
            }) != 0);
         default:
            throw null;
      }
   }

   private static String _native_api_26(String var0) {
      switch ((2875 * 2876 & 1) != 0 ? 971190926 : 494911516) {
         case 494911516:
            return _jvm_bridge_105(var0);
         case 971190926:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_27(String var1, String var2) {
      switch ((2890 * 2891 & 1) != 0 ? -191799601 : 1317688429) {
         case -191799601:
            throw null;
         case 1317688429:
            switch (_jvm_bridge_106(var1) ? 1648922419 : -1123584064) {
               case 1648922419:
                  this.replacements.putIfAbsent(var1.toLowerCase(Locale.ROOT), var2);
               case -1123584064:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private Pattern _native_api_28() {
      switch ((1965 * 1966 & 1) != 0 ? 782385642 : 1440679181) {
         case 782385642:
            throw null;
         case 1440679181:
            switch (this.replacements.isEmpty() ? 2035286622 : -845981049) {
               case -845981049:
                  String var1 = this.replacements
                     .keySet()
                     .stream()
                     .sorted(Comparator.comparingInt(_jvm_bridge_107()).reversed())
                     .<CharSequence>map(_jvm_bridge_108())
                     .collect(Collectors.joining(new String(new char[]{(char)('饔' ^ '館')})));
                  return Pattern.compile(
                     new String(new char[]{(char)(27930 ^ 27954), (char)('긺' ^ '긅'), (char)(28607 ^ 28549)})
                        + var1
                        + new String(new char[]{(char)(11218 ^ 11259)}),
                     -71894534 + 71894600
                  );
               case 2035286622:
                  return null;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private String _native_api_29(String var1, Pattern var2) {
      switch ((1610 * 1611 & 1) != 0 ? -1946467517 : 812363980) {
         case -1946467517:
            throw null;
         case 812363980:
            return _jvm_bridge_110(var1, var2, _jvm_bridge_109(this));
         default:
            throw null;
      }
   }

   private String _native_api_30(String var1) {
      switch ((9772 * 9773 & 1) != 0 ? -185921570 : 1124454866) {
         case -185921570:
            throw null;
         case 1124454866:
            String var2 = this.replacements.get(var1.toLowerCase(Locale.ROOT));
            switch (!var1.equals(var1.toLowerCase(Locale.ROOT)) ? -1627292037 : -497144266) {
               case -1627292037:
                  switch (var1.equals(var1.toUpperCase(Locale.ROOT)) ? 894257790 : 1024118761) {
                     case 894257790:
                        var2 = var2.toUpperCase(Locale.ROOT);
                     case 1024118761:
                        break;
                     default:
                        throw null;
                  }
               case -497144266:
                  return var2;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static String _native_api_31(String var0) {
      switch ((519 * 520 & 1) != 0 ? -522860478 : 63373146) {
         case -522860478:
            throw null;
         case 63373146:
            String var1 = switch (!var0.contains(new String(new char[]{(char)(17611 ^ 17637)})) ? -402209280 : 610615430) {
               case -402209280 -> {
                  switch (var0.contains(new String(new char[]{(char)('늅' ^ '늪')})) ? -1811014999 : -38223409) {
                     case -1811014999:
                        break;
                     case -38223409:
                        yield new String(new char[]{(char)(22106 ^ 22132)});
                     default:
                        throw null;
                  }
               }
               case 610615430 -> {
                  yield "";
                  switch (2065418431) {
                     case 2065418431:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
            String var2 = new String(
                  new char[]{
                     (char)(9760 ^ 9736),
                     (char)(20935 ^ 20984),
                     (char)('錽' ^ '錇'),
                     (char)('鼑' ^ '鼹'),
                     (char)('门' ^ '闗'),
                     (char)(24874 ^ 24854),
                     (char)(9841 ^ 9808),
                     (char)(24280 ^ 24195),
                     (char)('\ue4d6' ^ '\ue48a'),
                     (char)('띝' ^ '뜭'),
                     (char)('쟜' ^ '잧'),
                     (char)(10995 ^ 10943),
                     (char)('텘' ^ '턥'),
                     (char)(11291 ^ 11335),
                     (char)('茥' ^ '荕'),
                     (char)(24953 ^ 24834),
                     (char)('\ue806' ^ '\ue848'),
                     (char)(7426 ^ 7551),
                     (char)('쌃' ^ '썜'),
                     (char)(15851 ^ 15812),
                     (char)('겜' ^ '곜')
                  }
               )
               + var1
               + _str_ff70b9(23, 1411108585);
            String var4 = Pattern.quote(var0);
            return var2
               + var4
               + new String(
                  new char[]{
                     (char)(30618 ^ 30642),
                     (char)(22878 ^ 22881),
                     (char)('엓' ^ '엲'),
                     (char)(24215 ^ 24268),
                     (char)('켵' ^ '콩'),
                     (char)('\ue0e7' ^ '\ue097'),
                     (char)('輒' ^ '轩'),
                     (char)('鲱' ^ '鳽'),
                     (char)(26013 ^ 26080),
                     (char)('\uda96' ^ '\udaca'),
                     (char)(5011 ^ 5091),
                     (char)('\ue167' ^ '\ue11c'),
                     (char)(20656 ^ 20734),
                     (char)(20000 ^ 20061),
                     (char)(10714 ^ 10629),
                     (char)('ꊌ' ^ 'ꊣ')
                  }
               )
               + var1
               + _str_ff70b9(24, -1210822310);
         default:
            throw null;
      }
   }

   private static ToIntFunction _jvm_bridge_32() {
      return String::length;
   }

   private static Function _jvm_bridge_33() {
      return var0 -> _native_api_31(var0);
   }

   private static UnaryOperator _jvm_bridge_34(SetupPlaceholders var0) {
      return var1 -> this._native_api_30(var1);
   }

   private static void _native_clinit_35() {
      _c_537065 = new String[31];
      _b_87f3a0 = new byte[31][];
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _sec_331a4e();
   }

   private static void _jvm_bridge_36(SetupPlaceholders var0, JsonObject var1, String var2, String var3, String var4) {
      var0.update(var1, var2, var3, var4);
   }

   private static JsonArray _jvm_bridge_37(JsonObject var0, String var1) {
      return var0.getAsJsonArray(var1);
   }

   private static Iterator _jvm_bridge_38(JsonArray var0) {
      return var0.iterator();
   }

   private static JsonObject _jvm_bridge_39(JsonElement var0) {
      return var0.getAsJsonObject();
   }

   private static boolean _jvm_bridge_40(JsonObject var0, String var1) {
      return var0.has(var1);
   }

   private static boolean _jvm_bridge_41(JsonObject var0, String var1) {
      return var0.has(var1);
   }

   private static JsonObject _jvm_bridge_42(JsonObject var0, String var1) {
      return var0.getAsJsonObject(var1);
   }

   private static JsonElement _jvm_bridge_43(JsonObject var0, String var1) {
      return var0.get(var1);
   }

   private static boolean _jvm_bridge_44(JsonElement var0) {
      return var0.isJsonPrimitive();
   }

   private static JsonElement _jvm_bridge_45(JsonObject var0, String var1) {
      return var0.get(var1);
   }

   private static String _jvm_bridge_46(JsonElement var0) {
      return var0.getAsString();
   }

   private static String _jvm_bridge_47(JsonElement var0) {
      return var0.getAsString();
   }

   private static SetupPlaceholders.Site _jvm_bridge_48(String var0) {
      return SetupPlaceholders.Site.parse(var0);
   }

   private static String _jvm_bridge_49(String var0) {
      return plain(var0);
   }

   private static boolean _jvm_bridge_50(String var0) {
      return literal(var0);
   }

   private static SetupPlaceholders.Site _jvm_bridge_51(String var0) {
      return SetupPlaceholders.Site.parse(var0);
   }

   private static void _jvm_bridge_52(SetupPlaceholders var0, String var1, String var2) {
      var0.replace(var1, var2);
   }

   private static void _jvm_bridge_53(SetupPlaceholders var0, String var1, String var2) {
      var0.replace(var1, var2);
   }

   private static void _jvm_bridge_54(SetupPlaceholders var0, String var1, String var2) {
      var0.replace(var1, var2);
   }

   private static void _jvm_bridge_55(SetupPlaceholders var0, String var1, String var2) {
      var0.replace(var1, var2);
   }

   private static void _jvm_bridge_56(SetupPlaceholders var0, Map var1, String var2, String var3) {
      var0.setDerived(var1, var2, var3);
   }

   private static void _jvm_bridge_57(SetupPlaceholders var0, Map var1, String var2, String var3) {
      var0.setDerived(var1, var2, var3);
   }

   private static void _jvm_bridge_58(SetupPlaceholders var0, Map var1, String var2, String var3) {
      var0.setDerived(var1, var2, var3);
   }

   private static void _jvm_bridge_59(SetupPlaceholders var0, Map var1, String var2, String var3) {
      var0.setDerived(var1, var2, var3);
   }

   private static String _jvm_bridge_60(String var0) {
      return plain(var0);
   }

   private static void _jvm_bridge_61(SetupPlaceholders var0, Map var1, String var2, String var3) {
      var0.setDerived(var1, var2, var3);
   }

   private static String _jvm_bridge_62(String var0) {
      return plain(var0);
   }

   private static boolean _jvm_bridge_63(String var0) {
      return literal(var0);
   }

   private static String _jvm_bridge_64(String var0) {
      return plain(var0);
   }

   private static void _jvm_bridge_65(SetupPlaceholders var0, String var1, String var2) {
      var0.replace(var1, var2);
   }

   private static void _jvm_bridge_66(SetupPlaceholders var0, Map var1, String var2, String var3) {
      var0.setDerived(var1, var2, var3);
   }

   private static String _jvm_bridge_67(String var0) {
      return plain(var0);
   }

   private static boolean _jvm_bridge_68(String var0) {
      return literal(var0);
   }

   private static void _jvm_bridge_69(SetupPlaceholders var0, String var1, String var2) {
      var0.replace(var1, var2);
   }

   private static String _jvm_bridge_70(String var0) {
      return plain(var0);
   }

   private static boolean _jvm_bridge_71(String var0) {
      return literal(var0);
   }

   private static void _jvm_bridge_72(SetupPlaceholders var0, String var1, String var2) {
      var0.replace(var1, var2);
   }

   private static void _jvm_bridge_73(SetupPlaceholders var0, Map var1, String var2, String var3) {
      var0.setDerived(var1, var2, var3);
   }

   private static void _jvm_bridge_74(SetupPlaceholders var0, Map var1, String var2, String var3) {
      var0.setDerived(var1, var2, var3);
   }

   private static void _jvm_bridge_75(SetupPlaceholders var0, Map var1, String var2, String var3) {
      var0.setDerived(var1, var2, var3);
   }

   private static String _jvm_bridge_76(String var0) {
      return plain(var0);
   }

   private static boolean _jvm_bridge_77(String var0) {
      return literal(var0);
   }

   private static String _jvm_bridge_78(String var0) {
      return plain(var0);
   }

   private static void _jvm_bridge_79(SetupPlaceholders var0, String var1, String var2) {
      var0.replace(var1, var2);
   }

   private static Pattern _jvm_bridge_80(SetupPlaceholders var0) {
      return var0.replacementPattern();
   }

   private static Iterator _jvm_bridge_81(JsonArray var0) {
      return var0.iterator();
   }

   private static JsonObject _jvm_bridge_82(JsonElement var0) {
      return var0.getAsJsonObject();
   }

   private static boolean _jvm_bridge_83(JsonObject var0, String var1) {
      return var0.has(var1);
   }

   private static JsonElement _jvm_bridge_84(JsonObject var0, String var1) {
      return var0.get(var1);
   }

   private static String _jvm_bridge_85(JsonElement var0) {
      return var0.getAsString();
   }

   private static boolean _jvm_bridge_86(JsonObject var0, String var1) {
      return var0.has(var1);
   }

   private static JsonObject _jvm_bridge_87(JsonObject var0, String var1) {
      return var0.getAsJsonObject(var1);
   }

   private static Set _jvm_bridge_88(JsonObject var0) {
      return var0.entrySet();
   }

   private static boolean _jvm_bridge_89(JsonElement var0) {
      return var0.isJsonPrimitive();
   }

   private static JsonPrimitive _jvm_bridge_90(JsonElement var0) {
      return var0.getAsJsonPrimitive();
   }

   private static boolean _jvm_bridge_91(JsonPrimitive var0) {
      return var0.isString();
   }

   private static String _jvm_bridge_92(JsonElement var0) {
      return var0.getAsString();
   }

   private static String _jvm_bridge_93(SetupPlaceholders var0, String var1, Pattern var2) {
      return var0.rewrite(var1, var2);
   }

   private static void _jvm_bridge_94(JsonObject var0, String var1, String var2) {
      var0.addProperty(var1, var2);
   }

   private static void _jvm_bridge_95(JsonObject var0, String var1, String var2) {
      var0.addProperty(var1, var2);
   }

   private static void _jvm_bridge_96(JsonObject var0, String var1, JsonElement var2) {
      var0.add(var1, var2);
   }

   private static void _jvm_bridge_97(JsonObject var0, String var1, String var2) {
      var0.addProperty(var1, var2);
   }

   private static void _jvm_bridge_98(JsonObject var0, String var1, String var2) {
      var0.addProperty(var1, var2);
   }

   private static void _jvm_bridge_99(JsonObject var0, String var1, String var2) {
      var0.addProperty(var1, var2);
   }

   private static void _jvm_bridge_100(JsonObject var0, String var1, JsonElement var2) {
      var0.add(var1, var2);
   }

   private static void _jvm_bridge_101(JsonArray var0, JsonElement var1) {
      var0.add(var1);
   }

   private static String _jvm_bridge_102(String var0) {
      return plain(var0);
   }

   private static boolean _jvm_bridge_103(String var0) {
      return literal(var0);
   }

   private static String _jvm_bridge_104(String var0, String var1) {
      return FormattedText.retarget(var0, var1);
   }

   private static String _jvm_bridge_105(String var0) {
      return FormattedText.plain(var0);
   }

   private static boolean _jvm_bridge_106(String var0) {
      return literal(var0);
   }

   private static ToIntFunction _jvm_bridge_107() {
      return _lambda_bridge_11();
   }

   private static Function _jvm_bridge_108() {
      return _lambda_bridge_12();
   }

   private static UnaryOperator _jvm_bridge_109(SetupPlaceholders var0) {
      return _lambda_bridge_13(var0);
   }

   private static String _jvm_bridge_110(String var0, Pattern var1, UnaryOperator var2) {
      return FormattedText.rewrite(var0, var1, var2);
   }

   static record Site(String host, String url) {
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
      private static String[] _c_21604c;
      private static byte[][] _b_9f0736;

      static SetupPlaceholders.Site parse(String var0) {
         return _native_api_11(var0);
      }

      @Override
      public final String toString() {
         return this._native_api_12();
      }

      @Override
      public final int hashCode() {
         return this._native_api_13();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_14(var1);
      }

      public String host() {
         return this._native_api_15();
      }

      public String url() {
         return this._native_api_16();
      }

      private static void _sec_769004() {
      }

      static {
         _native_clinit_17();
      }

      private static String _str_98838c(int var0, int var1) {
         String var2 = _c_21604c[var0];
         switch (var2 != null ? -2095664728 : 68650300) {
            case -2095664728:
               return var2;
            case 68650300:
               byte[] var3 = _b_9f0736[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -33,
                  1,
                  -126,
                  118,
                  64,
                  30,
                  99,
                  47,
                  67,
                  -102,
                  -6,
                  120,
                  -77,
                  123,
                  104,
                  -63,
                  -58,
                  -112,
                  88,
                  11,
                  31,
                  -14,
                  -57,
                  61,
                  -71,
                  -26,
                  113,
                  -85,
                  -48,
                  -10,
                  -41,
                  10
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 1086362776 : 1161080805) {
                     case 1086362776:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-1476535578) {
                           case -1476535578:
                              continue;
                           default:
                              throw null;
                        }
                     case 1161080805:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_21604c[var0] = var7;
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
         _b_9f0736[0] = new byte[]{76, -13, -86, 47, -91, -69, 86, 43, -120, 36, -124, 50, 39, -103, 7, -101};
         _b_9f0736[1] = new byte[]{15, 56, -128, -24, -117, 105, 58, -18};
         _b_9f0736[2] = new byte[]{32};
         _b_9f0736[3] = new byte[]{
            55,
            -126,
            -75,
            105,
            -88,
            -70,
            84,
            59,
            -86,
            4,
            -52,
            82,
            91,
            -48,
            95,
            -47,
            47,
            12,
            111,
            28,
            -10,
            103,
            -16,
            46,
            -95,
            40,
            38,
            -47,
            92,
            57,
            -80,
            112,
            82,
            -50,
            -28,
            -4,
            -87,
            -127,
            84,
            53,
            -85,
            61,
            -52,
            80,
            91,
            -43,
            -75,
            75
         };
         _b_9f0736[4] = new byte[]{41, -58, 119, 87, -64, -111, -120, 80, -63, 76};
         _b_9f0736[5] = new byte[]{-68, -20, -78, 58, 61};
         _b_9f0736[6] = new byte[]{75, 108, -21, -42, -105, 102, 1, -125, -104, -84, -98, -39, 125, 7};
         _b_9f0736[7] = new byte[]{17, 89, 51, 60, -106, 66, -122, 101, -115, -41, 90, 60, 97, 43, -39, -101, 70, -49, -4, 65, -45, -66, 112, 123};
         _b_9f0736[8] = new byte[]{-22, -36, 11, -126, 54, -47, -4, -39, 43};
         _b_9f0736[9] = new byte[]{90, 21, 84, -20, -118, 7, -74};
         _b_9f0736[10] = new byte[]{-3, -72, -118, 73, 118};
         _b_9f0736[11] = new byte[]{-17, -32, -43, -94, 112, -2};
      }

      private static SetupPlaceholders.Site _native_api_11(String var0) {
         if ((1745 * 1746 & 1) != 0) {
            throw null;
         } else {
            String var1 = var0.matches(_str_98838c(0, 1883360699)) ? var0 : _str_98838c(1, -294236744) + var0;

            try {
               URI var2 = URI.create(var1);
               String var3 = var2.getRawAuthority();
               if (var3 != null && !var3.isBlank() && !var3.contains(_str_98838c(2, 1278189503))) {
                  String var4 = var3.replaceFirst(_str_98838c(4, 144505054), "").replaceFirst(_str_98838c(5, 1733603673), "");
                  return new SetupPlaceholders.Site(var4, var1);
               } else {
                  throw new IllegalArgumentException(_str_98838c(3, -1427694024) + var0);
               }
            } catch (IllegalArgumentException var6) {
               throw new IllegalArgumentException(_str_98838c(3, -1427694024) + var0, var6);
            }
         }
      }

      private String _native_api_12() {
         switch ((2578 * 2579 & 1) != 0 ? 732401759 : -1595057015) {
            case -1595057015:
               return _jvm_bridge_18(this);
            case 732401759:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_13() {
         switch ((4696 * 4697 & 1) != 0 ? -810587949 : -6562160) {
            case -810587949:
               throw null;
            case -6562160:
               return _jvm_bridge_19(this);
            default:
               throw null;
         }
      }

      private boolean _native_api_14(Object var1) {
         switch ((6828 * 6829 & 1) != 0 ? -1879458454 : 762904559) {
            case -1879458454:
               throw null;
            case 762904559:
               return _jvm_bridge_20(this, var1);
            default:
               throw null;
         }
      }

      private String _native_api_15() {
         switch ((7284 * 7285 & 1) != 0 ? 1083600347 : 494835574) {
            case 494835574:
               return this.host;
            case 1083600347:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_16() {
         switch ((1031 * 1032 & 1) != 0 ? 1280517581 : -113340571) {
            case -113340571:
               return this.url;
            case 1280517581:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_17() {
         _c_21604c = new String[12];
         _b_9f0736 = new byte[12][];
         _str_chunk_0();
         _sec_769004();
      }

      private static String _jvm_bridge_18(SetupPlaceholders.Site var0) {
         return ("SetupPlaceholders.Site[host=" + (var0).host() + ", url=" + (var0).url() + "]");
      }

      private static int _jvm_bridge_19(SetupPlaceholders.Site var0) {
         return java.util.Objects.hash((var0).host(), (var0).url());
      }

      private static boolean _jvm_bridge_20(SetupPlaceholders.Site var0, Object var1) {
         return ((var1) instanceof SetupPlaceholders.Site _o && java.util.Objects.equals((var0).host(), _o.host()) && java.util.Objects.equals((var0).url(), _o.url()));
      }
   }
}
