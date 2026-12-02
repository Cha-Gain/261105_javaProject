package day19;

import java.io.File;

public class File04 {

	public static void main(String[] args) {
		// File 객체 : 경로+파일명+확장자+내용
		// D:\\AIWeb_261102_cgi\\java_workspace 
		// 파일 구분자 : 운영체제마다 /, \, \\ (윈도우, 맥, 리눅스, unix) 
		// File.separator : 파일 구분자 자동 생성 메서드
		
		
		File file = new File("D:\\AIWeb_261102_cgi\\java_workspace");
		
		File file2 = new File(file, File.separator+"javaProject\\word.txt"); // 파일은 여러개의 경로를 겹쳐서 만들 수 있다
				
		System.out.println(file2.getName()); // 파일명.확장자
		System.out.println(file2.getPath()); // 경로 + 파일명.확장자
		System.out.println(file2.getParent()); // 경로만
		
		file2.exists();//파일의 존재 여부를 확인 T/F
	}

}
