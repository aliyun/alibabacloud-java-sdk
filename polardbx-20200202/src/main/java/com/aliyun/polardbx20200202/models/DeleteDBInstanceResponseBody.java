// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardbx20200202.models;

import com.aliyun.tea.*;

public class DeleteDBInstanceResponseBody extends TeaModel {
    /**
     * <p>The operation result.</p>
     */
    @NameInMap("Data")
    public DeleteDBInstanceResponseBodyData data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>9B2F3840-5C98-475C-B269-2D5C3A31797C</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DeleteDBInstanceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteDBInstanceResponseBody self = new DeleteDBInstanceResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteDBInstanceResponseBody setData(DeleteDBInstanceResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DeleteDBInstanceResponseBodyData getData() {
        return this.data;
    }

    public DeleteDBInstanceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DeleteDBInstanceResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the submitted resource deletion task. This ID is used only to associate the task and does not indicate that the resource deletion is complete or that the billing contract is terminated.</p>
         * 
         * <strong>example:</strong>
         * <p>3797497</p>
         */
        @NameInMap("TaskId")
        public Long taskId;

        public static DeleteDBInstanceResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DeleteDBInstanceResponseBodyData self = new DeleteDBInstanceResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DeleteDBInstanceResponseBodyData setTaskId(Long taskId) {
            this.taskId = taskId;
            return this;
        }
        public Long getTaskId() {
            return this.taskId;
        }

    }

}
