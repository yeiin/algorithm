import java.util.*;

class Solution {

    // 두 지점 사이의 직선 경로를 확인한다.
    public boolean checkLine(
            char[][] map, int x, int y, int tx, int ty, char node) {

        int dx = Integer.compare(tx, x);
        int dy = Integer.compare(ty, y);

        while (true) {
            // 지나갈 수 없거나
            if (map[x][y] == '*') return false;

            //다른 사천성에 막혀있으면 지나갈 수 없다.
            if (map[x][y] != '.' && map[x][y] != node) {
                return false;
            }

            if (x == tx && y == ty) return true;

            x += dx;
            y += dy;
        }
    }

    public boolean canConnect(
            char[][] map, int[] first, int[] second, char node) {

        int a = first[0];
        int b = first[1];
        int c = second[0];
        int d = second[1];

        // 한번만 꺾을 수 있으므로 해당 사천성이 연결되려면
        // (a, b) (c, d) 일 경우에 a->c + b->d 또는 b->d + a->c가 막히는 지점없이 가능해야한다.

        //a->c + b->d
        if (checkLine(map, a, b, c, b, node)
                && checkLine(map, c, b, c, d, node)) {
            return true;
        }

        //b->d + a->c
        return checkLine(map, a, b, a, d, node)
                && checkLine(map, a, d, c, d, node);
    }

    public String solution(int m, int n, String[] board) {
        StringBuilder answer = new StringBuilder();

        // board에 원소들의 set을 구한다.
        // 탐색을 위해서 board -> char[][] 으로 선언한다.
        char[][] map = new char[m][n];
        Set<Character> set = new TreeSet<>();

        Map<Character, List<int[]>> nodes = new HashMap<>();

        for (int i = 0; i < m; i++) {
            map[i] = board[i].toCharArray();

            for (int j = 0; j < n; j++) {
                char tile = map[i][j];

                if (tile == '.' || tile == '*') continue;
                set.add(tile);

                if (!nodes.containsKey(tile)) {
                    nodes.put(tile, new ArrayList<>());
                }

                nodes.get(tile).add(new int[]{i, j});
            }
        }

        // 가능한 타일을 알파벳 순으로 탐색한다.
        List<Character> tiles = new ArrayList<>(set);

        while (!tiles.isEmpty()) {
            boolean removed = false;

            for (int i = 0; i < tiles.size(); i++) {
                char node = tiles.get(i);

                int[] first = nodes.get(node).get(0);
                int[] second = nodes.get(node).get(1);

                if (!canConnect(map, first, second, node)) {
                    continue;
                }

                map[first[0]][first[1]] = '.';
                map[second[0]][second[1]] = '.';

                answer.append(node);
                tiles.remove(i);
                removed = true;

                // 제거 후 앞선 알파벳도 연결 가능해질 수 있으므로 처음부터 확인한다.
                break;
            }

            // 남은 타일 중 제거 가능한 타일이 없으면 IMPOSSIBLE을 return 한다.
            if (!removed) {
                return "IMPOSSIBLE";
            }
        }

        return answer.toString();
    }
}