// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeImageEventOperationConditionResponseBody extends TeaModel {
    /**
     * <p>The return code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The returned data.</p>
     */
    @NameInMap("Data")
    public DescribeImageEventOperationConditionResponseBodyData data;

    /**
     * <p>The message returned by the request.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>ADE57832-9666-511C-9A80-B87DE2E8****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: The request is successful.</li>
     * <li><strong>false</strong>: The request fails.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DescribeImageEventOperationConditionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeImageEventOperationConditionResponseBody self = new DescribeImageEventOperationConditionResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeImageEventOperationConditionResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeImageEventOperationConditionResponseBody setData(DescribeImageEventOperationConditionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DescribeImageEventOperationConditionResponseBodyData getData() {
        return this.data;
    }

    public DescribeImageEventOperationConditionResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeImageEventOperationConditionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeImageEventOperationConditionResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class DescribeImageEventOperationConditionResponseBodyDataOperationsConditions extends TeaModel {
        /**
         * <p>The condition key. Valid values:</p>
         * <ul>
         * <li><strong>MD5</strong>: MD5.</li>
         * <li><strong>PATH</strong>: Path.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>MD5</p>
         */
        @NameInMap("ConditionKey")
        public String conditionKey;

        /**
         * <p>The condition name.</p>
         * 
         * <strong>example:</strong>
         * <p>MD5</p>
         */
        @NameInMap("ConditionName")
        public String conditionName;

        /**
         * <p>The match types.</p>
         */
        @NameInMap("SupportedMisType")
        public java.util.List<String> supportedMisType;

        public static DescribeImageEventOperationConditionResponseBodyDataOperationsConditions build(java.util.Map<String, ?> map) throws Exception {
            DescribeImageEventOperationConditionResponseBodyDataOperationsConditions self = new DescribeImageEventOperationConditionResponseBodyDataOperationsConditions();
            return TeaModel.build(map, self);
        }

        public DescribeImageEventOperationConditionResponseBodyDataOperationsConditions setConditionKey(String conditionKey) {
            this.conditionKey = conditionKey;
            return this;
        }
        public String getConditionKey() {
            return this.conditionKey;
        }

        public DescribeImageEventOperationConditionResponseBodyDataOperationsConditions setConditionName(String conditionName) {
            this.conditionName = conditionName;
            return this;
        }
        public String getConditionName() {
            return this.conditionName;
        }

        public DescribeImageEventOperationConditionResponseBodyDataOperationsConditions setSupportedMisType(java.util.List<String> supportedMisType) {
            this.supportedMisType = supportedMisType;
            return this;
        }
        public java.util.List<String> getSupportedMisType() {
            return this.supportedMisType;
        }

    }

    public static class DescribeImageEventOperationConditionResponseBodyDataOperations extends TeaModel {
        /**
         * <p>The rule conditions.</p>
         */
        @NameInMap("Conditions")
        public java.util.List<DescribeImageEventOperationConditionResponseBodyDataOperationsConditions> conditions;

        /**
         * <p>The operation code. Valid values:</p>
         * <ul>
         * <li><strong>whitelist</strong>: Whitelist.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>whitelist</p>
         */
        @NameInMap("OperationCode")
        public String operationCode;

        /**
         * <p>The operation name.</p>
         * 
         * <strong>example:</strong>
         * <p>whitelist</p>
         */
        @NameInMap("OperationName")
        public String operationName;

        public static DescribeImageEventOperationConditionResponseBodyDataOperations build(java.util.Map<String, ?> map) throws Exception {
            DescribeImageEventOperationConditionResponseBodyDataOperations self = new DescribeImageEventOperationConditionResponseBodyDataOperations();
            return TeaModel.build(map, self);
        }

        public DescribeImageEventOperationConditionResponseBodyDataOperations setConditions(java.util.List<DescribeImageEventOperationConditionResponseBodyDataOperationsConditions> conditions) {
            this.conditions = conditions;
            return this;
        }
        public java.util.List<DescribeImageEventOperationConditionResponseBodyDataOperationsConditions> getConditions() {
            return this.conditions;
        }

        public DescribeImageEventOperationConditionResponseBodyDataOperations setOperationCode(String operationCode) {
            this.operationCode = operationCode;
            return this;
        }
        public String getOperationCode() {
            return this.operationCode;
        }

        public DescribeImageEventOperationConditionResponseBodyDataOperations setOperationName(String operationName) {
            this.operationName = operationName;
            return this;
        }
        public String getOperationName() {
            return this.operationName;
        }

    }

    public static class DescribeImageEventOperationConditionResponseBodyData extends TeaModel {
        /**
         * <p>The alerting type. Valid values:</p>
         * <ul>
         * <li><strong>sensitiveFile</strong>: Sensitive file.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>sensitiveFile</p>
         */
        @NameInMap("EventType")
        public String eventType;

        /**
         * <p>The list of operations.</p>
         */
        @NameInMap("Operations")
        public java.util.List<DescribeImageEventOperationConditionResponseBodyDataOperations> operations;

        /**
         * <p>The rule scopes.</p>
         */
        @NameInMap("Scenarios")
        public java.util.List<String> scenarios;

        public static DescribeImageEventOperationConditionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DescribeImageEventOperationConditionResponseBodyData self = new DescribeImageEventOperationConditionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DescribeImageEventOperationConditionResponseBodyData setEventType(String eventType) {
            this.eventType = eventType;
            return this;
        }
        public String getEventType() {
            return this.eventType;
        }

        public DescribeImageEventOperationConditionResponseBodyData setOperations(java.util.List<DescribeImageEventOperationConditionResponseBodyDataOperations> operations) {
            this.operations = operations;
            return this;
        }
        public java.util.List<DescribeImageEventOperationConditionResponseBodyDataOperations> getOperations() {
            return this.operations;
        }

        public DescribeImageEventOperationConditionResponseBodyData setScenarios(java.util.List<String> scenarios) {
            this.scenarios = scenarios;
            return this;
        }
        public java.util.List<String> getScenarios() {
            return this.scenarios;
        }

    }

}
