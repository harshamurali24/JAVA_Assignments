public class AnnotationExample {

    // Apply the custom annotation to a method
    @MyAnnotation(value = "Hello, Annotation!")
    public void myMethod() {
        System.out.println("myMethod is called.");
    }

    public static void main(String[] args) {
        AnnotationExample example = new AnnotationExample();
        example.myMethod();

        // Use reflection to check if the method has the annotation and retrieve its value
        try {
            MyAnnotation annotation = example.getClass()
                                             .getMethod("myMethod")
                                             .getAnnotation(MyAnnotation.class);
            if (annotation != null) {
                System.out.println("Annotation value: " + annotation.value());
            }
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }
    }
