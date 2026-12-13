// public class RemoveDuplicate { 
//     public static void removeDuplicates(String str, int idx, StringBuilder newstr, boolean[] map) { 
//         if(idx == str.length()) { 
//             System.out.println(newstr); 
//             return; 
//         } 
        
//         char currChar = str.charAt(idx); 
        
//         // If the character is already present in our map
//         if(map[currChar - 'a'] == true) { 
//             removeDuplicates(str, idx + 1, newstr, map); 
//         } else { 
//             map[currChar - 'a'] = true; // Mark character as visited
//             removeDuplicates(str, idx + 1, newstr.append(currChar), map); 
//         } 
//     } 

//     public static void main(String[] args) { 
//         String str = "apnacollege"; 
        
//         // Note: new StringBuilder() starts empty, and map is size 26 for 'a'-'z'
//         removeDuplicates(str, 0, new StringBuilder(""), new boolean[26]); 
//     } 
// }

