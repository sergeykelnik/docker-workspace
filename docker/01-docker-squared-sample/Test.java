class Test {
    public static void main(String[] args) {
        System.out.println("Here is a input: "+args[0]);
		Integer number = Integer.parseInt(args[0]);
		
		for(int i=0; i<number; i++){
			System.out.println("Here is a result: "+i*i);
		}
    }
}