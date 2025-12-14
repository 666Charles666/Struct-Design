/**
 * @Author: Zhang Rongchang
 * @StudentID: 202383930031  20109705
 * @Date: 2025/12/1
 * @Description: Campus navigation system based on Dijkstra's algorithm and Floyd's algorithm
 * @Version: 2.0 (updated the map and added the Dijkstra algorithm)
 * @Usage:
 * 1. Run the program.
 * 2. Input the starting point and destination.
 * 3. Choose the navigation method (Dijkstra or Floyd).
 * 4. View the shortest path and distance.
 * 5. Repeat as needed.
 * 6. Exit the system.
 */

import java.util.*;
import java.awt.*;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.util.List;

public class Main {

    private static final Scanner input = new Scanner(System.in);

    public static void SchoolMap() {
        System.out.print("==================================================================================================================================================================================\n" +
                "|   [West Canteen]            [Wenyuan]                 [Talent Apartments]                     [Staff Canteen]                    [School of Information / Meteorology / Geoscience]     [Gymnasium]               |\n" +
                "|   ┌─────────────┐         ┌────────────┐          ┌──────────────────────────────┐       ┌─────────────────────────────┐      ┌────────────────────┐         ┌────────────────┐                                   |\n" +
                "|   | New Canteen |         |            |          | Mechanical & Electrical Labs A/B/C/D |   | West Dorm 1-8             |      | Info College / Atmospheric Sciences | | Indoor Stadium |                        |\n" +
                "|   | Old Canteen |         |            |          | Research Center / Teaching Bldg      |   |                              |      | Mathematics & Physics College        | | (Green Roof)    |                   |\n" +
                "|   └─────────────┘         └────────────┘          └──────────────────────────────┘       └─────────────────────────────┘      └────────────────────┘         └────────────────┘                                   |\n" +
                "|                                                                                                                                                                                                                   |\n" +
                "|     [West Sports Field]         [Main Road (Information Avenue)]         [Library]                                   [Student Activity Center]                 [Administration Building]                          |\n" +
                "|     ┌─────────────────┐      ---------------------------      ┌───────────────────────────┐        ┌────────────────────┐      ┌──────────────────────────────┐                                                   |\n" +
                "|     | Tennis/Basketball |      Main road connects West-Mid-East | | Largest building on campus      |        | Student Clubs        |      | Teaching Buildings (1/2/3)         |                                 |\n" +
                "|     | Track & Field    |                                      | | Sunken Courtyard & Plaza         |        |                      |      | Labs / Classrooms / Offices       |                                   |\n" +
                "|     └─────────────────┘                                      └───────────────────────────┘        └────────────────────┘      └──────────────────────────────┘                                                    |\n" +
                "|                                                                                                                                                                                                                   |\n" +
                "|        [West Teaching Area]      [Linjiang Building]            [Central Dormitory Area]                             [Food Court]                      [Meteorological Valley]                                    |\n" +
                "|        ┌─────────┐             ┌─────────────┐              ┌─────────────────────────────────┐       ┌─────────────────┐      ┌──────────────┐                                                                   |\n" +
                "|        | Binjiang |             | Waterford College |        | East Dorm 1-11 Series             |       | Seafood Hall      |      | Delivery Center |                                                           |\n" +
                "|        | Lanjing  |             | Business School    |        |                                   |       | Restaurant Area    |      |              |                                                            |\n" +
                "|        └  Yuejiang ┘            └─────────────┘              └─────────────────────────────────┘       └─────────────────┘      └──────────────┘                                                                  |\n" +
                "|                                                                                                                                                                                                                   |\n" +
                "|                                            [Central Track Field]                         [South Gate / Metro Station]                                                                                             |\n" +
                "|                                            ┌───────────────────────┐                 ┌────────────────────────┐                                                                                                   |\n" +
                "|                                            | Gym / Art Gallery      |                 | Main Entrance & Metro Access |                                                                                            |\n" +
                "|                                            | Multi-sport Indoor Area |                 | Main Access Road         |                                                                                               |\n" +
                "|                                            └───────────────────────┘                 └────────────────────────┘                                                                                                   |\n" +
                "==================================================================================================================================================================================\n");
        System.out.printf("\nReturn to the previous menu: Enter 1\n");
    }


