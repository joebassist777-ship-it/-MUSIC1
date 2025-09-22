ackage com.music.player;

import java.sql.Connection;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class MusicPlayer {
	private List<Music> musicList;
	public MusicPlayer(boolean change) {
		if (change) {
			musicList = new LinkedList<Music>();
		} else {
			musicList = new ArrayList<Music>();
		}
	}
	public void removeMusic(int idx) {
		musicList.remove(idx-1);
	}
	public void addMusic(
			Connection conn,
			String singer
			,String title
			,String releasDate
			) {
		
		try {
			Statement stmt = conn.createStatement();
			int result = stmt.executeUpdate("INSERT INTO MUSIC "
					+ "(MUSIC_NO, TITLE, VOCAL, RELEASE_DATE)"
					+ "VALUES (SEQ_MUSIC.NEXTVAL,'"+title+"','"+singer+"','"+releasDate+"')");
		} catch (Exception e) {
			e.printStackTrace();			
		}
//		Music music = new Music();
//		music.setSinger(singer);
//		music.setTitle(title);
//		music.setReleasDate(releasDate);
//		musicList.add(music);
	}
	public List<Music> getMusicList() {
		return musicList;
	}	
}


===================================


package com.music.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;

public class OracleConnection {

	public static Connection getConnection() {
		Connection conn = null;
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			System.out.println("success");

			conn = DriverManager.getConnection(
					"jdbc:oracle:thin:@localhost:1521:xe", "MSIC", "TOWN");
			System.out.println(conn);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return conn;
	}
}
================================



package com.music.player;

public class Test {
	public static void main(String[] args) {
		new UserInterface().start();
//		MusicPlayer mp = new MusicPlayer();
//		mp.addMusic("KPop Demon Hunters Cast", "Golden", "2025.06.20");
//		mp.addMusic("BLACKPINK", "뛰어(JUMP)", "2025.07.11");
//		mp.addMusic("IVE (아이브)", "XOXZ", "2025.08.25");
//		mp.addMusic("aespa", "Rich Man", "2025.09.05");
//		mp.addMusic("ALLDAY PROJECT", "FAMOUS", "2025.06.23");
//		mp.addMusic("WOODZ", "Drowning", "2023.04.26");
//		System.out.println();
	}

}


===============================


