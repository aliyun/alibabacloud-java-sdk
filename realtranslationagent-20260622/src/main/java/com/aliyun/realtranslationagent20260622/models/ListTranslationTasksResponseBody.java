// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.realtranslationagent20260622.models;

import com.aliyun.tea.*;

public class ListTranslationTasksResponseBody extends TeaModel {
    /**
     * <p>The response code.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The business data.</p>
     */
    @NameInMap("Data")
    public ListTranslationTasksResponseBodyData data;

    /**
     * <p>The response message.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>50ABF118-2F9D-51DF-B1FB-1E389817DC47</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>True</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static ListTranslationTasksResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListTranslationTasksResponseBody self = new ListTranslationTasksResponseBody();
        return TeaModel.build(map, self);
    }

    public ListTranslationTasksResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListTranslationTasksResponseBody setData(ListTranslationTasksResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListTranslationTasksResponseBodyData getData() {
        return this.data;
    }

    public ListTranslationTasksResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListTranslationTasksResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListTranslationTasksResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListTranslationTasksResponseBodyDataConcurrencyCategories extends TeaModel {
        /**
         * <p>The concurrency limit for the current member in this category.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Limit")
        public Integer limit;

        /**
         * <p>The number of tasks being processed in this category. Each simultaneous interpretation session is counted as one task.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ProcessingTaskCount")
        public Long processingTaskCount;

        /**
         * <p>The task category. Valid values: OFFICE, PDF_IMAGE, VIDEO, and REALTIME.</p>
         * 
         * <strong>example:</strong>
         * <p>OFFICE</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListTranslationTasksResponseBodyDataConcurrencyCategories build(java.util.Map<String, ?> map) throws Exception {
            ListTranslationTasksResponseBodyDataConcurrencyCategories self = new ListTranslationTasksResponseBodyDataConcurrencyCategories();
            return TeaModel.build(map, self);
        }

        public ListTranslationTasksResponseBodyDataConcurrencyCategories setLimit(Integer limit) {
            this.limit = limit;
            return this;
        }
        public Integer getLimit() {
            return this.limit;
        }

        public ListTranslationTasksResponseBodyDataConcurrencyCategories setProcessingTaskCount(Long processingTaskCount) {
            this.processingTaskCount = processingTaskCount;
            return this;
        }
        public Long getProcessingTaskCount() {
            return this.processingTaskCount;
        }

        public ListTranslationTasksResponseBodyDataConcurrencyCategories setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListTranslationTasksResponseBodyDataConcurrency extends TeaModel {
        /**
         * <p>The concurrency limit and actual usage of translation tasks in each category for the current member.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;Type&quot;:&quot;OFFICE&quot;,&quot;Limit&quot;:1,&quot;ProcessingTaskCount&quot;:1},{&quot;Type&quot;:&quot;PDF_IMAGE&quot;,&quot;Limit&quot;:1,&quot;ProcessingTaskCount&quot;:0},{&quot;Type&quot;:&quot;VIDEO&quot;,&quot;Limit&quot;:1,&quot;ProcessingTaskCount&quot;:0},{&quot;Type&quot;:&quot;REALTIME&quot;,&quot;Limit&quot;:1,&quot;ProcessingTaskCount&quot;:0}]</p>
         */
        @NameInMap("Categories")
        public java.util.List<ListTranslationTasksResponseBodyDataConcurrencyCategories> categories;

        /**
         * <p>The seat tier. Valid values: FREE, PRO, and MAX.</p>
         * 
         * <strong>example:</strong>
         * <p>FREE</p>
         */
        @NameInMap("SeatTier")
        public String seatTier;

        public static ListTranslationTasksResponseBodyDataConcurrency build(java.util.Map<String, ?> map) throws Exception {
            ListTranslationTasksResponseBodyDataConcurrency self = new ListTranslationTasksResponseBodyDataConcurrency();
            return TeaModel.build(map, self);
        }

        public ListTranslationTasksResponseBodyDataConcurrency setCategories(java.util.List<ListTranslationTasksResponseBodyDataConcurrencyCategories> categories) {
            this.categories = categories;
            return this;
        }
        public java.util.List<ListTranslationTasksResponseBodyDataConcurrencyCategories> getCategories() {
            return this.categories;
        }

