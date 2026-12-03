// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class GetTenantPasswordStrategyResponseBody extends TeaModel {
    /**
     * <p>The list of alternative characters in the password policy.</p>
     */
    @NameInMap("AlternativeChars")
    public java.util.List<String> alternativeChars;

    /**
     * <p>The password length required by the password policy.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PasswordLength")
    public String passwordLength;

    /**
     * <p>The unique ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetTenantPasswordStrategyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetTenantPasswordStrategyResponseBody self = new GetTenantPasswordStrategyResponseBody();
        return TeaModel.build(map, self);
    }

    public GetTenantPasswordStrategyResponseBody setAlternativeChars(java.util.List<String> alternativeChars) {
        this.alternativeChars = alternativeChars;
        return this;
    }
    public java.util.List<String> getAlternativeChars() {
        return this.alternativeChars;
    }

    public GetTenantPasswordStrategyResponseBody setPasswordLength(String passwordLength) {
        this.passwordLength = passwordLength;
        return this;
    }
    public String getPasswordLength() {
        return this.passwordLength;
    }

    public GetTenantPasswordStrategyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
