
package session1;

class vowel_frequency {
    public static void main(String[] args) {
        String vowelStr = "Hello World, Welcome to Java Programming";
        System.out.println("The number of Vowels in "+vowelStr+" is :"+vowelCount(vowelStr));
    }

   public static int vowelCount(String str){
            int count=0;
            for(int i=0;i<str.length();i++){
                char ch= str.charAt(i);
                if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
                    count++;
                }
            }
            return count;
        }

}