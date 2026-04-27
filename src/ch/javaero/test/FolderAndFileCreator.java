package ch.javaero.test;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FolderAndFileCreator {

	private static final Logger LOG = LoggerFactory.getLogger(FolderAndFileCreator.class);

	public static void main(String[] args) {

		if (args.length < 2) {
			System.out.println(
					"not enough arguments provided, argument 1 how many folders, argument 2 how many files per folder");
			System.exit(20);
		}

		int folderCount = Integer.parseInt(args[0]);
		int fileCount = Integer.parseInt(args[1]);

		try {
			File root = new File("folderall");
			if (!root.exists()) {
				root.mkdir();
			}
			for (int i = 0; i <= folderCount; i++) {
				File folder = new File(root.getAbsolutePath() + "/folder" + i);
				if (!folder.exists()) {
					folder.mkdir();
					LOG.info("folder: " + folder.getAbsolutePath() + " created.");
				}

				for (int j = 0; j <= fileCount; j++) {
					File file = new File(folder.getAbsolutePath() + "/file" + j + ".txt");
					if (!file.exists()) {
						file.createNewFile();
						LOG.info("file: " + file.getAbsolutePath() + " created.");

						FileWriter fw = new FileWriter(file);
						BufferedWriter br = new BufferedWriter(fw);

						StringBuffer sb = new StringBuffer();
						for (int k = 0; k < j + 5; k++) {
							sb.append(j);
						}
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
