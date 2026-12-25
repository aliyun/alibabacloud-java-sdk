// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class KnowledgeJobInfoVO extends TeaModel {
    /**
     * <p>The creation time of the task. The format is yyyy-MM-dd HH:mm:ss.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-10-22 10:00:00</p>
     */
    @NameInMap("CreateTime")
    public String createTime;

    /**
     * <p>The creator of the task.</p>
     * 
     * <strong>example:</strong>
     * <p>Sample user</p>
     */
    @NameInMap("Creator")
    public String creator;

    /**
     * <p>The description of the task provided when the task is created.</p>
     * 
     * <strong>example:</strong>
     * <p>Inventory the business knowledge of the order database</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The end time of the task. The format is yyyy-MM-dd HH:mm:ss.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-10-22 10:30:00</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>The ID of the knowledge inventory task.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("JobId")
    public Integer jobId;

    /**
     * <p>The number of knowledge items inventoried in the task, which is the sum of the counts of all knowledge types.</p>
     * 
     * <strong>example:</strong>
     * <p>25</p>
     */
    @NameInMap("KnowledgeCnt")
    public Integer knowledgeCnt;

    /**
     * <p>The execution progress of the task, in percentage. It is calculated as the average progress of all subtasks. If there are no subtasks, the value is 0.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("Progress")
    public Integer progress;

    /**
     * <p>The task number for display. If the task ID is less than 1000, it is padded to four digits. For example, if the task ID is 1, TASK_0001 is displayed.</p>
     * 
     * <strong>example:</strong>
     * <p>TASK_0001</p>
     */
    @NameInMap("ShowJobId")
    public String showJobId;

    /**
     * <p>The status of the knowledge inventory task. Valid values:</p>
     * <ul>
     * <li>INIT: The task is created.</li>
     * <li>RUNNING: The task is running.</li>
     * <li>INTERCEPT: The task is interrupted.</li>
     * <li>FAILED: The task failed.</li>
     * <li>OVER: The task is terminated.</li>
     * <li>SUCCESS: The task succeeded.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The supplementary information provided when the task is created.</p>
     * 
     * <strong>example:</strong>
     * <p>Focus on sorting out the relationship between order and payment data</p>
     */
    @NameInMap("Supplement")
    public String supplement;

    /**
     * <p>The number of tables involved in the task.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("TableCnt")
    public Integer tableCnt;

    public static KnowledgeJobInfoVO build(java.util.Map<String, ?> map) throws Exception {
        KnowledgeJobInfoVO self = new KnowledgeJobInfoVO();
        return TeaModel.build(map, self);
    }

    public KnowledgeJobInfoVO setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public KnowledgeJobInfoVO setCreator(String creator) {
        this.creator = creator;
        return this;
    }
    public String getCreator() {
        return this.creator;
    }

    public KnowledgeJobInfoVO setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public KnowledgeJobInfoVO setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public KnowledgeJobInfoVO setJobId(Integer jobId) {
        this.jobId = jobId;
        return this;
    }
    public Integer getJobId() {
        return this.jobId;
    }

    public KnowledgeJobInfoVO setKnowledgeCnt(Integer knowledgeCnt) {
        this.knowledgeCnt = knowledgeCnt;
        return this;
    }
    public Integer getKnowledgeCnt() {
        return this.knowledgeCnt;
    }

    public KnowledgeJobInfoVO setProgress(Integer progress) {
        this.progress = progress;
        return this;
    }
    public Integer getProgress() {
        return this.progress;
    }

    public KnowledgeJobInfoVO setShowJobId(String showJobId) {
        this.showJobId = showJobId;
        return this;
    }
    public String getShowJobId() {
        return this.showJobId;
    }

    public KnowledgeJobInfoVO setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public KnowledgeJobInfoVO setSupplement(String supplement) {
        this.supplement = supplement;
        return this;
    }
    public String getSupplement() {
        return this.supplement;
    }

    public KnowledgeJobInfoVO setTableCnt(Integer tableCnt) {
        this.tableCnt = tableCnt;
        return this;
    }
    public Integer getTableCnt() {
        return this.tableCnt;
    }

}
