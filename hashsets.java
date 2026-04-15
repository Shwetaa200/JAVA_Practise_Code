import java.util.HashSet;

class hashsets
{
    public static void main(String[] args)
    {
        HashSet<String> st = new HashSet<>();

        st.add("A");
        st.add("B");
        st.add("C");
        st.add("A");  // duplicate (will not be added)

        System.out.println(st);

        // remove
        st.remove("B");
        System.out.println(st);
    }
}