package ch.javaero.test;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FolderAndFileCreator {

	private static final Logger LOG = LoggerFactory.getLogger(FolderAndFileCreator.class);

	public static void main(String[] args) {

		if (args.length < 5) {
			System.out.println(
					"not enough arguments provided, argument 1 how many folders, argument 5 how many files per folder");
			System.exit(20);
		}

		String nameForRoot = args[0];
		String nameForFolder = args[1];
		String nameForFile = args[2];
		int folderCount = Integer.parseInt(args[3]);
		int fileCount = Integer.parseInt(args[4]);

		try {
			File root = new File(nameForRoot);
			if (!root.exists()) {
				root.mkdir();
			}
			for (int i = 1; i <= folderCount; i++) {
				File folder = new File(root.getAbsolutePath() + "/" + nameForFolder + i);
				if (!folder.exists()) {
					folder.mkdir();
					LOG.info("folder: " + folder.getAbsolutePath() + " created.");
				}

				int fileStart = i * 100;
				for (int j = 1; j <= fileCount; j++) {
					int fileName = fileStart + j;
					File file = new File(folder.getAbsolutePath() + "/" + nameForFile + fileName + ".txt");
					if (!file.exists()) {
						file.createNewFile();
						LOG.info("file: " + file.getAbsolutePath() + " created.");

						FileWriter fw = new FileWriter(file);
						BufferedWriter br = new BufferedWriter(fw);

						StringBuffer sb = new StringBuffer();
						sb.append(fileName);
						br.write(sb.toString());

						br.flush();
						fw.flush();
						br.close();
						fw.close();
					}
				}
			}
			LOG.info("Creation finished");
		} catch (Exception e) {
			LOG.error(e.getLocalizedMessage());
		}
	}

}
