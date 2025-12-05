import dao.*;
import dto.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class TestDAO {

    public static void main(String[] args) throws Exception {

        // =======================
        // 1) UserDAO 테스트
        // =======================
        UserDAO userDAO = new UserDAO();

        System.out.println("=== 회원가입 테스트 ===");
        UserDTO newUser = new UserDTO("user1", "1234", "홍길동", "student", null);
        boolean inserted = userDAO.insertUser(newUser);
        System.out.println("회원가입 성공? " + inserted);

        System.out.println("=== 로그인 테스트 ===");
        UserDTO loginUser = userDAO.login("user1", "1234");
        System.out.println("로그인 결과: " + loginUser);


        // =======================
        // 2) 식당 조회
        // =======================
        RestaurantDAO restDAO = new RestaurantDAO();
        System.out.println("=== 식당 목록 조회 ===");
        List<RestaurantDTO> restList = restDAO.getAllRestaurants();
        restList.forEach(r -> System.out.println(r.getRestaurantId() + " | " + r.getName()));


        // =======================
        // 3) 메뉴 조회
        // =======================
        MenuDAO menuDAO = new MenuDAO();
        System.out.println("=== 식당 1번 메뉴 조회 ===");
        List<MenuDTO> menus = menuDAO.getMenusByRestaurant(1);
        menus.forEach(m -> System.out.println(m.getMenuName()));


        // =======================
        // 4) 메뉴 가격 조회
        // =======================
        PriceDAO priceDAO = new PriceDAO();
        System.out.println("=== 메뉴 1번 가격 조회 ===");
        PriceDTO price = priceDAO.getPriceByMenuId(1);
        System.out.println("가격: " + (price != null ? price.getPrice() : "없음"));


        // =======================
        // 5) 스케줄 조회
        // =======================
        MenuScheduleDAO scheduleDAO = new MenuScheduleDAO();
        System.out.println("=== 월요일 / 점심 스케줄 조회 ===");
        List<MenuScheduleDTO> schedules = scheduleDAO.getSchedule(1, "2025-12-05");
        System.out.println(schedules);



        // =======================
        // 6) 쿠폰 조회 및 사용
        // =======================
        CouponDAO couponDAO = new CouponDAO();
        System.out.println("=== user1의 쿠폰 조회 ===");
        List<CouponDTO> coupons = couponDAO.getCouponsByUser("user1");
        coupons.forEach(c -> System.out.println(c.getCouponId() + " | " + c.getDiscount()));

        if (!coupons.isEmpty()) {
            System.out.println("=== 첫 번째 쿠폰 사용 ===");
            boolean used = couponDAO.useCoupon(coupons.get(0).getCouponId());
            System.out.println("쿠폰 사용 성공? " + used);
        }


        // =======================
        // 7) 결제 기록 저장
        // =======================
        PaymentDAO paymentDAO = new PaymentDAO();
        PaymentHistoryDTO pay = new PaymentHistoryDTO(0, "user1", 1, 6000, null);

        System.out.println("=== 결제 저장 ===");
        boolean payOk = paymentDAO.insertPayment(pay);
        System.out.println("결제 저장 성공? " + payOk);

        // 결제 목록 조회
        System.out.println("=== user1 결제 목록 ===");
        paymentDAO.getPaymentsByUser("user1")
                .forEach(p -> System.out.println(p.getPaymentId() + " | " + p.getPrice()));


        // =======================
        // 8) 이미지 저장 및 조회
        // =======================
//        ImageDAO imgDAO = new ImageDAO();
//
//        System.out.println("=== 이미지 저장 ===");
//        byte[] imgBytes = Files.readAllBytes(Paths.get("test.jpg"));  // 프로젝트 루트에 이미지 넣기
//        MenuImageDTO img = new MenuImageDTO(0, 1, imgBytes);
//
//        boolean imgInserted = imgDAO.insertImage(img);
//        System.out.println("이미지 업로드 성공? " + imgInserted);
//
//
//        System.out.println("=== 이미지 조회 ===");
//        MenuImageDTO loadedImg = imgDAO.getImageByMenuId(1);
//        System.out.println("조회 이미지 byte 길이: " + (loadedImg != null ? loadedImg.getImageData().length : 0));
    }
}

