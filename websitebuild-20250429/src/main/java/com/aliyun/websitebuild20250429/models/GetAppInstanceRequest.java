// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class GetAppInstanceRequest extends TeaModel {
    /**
     * <p>The business ID.</p>
     * 
     * <strong>example:</strong>
     * <p>WS20250801152639000005</p>
     */
    @NameInMap("BizId")
    public String bizId;

    /**
     * <p>Optional. Default value: false. If you explicitly set this parameter to true, you must specify BizId. Only the owner of the native instance can apply for a passwordless logon entry to the console.</p>
     */
    @NameInMap("IncludeInstanceLoginUrl")
    public Boolean includeInstanceLoginUrl;

    public static GetAppInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAppInstanceRequest self = new GetAppInstanceRequest();
        return TeaModel.build(map, self);
    }

    public GetAppInstanceRequest setBizId(String bizId) {
        this.bizId = bizId;
        return this;
    }
    public String getBizId() {
        return this.bizId;
    }

    public GetAppInstanceRequest setIncludeInstanceLoginUrl(Boolean includeInstanceLoginUrl) {
        this.includeInstanceLoginUrl = includeInstanceLoginUrl;
        return this;
    }
    public Boolean getIncludeInstanceLoginUrl() {
        return this.includeInstanceLoginUrl;
    }

}