    public static void MainInterface() {
        System.out.printf("\t\t***************************************************\n\n");
        System.out.printf("\t\t*       Welcome to the Campus Navigation System       *\n\n");
        System.out.printf("\t\t***************************************************\n\n");
        System.out.printf("1: Scenic spot information\n");
        System.out.printf("2: Shortest path query\n");
        System.out.printf("3: View campus map\n");
        System.out.printf("4: About the developer\n");
        System.out.printf("5: Exit system\n");
    }

    // ==================== clear ====================
    public static void clear() throws AWTException {
        Robot r = new Robot();
        r.mousePress(InputEvent.BUTTON3_MASK);
        r.mouseRelease(InputEvent.BUTTON3_MASK);
        r.keyPress(KeyEvent.VK_CONTROL);
        r.keyPress(KeyEvent.VK_R);
        r.keyRelease(KeyEvent.VK_R);
        r.keyRelease(KeyEvent.VK_CONTROL);
        r.delay(100);
    }

    // ==================== producer ====================
    public static void Producer() {
        System.out.printf("**************************************************\n");
        System.out.printf("*                    Developer                    *\n");
        System.out.printf("*           Nanjing University of Information     *\n");
        System.out.printf("*                 Science & Technology            *\n");
        System.out.printf("*               Waterford Institute               *\n");
        System.out.printf("*                |   Zhang Rongchang   |          *\n");
        System.out.printf("**************************************************\n");
        System.out.println("Enter 1 to return.");
    }

    // ========== init value ==========
    public static void initGraph(int[][] mp, int n) {

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                mp[i][j] = (i == j ? 0 : INF);

        mp[0][1] = mp[1][0] = 33;
        mp[0][6] = mp[6][0] = 193;

        mp[1][2] = mp[2][1] = 615;

        mp[2][3] = mp[3][2] = 397;
        mp[2][7] = mp[7][2] = 264;

        mp[3][4] = mp[4][3] = 210;

        mp[4][5] = mp[5][4] = 692;

        mp[5][9] = mp[9][5] = 234;

        mp[6][10] = mp[10][6] = 237;

        mp[7][8] = mp[8][7] = 597;
        mp[7][12] = mp[12][7] = 93;
        mp[7][15] = mp[15][7] = 535;

        mp[8][9] = mp[9][8] = 636;

        mp[9][16] = mp[16][9] = 231;

        mp[10][11] = mp[11][10] = 97;

        mp[11][15] = mp[15][11] = 394;

        mp[15][12] = mp[12][15] = 193;

        mp[12][13] = mp[13][12] = 101;

        mp[13][14] = mp[14][13] = 199;

        mp[14][16] = mp[16][14] = 635;
    }


    public static final int INF = 99999;

    // ==================== Floyd path print ====================
    public static void PrintPathByFloyd(Graph graph, int start, int end, int n) {

        int[][] mp = new int[n][n];  //Shortest distance matrix
        int[][] nex = new int[n][n]; //Path Recovery Matrix

        initGraph(mp, n);

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                nex[i][j] = (mp[i][j] < INF && i != j) ? j : -1;

        for (int k = 0; k < n; k++)
            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++)
                    if (mp[i][k] + mp[k][j] < mp[i][j]) {
                        mp[i][j] = mp[i][k] + mp[k][j];
                        nex[i][j] = nex[i][k];
                    }

        if (mp[start][end] >= INF) {
            System.out.println("No path found.");
            return;
        }

        System.out.print("Shortest distance: " + mp[start][end] + " m\nPath: ");

