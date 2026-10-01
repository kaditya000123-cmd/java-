// //given a route containing 4 direction (E,W,N,S),find the shortest path to reach destination
// // WNEENESENNN

// public class ShortestPath {
//     public static float getshortestpart(String path) {
//         int x = 0, y = 0;

//         for (int i = 0; i < path.length(); i++) {
//             char direction = Character.toLowerCase(path.charAt(i));

//             if (direction == 's') {
//                 y--;
//             } else if (direction == 'n') {
//                 y++;
//             } else if (direction == 'w') {
//                 x--;
//             } else if (direction == 'e') {
//                 x++;
//             }
//         }

//         int x2 = x * x;
//         int y2 = y * y;

//         return (float) Math.sqrt(x2 + y2);
//     }

//     public static void main(String[] args) {
//         String path = "WNEENESENNN";
//         System.out.println(getshortestpart(path));
//     }
// }

// //ans 

