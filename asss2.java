package asssss;

public class one {//  {
    

	class Hello {
	    public void display() {
	        System.out.println("Hello! Dynamic Class Loading Successful.");
	    }
	}

	// Main class
	public class DynamicClassLoaderDemo {
	    public static void main(String[] args) {
	        try {
	            // Load class dynamically
	            Class<?> cls = Class.forName("Hello");

	            // Create object of the loaded class
	            Object obj = cls.getDeclaredConstructor().newInstance();

	            // Call method using reflection
	            java.lang.reflect.Method method = cls.getMethod("display");
	            method.invoke(obj);

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}


}