        int cur = start;
        System.out.print(graph.vex[cur].name);
        while (cur != end) {
            cur = nex[cur][end];
            System.out.print(" -> " + graph.vex[cur].name);
        }
        System.out.println();
    }


    public static void Dijkstra(Graph graph, int start, int end, int n) {

        int[][] mp = new int[n][n];
        initGraph(mp, n);

        int[] dist = new int[n];
        int[] pre = new int[n];
        boolean[] vis = new boolean[n];

        Arrays.fill(dist, INF);
        Arrays.fill(pre, -1);
        dist[start] = 0;

        for (int i = 0; i < n; i++) {

            int u = -1, min = INF;

            for (int j = 0; j < n; j++)
                if (!vis[j] && dist[j] < min) {
                    min = dist[j];
                    u = j;
                }

            if (u == -1) break;
            vis[u] = true;

            for (int v = 0; v < n; v++) {
                if (mp[u][v] < INF && dist[v] > dist[u] + mp[u][v]) {
                    dist[v] = dist[u] + mp[u][v];
                    pre[v] = u;
                }
            }
        }

        if (dist[end] >= INF) {
            System.out.println("No reachable path!");
            return;
        }

        System.out.println("Shortest distance: " + dist[end] + " m");
        System.out.print("Path: ");

        List<Integer> path = new ArrayList<>();
        for (int cur = end; cur != -1; cur = pre[cur]) {
            path.add(cur);
        }
        Collections.reverse(path);

        for (int i = 0; i < path.size(); i++) {
            System.out.print(graph.vex[path.get(i)].name);
            if (i != path.size() - 1) System.out.print(" -> ");
        }
        System.out.println();
    }





    public static void main(String[] args) throws AWTException {

        Graph graph = new Graph();

        String[] vex_name = new String[]{
                "West Canteen", "Wenyuan", "Talent Apartments", "Staff Canteen",
                "teaching building", "Gymnasium",
                "West Sports Field", "Library", "Student Activity Center", "Administration Building",
                "West Teaching Area", "Linjiang Building", "Central Dormitory Area",
                "Food Court", "Meteorological Valley", "Central Track Field", "South Gate / Metro Station"
        };

        String[] vex_info = new String[]{
                "Main dining area of the west district (new & old canteen).",
                "Xiyuan Student Dormitory Area",
                "Teacher/visitor/overseas student apartment area.",
                "Staff dining hall, there's food is delicious.",
                "School of Information, Meteorology, Geoscience complex.",
                "Indoor stadium and sports facilities.",
                "Basketball, tennis, running track and sports area.",
                "Campus library and landmark building.",
                "Major student activity center.",
                "Administrative offices of the university.",
                "Teaching buildings such as Binjiang/Lanjing/Yuejiang.",
                "Linjiang classroom complex.",
                "Central dormitory area (red-roof buildings).",
                "Food court and restaurant area.",
                "Meteorological Valley with many shops.",
                "Large athletic field for events.",
                "Main entrance and metro access point."
        };

        int n = vex_name.length;

        for (int i = 0; i < n; i++) {
            graph.vex[i] = new Vertex(vex_name[i], vex_info[i]);
        }

        boolean flag_1 = true;

        while (true) {
            if (flag_1) MainInterface();
            int select = input.nextInt();

            if (select == 1) {
                clear();
                System.out.println("Campus Locations:");
                for (int i = 0; i < n; i++) {
                    System.out.println((i + 1) + ". " + graph.vex[i].name);
                }
                System.out.println((n + 1) + ". Return\nEnter number:");

                while (true) {
                    int num = input.nextInt();
                    if (num == n + 1) {
                        clear();
                        break;
                    } else if (num >= 1 && num <= n) {
                        System.out.println(graph.vex[num - 1].info);
                    } else {
                        System.out.println("Invalid input!");
                    }
                }
            }

            else if (select == 2) {
                clear();
                System.out.println("Campus Locations:");
                for (int i = 0; i < n; i++) {
                    System.out.println((i + 1) + "." + graph.vex[i].name);
                }
                System.out.println((n + 1) + ". Return");

                while (true) {
                    System.out.println("Enter start point number (1-" + n + ") or " + (n + 1) + " to return:");
                    int v0 = input.nextInt();
                    if (v0 == n + 1) {
                        clear();
                        break;
                    }
                    System.out.println("Enter destination point number (1-" + n + "):");
                    int v1 = input.nextInt();
                    if (v0 >= 1 && v0 <= n && v1 >= 1 && v1 <= n) {
                        System.out.println("Choose algorithm (1. Floyd  2. Dijkstra)");
                        System.out.println("Enter your choice (1-2):");
                        int select1 = input.nextInt();
                        if (select1 == 1) {
                            PrintPathByFloyd(graph, v0 - 1, v1 - 1, n);
                        } else if (select1 == 2) {
                            Dijkstra(graph, v0 - 1, v1 - 1, n);
                        }
                        else {
                            System.out.println("Invalid input!");
                        }

                    } else {
                        System.out.println("Out of range!");
                    }
                }
            }

            else if (select == 3) {
                clear();
                SchoolMap();
                if (input.nextInt() == 1) {
                    clear();
                }
            }

            else if (select == 4) {
                clear();
                Producer();
                if (input.nextInt() == 1) {
                    clear();
                }
            }

            else if (select == 5) {
                clear();
                break;
            }

            else {
                System.out.println("Invalid input!");
            }
        }
    }
}
