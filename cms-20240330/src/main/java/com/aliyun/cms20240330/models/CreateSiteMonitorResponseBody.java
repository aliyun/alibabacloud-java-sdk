// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateSiteMonitorResponseBody extends TeaModel {
    /**
     * <p>The request ID of the API call.</p>
     * 
     * <strong>example:</strong>
     * <p>41E1B836-28DF-4732-9F2C-5A68BD11C204</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The information about the site monitoring task created in this request, including the task ID and task name.</p>
     */
    @NameInMap("taskInfo")
    public CreateSiteMonitorResponseBodyTaskInfo taskInfo;

    public static CreateSiteMonitorResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateSiteMonitorResponseBody self = new CreateSiteMonitorResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateSiteMonitorResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateSiteMonitorResponseBody setTaskInfo(CreateSiteMonitorResponseBodyTaskInfo taskInfo) {
        this.taskInfo = taskInfo;
        return this;
    }
    public CreateSiteMonitorResponseBodyTaskInfo getTaskInfo() {
        return this.taskInfo;
    }

    public static class CreateSiteMonitorResponseBodyTaskInfo extends TeaModel {
        /**
         * <p>The ID of the site monitoring task created in this request.</p>
         * 
         * <strong>example:</strong>
         * <p>249383d4-4e16-4c2b-85a7-5ab6d6cd70cb</p>
         */
        @NameInMap("taskId")
        public String taskId;

        /**
         * <p>The name of the site monitoring task created in this request.</p>
         * 
         * <strong>example:</strong>
         * <p>homepage_probe</p>
         */
        @NameInMap("taskName")
        public String taskName;

        public static CreateSiteMonitorResponseBodyTaskInfo build(java.util.Map<String, ?> map) throws Exception {
            CreateSiteMonitorResponseBodyTaskInfo self = new CreateSiteMonitorResponseBodyTaskInfo();
            return TeaModel.build(map, self);
        }

        public CreateSiteMonitorResponseBodyTaskInfo setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public CreateSiteMonitorResponseBodyTaskInfo setTaskName(String taskName) {
            this.taskName = taskName;
            return this;
        }
        public String getTaskName() {
            return this.taskName;
        }

    }

}
