package com.etlmonitor.app.api;

import com.etlmonitor.app.models.ETLExecution;
import com.etlmonitor.app.models.ETLJob;
import com.etlmonitor.app.models.ETLLog;
import com.etlmonitor.app.utils.DateUtils;

import java.util.ArrayList;
import java.util.List;

public class MockDataProvider {

    public static List<ETLJob> getMockJobs() {
        List<ETLJob> jobs = new ArrayList<>();
        String today = DateUtils.today();
        String yesterday = DateUtils.dateOffset(1);

        jobs.add(createJob("JOB001","Customer_Data_Load","Customer Pipeline",
                "MySQL","Data Warehouse","SUCCESS",
                today+" 02:00:00",today+" 02:47:30",2850,125430,0,
                125430,125430,125430,0,"",0,0,today,"LOW"));

        jobs.add(createJob("JOB002","Orders_ETL","Orders Pipeline",
                "PostgreSQL","Snowflake","RUNNING",
                today+" 08:15:00","",0,82540,0,
                82540,72000,0,0,"",0,0,today,"MEDIUM"));

        jobs.add(createJob("JOB003","Claims_Data_Load","Claims Pipeline",
                "SQL Server","Data Warehouse","FAILED",
                today+" 06:00:00",today+" 06:18:10",1090,45210,3200,
                45210,41000,0,3200,"Connection timeout: unable to reach host",3,2,today,"HIGH"));

        jobs.add(createJob("JOB004","Product_Sync","Product Pipeline",
                "Oracle","BigQuery","SUCCESS",
                yesterday+" 22:00:00",yesterday+" 22:12:30",750,18750,0,
                18750,18750,18750,0,"",0,0,yesterday,"LOW"));

        jobs.add(createJob("JOB005","Financial_Report_ETL","Finance Pipeline",
                "SAP","Redshift","PENDING",
                "","",0,0,0,
                0,0,0,0,"",0,0,today,"MEDIUM"));

        jobs.add(createJob("JOB006","User_Behavior_Analytics","Analytics Pipeline",
                "MongoDB","Elasticsearch","SUCCESS",
                yesterday+" 23:00:00",today+" 00:42:15",5535,2340000,0,
                2340000,2340000,2340000,0,"",0,0,yesterday,"LOW"));

        jobs.add(createJob("JOB007","Inventory_Update","Inventory Pipeline",
                "MySQL","PostgreSQL","RUNNING",
                today+" 09:00:00","",0,34892,0,
                34892,28000,0,0,"",0,0,today,"LOW"));

        jobs.add(createJob("JOB008","HR_Data_Migration","HR Pipeline",
                "SQL Server","Snowflake","FAILED",
                today+" 07:30:00",today+" 07:35:20",320,12000,800,
                12000,11200,0,800,"Schema mismatch on column emp_id",5,1,today,"CRITICAL"));

        return jobs;
    }

    private static ETLJob createJob(String jobId, String name, String pipeline,
            String src, String dst, String status,
            String start, String end, long duration, long processed, long failed,
            long extracted, long transformed, long loaded, long rejected,
            String errMsg, int errCount, int retryCount, String date, String severity) {
        ETLJob j = new ETLJob();
        j.setJobId(jobId); j.setJobName(name); j.setPipelineName(pipeline);
        j.setSource(src); j.setDestination(dst); j.setStatus(status);
        j.setStartTime(start); j.setEndTime(end); j.setDuration(duration);
        j.setRecordsProcessed(processed); j.setRecordsFailed(failed);
        j.setRecordsExtracted(extracted); j.setRecordsTransformed(transformed);
        j.setRecordsLoaded(loaded); j.setRecordsRejected(rejected);
        j.setErrorMessage(errMsg); j.setErrorCount(errCount);
        j.setRetryCount(retryCount); j.setExecutionDate(date); j.setSeverity(severity);
        return j;
    }