package com.music.jdbc;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class JdbcTest {
	public static void main(String[] args) {
		try {
			Connection conn = OracleConnection.getConnection();
			System.out.println(conn);
			Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery("SELECT * FROM MUSIC");
			while (rs.next()) {
				String musicNo = rs.getString("MUSIC_NO");
				String title = rs.getString("TITLE");
				String vocal = rs.getString("VOCAL");
				String releaseDate = rs.getString("RELEASE_DATE");
				System.out.printf("%s. %s (%s). %s", musicNo, 
						title, vocal, releaseDate);
				System.out.println();
			}

//	               int result = stmt.executeUpdate("INSERT INTO MUSIC (MUSIC_NO, TITLE, VOCAL, RELEASE_DATE)"
//	                     + "VALUES (1,'ランデブー','シャイトープ','2025.8.1')");
//	           System.out.println(result);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}

==============================================



package com.music.player;

import java.sql.Connection;
import java.util.List;
import java.util.Scanner;

import com.music.jdbc.OracleConnection;

public class UserInterface {
	private Connection conn;
	private Scanner scanner;
	private MusicPlayer mp;
	 
	public UserInterface() {
		conn = OracleConnection.getConnection();
		scanner = new Scanner(System.in);
		mp = new MusicPlayer(false);
	}
	public void start() {
		while (true) {
			System.out.println("==============================");
			System.out.println("글로벌 뮤직타운에 오신것을 환영합니다.");
			System.out.println("1>뮤직 등록");
			System.out.println("2>뮤직 조회");
			String menu = scanner.nextLine();
			if ("1".equals(menu)) {
				addMusic();
			}
			if ("2".equals(menu)) {
				showMusic();
			}
			System.out.println();
		}
	}
	private void addMusic() {
		System.out.println("==============================");
		System.out.println("가수명?");
		String singer = scanner.nextLine();
		System.out.println("곡명?");
		String title = scanner.nextLine();
		System.out.println("발매일?");
		String releasDate = scanner.nextLine();
		mp.addMusic(conn,singer, title, releasDate);
	}
	private void showMusic() {
		
		System.out.println("==============================");
		List<Music> musicList = mp.getMusicList();
		for (int i = 0 ; i < musicList.size() ; i++) {
			Music music = musicList.get(i);
			System.out.printf(
					"[%d] title:%s (singer:%s, releaseDate:%s)"
					,(i+1)
					,music.getTitle()
					,music.getSinger()
					,music.getReleasDate()
					);
			System.out.println();
		}
		System.out.println("삭제 번호?");
		int removeNo = Integer.parseInt(scanner.nextLine());
		mp.removeMusic(removeNo);
	}		
}




















=======================================================

public class MusicPlayer {
	// 음악을 담을 리스트 (노래들을 저장하는 공간)
	private List<Music> musicList;

	// 생성자: 음악을 저장할 리스트를 어떤 방식으로 만들지 선택
	public MusicPlayer(boolean change) {
		if (change) {
			// 연결된 방식으로 저장 (LinkedList)
			musicList = new LinkedList<Music>();
		} else {
			// 일반적인 방식으로 저장 (ArrayList)
			musicList = new ArrayList<Music>();
		}
	}

	// 음악 삭제하기 (번호를 받아서 리스트에서 제거)
	public void removeMusic(int idx) {
		musicList.remove(idx - 1); // 리스트는 0부터 시작하니까 -1
	}

	// 음악 추가하기 (DB에 저장하는 기능)
	public void addMusic(Connection conn, String singer, String title, String releasDate) {
		try {
			Statement stmt = conn.createStatement();
			// SQL 문으로 DB에 음악 정보 넣기
			stmt.executeUpdate("INSERT INTO MUSIC "
					+ "(MUSIC_NO, TITLE, VOCAL, RELEASE_DATE)"
					+ "VALUES (SEQ_MUSIC.NEXTVAL,'" + title + "','" + singer + "','" + releasDate + "')");
		} catch (Exception e) {
			e.printStackTrace(); // 에러가 나면 화면에 보여줌
		}
	}

	// 지금까지 저장된 음악 리스트를 가져오기
	public List<Music> getMusicList() {
		return musicList;
	}
}


===========================================================

public class OracleConnection {
	public static Connection getConnection() {
		Connection conn = null;
		try {
			// 오라클 드라이버 불러오기
			Class.forName("oracle.jdbc.driver.OracleDriver");
			System.out.println("드라이버 로딩 성공!");

			// DB에 연결하기 (주소, 아이디, 비밀번호)
			conn = DriverManager.getConnection(
					"jdbc:oracle:thin:@localhost:1521:xe", "MSIC", "TOWN");
			System.out.println("DB 연결 성공!");
		} catch (Exception e) {
			e.printStackTrace(); // 연결 실패 시 에러 출력
		}
		return conn; // 연결된 DB 객체 반환
	}
}


=================================

public class JdbcTest {
	public static void main(String[] args) {
		try {
			// DB 연결
			Connection conn = OracleConnection.getConnection();
			Statement stmt = conn.createStatement();

			// MUSIC 테이블에서 모든 음악 가져오기
			ResultSet rs = stmt.executeQuery("SELECT * FROM MUSIC");

			// 하나씩 꺼내서 화면에 출력
			while (rs.next()) {
				String musicNo = rs.getString("MUSIC_NO");
				String title = rs.getString("TITLE");
				String vocal = rs.getString("VOCAL");
				String releaseDate = rs.getString("RELEASE_DATE");

				System.out.printf("%s. %s (%s). %s", musicNo, title, vocal, releaseDate);
				System.out.println();
			}
		} catch (Exception e) {
			e.printStackTrace(); // 에러 출력
		}
	}
}

=====================

public class UserInterface {
	private Connection conn; // DB 연결
	private Scanner scanner; // 사용자 입력 받기
	private MusicPlayer mp;  // 음악 저장 기능

	public UserInterface() {
		conn = OracleConnection.getConnection(); // DB 연결
		scanner = new Scanner(System.in); // 입력 도구 준비
		mp = new MusicPlayer(false); // 음악 리스트 만들기
	}

	public void start() {
		while (true) {
			System.out.println("==============================");
			System.out.println("글로벌 뮤직타운에 오신 것을 환영합니다!");
			System.out.println("1> 음악 등록");
			System.out.println("2> 음악 조회 및 삭제");
			String menu = scanner.nextLine(); // 메뉴 선택

			if ("1".equals(menu)) {
				addMusic(); // 음악 등록
			}
			if ("2".equals(menu)) {
				showMusic(); // 음악 보기 + 삭제
			}
			System.out.println();
		}
	}

	// 음악 등록하는 화면
	private void addMusic() {
		System.out.println("가수 이름?");
		String singer = scanner.nextLine();
		System.out.println("노래 제목?");
		String title = scanner.nextLine();
		System.out.println("발매일?");
		String releasDate = scanner.nextLine();

		// 입력받은 정보로 음악 추가
		mp.addMusic(conn, singer, title, releasDate);
	}

	// 음악 목록 보여주고 삭제하는 화면
	private void showMusic() {
		List<Music> musicList = mp.getMusicList(); // 음악 리스트 가져오기

		// 하나씩 출력
		for (int i = 0; i < musicList.size(); i++) {
			Music music = musicList.get(i);
			System.out.printf("[%d] 제목: %s (가수: %s, 발매일: %s)",
					(i + 1),
					music.getTitle(),
					music.getSinger(),
					music.getReleasDate());
			System.out.println();
		}

		// 삭제할 번호 입력받기
		System.out.println("삭제할 번호?");
		int removeNo = Integer.parseInt(scanner.nextLine());
		mp.removeMusic(removeNo); // 해당 음악 삭제
	}
}

=======================

public class Test {
	public static void main(String[] args) {
		// 사용자 인터페이스 실행 (메뉴 화면 보여줌)
		new UserInterface().start();
	}
}
