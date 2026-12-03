// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class SubmitSessionRunInputResponseBody extends TeaModel {
    /**
     * <p>本次操作返回的业务数据，字段含义见下级参数。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Data")
    public SubmitSessionRunInputResponseBodyData data;

    /**
     * <p>请求的唯一标识，可用于定位本次调用。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>072a44b4-39bf-52c5-8427-55e9e2636c18</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static SubmitSessionRunInputResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SubmitSessionRunInputResponseBody self = new SubmitSessionRunInputResponseBody();
        return TeaModel.build(map, self);
    }

    public SubmitSessionRunInputResponseBody setData(SubmitSessionRunInputResponseBodyData data) {
        this.data = data;
        return this;
    }
    public SubmitSessionRunInputResponseBodyData getData() {
        return this.data;
    }

    public SubmitSessionRunInputResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class SubmitSessionRunInputResponseBodyData extends TeaModel {
        /**
         * <p>调用方提交的补充输入标识。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>3be6bfba-66b0-524a-8e02-c5a88f5b71dc</p>
         */
        @NameInMap("InputId")
        public String inputId;

        /**
         * <p>该输入在目标轮内的受理顺序，从 1 开始。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Ordinal")
        public Long ordinal;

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
         * <p>这条补充输入的处理状态。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>accepted</p>
         */
        @NameInMap("Status")
        public String status;

        public static SubmitSessionRunInputResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            SubmitSessionRunInputResponseBodyData self = new SubmitSessionRunInputResponseBodyData();
            return TeaModel.build(map, self);
        }

        public SubmitSessionRunInputResponseBodyData setInputId(String inputId) {
            this.inputId = inputId;
            return this;
        }
        public String getInputId() {
            return this.inputId;
        }

        public SubmitSessionRunInputResponseBodyData setOrdinal(Long ordinal) {
            this.ordinal = ordinal;
            return this;
        }
        public Long getOrdinal() {
            return this.ordinal;
        }

        public SubmitSessionRunInputResponseBodyData setRunId(String runId) {
            this.runId = runId;
            return this;
        }
        public String getRunId() {
            return this.runId;
        }

        public SubmitSessionRunInputResponseBodyData setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public SubmitSessionRunInputResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
