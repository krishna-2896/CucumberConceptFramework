package com.reports;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.base.BaseClass;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;
/**
 * Description Used to execute the reporting for jvm 
 * @author Krishna
 * @27/09/2022
 */

public class Reporting  extends BaseClass{
	/**
	 * Description Used to generate the Jvm report
	 * @param jsonFile
	 * @throws FileNotFoundException
	 * @throws IOException
	 */
	public static void generateJvmReport(String jsonFile) throws FileNotFoundException, IOException {

		File file=new File(System.getProperty("user.dir")+ getPropertyFileValue("jvmReportPath"));

		Configuration configuration=new Configuration(file, "OMRBranchAPI");


		configuration.addClassifications("Env", "QA");
		configuration.addClassifications("Testing type", "Reg");
		configuration.addClassifications("Sprit", "windows 10");

		List<String> jsonFiles=new ArrayList<String>();
		jsonFiles.add(jsonFile);

		ReportBuilder builder=new ReportBuilder(jsonFiles, configuration);

		builder.generateReports();
	}

}
