package jr.cutrope.core;

public class validatePassword {
    public static boolean validSize(String pass){
        return pass.length()>=8;
    }

    public static boolean hasMayus(String pass){
        return hasMayus(pass.toCharArray(), 0);
    }

    public static boolean hasMayus(char[] pass, int p){
        if(p==pass.length){
            return false;
        }
        if(Character.isUpperCase(pass[p])){
            return true;
        }else{
            return hasMayus(pass, p+1);
        }
    }

    public static boolean hasMinus(String pass){
        return hasMinus(pass.toCharArray(), 0);
    }

    public static boolean hasMinus(char[] pass, int p){
        if(p==pass.length){
            return false;
        }
        if(Character.isLowerCase(pass[p])){
            return true;
        }else{
            return hasMinus(pass, p+1);
        }
    }

    public static boolean hasDigit(String pass){
        for (char c : pass.toCharArray()){
            if(Character.isDigit(c)){
                return true;
            }
        }
        return false;
    }


    public static boolean hasSymbol(String pass){
        for(char c : pass.toCharArray()){
            if(!Character.isLetterOrDigit(c)){
                return true;
            }
        }
        return false;
    }


}
