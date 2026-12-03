// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class CancelSessionRunResponseBody extends TeaModel {
    /**
     * <p>本次操作返回的业务数据，字段含义见下级参数。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Data")
    public CancelSessionRunResponseBodyData data;

    /**
     * <p>请求的唯一标识，可用于定位本次调用。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>072a44b4-39bf-52c5-8427-55e9e2636c18</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CancelSessionRunResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CancelSessionRunResponseBody self = new CancelSessionRunResponseBody();
        return TeaModel.build(map, self);
    }

    public CancelSessionRunResponseBody setData(CancelSessionRunResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CancelSessionRunResponseBodyData getData() {
        return this.data;
    }

    public CancelSessionRunResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class CancelSessionRunResponseBodyData extends TeaModel {
        /**
         * <p>运行 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1cf936e7-dad9-5e91-97aa-b50a6c958174</p>
         */
        @NameInMap("RunId")
        public String runId;

        /**
         * <p>会话 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>b2a5b118-684c-513f-80c0-5265081790a8</p>
         */
        @NameInMap("SessionId")
        public String sessionId;

        /**
         * <p>本次观察到的状态。cancel_requested 后可接回原轮事件流或查询 GetSession。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>accepted</p>
         */
        @NameInMap("Status")
        public String status;

        public static CancelSessionRunResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CancelSessionRunResponseBodyData self = new CancelSessionRunResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CancelSessionRunResponseBodyData setRunId(String runId) {
            this.runId = runId;
            return this;
        }
        public String getRunId() {
            return this.runId;
        }

        public CancelSessionRunResponseBodyData setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public CancelSessionRunResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
