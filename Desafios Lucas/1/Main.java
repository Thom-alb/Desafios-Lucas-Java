
public class Main{
//função para retornar um numero inteiro aleatorio até 10

public static int getRandomInt(){
	return (int)(Math.random() * 10);
}
//função que retorna algum numero inteiro aleatorio exceto o numero inteiro passaod como paramentro

public static int getRandomIntExcept(int num){
	 int r = getRandomInt();
	// if(num == r){ return getRandomIntExcept(num); }
	 //return r; 
	 return r ==  num ? getRandomIntExcept(num) : r ;
}
	public static void main (String[] args){
	System.out.println(getRandomInt());
	System.out.println(getRandomIntExcept(5));
	
	}
}