    public static List<ETLExecution> getMockExecutions() {
        List<ETLExecution> list = new ArrayList<>();
        String today = DateUtils.today();
        String yesterday = DateUtils.dateOffset(1);
        String d1 = yesterday, d2 = DateUtils.dateOffset(2),
               d3 = DateUtils.dateOffset(3), d4 = DateUtils.dateOffset(4);

        list.add(createExec("EX001","JOB001","Customer_Data_Load",today,"02:00:00","02:47:30",2850,"SUCCESS",125430,125430,125430,0));
        list.add(createExec("EX002","JOB003","Claims_Data_Load",today,"06:00:00","06:18:10",1090,"FAILED",45210,41000,0,3200));
        list.add(createExec("EX003","JOB004","Product_Sync",yesterday,"22:00:00","22:12:30",750,"SUCCESS",18750,18750,18750,0));
        list.add(createExec("EX004","JOB006","User_Behavior_Analytics",yesterday,"23:00:00","00:42:15",5535,"SUCCESS",2340000,2340000,2340000,0));
        list.add(createExec("EX005","JOB001","Customer_Data_Load",d1,"02:00:00","02:52:00",3120,"SUCCESS",118200,118200,118200,0));
        list.add(createExec("EX006","JOB003","Claims_Data_Load",d1,"06:00:00","06:45:00",2700,"SUCCESS",44100,44100,44100,0));
        list.add(createExec("EX007","JOB001","Customer_Data_Load",d2,"02:00:00","02:40:00",2400,"SUCCESS",121500,121500,121500,0));
        list.add(createExec("EX008","JOB008","HR_Data_Migration",today,"07:30:00","07:35:20",320,"FAILED",12000,11200,0,800));
        list.add(createExec("EX009","JOB004","Product_Sync",d2,"22:00:00","22:10:00",600,"SUCCESS",17900,17900,17900,0));
        list.add(createExec("EX010","JOB001","Customer_Data_Load",d3,"02:00:00","02:55:00",3300,"SUCCESS",119800,119800,119800,0));
        return list;
    }

    private static ETLExecution createExec(String id,String jobId,String name,String date,
            String start,String end,long dur,String status,
            long extracted,long transformed,long loaded,long rejected){
        ETLExecution e=new ETLExecution();
        e.setExecutionId(id);e.setJobId(jobId);e.setJobName(name);
        e.setExecutionDate(date);e.setStartTime(date+" "+start);e.setEndTime(end.isEmpty()?"":date+" "+end);
        e.setDuration(dur);e.setStatus(status);
        e.setRecordsExtracted(extracted);e.setRecordsTransformed(transformed);
        e.setRecordsLoaded(loaded);e.setRecordsRejected(rejected);
        return e;
    }

    public static List<ETLLog> getMockLogs() {
        List<ETLLog> list = new ArrayList<>();
        String today = DateUtils.today();

        list.add(createLog("LOG001","JOB001","Customer_Data_Load",today+" 02:00:01","INFO","Job started. Connecting to MySQL source."));
        list.add(createLog("LOG002","JOB001","Customer_Data_Load",today+" 02:01:15","INFO","Extraction started. Fetching 125,430 records."));
        list.add(createLog("LOG003","JOB001","Customer_Data_Load",today+" 02:25:00","INFO","Extraction complete. Applying transformation rules."));
        list.add(createLog("LOG004","JOB001","Customer_Data_Load",today+" 02:44:00","INFO","Transform complete. Loading into Data Warehouse."));
        list.add(createLog("LOG005","JOB001","Customer_Data_Load",today+" 02:47:30","INFO","Job completed successfully. 125,430 records loaded."));

        list.add(createLog("LOG006","JOB003","Claims_Data_Load",today+" 06:00:01","INFO","Job started. Connecting to SQL Server."));
        list.add(createLog("LOG007","JOB003","Claims_Data_Load",today+" 06:05:10","WARNING","Slow query detected. Threshold exceeded by 2x."));
        list.add(createLog("LOG008","JOB003","Claims_Data_Load",today+" 06:18:05","ERROR","Connection timeout: unable to reach Data Warehouse host."));
        list.add(createLog("LOG009","JOB003","Claims_Data_Load",today+" 06:18:10","ERROR","Job FAILED after 2 retries. 3,200 records lost."));

        list.add(createLog("LOG010","JOB002","Orders_ETL",today+" 08:15:01","INFO","Job started. Connecting to PostgreSQL."));
        list.add(createLog("LOG011","JOB002","Orders_ETL",today+" 08:30:00","INFO","Extraction in progress: 82,540 records fetched."));
        list.add(createLog("LOG012","JOB002","Orders_ETL",today+" 08:55:00","INFO","Transform in progress: 72,000 records transformed."));

        list.add(createLog("LOG013","JOB008","HR_Data_Migration",today+" 07:30:01","INFO","Job started. Reading HR data from SQL Server."));
        list.add(createLog("LOG014","JOB008","HR_Data_Migration",today+" 07:33:00","ERROR","Schema mismatch on column emp_id. Expected INT, got VARCHAR."));
        list.add(createLog("LOG015","JOB008","HR_Data_Migration",today+" 07:35:20","ERROR","Job FAILED. 800 records rejected due to schema errors."));

        return list;
    }

    private static ETLLog createLog(String id,String jobId,String name,String ts,String level,String msg){
        ETLLog l=new ETLLog();
        l.setLogId(id);l.setJobId(jobId);l.setJobName(name);
        l.setTimestamp(ts);l.setLevel(level);l.setMessage(msg);
        return l;
    }
}