// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DescribeGatewayCategoriesResponseBody extends TeaModel {
    /**
     * <p>The gateway category. The following values are returned:</p>
     * <ul>
     * <li>Aliyun: Alibaba Cloud Cloud Storage Gateway.</li>
     * <li>Apsara: hybrid cloud array gateway.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Aliyun,Apsara</p>
     */
    @NameInMap("Categories")
    public String categories;

    /**
     * <p>The status code. A value of 200 indicates that the request was successful. Other values indicate that the request failed.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The message that is returned.</p>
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
     * <p>4DA9D8E2-2C27-5FD8-83D7-F0AA00C1****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request was successful. The following values are returned:</p>
     * <ul>
     * <li>true: The request was successful.</li>
     * <li>false: The request failed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DescribeGatewayCategoriesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeGatewayCategoriesResponseBody self = new DescribeGatewayCategoriesResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeGatewayCategoriesResponseBody setCategories(String categories) {
        this.categories = categories;
        return this;
    }
    public String getCategories() {
        return this.categories;
    }

    public DescribeGatewayCategoriesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeGatewayCategoriesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeGatewayCategoriesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeGatewayCategoriesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
