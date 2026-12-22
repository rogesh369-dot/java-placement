abstract class CloudFile {

    double fileSize;
    final double MAX_SIZE = 1000;
    CloudFile(double fileSize) {
        this.fileSize = fileSize;
    }
    void validateFile() {
        if (fileSize > 0 && fileSize <= MAX_SIZE) {
            System.out.println("File is valid");
        } else {
            System.out.println("Invalid file size");
        }
    }

    abstract double calculateStorageCost();
    abstract void displayFileType();
}

class ImageFile extends CloudFile {
    ImageFile(double size) {
        super(size);
    }

    @Override
    double calculateStorageCost() {
        return fileSize * 2;
    }

    @Override
    void displayFileType() {
        System.out.println("File Type: Image File");
    }
}

class VideoFile extends CloudFile {

    VideoFile(double size) {
        super(size);
    }
    @Override
    double calculateStorageCost() {
        return fileSize * 5;
    }

    @Override
    void displayFileType() {
        System.out.println("File Type: Video File");
    }
}

class DocumentFile extends CloudFile {

    DocumentFile(double size) {
        super(size);
    }

    @Override
    double calculateStorageCost() {
        return fileSize * 1;
    }

    @Override
    void displayFileType() {
        System.out.println("File Type: Document File");
    }
}

public class CloudStorageManagement {

    public static void main(String[] args) {

        CloudFile f1 = new ImageFile(100);
        CloudFile f2 = new VideoFile(200);
        CloudFile f3 = new DocumentFile(50);
        System.out.println("---- IMAGE FILE ----");
        f1.displayFileType();
        f1.validateFile();
        System.out.println("Storage Size: " + f1.fileSize + " MB");
        System.out.println("Storage Cost: Rs." + f1.calculateStorageCost());
        System.out.println("\n---- VIDEO FILE ----");
        f2.displayFileType();
        f2.validateFile();
        System.out.println("Storage Size: " + f2.fileSize + " MB");
        System.out.println("Storage Cost: Rs." +  f2.calculateStorageCost());
        System.out.println("\n---- DOCUMENT FILE ----");
        f3.displayFileType();
        f3.validateFile();
        System.out.println("Storage Size: " + f3.fileSize + " MB");
        System.out.println("Storage Cost: Rs." + f3.calculateStorageCost());
    }
}
