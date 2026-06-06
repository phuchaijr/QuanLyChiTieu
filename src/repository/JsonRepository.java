package repository;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import com.google.gson.Gson;
/**
 * Generic Repository sử dụng JSON để lưu/tải dữ liệu
 */
public class JsonRepository<T> {
	private final String filePath;
	private final Class<T> entityClass;
	private final Gson gson;
	public JsonRepository(String filePath, Class<T> entityClass) {
		this.filePath = filePath;
		this.entityClass = entityClass;
		this.gson = repository.GsonProvider.getGson();
		ensureDirectory();
	}
	private void ensureDirectory() {
		File directory = new File(new File(filePath).getParent());
		if (!directory.exists()) {
			directory.mkdirs();
		}
	}
	public void save(String id, T entity) {
		try {
			Map<String, Object> data = loadAllAsMap();
			data.put(id, entity);
			try (FileWriter writer = new FileWriter(filePath)) {
				gson.toJson(data, writer);
			}
		} catch (IOException e) {
			throw new RuntimeException("Lỗi khi lưu dữ liệu: " + e.getMessage(), e);
		}
	}
	public T findById(String id) {
		try {
			Map<String, Object> data = loadAllAsMap();
			Object obj = data.get(id);
			if (obj != null) {
				return gson.fromJson(gson.toJson(obj), entityClass);
			}
		} catch (IOException e) {
			System.err.println("Lỗi khi tìm dữ liệu: " + e.getMessage());
		}
		return null;
	}
	public void delete(String id) {
		try {
			Map<String, Object> data = loadAllAsMap();
			data.remove(id);
			try (FileWriter writer = new FileWriter(filePath)) {
				gson.toJson(data, writer);
			}
		} catch (IOException e) {
			throw new RuntimeException("Lỗi khi xóa dữ liệu: " + e.getMessage(), e);
		}
	}
	private Map<String, Object> loadAllAsMap() throws IOException {
		File file = new File(filePath);
		if (!file.exists()) {
			return new HashMap<>();
		}
		String content = new String(Files.readAllBytes(Paths.get(filePath)));
		if (content.trim().isEmpty()) {
			return new HashMap<>();
		}
		@SuppressWarnings("unchecked")
		Map<String, Object> data = gson.fromJson(content, Map.class);
		return data != null ? data : new HashMap<>();
	}
	public boolean exists(String id) {
		try {
			return loadAllAsMap().containsKey(id);
		} catch (IOException e) {
			return false;
		}
	}
}
