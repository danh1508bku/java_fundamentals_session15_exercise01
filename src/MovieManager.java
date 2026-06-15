import java.util.ArrayList;
import java.util.List;

public class MovieManager<T extends Movie> {
    private List<T> list;

    public MovieManager() {
        this.list = new ArrayList<>();
    }

    // 1. Thêm phim
    public void addMovie(T movie) {
        list.add(movie);
        System.out.println("Phim đã được thêm thành công.");
    }

    // 2. Xóa phim theo ID
    public boolean deleteMovie(int id) {
        for (T movie : list) {
            if (movie.getId() == id) {
                list.remove(movie);
                return true;
            }
        }
        return false;
    }

    // 3. Tìm phim theo ID (Hỗ trợ cho chức năng Sửa)
    public T findById(int id) {
        for (T movie : list) {
            if (movie.getId() == id) {
                return movie;
            }
        }
        return null;
    }

    // 4. Hiển thị danh sách phim
    public void displayAll() {
        if (list.isEmpty()) {
            System.out.println("Danh sách phim trống.");
            return;
        }
        System.out.println("Danh sách phim:");
        for (T movie : list) {
            System.out.println(movie);
        }
    }

    // 5. Tìm kiếm phim theo tên (Chứa từ khóa)
    public void searchByTitle(String title) {
        boolean found = false;
        for (T movie : list) {
            if (movie.getTitle().toLowerCase().contains(title.toLowerCase())) {
                System.out.println("Phim tìm thấy: " + movie);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy phim");
        }
    }

    // 6. Lọc phim theo rating tối thiểu
    public void filterByRating(double minRating) {
        System.out.println("Phim có rating lớn hơn " + minRating + ":");
        boolean found = false;
        for (T movie : list) {
            if (movie.getRating() > minRating) {
                System.out.println(movie);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không có bộ phim nào thỏa mãn điều kiện.");
        }
    }
}