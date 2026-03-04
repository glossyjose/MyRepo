package stringprogram;

public class BufferBuilderDifference {

	public static void main(String[] args) {

        long start = System.currentTimeMillis();

        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < 100000; i++){
            sb.append("a");
        }
        
        long end = System.currentTimeMillis();
        System.out.println("Time taken by StringBuilder: " + (end - start));

	}

}
