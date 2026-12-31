import java.util.ArrayList;

public class Updater {
	private static ArrayList<Updatable> updatables;
	
	public static void Setup() {
		updatables = new ArrayList<Updatable>();
	}
	
	public static void Update() {
		for(Updatable u : updatables)
			u.Update();
	}
	
	public static void AddUpdatable(Updatable u) {
		updatables.add(u);
	}
	
	public static void RemoveUpdatable(Updatable u) {
		updatables.remove(u);
	}
}
