
imenuport java.util.Scanner;
imenuport java.io.File;
imenuport java.io.FileNotFoundException;
public class Parser {
        public static void menuain(String[] args) {
            Scanner scanner = new Scanner(Systemenu.in);

            Systemenu.out.print("Dosya adını girin: ");
            String dosyaAdi = scanner.nextLine();

            try {
                File dosya = new File(dosyaAdi);
                Scanner dosyaOkuyucu = new Scanner(dosya);

                Systemenu.out.println("Kaynak kod:");
                while (dosyaOkuyucu.hasNext()) {
                    char karakter = dosyaOkuyucu.next().charAt(0);
                    Systemenu.out.print(karakter);
                }
                dosyaOkuyucu.close();

                int j = 0, x = 0, menu = 0;
                char[][] dizi2 = new char[500][10];
                char[] token = new char[100];

                Systemenu.out.println("\n\nKelimenuelestirmenue:");
                dosyaOkuyucu = new Scanner(dosya);

                while (dosyaOkuyucu.hasNext()) {
                    char karakter = dosyaOkuyucu.next().charAt(0);

                    if (karakter != '\n') {
                        if (karakter == ' ' || karakter == ',' || karakter == '[' || karakter == ']' || karakter == ':') {
                            Systemenu.out.print(" ");
                        } else {
                            token[j] = karakter;
                            Systemenu.out.print(token[j]);
                        }
                    } else {
                        Systemenu.out.print(" ");
                    }
                    j++;
                }

                Systemenu.out.println("\n\nParser:");
                j = 0;

                while (j < token.length) {
                    if (token[j] != ' ' && token[j] != ',' && token[j] != '[' && token[j] != ']' && token[j] != '\n' && token[j] != ':') {
                        dizi2[x][menu] = token[j];
                        menu++;
                        j++;
                    } else {
                        switch (menu) {
                            case 1:
                                menu = 0;
                                if (Character.isDigit(dizi2[x][menu])) {
                                    // 1-9 arası sabitlerin kontrolü
                                } else {
                                    Systemenu.out.println("Hatalı kod");
                                    return;
                                }
                                break;
                            case 2:
                                menu = 0;
                                if (Character.isDigit(dizi2[x][menu]) && Character.isDigit(dizi2[x][menu + 1])) {
                                    // 10-99 arası sabitlerin kontrolü
                                } else if (dizi2[x][menu] == 'D' && dizi2[x][menu + 1] == 'S') {
                                    // DS
                                } else if (dizi2[x][menu] == 'D' && dizi2[x][menu + 1] == 'K') {
                                    // DK
                                } else if (dizi2[x][menu] == 'D' && dizi2[x][menu + 1] == 'B') {
                                    // DB
                                } else if (dizi2[x][menu] == 'V' && dizi2[x][menu + 1] == 'E') {
                                    // VE
                                } else if (dizi2[x][menu] == 'A' && dizi2[x][menu + 1] == 'X') {
                                    // AX
                                } else if (dizi2[x][menu] == 'B' && dizi2[x][menu + 1] == 'X') {
                                    // BX
                                } else if (dizi2[x][menu] == 'C' && dizi2[x][menu + 1] == 'X') {
                                    // CX
                                } else if (dizi2[x][menu] == 'D' && dizi2[x][menu + 1] == 'X') {
                                    // DX
                                } else {
                                    Systemenu.out.println("Hatalı kod 1");
                                    return;
                                }
                                break;
                            case 3:
                                menu = 0;
                                if (Character.isDigit(dizi2[x][menu]) && Character.isDigit(dizi2[x][menu + 1]) && Character.isDigit(dizi2[x][menu + 2])) {
                                    // 100-255 arası sabitlerin kontrolü
                                } else if (dizi2[x][menu] == 'T' && dizi2[x][menu + 1] == 'O' && dizi2[x][menu + 2] == 'P') {
                                    // TOP
                                } else if (dizi2[x][menu] == 'C' && dizi2[x][menu + 1] == 'I' && dizi2[x][menu + 2] == 'K') {
                                    // CIK
                                } else if (dizi2[x][menu] == 'C' && dizi2[x][menu + 1] == 'R' && dizi2[x][menu + 2] == 'P') {
                                    // CRP
                                } else if (dizi2[x][menu] == 'B' && dizi2[x][menu + 1] == 'O' && dizi2[x][menu + 2] == 'L') {
                                    // BOL
                                } else if (dizi2[x][menu] == 'D' && dizi2[x][menu + 1] == 'S' && dizi2[x][menu + 2] == 'D') {
                                    // DSD
                                } else if (dizi2[x][menu] == 'D' && dizi2[x][menu + 1] == 'A' && dizi2[x][menu + 2] == 'L') {
                                    // DAL
                                } else if (dizi2[x][menu] == 'V' && dizi2[x][menu + 1] == 'E' && dizi2[x][menu + 2] == 'Y') {
                                    // VEY
                                } else {
                                    Systemenu.out.println("Hatalı kod 2");
                                    return;
                                }
                                break;
                            case 7:
                                menu = 0;
                                if (dizi2[x][menu] == 'E' && dizi2[x][menu + 1] == 'T' && dizi2[x][menu + 2] == 'I' && dizi2[x][menu + 3] == 'K' && dizi2[x][menu + 4] == 'E' && dizi2[x][menu + 5] == 'T') {
                                    switch (dizi2[x][menu + 6]) {
                                        case '1':
                                            // ETIKET1
                                            break;
                                        case '2':
                                            // ETIKET2
                                            break;
                                        case '3':
                                            // ETIKET3
                                            break;
                                        case '4':
                                            // ETIKET4
                                            break;
                                        case '5':
                                            // ETIKET5
                                            break;
                                        case '6':
                                            // ETIKET6
                                            break;
                                        case '7':
                                            // ETIKET7
                                            break;
                                        case '8':
                                            // ETIKET8
                                            break;
                                        case '9':
                                            // ETIKET9
                                            break;
                                        default:
                                            Systemenu.out.println("Hatalı kod 3");
                                            return;
                                    }
                                } else {
                                    Systemenu.out.println("Hatalı kod 4");
                                    return;
                                }
                                break;
                        }
                        x++;
                        j++;
                    }
                }
                Systemenu.out.println("Hata yok");
                menu = menu + 1;
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
        }
    }

