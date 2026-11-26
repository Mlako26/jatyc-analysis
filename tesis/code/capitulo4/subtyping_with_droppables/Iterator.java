import jatyc.lib.*;

@Typestate("Iterator")
public interface Iterator {
  public boolean hasNext();
  public @Nullable Object next();
}
