import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public static void main(String[] args) {
        MovieManager<Movie> manager = new MovieManager<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nChọn chức năng:");
            System.out.println("1. Thêm phim");
            System.out.println("2. Xóa phim");
            System.out.println("3. Sửa phim");
            System.out.println("4. Hiển thị phim");
            System.out.println("5. Tìm kiếm phim theo tên");
            System.out.println("6. Lọc phim theo rating");
            System.out.println("7. Thoát");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng chỉ nhập số từ 1 đến 7!");
                continue;
            }

            switch (choice) {
                case 1: // Thêm phim mới
                    try {
                        System.out.println("Nhập ID phim:");
                        int id = Integer.parseInt(scanner.nextLine());

                        System.out.println("Nhập tiêu đề phim:");
                        String title = scanner.nextLine();

                        System.out.println("Nhập đạo diễn:");
                        String director = scanner.nextLine();

                        System.out.println("Nhập ngày phát hành (dd-MM-yyyy):");
                        LocalDate releaseDate = LocalDate.parse(scanner.nextLine(), formatter);

                        System.out.println("Nhập rating:");
                        double rating = Double.parseDouble(scanner.nextLine());

                        Movie newMovie = new Movie(id, title, director, releaseDate, rating);
                        manager.addMovie(newMovie);
                    } catch (NumberFormatException e) {
                        System.out.println("Lỗi: ID hoặc Rating phải là số hợp lệ!");
                    } catch (DateTimeParseException e) {
                        System.out.println("Lỗi: Định dạng ngày tháng không đúng (dd-MM-yyyy)!");
                    }
                    break;

                case 2: // Xóa phim
                    try {
                        System.out.println("Nhập ID phim cần xóa:");
                        int idDelete = Integer.parseInt(scanner.nextLine());
                        if (manager.deleteMovie(idDelete)) {
                            System.out.println("Phim đã được xóa thành công.");
                        } else {
                            System.out.println("Không tìm thấy phim muốn xóa !");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Lỗi: ID phải là số nguyên!");
                    }
                    break;

                case 3: // Sửa phim
                    try {
                        System.out.println("Mời nhập id phim muốn sửa :");
                        int idEdit = Integer.parseInt(scanner.nextLine());
                        Movie movieEdit = manager.findById(idEdit);

                        if (movieEdit != null) {
                            System.out.println("Nhập tiêu đề phim:");
                            movieEdit.setTitle(scanner.nextLine());

                            System.out.println("Nhập đạo diễn:");
                            movieEdit.setDirector(scanner.nextLine());

                            System.out.println("Nhập ngày phát hành (dd-MM-yyyy):");
                            movieEdit.setReleaseDate(LocalDate.parse(scanner.nextLine(), formatter));

                            System.out.println("Nhập rating:");
                            movieEdit.setRating(Double.parseDouble(scanner.nextLine()));

                            System.out.println("Cập nhật phim thành công !");
                        } else {
                            System.out.println("Không tìm thấy phim với id = " + idEdit);
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Lỗi: ID hoặc Rating nhập vào không hợp lệ!");
                    } catch (DateTimeParseException e) {
                        System.out.println("Lỗi: Định dạng ngày tháng phải là dd-MM-yyyy!");
                    }
                    break;

                case 4: // Hiển thị phim
                    manager.displayAll();
                    break;

                case 5: // Tìm kiếm phim theo tên
                    System.out.println("Nhập tiêu đề phim để tìm kiếm:");
                    String searchTitle = scanner.nextLine();
                    manager.searchByTitle(searchTitle);
                    break;

                case 6: // Lọc phim theo rating
                    try {
                        System.out.println("Nhập rating tối thiểu để lọc:");
                        double minRating = Double.parseDouble(scanner.nextLine());
                        manager.filterByRating(minRating);
                    } catch (NumberFormatException e) {
                        System.out.println("Lỗi: Rating lọc phải là một số thực!");
                    }
                    break;

                case 7: // Thoát
                    System.out.println("Đang dừng chương trình...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại!");
            }
        }
    }
}