        public ListTranslationTasksResponseBodyDataConcurrency setSeatTier(String seatTier) {
            this.seatTier = seatTier;
            return this;
        }
        public String getSeatTier() {
            return this.seatTier;
        }

    }

    public static class ListTranslationTasksResponseBodyDataList extends TeaModel {
        /**
         * <p>The time when the task was completed. The value is a 13-digit timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1782459562000</p>
         */
        @NameInMap("CompleteTime")
        public String completeTime;

        /**
         * <p>The number of credits consumed by the task.</p>
         * 
         * <strong>example:</strong>
         * <p>81.2992</p>
         */
        @NameInMap("CostCredits")
        public Double costCredits;

        /**
         * <p>The time consumed by the task, in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>196</p>
         */
        @NameInMap("CostTime")
        public Long costTime;

        /**
         * <p>The ID of the creator.</p>
         * 
         * <strong>example:</strong>
         * <p>acc_93****c936</p>
         */
        @NameInMap("Creator")
        public String creator;

        /**
         * <p>The name of the creator.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:tes_account@test.com">tes_account@test.com</a></p>
         */
        @NameInMap("CreatorName")
        public String creatorName;

        /**
         * <p>The error message returned when the task fails.</p>
         * 
         * <strong>example:</strong>
         * <p>device offline</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The failure code. This parameter has a value only when the task is blocked because no human voice is detected. Valid value: VIDEO_NO_SPEECH.</p>
         * 
         * <strong>example:</strong>
         * <p>VIDEO_NO_SPEECH</p>
         */
        @NameInMap("FailureCode")
        public String failureCode;

        /**
         * <p>The parsed file format.</p>
         * 
         * <strong>example:</strong>
         * <p>PPTX</p>
         */
        @NameInMap("FileFormat")
        public String fileFormat;

        /**
         * <p>The name of the file.</p>
         * 
         * <strong>example:</strong>
         * <p>translated_a_file.pptx</p>
         */
        @NameInMap("FileName")
        public String fileName;

        /**
         * <p>The time when the task was created. The value is a 13-digit timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1782459562000</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        /**
         * <p>The ID of the organization.</p>
         * 
         * <strong>example:</strong>
         * <p>org_c6******cdc2ce7</p>
         */
        @NameInMap("OrgId")
        public String orgId;

        /**
         * <p>The address of the source file.</p>
         * 
         * <strong>example:</strong>
         * <p>translated_a_file.pptx</p>
         */
        @NameInMap("OriginalFileName")
        public String originalFileName;

        /**
         * <p>The page count of the uploaded file.</p>
         * 
         * <strong>example:</strong>
         * <p>21</p>
         */
        @NameInMap("PageCount")
        public Long pageCount;

        /**
         * <p>The progress of the task.</p>
         * 
         * <strong>example:</strong>
         * <p>61</p>
         */
        @NameInMap("Progress")
        public Integer progress;

        /**
         * <p>The language of the source file.</p>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        @NameInMap("SourceLanguage")
        public String sourceLanguage;

        /**
         * <p>The start time of the task. The value is a 13-digit timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1782459562000</p>
         */
        @NameInMap("StartTime")
        public String startTime;

        /**
         * <p>The status of the task. Valid values:</p>
         * <ul>
         * <li>CANCELLED: The task is canceled.</li>
         * <li>COMPLETED: The task is completed.</li>
         * <li>FAILED: The task failed.</li>
         * <li>PROCESSING: The task is being processed.</li>
         * <li>PENDING: The task is pending.</li>
         * <li>ANALYZED: The task is analyzed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CANCELLED</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The target language.</p>
         * 
         * <strong>example:</strong>
         * <p>en</p>
         */
        @NameInMap("TargetLanguage")
        public String targetLanguage;

        /**
         * <p>The ID of the translation task.</p>
         * 
         * <strong>example:</strong>
         * <p>f9c35b0453b</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        /**
         * <p>The type of the task. Valid values:</p>
         * <ul>
         * <li>DOCUMENT: Document.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DOCUMENT</p>
         */
        @NameInMap("TaskType")
        public String taskType;

        /**
         * <p>The translation template. Valid values:</p>
         * <ul>
         * <li>common: General.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>common</p>
         */
        @NameInMap("Template")
        public String template;

        /**
         * <p>The word count of the uploaded file.</p>
         * 
         * <strong>example:</strong>
         * <p>1600</p>
         */
        @NameInMap("WordCount")
        public Long wordCount;

        /**
         * <p>The ID of the workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>6458351*****0cc5</p>
         */
        @NameInMap("WorkSpaceId")
        public String workSpaceId;

        public static ListTranslationTasksResponseBodyDataList build(java.util.Map<String, ?> map) throws Exception {
            ListTranslationTasksResponseBodyDataList self = new ListTranslationTasksResponseBodyDataList();
            return TeaModel.build(map, self);
        }

        public ListTranslationTasksResponseBodyDataList setCompleteTime(String completeTime) {
            this.completeTime = completeTime;
            return this;
        }
        public String getCompleteTime() {
            return this.completeTime;
        }

        public ListTranslationTasksResponseBodyDataList setCostCredits(Double costCredits) {
            this.costCredits = costCredits;
            return this;
        }
        public Double getCostCredits() {
            return this.costCredits;
        }

        public ListTranslationTasksResponseBodyDataList setCostTime(Long costTime) {
            this.costTime = costTime;
            return this;
        }
        public Long getCostTime() {
            return this.costTime;
        }

        public ListTranslationTasksResponseBodyDataList setCreator(String creator) {
            this.creator = creator;
            return this;
        }
        public String getCreator() {
            return this.creator;
        }

        public ListTranslationTasksResponseBodyDataList setCreatorName(String creatorName) {
            this.creatorName = creatorName;
            return this;
        }
        public String getCreatorName() {
            return this.creatorName;
        }

        public ListTranslationTasksResponseBodyDataList setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public ListTranslationTasksResponseBodyDataList setFailureCode(String failureCode) {
            this.failureCode = failureCode;
            return this;
        }
        public String getFailureCode() {
            return this.failureCode;
        }

        public ListTranslationTasksResponseBodyDataList setFileFormat(String fileFormat) {
            this.fileFormat = fileFormat;
            return this;
        }
        public String getFileFormat() {
            return this.fileFormat;
        }

        public ListTranslationTasksResponseBodyDataList setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public ListTranslationTasksResponseBodyDataList setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public ListTranslationTasksResponseBodyDataList setOrgId(String orgId) {
            this.orgId = orgId;
            return this;
        }
        public String getOrgId() {
            return this.orgId;
        }

        public ListTranslationTasksResponseBodyDataList setOriginalFileName(String originalFileName) {
            this.originalFileName = originalFileName;
            return this;
        }
        public String getOriginalFileName() {
            return this.originalFileName;
        }

        public ListTranslationTasksResponseBodyDataList setPageCount(Long pageCount) {
            this.pageCount = pageCount;
            return this;
        }
        public Long getPageCount() {
            return this.pageCount;
        }

        public ListTranslationTasksResponseBodyDataList setProgress(Integer progress) {
            this.progress = progress;
            return this;
        }
        public Integer getProgress() {
            return this.progress;
        }

        public ListTranslationTasksResponseBodyDataList setSourceLanguage(String sourceLanguage) {
            this.sourceLanguage = sourceLanguage;
            return this;
        }
        public String getSourceLanguage() {
            return this.sourceLanguage;
        }

        public ListTranslationTasksResponseBodyDataList setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

        public ListTranslationTasksResponseBodyDataList setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListTranslationTasksResponseBodyDataList setTargetLanguage(String targetLanguage) {
            this.targetLanguage = targetLanguage;
            return this;
        }
        public String getTargetLanguage() {
            return this.targetLanguage;
        }

        public ListTranslationTasksResponseBodyDataList setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public ListTranslationTasksResponseBodyDataList setTaskType(String taskType) {
            this.taskType = taskType;
            return this;
        }
        public String getTaskType() {
            return this.taskType;
        }

        public ListTranslationTasksResponseBodyDataList setTemplate(String template) {
            this.template = template;
            return this;
        }
        public String getTemplate() {
            return this.template;
        }

        public ListTranslationTasksResponseBodyDataList setWordCount(Long wordCount) {
            this.wordCount = wordCount;
            return this;
        }
        public Long getWordCount() {
            return this.wordCount;
        }

        public ListTranslationTasksResponseBodyDataList setWorkSpaceId(String workSpaceId) {
            this.workSpaceId = workSpaceId;
            return this;
        }
        public String getWorkSpaceId() {
            return this.workSpaceId;
        }

    }

    public static class ListTranslationTasksResponseBodyData extends TeaModel {
        /**
         * <p>The concurrent usage of the current member. This parameter is returned only when UseNewCommercialFlow is set to true.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;SeatTier&quot;:&quot;FREE&quot;,&quot;Categories&quot;:[{&quot;Type&quot;:&quot;OFFICE&quot;,&quot;Limit&quot;:1,&quot;ProcessingTaskCount&quot;:1}]}</p>
         */
        @NameInMap("Concurrency")
        public ListTranslationTasksResponseBodyDataConcurrency concurrency;

        /**
         * <p>The data list.</p>
         */
        @NameInMap("List")
        public java.util.List<ListTranslationTasksResponseBodyDataList> list;

        /**
         * <p>The maximum number of results to return per query when you use the NextToken parameter for pagination.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("MaxResults")
        public Integer maxResults;

        /**
         * <p>The token for the next query. Valid values:</p>
         * <ul>
         * <li>If <strong>NextToken</strong> is empty, no next query is available.</li>
         * <li>If <strong>NextToken</strong> returns a value, the value is the token for the next query.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>AAAAAVpfrV4aVmra0dxbtRB74lmSGzegoejeIqxIET/WdX50</p>
         */
        @NameInMap("NextToken")
        public String nextToken;

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("Total")
        public Long total;

        public static ListTranslationTasksResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListTranslationTasksResponseBodyData self = new ListTranslationTasksResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListTranslationTasksResponseBodyData setConcurrency(ListTranslationTasksResponseBodyDataConcurrency concurrency) {
            this.concurrency = concurrency;
            return this;
        }
        public ListTranslationTasksResponseBodyDataConcurrency getConcurrency() {
            return this.concurrency;
        }

        public ListTranslationTasksResponseBodyData setList(java.util.List<ListTranslationTasksResponseBodyDataList> list) {
            this.list = list;
            return this;
        }
        public java.util.List<ListTranslationTasksResponseBodyDataList> getList() {
            return this.list;
        }

        public ListTranslationTasksResponseBodyData setMaxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }
        public Integer getMaxResults() {
            return this.maxResults;
        }

        public ListTranslationTasksResponseBodyData setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

        public ListTranslationTasksResponseBodyData setTotal(Long total) {
            this.total = total;
            return this;
        }
        public Long getTotal() {
            return this.total;
        }

    }

}
