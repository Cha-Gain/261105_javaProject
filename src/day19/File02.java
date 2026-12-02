package day19;

import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class File02 {

	public static void main(String[] args) throws IOException {
		// FileWriter
		
		// 저장할 파일 객체, 저장할 파일 이름
		// 저장위치 : D:\AIWeb_261102_cgi\java_workspace\javaProject\src\day19\test.txt
		// ./src/day19/test.txt : 상대경로 가능
		FileWriter fw = new FileWriter("test.txt");
		
		StringBuffer sb = new StringBuffer();
		
		sb.append(false);
		String sbString = sb.toString();
		
		for(int i=1; i<=10; i++) {
			String data = i + ". test data!! \n"; // 쓸 데이터
			fw.write(data);
			fw.write("추가되는 데이터 !! \n");
		}
		
		fw.close();
		
		
		
		FileWriter fw2 = new FileWriter("test.txt", true);
		// 추가모드 : 기존에 있던 파일에 데이터 추가하기 / true
		
		for(int i=1; i<=10; i++) {
			String data = i + ". test data!! \n"; // 쓸 데이터
			fw2.write("추가되는 데이터 !!ssss \n");
		}

		fw2.close();
		
		PrintWriter pw = new PrintWriter("writer.txt");
		
		for(int i=1; i<=10; i++) {
			String data = i + ". test data!! \n"; // 쓸 데이터
			pw.write("추가되는 데이터 !!ssss \n");
		}
		
		pw.close();
		
		// 추가모드 없음. (생성자로FileWriter가져오기)
		PrintWriter pw2 = new PrintWriter(new FileWriter("writer.txt"), true);

		for(int i=1; i<=10; i++) {
			String data = i + ". test data!! \n"; // 쓸 데이터
			pw2.write("추가되는 데이터 !!123 \n");
			pw2.print("sss");
		}
		
		pw2.close();
		
		// 바이트 기반 스트림
		FileOutputStream output =  new FileOutputStream("out.txt");
		
		for(int i=1; i<=10; i++) {
			String data = i + ". test 바이트 기반 스트림 \n";
			output.write(data.getBytes());
		}
		output.close();

	}

}
