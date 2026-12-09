// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class UpdateJobField extends TeaModel {
    /**
     * <p>The expected value of the UpdateJob asynchronous operation.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;dlcxxx-master-0&quot;]</p>
     */
    @NameInMap("ExpectedValue")
    public String expectedValue;

    /**
     * <p>The field of the UpdateJob asynchronous operation.</p>
     * 
     * <strong>example:</strong>
     * <p>HotReplace</p>
     */
    @NameInMap("Field")
    public String field;

    /**
     * <p>The ID of the UpdateJob asynchronous operation.</p>
     * 
     * <strong>example:</strong>
     * <p>oper14xxx</p>
     */
    @NameInMap("OperationID")
    public String operationID;

    /**
     * <p>The error code of the UpdateJob asynchronous operation.</p>
     * 
     * <strong>example:</strong>
     * <p>Completed</p>
     */
    @NameInMap("ReasonCode")
    public String reasonCode;

    /**
     * <p>The error message of the UpdateJob asynchronous operation.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("ReasonMessage")
    public String reasonMessage;

    /**
     * <p>The status of the UpdateJob asynchronous operation.</p>
     * 
     * <strong>example:</strong>
     * <p>Succeeded</p>
     */
    @NameInMap("Status")
    public String status;

    public static UpdateJobField build(java.util.Map<String, ?> map) throws Exception {
        UpdateJobField self = new UpdateJobField();
        return TeaModel.build(map, self);
    }

    public UpdateJobField setExpectedValue(String expectedValue) {
        this.expectedValue = expectedValue;
        return this;
    }
    public String getExpectedValue() {
        return this.expectedValue;
    }

    public UpdateJobField setField(String field) {
        this.field = field;
        return this;
    }
    public String getField() {
        return this.field;
    }

    public UpdateJobField setOperationID(String operationID) {
        this.operationID = operationID;
        return this;
    }
    public String getOperationID() {
        return this.operationID;
    }

    public UpdateJobField setReasonCode(String reasonCode) {
        this.reasonCode = reasonCode;
        return this;
    }
    public String getReasonCode() {
        return this.reasonCode;
    }

    public UpdateJobField setReasonMessage(String reasonMessage) {
        this.reasonMessage = reasonMessage;
        return this;
    }
    public String getReasonMessage() {
        return this.reasonMessage;
    }

    public UpdateJobField setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
