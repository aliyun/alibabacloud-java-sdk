// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class GetAppTranslateConfigRequest extends TeaModel {
    /**
     * <p>The business ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>WS20250731233102000001</p>
     */
    @NameInMap("BizId")
    public String bizId;

    public static GetAppTranslateConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAppTranslateConfigRequest self = new GetAppTranslateConfigRequest();
        return TeaModel.build(map, self);
    }

    public GetAppTranslateConfigRequest setBizId(String bizId) {
        this.bizId = bizId;
        return this;
    }
    public String getBizId() {
        return this.bizId;
    }

}
