import java.util.ArrayList;
import java.util.Scanner;

        class Track {
            String title;
            String artist;
            int duration;
            String style;

            public Track(String title, String artist, int duration, String style) {
                this.title = title;
                this.artist = artist;
                this.duration = duration;
                this.style = style;
            }

            public void printInfo() {
                System.out.println("Трек: " + title + " - " + artist + " | Стиль: " + style + " | Длительность: " + duration + " сек.");
            }
        }

        class RockTrack extends Track {
            boolean hasGuitarSolo;

            public RockTrack(String title, String artist, int duration, boolean hasGuitarSolo) {
                super(title, artist, duration, "Rock");
                this.hasGuitarSolo = hasGuitarSolo;
            }
        }


        class PopTrack extends Track {
            boolean isDanceable;

            public PopTrack(String title, String artist, int duration, boolean isDanceable) {
                super(title, artist, duration, "Pop");
                this.isDanceable = isDanceable;
            }
        }

        class RapTrack extends Track {
            int wordsPerMinute; // скорость читки

            public RapTrack(String title, String artist, int duration, int wordsPerMinute) {
                super(title, artist, duration, "Rap");
                this.wordsPerMinute = wordsPerMinute;
            }
        }

        class Disk {
            ArrayList<Track> tracks = new ArrayList<>();

            public void addTrack(Track track) {
                tracks.add(track);
            }

            public void showAllTracks() {
                for (int i = 0; i < tracks.size(); i++) {
                    tracks.get(i).printInfo();
                }
            }

            public int getTotalDuration() {
                int sum = 0;
                for (int i = 0; i < tracks.size(); i++) {
                    sum = sum + tracks.get(i).duration;
                }
                return sum;
            }

            public void sortByStyle() {
                for (int i = 0; i < tracks.size() - 1; i++) {
                    for (int j = 0; j < tracks.size() - i - 1; j++) {
                        Track track1 = tracks.get(j);
                        Track track2 = tracks.get(j + 1);

                        if (track1.style.compareTo(track2.style) > 0) {
                            tracks.set(j, track2);
                            tracks.set(j + 1, track1);
                        }
                    }
                }
            }

            public void findTracksByDuration(int minSeconds, int maxSeconds) {
                boolean found = false;
                for (int i = 0; i < tracks.size(); i++) {
                    Track t = tracks.get(i);
                    if (t.duration >= minSeconds && t.duration <= maxSeconds) {
                        t.printInfo();
                        found = true;
                    }
                }

                if (!found) {
                    System.out.println("Треков в таком диапазоне не найдено.");
                }
            }
        }

        public class Main {
            public static void main(String[] args) {
                Disk myDisk = new Disk();

                myDisk.addTrack(new RockTrack("Numb", "Linkin Park", 185, true));
                myDisk.addTrack(new PopTrack("Bad Guy", "Billie Eilish", 194, true));
                myDisk.addTrack(new RapTrack("Lose Yourself", "Eminem", 326, 110));
                myDisk.addTrack(new RockTrack("Smells Like Teen Spirit", "Nirvana", 301, true));
                myDisk.addTrack(new PopTrack("Blinding Lights", "The Weeknd", 200, true));

                System.out.println("--- Сборка записана на диск ---");
                myDisk.showAllTracks();

                int totalSec = myDisk.getTotalDuration();
                System.out.println("\nОбщая продолжительность диска: " + totalSec + " секунд.");

                System.out.println("\n--- Сортируем треки по стилю ---");
                myDisk.sortByStyle();
                myDisk.showAllTracks();

                Scanner scanner = new Scanner(System.in);
                System.out.println("\n--- Поиск треков по длине ---");
                System.out.print("Введите минимальную длину (в секундах): ");
                int min = scanner.nextInt();
                System.out.print("Введите максимальную длину (в секундах): ");
                int max = scanner.nextInt();

                System.out.println("Найденные треки:");
                myDisk.findTracksByDuration(min, max);
            }
        }


