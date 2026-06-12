package ssemi;

import ssemi.db.DatabaseManager;
import ssemi.model.Sample;
import ssemi.repository.SampleRepository;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final SampleRepository repo = new SampleRepository();
    private static final Scanner scanner = new Scanner(System.in);
    private static int idSeq = 1;

    public static void main(String[] args) {
        DatabaseManager.initialize();
        // 기존 데이터 기반으로 시퀀스 복원
        idSeq = repo.findAll().size() + 1;

        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> create();
                case "2" -> readAll();
                case "3" -> update();
                case "4" -> delete();
                case "0" -> { System.out.println("종료"); return; }
                default  -> System.out.println("[오류] 잘못된 입력");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n===== S-Semi 시료 관리 (POC 2 — 데이터 영속성) =====");
        System.out.println("[1] 시료 등록  (Create)");
        System.out.println("[2] 전체 조회  (Read)");
        System.out.println("[3] 재고 수정  (Update)");
        System.out.println("[4] 시료 삭제  (Delete)");
        System.out.println("[0] 종료");
        System.out.print("선택 > ");
    }

    private static void create() {
        System.out.print("시료명 > "); String name = scanner.nextLine().trim();
        System.out.print("규격   > "); String spec = scanner.nextLine().trim();
        System.out.print("초기 재고 > "); int stock = readInt();

        String id = "S" + String.format("%03d", idSeq++);
        Sample sample = new Sample(id, name, spec, stock);
        repo.save(sample);
        System.out.println("등록 완료: " + sample);
    }

    private static void readAll() {
        List<Sample> samples = repo.findAll();
        if (samples.isEmpty()) { System.out.println("등록된 시료 없음"); return; }
        System.out.println("─── 전체 시료 목록 ──────────────────");
        samples.forEach(s -> System.out.println("  " + s));
    }

    private static void update() {
        readAll();
        System.out.print("수정할 시료 ID > "); String id = scanner.nextLine().trim();
        System.out.print("새 재고 수량   > "); int stock = readInt();

        if (repo.update(id, stock)) {
            System.out.println("수정 완료: " + id + " → 재고 " + stock);
        } else {
            System.out.println("[오류] ID 없음: " + id);
        }
    }

    private static void delete() {
        readAll();
        System.out.print("삭제할 시료 ID > "); String id = scanner.nextLine().trim();

        if (repo.delete(id)) {
            System.out.println("삭제 완료: " + id);
        } else {
            System.out.println("[오류] ID 없음: " + id);
        }
    }

    private static int readInt() {
        while (true) {
            try { return Integer.parseInt(scanner.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.print("[오류] 숫자 입력 > "); }
        }
    }
}
