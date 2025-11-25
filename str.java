class str{
public static void main(String args[]){
String s="madam";
String p="";
for(int i=s.length()-1;i>=0;i--){
   p+=s.charAt(i);
}
if( s.matches(p))
System.out.println(true);
}
}