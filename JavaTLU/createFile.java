import java.io.File;

public class createFile {
    public static void main(String[] args){
        String directoryPath = "Business";
        String filePath = directoryPath + File.separator + "Demo.txt";
        File directory = new File(directoryPath);
        if(directory.mkdir()){
            System.out.println("Tạo directory thành công");
            File file = new File(filePath);
            try {
                if(file.createNewFile()){
                    System.out.println("Tạo mới file thành công");
                }
                else{
                    System.out.println("File đã tồn tại");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    }
}
