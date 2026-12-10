// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class GenerateSQLCatalogProfilesResponseBody extends TeaModel {
    /**
     * <p>The request ID, which is used for troubleshooting. This is not an asynchronous task ID.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-0000-0000-000000000000</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The asynchronous profile tasks for each template.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;TemplateId&quot;:&quot;t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa&quot;,&quot;TaskId&quot;:&quot;00000000-0000-0000-0000-000000000001&quot;,&quot;Status&quot;:&quot;READY&quot;}]</p>
     */
    @NameInMap("Tasks")
    public java.util.List<GenerateSQLCatalogProfilesResponseBodyTasks> tasks;

    public static GenerateSQLCatalogProfilesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GenerateSQLCatalogProfilesResponseBody self = new GenerateSQLCatalogProfilesResponseBody();
        return TeaModel.build(map, self);
    }

    public GenerateSQLCatalogProfilesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GenerateSQLCatalogProfilesResponseBody setTasks(java.util.List<GenerateSQLCatalogProfilesResponseBodyTasks> tasks) {
        this.tasks = tasks;
        return this;
    }
    public java.util.List<GenerateSQLCatalogProfilesResponseBodyTasks> getTasks() {
        return this.tasks;
    }

    public static class GenerateSQLCatalogProfilesResponseBodyTasks extends TeaModel {
        /**
         * <p>The status of the current object. For a profile task, READY indicates that the task is complete, and PENDING or PROCESSING indicates that the task is accepted or in progress. To check the data progress status, you must also refer to CompleteThrough.</p>
         * 
         * <strong>example:</strong>
         * <p>READY</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The asynchronous task identifier. For switch tasks, use DescribeTaskInfo to query the task. For profile tasks, retrieve the status by reading ProfileStatus and ProfileTaskId in the template details.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-0000-0000-000000000001</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        /**
         * <p>The SQL template identifier. The format is t2_ followed by 64 lowercase hexadecimal characters. It is obtained from the template list of the current instance.</p>
         * 
         * <strong>example:</strong>
         * <p>t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa</p>
         */
        @NameInMap("TemplateId")
        public String templateId;

        public static GenerateSQLCatalogProfilesResponseBodyTasks build(java.util.Map<String, ?> map) throws Exception {
            GenerateSQLCatalogProfilesResponseBodyTasks self = new GenerateSQLCatalogProfilesResponseBodyTasks();
            return TeaModel.build(map, self);
        }

        public GenerateSQLCatalogProfilesResponseBodyTasks setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GenerateSQLCatalogProfilesResponseBodyTasks setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public GenerateSQLCatalogProfilesResponseBodyTasks setTemplateId(String templateId) {
            this.templateId = templateId;
            return this;
        }
        public String getTemplateId() {
            return this.templateId;
        }

    }

}
