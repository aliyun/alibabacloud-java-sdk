// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ImportAlertRulesResponseBody extends TeaModel {
    /**
     * <p>The business response code in the response body. The value is 200 when batch processing results are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The processing results of the current batch import. total is the number of rules processed individually, successCount is the number of successful imports, skippedCount is the number of skipped or failed rules, and results contains the individual processing results.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;total&quot;:1,&quot;successCount&quot;:1,&quot;skippedCount&quot;:0,&quot;results&quot;:[{&quot;ruleName&quot;:&quot;[node-alerts] HighCpuUsage&quot;,&quot;ruleId&quot;:&quot;2e3a241a-2b97-4d30-8454-4087ac104a5e&quot;,&quot;errorInfo&quot;:&quot;Imported successfully&quot;,&quot;success&quot;:true}]}</p>
     */
    @NameInMap("data")
    public Object data;

    /**
     * <p>The error description when the entire batch import fails. An example is the field-level error cause when the rule list is empty, which corresponds to ParameterInvalid (HTTP 400). The final prompt from the gateway may include a prefix. This field is omitted when batch results are returned normally. For the processing description of a single rule, see data.results[].errorInfo.</p>
     * 
     * <strong>example:</strong>
     * <p>No rules to import</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>6B175268-4F7A-4C18-9B2A-3D56E259F0C1</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the batch import request successfully returned processing results. When the value is true, you can check data.results[].success to confirm whether each rule was imported successfully.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static ImportAlertRulesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ImportAlertRulesResponseBody self = new ImportAlertRulesResponseBody();
        return TeaModel.build(map, self);
    }

    public ImportAlertRulesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ImportAlertRulesResponseBody setData(Object data) {
        this.data = data;
        return this;
    }
    public Object getData() {
        return this.data;
    }

    public ImportAlertRulesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ImportAlertRulesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ImportAlertRulesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
