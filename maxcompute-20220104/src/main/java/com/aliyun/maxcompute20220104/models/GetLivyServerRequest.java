// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetLivyServerRequest extends TeaModel {
    /**
     * <p>Specifies whether to refresh the access token of the Livy server. If you set this parameter to true, a new token is generated. If this parameter is omitted or set to false, the server is directly queried.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("refresh_token")
    public Boolean refreshToken;

    public static GetLivyServerRequest build(java.util.Map<String, ?> map) throws Exception {
        GetLivyServerRequest self = new GetLivyServerRequest();
        return TeaModel.build(map, self);
    }

    public GetLivyServerRequest setRefreshToken(Boolean refreshToken) {
        this.refreshToken = refreshToken;
        return this;
    }
    public Boolean getRefreshToken() {
        return this.refreshToken;
    }

}
